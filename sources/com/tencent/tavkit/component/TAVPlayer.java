package com.tencent.tavkit.component;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.player.IPlayer;
import com.tencent.tav.player.OnCompositionUpdateListener;
import com.tencent.tav.player.Player;
import com.tencent.tav.player.PlayerItem;
import com.tencent.tav.player.PlayerLayer;
import com.tencent.tavkit.composition.TAVComposition;
import com.tencent.tavkit.composition.TAVSource;
import com.tencent.tavkit.composition.builder.TAVCompositionBuilder;

/* loaded from: classes13.dex */
public class TAVPlayer {
    public static final int VIDEO_PLAYER_HEIGHT = 960;
    public static final int VIDEO_PLAYER_WIDTH = 540;
    private AudioManager audioManager;
    private OnCompositionUpdateListener compositionUpdateListener;
    private Context context;
    private FrameLayout mPlayerLayout;
    private CMTimeRange playRange;
    private Player player;
    private IPlayer.PlayerListener playerListener;
    private PostUpdateThread postUpdateThread;
    private Surface surface;
    private int surfaceHeight;
    private int surfaceWidth;
    private TAVComposition tavComposition;
    private final String TAG = "GameTemplatePlayer@" + Integer.toHexString(hashCode());
    private boolean isAllowInterrupt = true;
    private boolean isAutoPlay = true;
    private boolean loopPlay = false;
    private float volume = 1.0f;
    private CMTime position = CMTime.CMTimeZero;
    private boolean videoTracksMerge = true;
    private boolean audioTracksMerge = true;
    private float rate = 1.0f;
    private int bgColor = -16777216;
    private boolean isResetting = false;
    private AudioManager.OnAudioFocusChangeListener audioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.tencent.tavkit.component.TAVPlayer.4
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i16) {
            if (i16 == -2 || i16 == -1) {
                if (TAVPlayer.this.isAllowInterrupt && TAVPlayer.this.player != null) {
                    TAVPlayer.this.player.pause();
                    return;
                }
                return;
            }
            if (i16 == 1 && TAVPlayer.this.player != null) {
                TAVPlayer.this.player.play();
            }
        }
    };

    public interface ICompositionBuilder extends OnCompositionUpdateListener {
        TAVComposition buildComposition();
    }

    public interface PlayerListener {
        void onPositionChanged(CMTime cMTime, CMTime cMTime2);

        void onStatusChanged(IPlayer.PlayerStatus playerStatus, Player player);
    }

    public class PostUpdateThread extends HandlerThread implements Handler.Callback {
        private static final int MSG_UNLOCK = 95;
        private static final int MSG_UPDATE = 223;
        private boolean autoPlay;
        private Handler handler;
        private volatile boolean msgLock;
        private ICompositionBuilder templateSource;

        private void doUnlockMsg() {
            if (this.msgLock) {
                this.msgLock = false;
                ICompositionBuilder iCompositionBuilder = this.templateSource;
                if (iCompositionBuilder != null) {
                    update(iCompositionBuilder, this.autoPlay);
                }
            }
        }

        private void doUpdateComposition(final ICompositionBuilder iCompositionBuilder, boolean z16) {
            unlockMsg(1000);
            TAVPlayer.this.updateComposition(iCompositionBuilder.buildComposition(), CMTime.CMTimeZero, z16, new OnCompositionUpdateListener() { // from class: com.tencent.tavkit.component.TAVPlayer.PostUpdateThread.1
                @Override // com.tencent.tav.player.OnCompositionUpdateListener
                public void onUpdated(Player player, boolean z17) {
                    iCompositionBuilder.onUpdated(player, z17);
                    PostUpdateThread.this.unlockMsg(0);
                }
            });
        }

        private void doUpdateMsg() {
            if (this.msgLock || this.templateSource == null) {
                return;
            }
            String unused = TAVPlayer.this.TAG;
            this.msgLock = true;
            doUpdateComposition(this.templateSource, this.autoPlay);
            this.templateSource = null;
            this.autoPlay = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void unlockMsg(int i16) {
            Logger.d(TAVPlayer.this.TAG, "unlockMsg() called thread = " + Thread.currentThread().getName());
            this.handler.removeMessages(95);
            this.handler.sendEmptyMessageDelayed(95, (long) i16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void update(ICompositionBuilder iCompositionBuilder, boolean z16) {
            Logger.d(TAVPlayer.this.TAG, "update() called with: thread = " + Thread.currentThread().getName() + ", templateSource = [" + iCompositionBuilder + "], autoPlay = [" + z16 + "]");
            this.templateSource = iCompositionBuilder;
            this.autoPlay = z16;
            this.handler.removeMessages(223);
            this.handler.sendEmptyMessage(223);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            Logger.d(TAVPlayer.this.TAG, "handleMessage() called with: msg = [" + message + "] msgLock = " + this.msgLock + ",templateSource = " + this.templateSource);
            int i16 = message.what;
            if (i16 == 95) {
                doUnlockMsg();
                return true;
            }
            if (i16 != 223) {
                return true;
            }
            doUpdateMsg();
            return true;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
        }

        public void release() {
            this.templateSource = null;
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.handler = null;
            }
            quit();
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            super.start();
            this.handler = new Handler(getLooper(), this);
        }

        private PostUpdateThread(String str) {
            super(str);
            this.msgLock = false;
        }
    }

    public TAVPlayer() {
    }

    private void abandonAudioFocus() {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return;
        }
        audioManager.abandonAudioFocus(this.audioFocusChangeListener);
    }

    private PlayerItem buildPlayerItem(TAVComposition tAVComposition) {
        Logger.d(this.TAG, "buildPlayerItem() called with: tavComposition = [" + tAVComposition + "]");
        TAVCompositionBuilder tAVCompositionBuilder = new TAVCompositionBuilder(tAVComposition);
        tAVCompositionBuilder.setVideoTracksMerge(this.videoTracksMerge);
        tAVCompositionBuilder.setAudioTracksMerge(this.audioTracksMerge);
        TAVSource tAVSourceBuildSource = tAVCompositionBuilder.buildSource();
        PlayerItem playerItem = new PlayerItem(tAVSourceBuildSource.getAsset());
        playerItem.setVideoComposition(tAVSourceBuildSource.getVideoComposition());
        playerItem.setAudioMix(tAVSourceBuildSource.getAudioMix());
        return playerItem;
    }

    private void initContentView() {
        FrameLayout frameLayout = this.mPlayerLayout;
        if (frameLayout == null) {
            return;
        }
        frameLayout.removeAllViews();
        TextureView textureView = new TextureView(this.context);
        textureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mPlayerLayout.addView(textureView);
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.tencent.tavkit.component.TAVPlayer.1
            private final String TAG = "GameTextureView@" + Integer.toHexString(hashCode());

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
                TAVPlayer.this.onSurfaceCreate(new Surface(surfaceTexture), i17, i16);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                TAVPlayer.this.onSurfaceDestory();
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
                TAVPlayer.this.onSurfaceSizeChanged(i16, i17);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
    }

    private Player newPlayer(PlayerItem playerItem, CMTime cMTime, boolean z16) {
        Logger.d(this.TAG, "newPlayer() called with: playerItem = [" + playerItem + "], position = [" + cMTime + "], autoPlay = [" + z16 + "]");
        Player player = new Player(playerItem);
        player.setPlayerListener(this.playerListener);
        player.setLoop(this.loopPlay);
        player.setRate(this.rate);
        player.setBgColor(this.bgColor);
        player.setPlayRange(this.playRange);
        player.setVolume(this.volume);
        player.seekToTime(cMTime);
        new PlayerLayer(this.surface, this.surfaceWidth, this.surfaceHeight).setPlayer(player);
        if (z16 && requestAudioFocus()) {
            player.play();
        }
        OnCompositionUpdateListener onCompositionUpdateListener = this.compositionUpdateListener;
        if (onCompositionUpdateListener != null) {
            onCompositionUpdateListener.onUpdated(player, false);
        }
        this.isResetting = false;
        return player;
    }

    private boolean requestAudioFocus() {
        Context context = this.context;
        if (context == null) {
            return true;
        }
        if (this.audioManager == null) {
            this.audioManager = (AudioManager) context.getSystemService("audio");
        }
        return this.audioManager.requestAudioFocus(this.audioFocusChangeListener, 3, 1) == 1;
    }

    public synchronized IPlayer.PlayerStatus getCurrentStatus() {
        Player player = this.player;
        if (player == null) {
            return IPlayer.PlayerStatus.ERROR;
        }
        return player.currentStatus();
    }

    public synchronized CMTime getDuration() {
        Player player = this.player;
        if (player != null) {
            return player.duration();
        }
        return CMTime.CMTimeZero;
    }

    public synchronized CMTime getPosition() {
        Player player = this.player;
        if (player != null) {
            return player.position();
        }
        return CMTime.CMTimeInvalid;
    }

    public synchronized float getVolume() {
        return this.volume;
    }

    public synchronized boolean isPlaying() {
        Player player = this.player;
        if (player == null) {
            return false;
        }
        return player.isPlaying();
    }

    public boolean isResetting() {
        return this.isResetting;
    }

    public void onSurfaceCreate(Surface surface, int i16, int i17) {
        this.surfaceWidth = i17;
        this.surfaceHeight = i16;
        this.surface = surface;
        updateComposition(this.tavComposition, this.position, this.isAutoPlay, this.compositionUpdateListener);
    }

    public void onSurfaceDestory() {
        Player player = this.player;
        if (player != null && !player.isReleased()) {
            this.position = this.player.position();
            this.player.release();
        }
        this.surface = null;
    }

    public void onSurfaceSizeChanged(int i16, int i17) {
        Player player = this.player;
        if (player != null) {
            player.updateViewport(i16, i17);
        }
    }

    public synchronized void pause() {
        Logger.d(this.TAG, "pause: player = " + this.player);
        if (this.player != null) {
            abandonAudioFocus();
            this.player.pause();
        } else {
            this.isAutoPlay = false;
        }
    }

    public synchronized void play() {
        Logger.d(this.TAG, "play: player = " + this.player);
        if (this.player == null) {
            this.isAutoPlay = true;
        } else if (requestAudioFocus()) {
            this.player.play();
        }
    }

    public synchronized void postUpdate(final TAVComposition tAVComposition, boolean z16) {
        postUpdate(new ICompositionBuilder() { // from class: com.tencent.tavkit.component.TAVPlayer.5
            @Override // com.tencent.tavkit.component.TAVPlayer.ICompositionBuilder
            public TAVComposition buildComposition() {
                return tAVComposition;
            }

            @Override // com.tencent.tav.player.OnCompositionUpdateListener
            public void onUpdated(Player player, boolean z17) {
            }
        }, z16);
    }

    public synchronized void release() {
        Logger.d(this.TAG, "release: player = " + this.player);
        Player player = this.player;
        if (player != null) {
            this.position = player.position();
            abandonAudioFocus();
            this.player.release();
            this.player = null;
        }
        PostUpdateThread postUpdateThread = this.postUpdateThread;
        if (postUpdateThread != null) {
            postUpdateThread.quit();
            this.postUpdateThread = null;
        }
        this.isResetting = false;
    }

    public synchronized void reset() {
        this.isResetting = true;
        initContentView();
    }

    public void seekToTime(CMTime cMTime) {
        Logger.d(this.TAG, "seekToTime() called with: cmTime = [" + cMTime + "],player = " + this.player);
        Player player = this.player;
        if (player != null) {
            player.seekToTime(cMTime);
        }
    }

    public void setAllowInterrupt(boolean z16) {
        this.isAllowInterrupt = z16;
    }

    public void setAudioTracksMerge(boolean z16) {
        this.audioTracksMerge = z16;
    }

    public synchronized void setAutoPlay(boolean z16) {
        this.isAutoPlay = z16;
    }

    public void setBgColor(int i16) {
        this.bgColor = i16;
        Player player = this.player;
        if (player != null) {
            player.setBgColor(i16);
        }
    }

    public synchronized void setLoopPlay(boolean z16) {
        Logger.d(this.TAG, "setLoopPlay() called with: loopPlay = [" + z16 + "],player = " + this.player);
        this.loopPlay = z16;
        Player player = this.player;
        if (player != null) {
            player.setLoop(z16);
        }
    }

    public synchronized void setPlayRange(CMTimeRange cMTimeRange) {
        Logger.d(this.TAG, "setPlayRange() called with: playRange = [" + cMTimeRange + "],player = " + this.player);
        this.playRange = cMTimeRange;
        Player player = this.player;
        if (player != null) {
            player.setPlayRange(cMTimeRange);
        }
    }

    public void setPlayerListener(final PlayerListener playerListener) {
        Logger.d(this.TAG, "setPlayerListener() called with: playerListener = [" + playerListener + "],player = " + this.player);
        setPlayerListener(new IPlayer.PlayerListener() { // from class: com.tencent.tavkit.component.TAVPlayer.2
            @Override // com.tencent.tav.player.IPlayer.PlayerListener
            public void onPositionChanged(CMTime cMTime) {
                if (playerListener == null || TAVPlayer.this.player == null) {
                    return;
                }
                playerListener.onPositionChanged(cMTime, TAVPlayer.this.player.duration());
            }

            @Override // com.tencent.tav.player.IPlayer.PlayerListener
            public void onStatusChanged(IPlayer.PlayerStatus playerStatus) {
                if (playerListener == null || TAVPlayer.this.player == null) {
                    return;
                }
                playerListener.onStatusChanged(playerStatus, TAVPlayer.this.player);
            }
        });
    }

    public synchronized void setRate(float f16) {
        Logger.d(this.TAG, "setLoopPlay() called with: loopPlay = [" + this.loopPlay + "],player = " + this.player);
        this.rate = f16;
        Player player = this.player;
        if (player != null) {
            player.setRate(f16);
        }
    }

    public void setVideoTracksMerge(boolean z16) {
        this.videoTracksMerge = z16;
    }

    public synchronized void setVolume(float f16) {
        Logger.d(this.TAG, "setVolume() called with: volume = [" + f16 + "],player = " + this.player);
        this.volume = f16;
        Player player = this.player;
        if (player != null) {
            player.setVolume(f16);
        }
    }

    public void updateComposition(TAVComposition tAVComposition, boolean z16) {
        updateComposition(tAVComposition, CMTime.CMTimeZero, z16);
    }

    public void updateComposition(TAVComposition tAVComposition, CMTime cMTime, boolean z16) {
        updateComposition(tAVComposition, cMTime, z16, null);
    }

    private void setPlayerListener(IPlayer.PlayerListener playerListener) {
        Logger.d(this.TAG, "setPlayerListener() called with: playerListener = [" + playerListener + "],player = " + this.player);
        this.playerListener = playerListener;
        Player player = this.player;
        if (player != null) {
            player.setPlayerListener(playerListener);
        }
    }

    public synchronized void postUpdate(ICompositionBuilder iCompositionBuilder, boolean z16) {
        if (this.postUpdateThread == null) {
            PostUpdateThread postUpdateThread = new PostUpdateThread("PostUpdateThread");
            this.postUpdateThread = postUpdateThread;
            postUpdateThread.start();
        }
        this.postUpdateThread.update(iCompositionBuilder, z16);
    }

    public void updateComposition(TAVComposition tAVComposition, final CMTime cMTime, final boolean z16, OnCompositionUpdateListener onCompositionUpdateListener) {
        Logger.d(this.TAG, "updateComposition() called with: tavComposition = [" + tAVComposition + "], position = [" + cMTime + "], autoPlay = [" + z16 + "]");
        this.tavComposition = tAVComposition;
        this.position = cMTime;
        this.compositionUpdateListener = onCompositionUpdateListener;
        if (tAVComposition == null) {
            this.isResetting = false;
            return;
        }
        if (this.surface == null) {
            this.isAutoPlay = z16;
            this.isResetting = false;
            return;
        }
        PlayerItem playerItemBuildPlayerItem = buildPlayerItem(tAVComposition);
        Player player = this.player;
        if (player != null && !player.isReleased()) {
            Player player2 = this.player;
            if (onCompositionUpdateListener == null) {
                onCompositionUpdateListener = new OnCompositionUpdateListener() { // from class: com.tencent.tavkit.component.TAVPlayer.3
                    @Override // com.tencent.tav.player.OnCompositionUpdateListener
                    public void onUpdated(Player player3, boolean z17) {
                        TAVPlayer.this.seekToTime(cMTime);
                        if (z16 && z17) {
                            TAVPlayer.this.play();
                        }
                        TAVPlayer.this.isResetting = false;
                    }
                };
            }
            player2.update(playerItemBuildPlayerItem, cMTime, onCompositionUpdateListener);
            this.compositionUpdateListener = null;
            return;
        }
        this.player = newPlayer(playerItemBuildPlayerItem, cMTime, z16);
    }

    public TAVPlayer(Surface surface, int i16, int i17) {
        onSurfaceCreate(surface, i17, i16);
    }

    public TAVPlayer(FrameLayout frameLayout) {
        this.context = frameLayout.getContext();
        this.mPlayerLayout = frameLayout;
        initContentView();
    }
}

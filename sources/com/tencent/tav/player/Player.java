package com.tencent.tav.player;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.tav.asset.Asset;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.RenderContextParams;
import com.tencent.tav.player.IPlayer;

/* loaded from: classes13.dex */
public class Player implements IPlayer, Handler.Callback {
    private static final int DEFAULT_MAX_CACHE_SIZE = 60;
    public static final String TAG = "PlayerThreadMain";
    public static final int TYPE_PROGRESS = 2;
    public static final int TYPE_STATES = 1;
    public static final int TYPE_VIEWPORT_UPDATE = 3;
    public static String time = "time";
    private AVPlayerActionAtItemEnd actionAtItemEnd;
    private Asset asset;
    private int bgColor;
    private PlayerItem currentItem;
    private ErrorMsg errMsg;
    private boolean loop;
    private AudioFocusHelper mAudioFocuser;
    private boolean mHasPostedSeek;
    private CMTime mLastSeekTargetTimeUs;
    Handler mMainHandler;
    private CMTimeRange mPlayRange;
    private PlayerThread mPlayThread;
    private IPlayer.PlayerListener mPlayerListener;
    private IPlayer.PlayerStatus mPlayerStatus;
    private CMTime mPosition;
    private CMTime mSeekTargetTimeUs;
    private boolean muted;
    private OnCompositionUpdateListener onCompositionUpdateListener;
    private PlayerLayer playerLayer;
    private float rate;
    private volatile boolean released;
    private PlayerStatus status;
    private OnViewportUpdateListener viewportUpdateListener;
    private float volume;

    /* loaded from: classes6.dex */
    public enum AVPlayerActionAtItemEnd {
        AVPlayerActionAtItemEndAdvance,
        AVPlayerActionAtItemEndPause,
        AVPlayerActionAtItemEndNone
    }

    /* loaded from: classes6.dex */
    public enum PlayerStatus {
        PlayerStatusUnknown,
        PlayerStatusReadyToPlay,
        PlayerStatusFailed
    }

    public Player(String str) {
        this(new PlayerItem(str));
    }

    private synchronized void checkAndReady() {
        if (this.mPlayerStatus == IPlayer.PlayerStatus.IDLE) {
            this.mPlayThread.sendMessage(1, FlattProperty.PROC_MM);
        }
    }

    public void bindLayer(PlayerLayer playerLayer) {
        this.playerLayer = playerLayer;
        this.currentItem.bindLayer(playerLayer);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized IPlayer.PlayerStatus currentStatus() {
        return this.mPlayerStatus;
    }

    public CMTime currentTime() {
        PlayerThread playerThread = this.mPlayThread;
        return playerThread == null ? CMTime.CMTimeZero : playerThread.getPosition();
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized CMTime duration() {
        Asset asset;
        asset = this.asset;
        return asset == null ? CMTime.CMTimeZero : asset.getDuration();
    }

    public void enAbleAudioFocus(Context context, boolean z16) {
        if (z16) {
            if (this.mAudioFocuser == null) {
                this.mAudioFocuser = new AudioFocusHelper(context, this);
            }
        } else {
            AudioFocusHelper audioFocusHelper = this.mAudioFocuser;
            if (audioFocusHelper != null) {
                audioFocusHelper.release();
            }
        }
    }

    public int getBgColor() {
        return this.bgColor;
    }

    public PlayerItem getCurrentItem() {
        return this.currentItem;
    }

    public ErrorMsg getErrMsg() {
        return this.errMsg;
    }

    public CGRect getGlViewport() {
        PlayerThread playerThread = this.mPlayThread;
        if (playerThread == null) {
            return null;
        }
        return playerThread.getGlViewportRect();
    }

    public float getRate() {
        return this.rate;
    }

    public RenderContextParams getRenderContextParams() {
        PlayerThread playerThread = this.mPlayThread;
        if (playerThread != null) {
            return playerThread.getRenderContextParams();
        }
        return null;
    }

    public PlayerStatus getStatus() {
        return this.status;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.released) {
            return false;
        }
        int i16 = message.what;
        if (i16 == 1) {
            IPlayer.PlayerStatus playerStatus = this.mPlayerStatus;
            PlayerStatusMsg playerStatusMsg = (PlayerStatusMsg) message.obj;
            IPlayer.PlayerStatus playerStatus2 = playerStatusMsg.getPlayerStatus();
            this.mPlayerStatus = playerStatus2;
            if (playerStatus == IPlayer.PlayerStatus.PLAYING && ((playerStatus2 == IPlayer.PlayerStatus.FINISHED || playerStatus2 == IPlayer.PlayerStatus.ERROR) && this.loop)) {
                synchronized (this) {
                    if (!this.mPlayThread.hasMessage(3) && !this.mPlayThread.hasMessage(6) && !this.mPlayThread.hasMessage(4) && !this.mPlayThread.hasMessage(11) && !this.mMainHandler.hasMessages(1)) {
                        CMTimeRange cMTimeRange = this.mPlayRange;
                        if (cMTimeRange == null || cMTimeRange.getDuration().getValue() <= 0) {
                            seekToTime(CMTime.CMTimeZero);
                        } else {
                            seekToTime(this.mPlayRange.getStart());
                        }
                        IPlayer.PlayerListener playerListener = this.mPlayerListener;
                        if (playerListener != null) {
                            playerListener.onStatusChanged(IPlayer.PlayerStatus.REPLAY);
                        }
                        play();
                    }
                }
            } else {
                IPlayer.PlayerListener playerListener2 = this.mPlayerListener;
                if (playerListener2 != null) {
                    playerListener2.onStatusChanged(playerStatus2);
                }
                if (this.mPlayerStatus == IPlayer.PlayerStatus.ERROR) {
                    this.errMsg = new ErrorMsg(-1, playerStatusMsg.getErrorMsg());
                }
            }
        } else if (i16 == 2) {
            this.mPosition = (CMTime) message.obj;
            if (this.mPlayerListener != null && !this.mMainHandler.hasMessages(2)) {
                this.mPlayerListener.onPositionChanged(this.mPosition);
            }
            CMTimeRange cMTimeRange2 = this.mPlayRange;
            if (cMTimeRange2 != null && !this.mPosition.smallThan(cMTimeRange2.getEnd()) && isPlaying()) {
                if (this.loop) {
                    IPlayer.PlayerListener playerListener3 = this.mPlayerListener;
                    if (playerListener3 != null) {
                        playerListener3.onStatusChanged(IPlayer.PlayerStatus.REPLAY);
                    }
                    seekToTime(this.mPlayRange.getStart());
                } else {
                    pause();
                }
            }
        } else {
            if (i16 != 3) {
                return false;
            }
            OnViewportUpdateListener onViewportUpdateListener = this.viewportUpdateListener;
            if (onViewportUpdateListener != null) {
                Object obj = message.obj;
                if (obj instanceof CGRect) {
                    onViewportUpdateListener.onViewportUpdate(((CGRect) obj).m289clone());
                }
            }
        }
        return true;
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized boolean isPlaying() {
        return this.mPlayerStatus == IPlayer.PlayerStatus.PLAYING;
    }

    public synchronized boolean isReleased() {
        return this.released;
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void pause() {
        if (this.released) {
            return;
        }
        this.mPlayThread.removeReadSampleMessage();
        this.mPlayThread.enableScheduleNext(false);
        this.mPlayThread.sendMessage(3, FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void play() {
        if (this.released) {
            return;
        }
        CMTimeRange cMTimeRange = this.mPlayRange;
        if (cMTimeRange != null && !cMTimeRange.containsTime(currentTime())) {
            seekToTime(this.mPlayRange.getStart());
        }
        this.mPlayThread.sendMessage(2, FlattProperty.PROC_MM);
        AudioFocusHelper audioFocusHelper = this.mAudioFocuser;
        if (audioFocusHelper != null) {
            audioFocusHelper.requestFocus();
        }
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized CMTime position() {
        PlayerThread playerThread;
        playerThread = this.mPlayThread;
        return playerThread == null ? CMTime.CMTimeZero : playerThread.getPosition();
    }

    public void prepare(PlayerPrepareListener playerPrepareListener) {
        IPlayer.PlayerStatus playerStatus = IPlayer.PlayerStatus.IDLE;
    }

    public void readSnapShootBitmap(OnReadSnapShootListener onReadSnapShootListener) {
        PlayerThread playerThread = this.mPlayThread;
        if (playerThread == null) {
            return;
        }
        playerThread.sendMessage(24, onReadSnapShootListener, "readSnapShootBitmap");
    }

    public void refreshSurface(Callback callback) {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(26, callback, FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void release() {
        release(null);
    }

    public void replaceCurrentItemWithPlayerItem(PlayerItem playerItem) {
        update(playerItem, position());
    }

    public void seekToTime(CMTime cMTime) {
        seekToTime(cMTime, null);
    }

    public void setBgColor(int i16) {
        this.bgColor = i16;
    }

    public void setGetTavExtraListener(OnGetTavExtraListener onGetTavExtraListener) {
        PlayerThread playerThread = this.mPlayThread;
        if (playerThread != null) {
            playerThread.sendMessage(25, onGetTavExtraListener, "setGetTavExtraListener");
        }
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void setLoop(boolean z16) {
        this.loop = z16;
    }

    @Override // com.tencent.tav.player.IPlayer
    public void setOnCompositionUpdateListener(OnCompositionUpdateListener onCompositionUpdateListener) {
        this.onCompositionUpdateListener = onCompositionUpdateListener;
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void setPlayRange(CMTimeRange cMTimeRange) {
        this.mPlayRange = cMTimeRange;
        if (cMTimeRange != null && !cMTimeRange.containsTime(currentTime()) && isPlaying()) {
            seekToTime(cMTimeRange.getStart());
        }
        this.mPlayThread.setPlayRange(cMTimeRange);
    }

    @Override // com.tencent.tav.player.IPlayer
    public void setPlayerListener(IPlayer.PlayerListener playerListener) {
        this.mPlayerListener = playerListener;
    }

    public void setRate(float f16) {
        setRate(f16, 60);
    }

    public void setRateAtTimeAndHostTime(float f16, CMTime cMTime, CMTime cMTime2) {
    }

    public void setRenderContextParams(RenderContextParams renderContextParams) {
        PlayerThread playerThread = this.mPlayThread;
        if (playerThread != null) {
            playerThread.setRenderContextParams(renderContextParams);
        }
    }

    public void setViewportUpdateListener(OnViewportUpdateListener onViewportUpdateListener) {
        this.viewportUpdateListener = onViewportUpdateListener;
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void setVolume(float f16) {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(7, Float.valueOf(f16), FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void stop() {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(4, Boolean.TRUE, FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void update(PlayerItem playerItem, CMTime cMTime) {
        if (this.released) {
            return;
        }
        this.currentItem = playerItem;
        this.asset = playerItem.getAsset();
        this.currentItem.updateDecoderTrack();
        this.mMainHandler.removeMessages(2);
        this.mPlayThread.removePendingUpdateCompositionMessage();
        this.mPlayThread.updatePositionRightAway(cMTime);
        this.mPlayThread.removeReadSampleMessage();
        this.mPlayThread.enableScheduleNext(false);
        this.mPlayThread.sendMessage(11, new UpdateCompositionMessage(playerItem, this.onCompositionUpdateListener), "update clips");
        this.mLastSeekTargetTimeUs = CMTime.CMTimeZero;
    }

    public synchronized void updateAllProperties() {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(20, FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void updateAudioClipsProperties() {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(22, FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void updateAudioVolumeProperties() {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(23, FlattProperty.PROC_MM);
    }

    public synchronized void updateProperties() {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(10, FlattProperty.PROC_MM);
    }

    public void updateViewport(int i16, int i17) {
        if (this.released) {
            return;
        }
        this.mPlayThread.sendMessage(21, new CGSize(i16, i17), FlattProperty.PROC_MM);
    }

    @Override // com.tencent.tav.player.IPlayer
    public int videoHeight() {
        PlayerItem playerItem = this.currentItem;
        if (playerItem == null) {
            return 0;
        }
        return (int) playerItem.getPresentationSize().height;
    }

    @Override // com.tencent.tav.player.IPlayer
    public int videoWidth() {
        PlayerItem playerItem = this.currentItem;
        if (playerItem == null) {
            return 0;
        }
        return (int) playerItem.getPresentationSize().width;
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void waitForRelease(long j16) {
    }

    public Player(PlayerItem playerItem) {
        this.mPlayerStatus = IPlayer.PlayerStatus.IDLE;
        this.loop = false;
        this.released = false;
        this.bgColor = -16777216;
        this.currentItem = playerItem;
        this.mMainHandler = new Handler(Looper.getMainLooper(), this);
        this.asset = this.currentItem.getAsset();
        this.currentItem.start(this);
        this.mPlayThread = this.currentItem.getPlayerThreadMain();
    }

    public void seekToTime(CMTime cMTime, CMTime cMTime2, CMTime cMTime3) {
        seekToTime(cMTime, cMTime2, cMTime3, null);
    }

    public void setRate(float f16, int i16) {
        IPlayer.PlayerStatus playerStatus = this.mPlayerStatus;
        if (playerStatus == IPlayer.PlayerStatus.PLAYING || playerStatus == IPlayer.PlayerStatus.PAUSED) {
            return;
        }
        this.rate = f16;
        this.currentItem.setRate(f16, i16);
    }

    @Override // com.tencent.tav.player.IPlayer
    public synchronized void release(Runnable runnable) {
        if (!this.released) {
            this.released = true;
            this.mMainHandler.removeCallbacksAndMessages(null);
            this.mMainHandler = null;
            this.mPlayThread.sendMessage(4, FlattProperty.PROC_MM);
            this.mPlayThread.sendMessage(6, runnable, FlattProperty.PROC_MM);
            this.mPlayThread = null;
            AudioFocusHelper audioFocusHelper = this.mAudioFocuser;
            if (audioFocusHelper != null) {
                audioFocusHelper.release();
            }
            PlayerItem playerItem = this.currentItem;
            if (playerItem != null) {
                playerItem.release();
            }
            this.currentItem = null;
        }
    }

    @Override // com.tencent.tav.player.IPlayer
    public void seekToTime(CMTime cMTime, Callback callback) {
        CMTime cMTime2 = CMTime.CMTimeZero;
        seekToTime(cMTime, cMTime2, cMTime2, callback);
    }

    public void seekToTime(CMTime cMTime, CMTime cMTime2, CMTime cMTime3, Callback callback) {
        if (this.released) {
            return;
        }
        this.mSeekTargetTimeUs = cMTime;
        this.mLastSeekTargetTimeUs = cMTime;
        this.mPlayThread.updatePositionRightAway(cMTime);
        this.mPlayThread.enableScheduleNext(true);
        this.mPlayThread.cancelAllPendingSeeks();
        this.mPlayThread.sendMessage(5, this.mSeekTargetTimeUs, FlattProperty.PROC_MM, callback);
    }

    public synchronized void update(PlayerItem playerItem, CMTime cMTime, final OnCompositionUpdateListener onCompositionUpdateListener) {
        if (this.released) {
            return;
        }
        this.currentItem = playerItem;
        this.asset = playerItem.getAsset();
        this.currentItem.updateDecoderTrack();
        this.mMainHandler.removeMessages(2);
        this.mPlayThread.removePendingUpdateCompositionMessage();
        this.mPlayThread.updatePositionRightAway(cMTime);
        this.mPlayThread.removeReadSampleMessage();
        this.mPlayThread.enableScheduleNext(false);
        this.mPlayThread.sendMessage(11, new UpdateCompositionMessage(playerItem, new OnCompositionUpdateListener() { // from class: com.tencent.tav.player.Player.1
            @Override // com.tencent.tav.player.OnCompositionUpdateListener
            public void onUpdated(Player player, boolean z16) {
                OnCompositionUpdateListener onCompositionUpdateListener2 = onCompositionUpdateListener;
                if (onCompositionUpdateListener2 != null) {
                    onCompositionUpdateListener2.onUpdated(player, z16);
                }
                if (Player.this.onCompositionUpdateListener != null) {
                    Player.this.onCompositionUpdateListener.onUpdated(player, z16);
                }
            }
        }), "update clips");
        this.mLastSeekTargetTimeUs = CMTime.CMTimeZero;
    }
}

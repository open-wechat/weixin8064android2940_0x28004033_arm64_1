package com.tencent.thumbplayer.adapter.player.systemplayer;

import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPThreadPool;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class TPAsyncMediaPlayer extends TPMediaPlayer {
    private static final String TAG = "TPThumbPlayer[TPAsyncMediaPlayer.java]";
    private static final int TP_MEDIAPLAYER_MSG_PAUSE = 3;
    private static final int TP_MEDIAPLAYER_MSG_RELEASE = 8;
    private static final int TP_MEDIAPLAYER_MSG_RESET = 7;
    private static final int TP_MEDIAPLAYER_MSG_SEEK = 4;
    private static final int TP_MEDIAPLAYER_MSG_SEEK_BY_MODE = 5;
    private static final int TP_MEDIAPLAYER_MSG_SETSURFACE = 1;
    private static final int TP_MEDIAPLAYER_MSG_SET_PLAY_PARAM = 9;
    private static final int TP_MEDIAPLAYER_MSG_START = 2;
    private static final int TP_MEDIAPLAYER_MSG_STOP = 6;
    private static final int WAIT_STOP_TIMEOUT = 2500;
    private MediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    private final Object mStopCondition = new Object();
    private final Object mResetCondition = new Object();
    private final Object mReleaseCondition = new Object();
    private long mLastSeekPos = 0;
    private boolean mIsSeeking = false;
    private final Object mStateLock = new Object();
    private MediaPlayer.OnSeekCompleteListener mOnSeekCompleteListenerInner = new MediaPlayer.OnSeekCompleteListener() { // from class: com.tencent.thumbplayer.adapter.player.systemplayer.TPAsyncMediaPlayer.1
        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            synchronized (TPAsyncMediaPlayer.this.mStateLock) {
                TPAsyncMediaPlayer.this.mIsSeeking = false;
            }
            MediaPlayer.OnSeekCompleteListener onSeekCompleteListener = TPAsyncMediaPlayer.this.mOnSeekCompleteListener;
            if (onSeekCompleteListener != null) {
                onSeekCompleteListener.onSeekComplete(mediaPlayer);
            }
        }
    };
    private HandlerThread mHandlerThread = TPThreadPool.getInstance().obtainShareThread();
    private EventHandler mEventHandler = new EventHandler(this.mHandlerThread.getLooper(), this);

    public static class EventHandler extends Handler {
        private WeakReference<TPAsyncMediaPlayer> mWeakRef;

        public EventHandler(Looper looper, TPAsyncMediaPlayer tPAsyncMediaPlayer) {
            super(looper);
            this.mWeakRef = new WeakReference<>(tPAsyncMediaPlayer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IllegalStateException {
            TPLogUtil.i(TPAsyncMediaPlayer.TAG, "EventHandler msg msg.what: " + message.what + ", value: " + message.what + ", arg1: " + message.arg1 + ", arg2: " + message.arg2);
            TPAsyncMediaPlayer tPAsyncMediaPlayer = this.mWeakRef.get();
            if (tPAsyncMediaPlayer == null) {
                TPLogUtil.e(TPAsyncMediaPlayer.TAG, "mWeakRef is null");
            }
            switch (message.what) {
                case 1:
                    tPAsyncMediaPlayer.handleSetSurface(message);
                    break;
                case 2:
                    tPAsyncMediaPlayer.handleStart();
                    break;
                case 3:
                    tPAsyncMediaPlayer.handlePause();
                    break;
                case 4:
                    tPAsyncMediaPlayer.handleSeekTo(message);
                    break;
                case 5:
                    tPAsyncMediaPlayer.handleSeekToByMode(message);
                    break;
                case 6:
                    tPAsyncMediaPlayer.handleStop();
                    break;
                case 7:
                    tPAsyncMediaPlayer.handleReset();
                    break;
                case 8:
                    tPAsyncMediaPlayer.handleRelease();
                    break;
                case 9:
                    tPAsyncMediaPlayer.handleSetPlaybackParams(message);
                    break;
                default:
                    TPLogUtil.i(TPAsyncMediaPlayer.TAG, "eventHandler unknow msg");
                    break;
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.TPMediaPlayer, android.media.MediaPlayer
    public int getCurrentPosition() {
        return this.mIsSeeking ? (int) this.mLastSeekPos : super.getCurrentPosition();
    }

    public void handlePause() throws IllegalStateException {
        try {
            super.pause();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16);
        }
    }

    public void handleRelease() {
        try {
            super.release();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16);
        }
        TPThreadPool.getInstance().recycle(this.mHandlerThread, this.mEventHandler);
        this.mHandlerThread = null;
        this.mEventHandler = null;
        synchronized (this.mReleaseCondition) {
            this.mReleaseCondition.notify();
        }
    }

    public void handleReset() {
        try {
            super.reset();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16);
        }
        synchronized (this.mResetCondition) {
            this.mResetCondition.notify();
        }
    }

    public void handleSeekTo(Message message) {
        synchronized (this.mStateLock) {
            try {
                super.seekTo(message.arg1);
            } catch (Exception e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    public void handleSeekToByMode(Message message) {
        synchronized (this.mStateLock) {
            try {
                super.seekTo(((Long) message.obj).longValue(), message.arg1);
            } catch (Exception e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    public void handleSetPlaybackParams(Message message) {
        try {
            super.setPlaybackParams((PlaybackParams) message.obj);
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16);
        }
    }

    public void handleSetSurface(Message message) {
        super.setSurface((Surface) message.obj);
    }

    public void handleStart() throws IllegalStateException {
        try {
            super.start();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16);
        }
    }

    public void handleStop() {
        try {
            super.stop();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, e16);
        }
        synchronized (this.mStopCondition) {
            this.mStopCondition.notify();
        }
    }

    @Override // android.media.MediaPlayer
    public void pause() {
        this.mEventHandler.sendEmptyMessage(3);
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.TPMediaPlayer, android.media.MediaPlayer
    public void release() {
        synchronized (this.mReleaseCondition) {
            this.mEventHandler.sendEmptyMessage(8);
            try {
                this.mReleaseCondition.wait(2500L);
            } catch (InterruptedException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.TPMediaPlayer, android.media.MediaPlayer
    public void reset() {
        synchronized (this.mResetCondition) {
            this.mEventHandler.sendEmptyMessage(7);
            try {
                this.mResetCondition.wait(2500L);
            } catch (InterruptedException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    @Override // android.media.MediaPlayer
    public void seekTo(int i16) {
        synchronized (this.mStateLock) {
            this.mLastSeekPos = i16;
            this.mIsSeeking = true;
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.arg1 = i16;
            this.mEventHandler.sendMessage(messageObtain);
        }
    }

    @Override // android.media.MediaPlayer
    public void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.mOnSeekCompleteListener = onSeekCompleteListener;
        super.setOnSeekCompleteListener(this.mOnSeekCompleteListenerInner);
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.TPMediaPlayer, android.media.MediaPlayer
    public void setPlaybackParams(PlaybackParams playbackParams) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 9;
        messageObtain.obj = playbackParams;
        this.mEventHandler.sendMessage(messageObtain);
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.TPMediaPlayer, android.media.MediaPlayer
    public void setSurface(Surface surface) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = surface;
        this.mEventHandler.sendMessage(messageObtain);
    }

    @Override // android.media.MediaPlayer
    public void start() {
        this.mEventHandler.sendEmptyMessage(2);
    }

    @Override // com.tencent.thumbplayer.adapter.player.systemplayer.TPMediaPlayer, android.media.MediaPlayer
    public void stop() {
        synchronized (this.mStopCondition) {
            this.mEventHandler.sendEmptyMessage(6);
            try {
                this.mStopCondition.wait(2500L);
            } catch (InterruptedException e16) {
                TPLogUtil.e(TAG, e16);
            }
        }
    }

    @Override // android.media.MediaPlayer
    public void seekTo(long j16, int i16) {
        synchronized (this.mStateLock) {
            this.mLastSeekPos = j16;
            this.mIsSeeking = true;
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            messageObtain.arg1 = i16;
            messageObtain.obj = Long.valueOf(j16);
            this.mEventHandler.sendMessage(messageObtain);
        }
    }
}

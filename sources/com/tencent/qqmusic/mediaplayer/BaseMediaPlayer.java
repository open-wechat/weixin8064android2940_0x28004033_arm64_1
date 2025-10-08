package com.tencent.qqmusic.mediaplayer;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;
import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.network.IMediaHTTPService;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory;
import com.tencent.qqmusic.mediaplayer.upstream.UriLoader;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.File;
import java.io.FileDescriptor;

/* loaded from: classes13.dex */
public abstract class BaseMediaPlayer {
    public static final int DECODER_TYPE_ANDROID_MEDIA_PLAYER = 0;
    public static final int DECODER_TYPE_MEDIA_CODEC = 2;
    public static final int DECODER_TYPE_SOFT = 1;
    private static final String TAG = "BaseMediaPlayer";
    private long startTime = 0;
    private long duration = 0;
    private boolean isPaused = false;
    protected String mCacheDir = null;

    public abstract void TransferStateTo(int i16);

    public abstract void addAudioListener(IAudioListener iAudioListener);

    public abstract SeekTable createSeekTable();

    public abstract void flush();

    public long getCurPlayTime() {
        if (this.startTime <= 0) {
            return 0L;
        }
        return this.isPaused ? this.duration : (this.duration + SystemClock.elapsedRealtime()) - this.startTime;
    }

    public abstract AudioInformation getCurrentAudioInformation();

    public abstract long getCurrentPosition();

    public abstract long getCurrentPositionFromFile();

    public abstract int getDecoderType();

    public abstract int getDuration();

    public abstract int getPlayerState();

    public abstract int getSessionId();

    public abstract boolean isPlaying();

    public void notifyPauseSong() {
        this.isPaused = true;
        if (this.startTime > 0) {
            this.duration += SystemClock.elapsedRealtime() - this.startTime;
        }
    }

    public void notifyStartPlaySong() {
        this.isPaused = false;
        this.startTime = SystemClock.elapsedRealtime();
    }

    public abstract void pause();

    public abstract void pauseRealTime();

    public abstract void prepare();

    public abstract void prepareAsync();

    public abstract void release();

    public abstract void removeAudioListener(IAudioListener iAudioListener);

    public abstract void reset();

    public abstract void seekTo(int i16);

    public abstract void setAudioStreamType(int i16);

    public abstract void setDataSource(Context context, Uri uri);

    public abstract void setDataSource(Context context, UriLoader uriLoader);

    public abstract void setDataSource(TrackInfo trackInfo);

    public abstract void setDataSource(IMediaHTTPService iMediaHTTPService, Uri uri);

    public abstract void setDataSource(IDataSourceFactory iDataSourceFactory);

    public abstract void setDataSource(FileDescriptor fileDescriptor);

    public abstract void setDataSource(String str);

    public void setLeastCommonMultiple(int i16) {
    }

    public void setOnlinePlayCacheDir(String str) {
        if (new File(str).isDirectory()) {
            this.mCacheDir = str;
            return;
        }
        Logger.e(TAG, "setOnlinePlayCacheDir cacheDir is invalid! cacheDir = " + str);
    }

    public void setPlayLocalPath(String str) {
    }

    public abstract void setPlayerListenerCallback(PlayerListenerCallback playerListenerCallback);

    public abstract void setVolume(float f16, float f17);

    public abstract void setWakeMode(Context context, int i16);

    public abstract void start();

    public abstract void stop();
}

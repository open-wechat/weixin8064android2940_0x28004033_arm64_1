package com.tencent.qqmusic.mediaplayer.upstream;

import android.text.TextUtils;
import android.util.Pair;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.BaseMediaPlayer;
import com.tencent.qqmusic.mediaplayer.PlayerListenerCallback;
import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.File;
import java.io.IOException;

/* loaded from: classes13.dex */
public class TrackDataSource implements IDataSource, PlayerListenerCallback {
    private static final String TAG = "TrackDataSource";
    private IDataSource mDataSource;
    private long mEndBytePosition;
    private long mStartBytePosition;
    private long mStartTimePosition;
    private TrackInfo mTrackInfo;
    private TrackStateCallback mTrackStateCallback;

    public interface TrackStateCallback {
        void onTrackPrepared(TrackInfo trackInfo);
    }

    public TrackDataSource(TrackInfo trackInfo) throws DataSourceException {
        String uri = trackInfo.getUri();
        if (TextUtils.isEmpty(trackInfo.getUri())) {
            throw new DataSourceException(-1, "track info has no media file path!", null);
        }
        if (!new File(uri).exists()) {
            throw new DataSourceException(-1, "track info's media file not exists!", null);
        }
        this.mDataSource = new FileDataSource(trackInfo.getUri());
        this.mTrackInfo = trackInfo;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mDataSource.close();
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        return this.mDataSource.getAudioType();
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        return this.mDataSource.getSize();
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onBufferingUpdate(BaseMediaPlayer baseMediaPlayer, int i16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onCompletion(BaseMediaPlayer baseMediaPlayer) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onError(BaseMediaPlayer baseMediaPlayer, int i16, int i17, int i18) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onPrepared(BaseMediaPlayer baseMediaPlayer) {
        SeekTable seekTableCreateSeekTable;
        try {
            this.mDataSource.open();
            long size = this.mDataSource.getSize();
            try {
                seekTableCreateSeekTable = baseMediaPlayer.createSeekTable();
            } catch (IllegalStateException e16) {
                Logger.e(TAG, "createSeekTable ex occurred!!", e16);
                seekTableCreateSeekTable = null;
            }
            if (seekTableCreateSeekTable == null) {
                Logger.e(TAG, "createSeekTable is null, return");
                return;
            }
            Pair<Long, Long> range = this.mTrackInfo.getRange();
            Logger.i(TAG, "start time: " + range.first + ", end time: " + range.second);
            if (((Long) range.first).longValue() > ((Long) range.second).longValue()) {
                Logger.e(TAG, "start range larger, return");
                return;
            }
            this.mStartTimePosition = ((Long) range.first).longValue();
            long jSeek = seekTableCreateSeekTable.seek(((Long) range.first).longValue());
            long jSeek2 = seekTableCreateSeekTable.seek(((Long) range.second).longValue());
            if (size > 0 && jSeek > size) {
                Logger.e(TAG, "startBytePosition larger than size!");
                return;
            }
            if (size <= 0 || jSeek2 <= size) {
                size = jSeek2;
            }
            this.mStartBytePosition = jSeek;
            this.mEndBytePosition = size;
            Logger.i(TAG, "start byte: " + this.mStartBytePosition + ", end byte: " + this.mEndBytePosition);
            TrackStateCallback trackStateCallback = this.mTrackStateCallback;
            if (trackStateCallback != null) {
                trackStateCallback.onTrackPrepared(this.mTrackInfo);
            }
        } catch (IOException e17) {
            Logger.e(TAG, "dataSource open failed!", e17);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onSeekComplete(BaseMediaPlayer baseMediaPlayer, int i16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onStarted(BaseMediaPlayer baseMediaPlayer) {
        baseMediaPlayer.seekTo(0);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onStateChanged(BaseMediaPlayer baseMediaPlayer, int i16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        this.mDataSource.open();
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        long j17 = this.mEndBytePosition;
        if (j17 <= 0 || j16 <= j17) {
            return this.mDataSource.readAt(j16, bArr, i16, i17);
        }
        return -1;
    }

    public void setEndBytePosition(long j16) {
        this.mEndBytePosition = j16;
    }

    public void setTrackStateCallback(TrackStateCallback trackStateCallback) {
        this.mTrackStateCallback = trackStateCallback;
    }
}

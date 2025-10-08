package com.tencent.qqmusic.mediaplayer;

import android.os.Looper;
import com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo;
import com.tencent.qqmusic.mediaplayer.codec.NativeDecoder;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.TrackDataSource;
import com.tencent.qqmusic.mediaplayer.util.Logger;

/* loaded from: classes13.dex */
class TrackCorePlayer extends CorePlayer implements TrackDataSource.TrackStateCallback {
    private static final String TAG = "TrackCorePlayer";
    private long mStartPosition;

    public TrackCorePlayer(IDataSource iDataSource, PlayerCallback playerCallback, Looper looper, QMThreadExecutor qMThreadExecutor) {
        super(iDataSource, null, playerCallback, looper, new NativeDecoder(), qMThreadExecutor);
        this.mStartPosition = 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.CorePlayer
    public long getCurPosition() {
        return super.getCurPosition() - this.mStartPosition;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.TrackDataSource.TrackStateCallback
    public void onTrackPrepared(TrackInfo trackInfo) {
        this.mStartPosition = ((Long) trackInfo.getRange().first).longValue();
        long jLongValue = ((Long) trackInfo.getRange().second).longValue();
        long jLongValue2 = ((Long) trackInfo.getRange().first).longValue();
        Logger.i(TAG, "onTrackPrepared, start byte: " + jLongValue2 + ", end byte: " + jLongValue);
        this.mInformation.setDuration(jLongValue - jLongValue2);
    }

    @Override // com.tencent.qqmusic.mediaplayer.CorePlayer
    public void seek(int i16) {
        int i17 = (int) (i16 + this.mStartPosition);
        Logger.i(TAG, "seek, position: " + i16 + " ,realseek: " + i17);
        super.seek(i17);
    }
}

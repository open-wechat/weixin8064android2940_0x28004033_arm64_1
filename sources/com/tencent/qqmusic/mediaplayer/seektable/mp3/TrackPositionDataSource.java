package com.tencent.qqmusic.mediaplayer.seektable.mp3;

import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;

/* loaded from: classes14.dex */
class TrackPositionDataSource {
    private final IDataSource mDataSource;
    private long mPosition = 0;

    public TrackPositionDataSource(IDataSource iDataSource) {
        this.mDataSource = iDataSource;
    }

    public long getCurPosition() {
        return this.mPosition;
    }

    public long getSize() {
        return this.mDataSource.getSize();
    }

    public int read(byte[] bArr, int i16) {
        int at5 = this.mDataSource.readAt(this.mPosition, bArr, 0, i16);
        this.mPosition += at5;
        return at5;
    }

    public long seek(long j16) {
        if (j16 >= this.mDataSource.getSize()) {
            return -1L;
        }
        this.mPosition = j16;
        return j16;
    }
}

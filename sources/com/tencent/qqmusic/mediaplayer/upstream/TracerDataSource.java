package com.tencent.qqmusic.mediaplayer.upstream;

import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.util.Logger;

/* loaded from: classes13.dex */
public class TracerDataSource implements IDataSource {
    private static final String TAG = "TracerDataSource";
    private final IDataSource impl;

    public TracerDataSource(IDataSource iDataSource) {
        this.impl = iDataSource;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.impl.close();
        } catch (Throwable th6) {
            Logger.e(TAG, "[close] failed!", th6);
            throw th6;
        }
    }

    public boolean equals(Object obj) {
        return this.impl.equals(obj);
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        try {
            return this.impl.getAudioType();
        } catch (Throwable th6) {
            Logger.e(TAG, "[getAudioType] failed!", th6);
            throw th6;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        try {
            return this.impl.getSize();
        } catch (Throwable th6) {
            Logger.e(TAG, "[getSize] failed!", th6);
            throw th6;
        }
    }

    public int hashCode() {
        return this.impl.hashCode();
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        try {
            this.impl.open();
        } catch (Throwable th6) {
            Logger.e(TAG, "[open] failed!", th6);
            throw th6;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) {
        try {
            return this.impl.readAt(j16, bArr, i16, i17);
        } catch (Throwable th6) {
            Logger.e(TAG, "[readAt] failed! pos = " + j16 + ", offset = " + i16 + ", size = " + i17, th6);
            throw th6;
        }
    }

    public String toString() {
        return this.impl.toString();
    }
}

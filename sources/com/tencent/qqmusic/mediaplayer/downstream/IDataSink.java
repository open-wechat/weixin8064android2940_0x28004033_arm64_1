package com.tencent.qqmusic.mediaplayer.downstream;

import java.io.Closeable;

/* loaded from: classes14.dex */
public interface IDataSink extends Closeable {
    void open();

    int write(long j16, byte[] bArr, int i16, int i17);
}

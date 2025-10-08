package com.tencent.qqmusic.mediaplayer.upstream;

import com.tencent.qqmusic.mediaplayer.AudioFormat;
import java.io.Closeable;

/* loaded from: classes13.dex */
public interface IDataSource extends Closeable {
    AudioFormat.AudioType getAudioType();

    long getSize();

    void open();

    int readAt(long j16, byte[] bArr, int i16, int i17);
}

package com.tencent.mm.vfs;

import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public final class j5 extends i5 {
    public j5(String str) {
        super(str, true);
    }

    public int a(int i16) throws IOException {
        RandomAccessFile randomAccessFile = this.f199683d;
        long jMax = Math.max(randomAccessFile.length() + i16, 0L);
        randomAccessFile.setLength(jMax);
        return (int) jMax;
    }
}

package com.google.gson.internal.bind;

import java.io.Writer;

/* loaded from: classes11.dex */
public class a extends Writer {
    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new AssertionError();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        throw new AssertionError();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i16, int i17) {
        throw new AssertionError();
    }
}

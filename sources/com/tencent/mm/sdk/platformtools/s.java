package com.tencent.mm.sdk.platformtools;

import java.io.StringWriter;
import java.io.Writer;

/* loaded from: classes9.dex */
public class s extends Writer {

    /* renamed from: d, reason: collision with root package name */
    public StringWriter f182478d;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        flush();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        StringWriter stringWriter = this.f182478d;
        if (stringWriter == null) {
            return;
        }
        String string = stringWriter.toString();
        this.f182478d = null;
        m2.s("MicroMsg.BitmapTracer", string, null);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i16, int i17) {
        if (this.f182478d == null) {
            this.f182478d = new StringWriter();
        }
        this.f182478d.write(cArr, i16, i17);
    }
}

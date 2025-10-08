package com.tencent.mm.vfs;

import java.io.FilterOutputStream;
import java.io.IOException;

/* loaded from: classes6.dex */
public class y6 extends FilterOutputStream {
    public y6(String str) {
        super(w6.L(str, false));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i16) throws IOException {
        ((FilterOutputStream) this).out.write(i16);
    }

    public y6(r6 r6Var) {
        super(w6.J(r6Var.f199852d, r6Var.J(), false));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        ((FilterOutputStream) this).out.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i16, i17);
    }
}

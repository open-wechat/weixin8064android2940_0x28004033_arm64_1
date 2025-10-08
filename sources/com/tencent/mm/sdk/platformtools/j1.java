package com.tencent.mm.sdk.platformtools;

import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class j1 extends FilterInputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f182292d;

    public j1(FileInputStream fileInputStream) {
        super(fileInputStream);
        this.f182292d = 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i16) {
        try {
            this.f182292d = ((FileInputStream) ((FilterInputStream) this).in).getChannel().position();
        } catch (Exception e16) {
            m2.n("MicroMsg.FileSeekingInputStream", e16, "Failed seeking FileChannel.", new Object[0]);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        ((FileInputStream) ((FilterInputStream) this).in).getChannel().position(this.f182292d);
    }
}

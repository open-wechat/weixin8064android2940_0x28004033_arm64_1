package com.tencent.mm.vfs;

import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class f4 extends FileInputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f199610d;

    public f4(String str) {
        super(str);
        this.f199610d = 0L;
    }

    @Override // java.io.InputStream
    public void mark(int i16) {
        try {
            this.f199610d = getChannel().position();
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        getChannel().position(this.f199610d);
    }
}

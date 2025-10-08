package com.tencent.mm.graphics;

import com.tencent.stubs.logger.Log;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class g extends FilterInputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f64213d;

    public g(FileInputStream fileInputStream) {
        super(fileInputStream);
        this.f64213d = 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i16) {
        try {
            this.f64213d = ((FileInputStream) ((FilterInputStream) this).in).getChannel().position();
        } catch (IOException e16) {
            Log.e("MicroMsg.MMBitmapFactory", e16, "fail to mark position.");
            this.f64213d = -1L;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f64213d < 0) {
            throw new IOException("Illegal marked position: " + this.f64213d);
        }
        ((FileInputStream) ((FilterInputStream) this).in).getChannel().position(this.f64213d);
    }
}

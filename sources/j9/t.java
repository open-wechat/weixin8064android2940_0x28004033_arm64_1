package j9;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public final class t extends BufferedOutputStream {

    /* renamed from: d, reason: collision with root package name */
    public boolean f278628d;

    public void a(OutputStream outputStream) {
        a.d(this.f278628d);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f278628d = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f278628d = true;
        try {
            flush();
            th = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th7) {
            if (th == null) {
                th = th7;
            }
        }
        if (th == null) {
            return;
        }
        int i16 = d0.f278579a;
        throw th;
    }
}

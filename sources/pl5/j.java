package pl5;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes14.dex */
public final class j implements Closeable, Flushable {

    /* renamed from: d, reason: collision with root package name */
    public final rl5.m f328491d;

    /* renamed from: e, reason: collision with root package name */
    public final rl5.k f328492e;

    public j(File file, long j16) {
        wl5.b bVar = wl5.b.f393481a;
        this.f328491d = new d(this);
        Pattern pattern = rl5.k.A;
        if (j16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        byte[] bArr = ql5.e.f338036a;
        this.f328492e = new rl5.k(bVar, file, 201105, 2, j16, new ThreadPoolExecutor(0, 1, 60L, timeUnit, linkedBlockingQueue, new ql5.d("OkHttp DiskLruCache", true)));
    }

    public static String a(k0 k0Var) {
        return bm5.o.f17068h.a(k0Var.f328513h).k("MD5").m();
    }

    public static int b(bm5.m mVar) throws IOException {
        try {
            long jV1 = mVar.v1();
            String strV0 = mVar.V0();
            if (jV1 >= 0 && jV1 <= 2147483647L && strV0.isEmpty()) {
                return (int) jV1;
            }
            throw new IOException("expected an int but was \"" + jV1 + strV0 + "\"");
        } catch (NumberFormatException e16) {
            throw new IOException(e16.getMessage());
        }
    }

    public void c(w0 w0Var) {
        rl5.k kVar = this.f328492e;
        String strA = a(w0Var.f328656a);
        synchronized (kVar) {
            kVar.i();
            kVar.a();
            kVar.z(strA);
            rl5.i iVar = (rl5.i) kVar.f346905q.get(strA);
            if (iVar == null) {
                return;
            }
            kVar.v(iVar);
            if (kVar.f346903o <= kVar.f346901m) {
                kVar.f346910v = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f328492e.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f328492e.flush();
    }
}

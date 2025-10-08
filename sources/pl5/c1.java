package pl5;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes14.dex */
public abstract class c1 implements Closeable {
    public abstract long a();

    public abstract n0 b();

    public abstract bm5.m c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ql5.e.c(c());
    }
}

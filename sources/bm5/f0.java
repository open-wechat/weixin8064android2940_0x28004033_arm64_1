package bm5;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes14.dex */
public interface f0 extends Closeable, Flushable {
    void C1(k kVar, long j16);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    j0 h();
}

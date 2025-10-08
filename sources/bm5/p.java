package bm5;

/* loaded from: classes14.dex */
public abstract class p implements f0 {

    /* renamed from: d, reason: collision with root package name */
    public final f0 f17072d;

    public p(f0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f17072d = delegate;
    }

    @Override // bm5.f0
    public void C1(k source, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f17072d.C1(source, j16);
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f17072d.close();
    }

    @Override // bm5.f0, java.io.Flushable
    public void flush() {
        this.f17072d.flush();
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f17072d.h();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f17072d + ')';
    }
}

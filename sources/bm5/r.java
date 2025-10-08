package bm5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class r extends j0 {

    /* renamed from: e, reason: collision with root package name */
    public j0 f17074e;

    public r(j0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f17074e = delegate;
    }

    @Override // bm5.j0
    public j0 a() {
        return this.f17074e.a();
    }

    @Override // bm5.j0
    public j0 b() {
        return this.f17074e.b();
    }

    @Override // bm5.j0
    public long c() {
        return this.f17074e.c();
    }

    @Override // bm5.j0
    public j0 d(long j16) {
        return this.f17074e.d(j16);
    }

    @Override // bm5.j0
    public boolean e() {
        return this.f17074e.e();
    }

    @Override // bm5.j0
    public void f() throws InterruptedIOException {
        this.f17074e.f();
    }

    @Override // bm5.j0
    public j0 g(long j16, TimeUnit unit) {
        kotlin.jvm.internal.o.g(unit, "unit");
        return this.f17074e.g(j16, unit);
    }

    @Override // bm5.j0
    public long h() {
        return this.f17074e.h();
    }
}

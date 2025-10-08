package vn5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public class g0 extends rn5.p {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f385127d = new AtomicBoolean();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn5.p f385128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rn5.m f385129f;

    public g0(l0 l0Var, rn5.p pVar, rn5.m mVar) {
        this.f385128e = pVar;
        this.f385129f = mVar;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385127d.get();
    }

    @Override // rn5.s
    public void c() {
        if (this.f385127d.compareAndSet(false, true)) {
            this.f385128e.c();
            this.f385129f.d();
        }
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        j0 j0Var = new j0(aVar);
        this.f385129f.a(j0Var);
        return j0Var;
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        i0 i0Var = new i0(aVar, j16, timeUnit);
        this.f385129f.a(i0Var);
        return i0Var;
    }
}

package vn5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class i0 extends k0 {

    /* renamed from: e, reason: collision with root package name */
    public final tn5.a f385134e;

    /* renamed from: f, reason: collision with root package name */
    public final long f385135f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeUnit f385136g;

    public i0(tn5.a aVar, long j16, TimeUnit timeUnit) {
        this.f385134e = aVar;
        this.f385135f = j16;
        this.f385136g = timeUnit;
    }

    @Override // vn5.k0
    public rn5.s a(rn5.p pVar) {
        return pVar.e(this.f385134e, this.f385135f, this.f385136g);
    }
}

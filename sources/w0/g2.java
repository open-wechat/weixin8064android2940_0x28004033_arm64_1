package w0;

import j1.d5;

/* loaded from: classes12.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3.f f387894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f387895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387896f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(i3.f fVar, d5 d5Var, j1.u2 u2Var) {
        super(0);
        this.f387894d = fVar;
        this.f387895e = d5Var;
        this.f387896f = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = ((z1.e) ((di5.l) this.f387895e.getValue()).invoke(this.f387894d)).f441011a;
        j1.u2 u2Var = this.f387896f;
        return new z1.e((z1.f.c(((z1.e) u2Var.getValue()).f441011a) && z1.f.c(j16)) ? z1.e.f(((z1.e) u2Var.getValue()).f441011a, j16) : z1.e.f441009d);
    }
}

package w0;

import android.widget.Magnifier;
import j1.d5;

/* loaded from: classes12.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f388102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i3.f f388103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f388104f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d5 f388105g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d5 f388106h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388107i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f388108m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f388109n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d5 f388110o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(r2 r2Var, i3.f fVar, d5 d5Var, d5 d5Var2, d5 d5Var3, j1.u2 u2Var, d5 d5Var4, kotlin.jvm.internal.g0 g0Var, d5 d5Var5) {
        super(0);
        this.f388102d = r2Var;
        this.f388103e = fVar;
        this.f388104f = d5Var;
        this.f388105g = d5Var2;
        this.f388106h = d5Var3;
        this.f388107i = u2Var;
        this.f388108m = d5Var4;
        this.f388109n = g0Var;
        this.f388110o = d5Var5;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zBooleanValue = ((Boolean) this.f388104f.getValue()).booleanValue();
        r2 r2Var = this.f388102d;
        if (zBooleanValue) {
            long j16 = ((z1.e) this.f388105g.getValue()).f441011a;
            di5.l lVar = (di5.l) this.f388106h.getValue();
            i3.f fVar = this.f388103e;
            long j17 = ((z1.e) lVar.invoke(fVar)).f441011a;
            r2Var.a(j16, z1.f.c(j17) ? z1.e.f(((z1.e) this.f388107i.getValue()).f441011a, j17) : z1.e.f441009d, ((Number) this.f388108m.getValue()).floatValue());
            Magnifier magnifier = ((t2) r2Var).f388053a;
            long jA = i3.r.a(magnifier.getWidth(), magnifier.getHeight());
            kotlin.jvm.internal.g0 g0Var = this.f388109n;
            if (!i3.q.a(jA, g0Var.f292780d)) {
                g0Var.f292780d = jA;
                di5.l lVar2 = (di5.l) this.f388110o.getValue();
                if (lVar2 != null) {
                    lVar2.invoke(new i3.k(fVar.d(i3.r.b(jA))));
                }
            }
        } else {
            ((t2) r2Var).f388053a.dismiss();
        }
        return oh5.f0.f319900a;
    }
}

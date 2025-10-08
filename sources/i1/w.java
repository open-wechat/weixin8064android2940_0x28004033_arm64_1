package i1;

import j1.d5;
import kotlinx.coroutines.x0;
import w0.s1;

/* loaded from: classes12.dex */
public abstract class w implements s1 {

    /* renamed from: d */
    public final d0 f266172d;

    public w(boolean z16, d5 rippleAlpha) {
        kotlin.jvm.internal.o.g(rippleAlpha, "rippleAlpha");
        this.f266172d = new d0(z16, rippleAlpha);
    }

    public abstract void e(y0.r rVar, x0 x0Var);

    public final void f(c2.i drawStateLayer, float f16, long j16) {
        kotlin.jvm.internal.o.g(drawStateLayer, "$this$drawStateLayer");
        d0 d0Var = this.f266172d;
        d0Var.getClass();
        boolean zIsNaN = Float.isNaN(f16);
        boolean z16 = d0Var.f266104a;
        float fA = zIsNaN ? s.a(drawStateLayer, z16, drawStateLayer.a()) : drawStateLayer.Q(f16);
        float fFloatValue = ((Number) d0Var.f266106c.c()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = a2.y.b(j16, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
            if (!z16) {
                c2.h.b(drawStateLayer, jB, fA, 0L, 0.0f, null, null, 0, 124, null);
                return;
            }
            float fD = z1.k.d(drawStateLayer.a());
            float fB = z1.k.b(drawStateLayer.a());
            c2.b bVar = (c2.b) drawStateLayer.u();
            long jB2 = bVar.b();
            bVar.a().c();
            ((c2.d) bVar.f19071a).a(0.0f, 0.0f, fD, fB, 1);
            c2.h.b(drawStateLayer, jB, fA, 0L, 0.0f, null, null, 0, 124, null);
            bVar.a().b();
            bVar.c(jB2);
        }
    }

    public abstract void g(y0.r rVar);
}

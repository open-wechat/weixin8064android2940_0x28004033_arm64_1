package f1;

import com.tencent.wxmm.v2helper;

/* loaded from: classes12.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final float f225034a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f225035b;

    static {
        float f16 = 25;
        f225034a = f16;
        f225035b = (f16 * 2.0f) / 2.4142137f;
    }

    public static final void a(long j16, v1.t modifier, di5.p pVar, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-5185995);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.d(j16) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(modifier) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(pVar) ? 256 : 128;
        }
        if ((i17 & 731) == 146 && y0Var.v()) {
            y0Var.O();
        } else {
            g1.i.b(j16, g1.m.TopMiddle, q1.i.b(y0Var, -1458480226, true, new a(pVar, modifier, i17)), y0Var, (i17 & 14) | v2helper.EMethodSetSendToNetworkOn);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new b(j16, modifier, pVar, i16);
    }

    public static final void b(v1.t modifier, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(694251107);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            v1.t tVarI = z0.a3.i(modifier, f225035b, f225034a);
            kotlin.jvm.internal.o.g(tVarI, "<this>");
            z0.e3.a(v1.m.b(tVarI, null, f.f225023d, 1, null), y0Var, 0);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new c(modifier, i16);
    }
}

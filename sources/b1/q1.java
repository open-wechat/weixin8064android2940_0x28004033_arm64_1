package b1;

import java.util.List;

/* loaded from: classes12.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r1 f10788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var) {
        super(1);
        this.f10788d = r1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        int i17;
        int i18;
        float f16 = -((Number) obj).floatValue();
        r1 r1Var = this.f10788d;
        if ((f16 >= 0.0f || r1Var.f10810r) && (f16 <= 0.0f || r1Var.f10809q)) {
            if (!(Math.abs(r1Var.f10796d) <= 0.5f)) {
                throw new IllegalStateException(("entered drag with non-zero pending scroll: " + r1Var.f10796d).toString());
            }
            float f17 = r1Var.f10796d + f16;
            r1Var.f10796d = f17;
            if (Math.abs(f17) > 0.5f) {
                float f18 = r1Var.f10796d;
                o2.p1 p1Var = r1Var.f10805m;
                if (p1Var != null) {
                    ((q2.w) p1Var).i();
                }
                boolean z16 = r1Var.f10801i;
                if (z16) {
                    float f19 = f18 - r1Var.f10796d;
                    if (z16) {
                        l0 l0VarF = r1Var.f();
                        if (!l0VarF.b().isEmpty()) {
                            boolean z17 = f19 < 0.0f;
                            if (z17) {
                                q0 q0Var = (q0) ((k) ph5.n0.g0(l0VarF.b()));
                                i16 = (r1Var.f10799g ? q0Var.f10776e : q0Var.f10777f) + 1;
                                i17 = ((q0) ((k) ph5.n0.g0(l0VarF.b()))).f10774c + 1;
                            } else {
                                q0 q0Var2 = (q0) ((k) ph5.n0.V(l0VarF.b()));
                                i16 = (r1Var.f10799g ? q0Var2.f10776e : q0Var2.f10777f) - 1;
                                i17 = ((q0) ((k) ph5.n0.V(l0VarF.b()))).f10774c - 1;
                            }
                            if (i16 != r1Var.f10802j) {
                                if (i17 >= 0 && i17 < l0VarF.a()) {
                                    boolean z18 = r1Var.f10804l;
                                    k1.i iVar = r1Var.f10803k;
                                    if (z18 != z17 && (i18 = iVar.f285542f) > 0) {
                                        Object[] objArr = iVar.f285540d;
                                        int i19 = 0;
                                        do {
                                            ((androidx.compose.foundation.lazy.layout.t) objArr[i19]).cancel();
                                            i19++;
                                        } while (i19 < i18);
                                    }
                                    r1Var.f10804l = z17;
                                    r1Var.f10802j = i16;
                                    iVar.e();
                                    List list = (List) r1Var.f10807o.invoke(new i2(i16));
                                    int size = list.size();
                                    for (int i26 = 0; i26 < size; i26++) {
                                        oh5.l lVar = (oh5.l) list.get(i26);
                                        iVar.b(r1Var.f10811s.a(((Number) lVar.f319907d).intValue(), ((i3.c) lVar.f319908e).f266494a));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (Math.abs(r1Var.f10796d) > 0.5f) {
                f16 -= r1Var.f10796d;
                r1Var.f10796d = 0.0f;
            }
        } else {
            f16 = 0.0f;
        }
        return Float.valueOf(-f16);
    }
}

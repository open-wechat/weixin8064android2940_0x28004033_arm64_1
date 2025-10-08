package o2;

import j1.e4;
import j1.k3;

/* loaded from: classes12.dex */
public abstract class d2 {
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(o2.i2 r8, v1.t r9, di5.p r10, j1.o r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.d2.a(o2.i2, v1.t, di5.p, j1.o, int, int):void");
    }

    public static final void b(v1.t tVar, di5.p measurePolicy, j1.o oVar, int i16, int i17) {
        int i18;
        kotlin.jvm.internal.o.g(measurePolicy, "measurePolicy");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1298353104);
        int i19 = i17 & 1;
        if (i19 != 0) {
            i18 = i16 | 6;
        } else if ((i16 & 14) == 0) {
            i18 = (y0Var.e(tVar) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        if ((i17 & 2) != 0) {
            i18 |= 48;
        } else if ((i16 & 112) == 0) {
            i18 |= y0Var.e(measurePolicy) ? 32 : 16;
        }
        if ((i18 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            if (i19 != 0) {
                int i26 = v1.t.f377779a1;
                tVar = v1.p.f377778d;
            }
            y0Var.U(-492369756);
            Object objY = y0Var.y();
            int i27 = j1.o.f275753a;
            if (objY == j1.n.f275719a) {
                objY = new i2(c1.f315969a);
                y0Var.g0(objY);
            }
            y0Var.o(false);
            int i28 = i18 << 3;
            a((i2) objY, tVar, measurePolicy, y0Var, (i28 & 112) | 8 | (i28 & y61.h.CTRL_INDEX), 0);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new y1(tVar, measurePolicy, i16, i17);
    }
}

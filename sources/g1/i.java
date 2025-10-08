package g1;

import j1.e4;
import j1.k3;
import z0.a3;
import z0.e3;

/* loaded from: classes12.dex */
public abstract class i {
    public static final void a(v1.t modifier, boolean z16, h3.e direction, boolean z17, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(direction, "direction");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(47957398);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.f(z16) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(direction) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= y0Var.f(z17) ? 2048 : 1024;
        }
        if ((i17 & 5851) == 1170 && y0Var.v()) {
            y0Var.O();
        } else {
            v1.t tVarI = a3.i(modifier, y.f234892a, y.f234893b);
            kotlin.jvm.internal.o.g(tVarI, "<this>");
            e3.a(v1.m.b(tVarI, null, new h(z16, direction, z17), 1, null), y0Var, 0);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new a(modifier, z16, direction, z17, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(long r22, g1.m r24, di5.p r25, j1.o r26, int r27) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.i.b(long, g1.m, di5.p, j1.o, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(long r18, boolean r20, h3.e r21, boolean r22, v1.t r23, di5.p r24, j1.o r25, int r26) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.i.c(long, boolean, h3.e, boolean, v1.t, di5.p, j1.o, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final a2.g0 d(x1.c r30, float r31) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.i.d(x1.c, float):a2.g0");
    }
}

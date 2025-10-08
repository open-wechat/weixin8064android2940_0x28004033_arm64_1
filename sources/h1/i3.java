package h1;

import j1.d5;

/* loaded from: classes12.dex */
public abstract class i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f257509a;

    /* renamed from: c, reason: collision with root package name */
    public static final float f257511c;

    /* renamed from: f, reason: collision with root package name */
    public static final float f257514f;

    /* renamed from: g, reason: collision with root package name */
    public static final float f257515g;

    /* renamed from: h, reason: collision with root package name */
    public static final float f257516h;

    /* renamed from: b, reason: collision with root package name */
    public static final float f257510b = 14;

    /* renamed from: d, reason: collision with root package name */
    public static final float f257512d = 24;

    /* renamed from: e, reason: collision with root package name */
    public static final float f257513e = 2;

    /* renamed from: i, reason: collision with root package name */
    public static final v0.u2 f257517i = new v0.u2(100, 0, null, 6, null);

    /* renamed from: j, reason: collision with root package name */
    public static final float f257518j = 1;

    /* renamed from: k, reason: collision with root package name */
    public static final float f257519k = 6;

    static {
        float f16 = 34;
        f257509a = f16;
        float f17 = 20;
        f257511c = f17;
        f257514f = f16;
        f257515g = f17;
        f257516h = f16 - f17;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(boolean r44, di5.l r45, v1.t r46, boolean r47, y0.o r48, h1.y2 r49, j1.o r50, int r51, int r52) {
        /*
            Method dump skipped, instructions count: 909
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.i3.a(boolean, di5.l, v1.t, boolean, y0.o, h1.y2, j1.o, int, int):void");
    }

    public static final void b(z0.z zVar, boolean z16, boolean z17, y2 y2Var, d5 d5Var, y0.n nVar, j1.o oVar, int i16) {
        int i17;
        v1.p pVar;
        int i18;
        boolean z18;
        long jA;
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1834839253);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(zVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.f(z16) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.f(z17) ? 256 : 128;
        }
        if ((i16 & 7168) == 0) {
            i17 |= y0Var.e(y2Var) ? 2048 : 1024;
        }
        if ((57344 & i16) == 0) {
            i17 |= y0Var.e(d5Var) ? 16384 : 8192;
        }
        if ((458752 & i16) == 0) {
            i17 |= y0Var.e(nVar) ? 131072 : 65536;
        }
        if ((374491 & i17) == 74898 && y0Var.v()) {
            y0Var.O();
        } else {
            y0Var.U(-492369756);
            Object objY = y0Var.y();
            int i19 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = new t1.i0();
                y0Var.g0(objY);
            }
            y0Var.o(false);
            t1.i0 i0Var = (t1.i0) objY;
            int i26 = (i17 >> 15) & 14;
            y0Var.U(511388516);
            boolean zE = y0Var.e(nVar) | y0Var.e(i0Var);
            Object objY2 = y0Var.y();
            if (zE || objY2 == obj2) {
                objY2 = new e3(nVar, i0Var, null);
                y0Var.g0(objY2);
            }
            y0Var.o(false);
            j1.c2.c(nVar, (di5.p) objY2, y0Var, i26);
            float f16 = i0Var.isEmpty() ^ true ? f257519k : f257518j;
            x xVar = (x) y2Var;
            xVar.getClass();
            y0Var.U(-1176343362);
            d5 d5VarE = j1.r4.e(new a2.y(z17 ? z16 ? xVar.f257837b : xVar.f257839d : z16 ? xVar.f257841f : xVar.f257843h), y0Var, 0);
            y0Var.o(false);
            int i27 = v1.t.f377779a1;
            v1.p pVar2 = v1.p.f377778d;
            int i28 = v1.d.f377760a;
            v1.t tVarE = z0.a3.e(zVar.a(pVar2, v1.a.f377751d), 0.0f, 1, null);
            y0Var.U(1157296644);
            boolean zE2 = y0Var.e(d5VarE);
            Object objY3 = y0Var.y();
            if (zE2 || objY3 == obj2) {
                objY3 = new f3(d5VarE);
                y0Var.g0(objY3);
            }
            y0Var.o(false);
            w0.m.a(tVarE, (di5.l) objY3, y0Var, 0);
            x xVar2 = (x) y2Var;
            y0Var.U(-66424183);
            d5 d5VarE2 = j1.r4.e(new a2.y(z17 ? z16 ? xVar2.f257836a : xVar2.f257838c : z16 ? xVar2.f257840e : xVar2.f257842g), y0Var, 0);
            y0Var.o(false);
            c0 c0Var = (c0) y0Var.i(f0.f257424a);
            float f17 = ((i3.h) y0Var.i(f0.f257425b)).f266497d + f16;
            y0Var.U(-539245361);
            if (!a2.y.c(((a2.y) d5VarE2.getValue()).f779a, ((i) y0Var.i(k.f257533a)).i()) || c0Var == null) {
                pVar = pVar2;
                i18 = 1157296644;
                z18 = true;
                jA = ((a2.y) d5VarE2.getValue()).f779a;
            } else {
                pVar = pVar2;
                i18 = 1157296644;
                z18 = true;
                jA = ((w) c0Var).a(((a2.y) d5VarE2.getValue()).f779a, f17, y0Var, 0);
            }
            long j16 = jA;
            y0Var.o(false);
            v1.t tVarA = zVar.a(pVar, v1.a.f377750c);
            y0Var.U(i18);
            boolean zE3 = y0Var.e(d5Var);
            Object objY4 = y0Var.y();
            if (zE3 || objY4 == obj2) {
                objY4 = new g3(d5Var);
                y0Var.g0(objY4);
            }
            y0Var.o(false);
            di5.l offset = (di5.l) objY4;
            kotlin.jvm.internal.o.g(tVarA, "<this>");
            kotlin.jvm.internal.o.g(offset, "offset");
            boolean z19 = androidx.compose.ui.platform.f3.f6243a;
            androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
            v1.t requiredSize = w0.v1.a(tVarA.p(new z0.z1(offset, z18, e3Var)), nVar, i1.x.a(false, f257512d, 0L, y0Var, 54, 4));
            float f18 = f257511c;
            kotlin.jvm.internal.o.g(requiredSize, "$this$requiredSize");
            v1.t tVarP = requiredSize.p(new z0.d3(f18, f18, f18, f18, false, e3Var, null));
            e1.e eVar = e1.f.f217669a;
            z0.e3.a(w0.b.b(x1.s.a(tVarP, f16, eVar, false, 0L, 0L, 24, null), j16, eVar), y0Var, 0);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new h3(zVar, z16, z17, y2Var, d5Var, nVar, i16);
    }
}

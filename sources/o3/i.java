package o3;

import java.util.ArrayList;

/* loaded from: classes15.dex */
public class i {
    public final g[] A;
    public final ArrayList B;
    public final h[] C;
    public i D;
    public int E;
    public int F;
    public float G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f316146J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public float W;
    public Object X;
    public int Y;
    public String Z;

    /* renamed from: a0 */
    public boolean f316148a0;

    /* renamed from: b0 */
    public boolean f316150b0;

    /* renamed from: c */
    public p f316151c;

    /* renamed from: c0 */
    public boolean f316152c0;

    /* renamed from: d */
    public p f316153d;

    /* renamed from: d0 */
    public int f316154d0;

    /* renamed from: e0 */
    public int f316156e0;

    /* renamed from: f0 */
    public final float[] f316158f0;

    /* renamed from: g0 */
    public final i[] f316160g0;

    /* renamed from: h0 */
    public final i[] f316162h0;

    /* renamed from: s */
    public final g f316173s;

    /* renamed from: t */
    public final g f316174t;

    /* renamed from: u */
    public final g f316175u;

    /* renamed from: v */
    public final g f316176v;

    /* renamed from: w */
    public final g f316177w;

    /* renamed from: x */
    public final g f316178x;

    /* renamed from: y */
    public final g f316179y;

    /* renamed from: z */
    public final g f316180z;

    /* renamed from: a */
    public int f316147a = -1;

    /* renamed from: b */
    public int f316149b = -1;

    /* renamed from: e */
    public int f316155e = 0;

    /* renamed from: f */
    public int f316157f = 0;

    /* renamed from: g */
    public final int[] f316159g = new int[2];

    /* renamed from: h */
    public int f316161h = 0;

    /* renamed from: i */
    public int f316163i = 0;

    /* renamed from: j */
    public float f316164j = 1.0f;

    /* renamed from: k */
    public int f316165k = 0;

    /* renamed from: l */
    public int f316166l = 0;

    /* renamed from: m */
    public float f316167m = 1.0f;

    /* renamed from: n */
    public int f316168n = -1;

    /* renamed from: o */
    public float f316169o = 1.0f;

    /* renamed from: p */
    public k f316170p = null;

    /* renamed from: q */
    public final int[] f316171q = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: r */
    public float f316172r = 0.0f;

    public i() {
        g gVar = new g(this, f.LEFT);
        this.f316173s = gVar;
        g gVar2 = new g(this, f.TOP);
        this.f316174t = gVar2;
        g gVar3 = new g(this, f.RIGHT);
        this.f316175u = gVar3;
        g gVar4 = new g(this, f.BOTTOM);
        this.f316176v = gVar4;
        g gVar5 = new g(this, f.BASELINE);
        this.f316177w = gVar5;
        g gVar6 = new g(this, f.CENTER_X);
        this.f316178x = gVar6;
        g gVar7 = new g(this, f.CENTER_Y);
        this.f316179y = gVar7;
        g gVar8 = new g(this, f.CENTER);
        this.f316180z = gVar8;
        this.A = new g[]{gVar, gVar3, gVar2, gVar4, gVar5, gVar8};
        ArrayList arrayList = new ArrayList();
        this.B = arrayList;
        h hVar = h.FIXED;
        this.C = new h[]{hVar, hVar};
        this.D = null;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.f316146J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.V = 0.5f;
        this.W = 0.5f;
        this.Y = 0;
        this.Z = null;
        this.f316148a0 = false;
        this.f316150b0 = false;
        this.f316152c0 = false;
        this.f316154d0 = 0;
        this.f316156e0 = 0;
        this.f316158f0 = new float[]{-1.0f, -1.0f};
        this.f316160g0 = new i[]{null, null};
        this.f316162h0 = new i[]{null, null};
        arrayList.add(gVar);
        arrayList.add(gVar2);
        arrayList.add(gVar3);
        arrayList.add(gVar4);
        arrayList.add(gVar6);
        arrayList.add(gVar7);
        arrayList.add(gVar8);
        arrayList.add(gVar5);
    }

    /* JADX WARN: Removed duplicated region for block: B:285:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0331 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:511:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(n3.f r48) {
        /*
            Method dump skipped, instructions count: 1237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.i.a(n3.f):void");
    }

    public boolean b() {
        return this.Y != 8;
    }

    public void c(int i16) {
        int i17;
        int i18;
        for (int i19 = 0; i19 < 6; i19++) {
            o oVar = this.A[i19].f316132a;
            g gVar = oVar.f316215c;
            g gVar2 = gVar.f316135d;
            if (gVar2 != null) {
                g gVar3 = gVar2.f316135d;
                o oVar2 = gVar2.f316132a;
                if (gVar3 == gVar) {
                    oVar.f316220h = 4;
                    oVar2.f316220h = 4;
                }
                int iB = gVar.b();
                f fVar = f.RIGHT;
                f fVar2 = gVar.f316134c;
                if (fVar2 == fVar || fVar2 == f.BOTTOM) {
                    iB = -iB;
                }
                oVar.h(oVar2, iB);
            }
        }
        g gVar4 = this.f316173s;
        o oVar3 = gVar4.f316132a;
        g gVar5 = this.f316174t;
        o oVar4 = gVar5.f316132a;
        g gVar6 = this.f316175u;
        o oVar5 = gVar6.f316132a;
        g gVar7 = this.f316176v;
        o oVar6 = gVar7.f316132a;
        boolean z16 = (i16 & 8) == 8;
        h[] hVarArr = this.C;
        h hVar = hVarArr[0];
        h hVar2 = h.MATCH_CONSTRAINT;
        boolean z17 = hVar == hVar2 && n.a(this, 0);
        int i26 = oVar3.f316220h;
        h hVar3 = h.FIXED;
        if (i26 == 4 || oVar5.f316220h == 4) {
            i17 = 1;
        } else {
            if (hVarArr[0] == hVar3 || (z17 && this.Y == 8)) {
                g gVar8 = gVar4.f316135d;
                if (gVar8 == null && gVar6.f316135d == null) {
                    i18 = 1;
                    oVar3.f316220h = 1;
                    oVar5.f316220h = 1;
                    if (z16) {
                        oVar5.i(oVar3, 1, k());
                    } else {
                        oVar5.h(oVar3, l());
                    }
                } else {
                    i18 = 1;
                    if (gVar8 != null && gVar6.f316135d == null) {
                        oVar3.f316220h = 1;
                        oVar5.f316220h = 1;
                        if (z16) {
                            oVar5.i(oVar3, 1, k());
                        } else {
                            oVar5.h(oVar3, l());
                        }
                    } else if (gVar8 == null && gVar6.f316135d != null) {
                        oVar3.f316220h = 1;
                        oVar5.f316220h = 1;
                        oVar3.h(oVar5, -l());
                        if (z16) {
                            oVar3.i(oVar5, -1, k());
                        } else {
                            oVar3.h(oVar5, -l());
                        }
                    } else if (gVar8 != null && gVar6.f316135d != null) {
                        oVar3.f316220h = 2;
                        oVar5.f316220h = 2;
                        if (z16) {
                            k().a(oVar3);
                            k().a(oVar5);
                            p pVarK = k();
                            oVar3.f316221i = oVar5;
                            oVar3.f316224l = pVarK;
                            p pVarK2 = k();
                            oVar5.f316221i = oVar3;
                            oVar5.f316224l = pVarK2;
                        } else {
                            oVar3.f316221i = oVar5;
                            oVar5.f316221i = oVar3;
                        }
                    }
                }
                i17 = i18;
            } else if (z17) {
                int iL = l();
                oVar3.f316220h = 1;
                oVar5.f316220h = 1;
                g gVar9 = gVar4.f316135d;
                if (gVar9 == null && gVar6.f316135d == null) {
                    if (z16) {
                        oVar5.i(oVar3, 1, k());
                    } else {
                        oVar5.h(oVar3, iL);
                    }
                } else if (gVar9 == null || gVar6.f316135d != null) {
                    if (gVar9 != null || gVar6.f316135d == null) {
                        if (gVar9 != null && gVar6.f316135d != null) {
                            if (z16) {
                                k().a(oVar3);
                                k().a(oVar5);
                            }
                            if (this.G == 0.0f) {
                                oVar3.f316220h = 3;
                                oVar5.f316220h = 3;
                                oVar3.f316221i = oVar5;
                                oVar5.f316221i = oVar3;
                            } else {
                                oVar3.f316220h = 2;
                                oVar5.f316220h = 2;
                                oVar3.f316221i = oVar5;
                                oVar5.f316221i = oVar3;
                                x(iL);
                            }
                        }
                    } else if (z16) {
                        oVar3.i(oVar5, -1, k());
                    } else {
                        oVar3.h(oVar5, -iL);
                    }
                } else if (z16) {
                    oVar5.i(oVar3, 1, k());
                } else {
                    oVar5.h(oVar3, iL);
                }
            }
            i17 = 1;
        }
        int i27 = (hVarArr[i17] == hVar2 && n.a(this, i17)) ? i17 : 0;
        if (oVar4.f316220h == 4 || oVar6.f316220h == 4) {
            return;
        }
        h hVar4 = hVarArr[i17];
        g gVar10 = this.f316177w;
        if (hVar4 != hVar3 && (i27 == 0 || this.Y != 8)) {
            if (i27 != 0) {
                int iH = h();
                oVar4.f316220h = i17;
                oVar6.f316220h = i17;
                g gVar11 = gVar5.f316135d;
                if (gVar11 == null && gVar7.f316135d == null) {
                    if (z16) {
                        oVar6.i(oVar4, i17, j());
                        return;
                    } else {
                        oVar6.h(oVar4, iH);
                        return;
                    }
                }
                if (gVar11 != null && gVar7.f316135d == null) {
                    if (z16) {
                        oVar6.i(oVar4, i17, j());
                        return;
                    } else {
                        oVar6.h(oVar4, iH);
                        return;
                    }
                }
                if (gVar11 == null && gVar7.f316135d != null) {
                    if (z16) {
                        oVar4.i(oVar6, -1, j());
                        return;
                    } else {
                        oVar4.h(oVar6, -iH);
                        return;
                    }
                }
                if (gVar11 == null || gVar7.f316135d == null) {
                    return;
                }
                if (z16) {
                    j().a(oVar4);
                    k().a(oVar6);
                }
                if (this.G == 0.0f) {
                    oVar4.f316220h = 3;
                    oVar6.f316220h = 3;
                    oVar4.f316221i = oVar6;
                    oVar6.f316221i = oVar4;
                    return;
                }
                oVar4.f316220h = 2;
                oVar6.f316220h = 2;
                oVar4.f316221i = oVar6;
                oVar6.f316221i = oVar4;
                t(iH);
                int i28 = this.Q;
                if (i28 > 0) {
                    gVar10.f316132a.g(1, oVar4, i28);
                    return;
                }
                return;
            }
            return;
        }
        int i29 = i17;
        g gVar12 = gVar5.f316135d;
        if (gVar12 == null && gVar7.f316135d == null) {
            oVar4.f316220h = i29;
            oVar6.f316220h = i29;
            if (z16) {
                oVar6.i(oVar4, i29, j());
            } else {
                oVar6.h(oVar4, h());
            }
            if (gVar10.f316135d != null) {
                o oVar7 = gVar10.f316132a;
                oVar7.f316220h = i29;
                oVar4.g(i29, oVar7, -this.Q);
                return;
            }
            return;
        }
        if (gVar12 != null && gVar7.f316135d == null) {
            oVar4.f316220h = i29;
            oVar6.f316220h = i29;
            if (z16) {
                oVar6.i(oVar4, i29, j());
            } else {
                oVar6.h(oVar4, h());
            }
            int i36 = this.Q;
            if (i36 > 0) {
                gVar10.f316132a.g(i29, oVar4, i36);
                return;
            }
            return;
        }
        if (gVar12 == null && gVar7.f316135d != null) {
            oVar4.f316220h = i29;
            oVar6.f316220h = i29;
            if (z16) {
                oVar4.i(oVar6, -1, j());
            } else {
                oVar4.h(oVar6, -h());
            }
            int i37 = this.Q;
            if (i37 > 0) {
                gVar10.f316132a.g(1, oVar4, i37);
                return;
            }
            return;
        }
        if (gVar12 == null || gVar7.f316135d == null) {
            return;
        }
        oVar4.f316220h = 2;
        oVar6.f316220h = 2;
        if (z16) {
            p pVarJ = j();
            oVar4.f316221i = oVar6;
            oVar4.f316224l = pVarJ;
            p pVarJ2 = j();
            oVar6.f316221i = oVar4;
            oVar6.f316224l = pVarJ2;
            j().a(oVar4);
            k().a(oVar6);
        } else {
            oVar4.f316221i = oVar6;
            oVar6.f316221i = oVar4;
        }
        int i38 = this.Q;
        if (i38 > 0) {
            gVar10.f316132a.g(1, oVar4, i38);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x029d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x02ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x02c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(n3.f r25, boolean r26, n3.j r27, n3.j r28, o3.h r29, boolean r30, o3.g r31, o3.g r32, int r33, int r34, int r35, int r36, float r37, boolean r38, boolean r39, int r40, int r41, int r42, float r43, boolean r44) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.i.d(n3.f, boolean, n3.j, n3.j, o3.h, boolean, o3.g, o3.g, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }

    public void e(n3.f fVar) {
        fVar.j(this.f316173s);
        fVar.j(this.f316174t);
        fVar.j(this.f316175u);
        fVar.j(this.f316176v);
        if (this.Q > 0) {
            fVar.j(this.f316177w);
        }
    }

    public g f(f fVar) {
        switch (fVar) {
            case NONE:
                return null;
            case LEFT:
                return this.f316173s;
            case TOP:
                return this.f316174t;
            case RIGHT:
                return this.f316175u;
            case BOTTOM:
                return this.f316176v;
            case BASELINE:
                return this.f316177w;
            case CENTER:
                return this.f316180z;
            case CENTER_X:
                return this.f316178x;
            case CENTER_Y:
                return this.f316179y;
            default:
                throw new AssertionError(fVar.name());
        }
    }

    public ArrayList g() {
        return this.B;
    }

    public int h() {
        if (this.Y == 8) {
            return 0;
        }
        return this.F;
    }

    public int i(int i16) {
        if (i16 == 0) {
            return l();
        }
        if (i16 == 1) {
            return h();
        }
        return 0;
    }

    public p j() {
        if (this.f316153d == null) {
            this.f316153d = new p();
        }
        return this.f316153d;
    }

    public p k() {
        if (this.f316151c == null) {
            this.f316151c = new p();
        }
        return this.f316151c;
    }

    public int l() {
        if (this.Y == 8) {
            return 0;
        }
        return this.E;
    }

    public void m(f fVar, i iVar, f fVar2, int i16, int i17) {
        f(fVar).a(iVar.f(fVar2), i16, i17, e.STRONG, 0, true);
    }

    public final boolean n(int i16) {
        g gVar;
        g gVar2;
        int i17 = i16 * 2;
        g[] gVarArr = this.A;
        g gVar3 = gVarArr[i17];
        g gVar4 = gVar3.f316135d;
        return (gVar4 == null || gVar4.f316135d == gVar3 || (gVar2 = (gVar = gVarArr[i17 + 1]).f316135d) == null || gVar2.f316135d != gVar) ? false : true;
    }

    public boolean o() {
        return this.f316173s.f316132a.f316227b == 1 && this.f316175u.f316132a.f316227b == 1 && this.f316174t.f316132a.f316227b == 1 && this.f316176v.f316132a.f316227b == 1;
    }

    public void p() {
        this.f316173s.d();
        this.f316174t.d();
        this.f316175u.d();
        this.f316176v.d();
        this.f316177w.d();
        this.f316178x.d();
        this.f316179y.d();
        this.f316180z.d();
        this.D = null;
        this.f316172r = 0.0f;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = -1;
        this.I = 0;
        this.f316146J = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0.5f;
        this.W = 0.5f;
        h hVar = h.FIXED;
        h[] hVarArr = this.C;
        hVarArr[0] = hVar;
        hVarArr[1] = hVar;
        this.X = null;
        this.Y = 0;
        this.f316154d0 = 0;
        this.f316156e0 = 0;
        float[] fArr = this.f316158f0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f316147a = -1;
        this.f316149b = -1;
        int[] iArr = this.f316171q;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f316155e = 0;
        this.f316157f = 0;
        this.f316164j = 1.0f;
        this.f316167m = 1.0f;
        this.f316163i = Integer.MAX_VALUE;
        this.f316166l = Integer.MAX_VALUE;
        this.f316161h = 0;
        this.f316165k = 0;
        this.f316168n = -1;
        this.f316169o = 1.0f;
        p pVar = this.f316151c;
        if (pVar != null) {
            pVar.f();
        }
        p pVar2 = this.f316153d;
        if (pVar2 != null) {
            pVar2.f();
        }
        this.f316170p = null;
        this.f316148a0 = false;
        this.f316150b0 = false;
        this.f316152c0 = false;
    }

    public void q() {
        for (int i16 = 0; i16 < 6; i16++) {
            this.A[i16].f316132a.j();
        }
    }

    public void r(n3.c cVar) {
        this.f316173s.e(cVar);
        this.f316174t.e(cVar);
        this.f316175u.e(cVar);
        this.f316176v.e(cVar);
        this.f316177w.e(cVar);
        this.f316180z.e(cVar);
        this.f316178x.e(cVar);
        this.f316179y.e(cVar);
    }

    public void s() {
    }

    public void t(int i16) {
        this.F = i16;
        int i17 = this.S;
        if (i16 < i17) {
            this.F = i17;
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        String str = "";
        sb6.append("");
        if (this.Z != null) {
            str = "id: " + this.Z + " ";
        }
        sb6.append(str);
        sb6.append("(");
        sb6.append(this.I);
        sb6.append(", ");
        sb6.append(this.f316146J);
        sb6.append(") - (");
        sb6.append(this.E);
        sb6.append(" x ");
        sb6.append(this.F);
        sb6.append(") wrap: (");
        sb6.append(this.T);
        sb6.append(" x ");
        sb6.append(this.U);
        sb6.append(")");
        return sb6.toString();
    }

    public void u(h hVar) {
        this.C[0] = hVar;
        if (hVar == h.WRAP_CONTENT) {
            x(this.T);
        }
    }

    public void v(int i16, int i17) {
        this.O = i16;
        this.P = i17;
    }

    public void w(h hVar) {
        this.C[1] = hVar;
        if (hVar == h.WRAP_CONTENT) {
            t(this.U);
        }
    }

    public void x(int i16) {
        this.E = i16;
        int i17 = this.R;
        if (i16 < i17) {
            this.E = i17;
        }
    }

    public void y() {
        int i16 = this.I;
        int i17 = this.f316146J;
        this.M = i16;
        this.N = i17;
    }

    public void z(n3.f fVar) {
        int i16;
        int i17;
        int iM = fVar.m(this.f316173s);
        int iM2 = fVar.m(this.f316174t);
        int iM3 = fVar.m(this.f316175u);
        int iM4 = fVar.m(this.f316176v);
        int i18 = iM4 - iM2;
        if (iM3 - iM < 0 || i18 < 0 || iM == Integer.MIN_VALUE || iM == Integer.MAX_VALUE || iM2 == Integer.MIN_VALUE || iM2 == Integer.MAX_VALUE || iM3 == Integer.MIN_VALUE || iM3 == Integer.MAX_VALUE || iM4 == Integer.MIN_VALUE || iM4 == Integer.MAX_VALUE) {
            iM4 = 0;
            iM = 0;
            iM2 = 0;
            iM3 = 0;
        }
        int i19 = iM3 - iM;
        int i26 = iM4 - iM2;
        this.I = iM;
        this.f316146J = iM2;
        if (this.Y == 8) {
            this.E = 0;
            this.F = 0;
            return;
        }
        h[] hVarArr = this.C;
        h hVar = hVarArr[0];
        h hVar2 = h.FIXED;
        if (hVar == hVar2 && i19 < (i17 = this.E)) {
            i19 = i17;
        }
        if (hVarArr[1] == hVar2 && i26 < (i16 = this.F)) {
            i26 = i16;
        }
        this.E = i19;
        this.F = i26;
        int i27 = this.S;
        if (i26 < i27) {
            this.F = i27;
        }
        int i28 = this.R;
        if (i19 < i28) {
            this.E = i28;
        }
        this.f316150b0 = true;
    }
}

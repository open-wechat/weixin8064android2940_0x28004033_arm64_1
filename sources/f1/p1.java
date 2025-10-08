package f1;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public abstract class p1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0a05  */
    /* JADX WARN: Type inference failed for: r0v30, types: [v1.t] */
    /* JADX WARN: Type inference failed for: r0v35, types: [v1.t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(c3.e0 r60, di5.l r61, v1.t r62, w2.o1 r63, c3.t0 r64, di5.l r65, y0.o r66, a2.r r67, boolean r68, int r69, c3.l r70, f1.i2 r71, boolean r72, boolean r73, di5.q r74, j1.o r75, int r76, int r77, int r78) {
        /*
            Method dump skipped, instructions count: 2577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.p1.a(c3.e0, di5.l, v1.t, w2.o1, c3.t0, di5.l, y0.o, a2.r, boolean, int, c3.l, f1.i2, boolean, boolean, di5.q, j1.o, int, int, int):void");
    }

    public static final void b(v1.t tVar, g1.y0 y0Var, di5.p pVar, j1.o oVar, int i16) {
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-20551815);
        int i17 = (i16 & 14) | 384;
        y0Var2.U(733328855);
        int i18 = v1.d.f377760a;
        int i19 = i17 >> 3;
        o2.s0 s0VarC = z0.y.c(v1.a.f377748a, true, y0Var2, (i19 & 112) | (i19 & 14));
        y0Var2.U(-1323940314);
        i3.f fVar = (i3.f) y0Var2.i(androidx.compose.ui.platform.m2.f6320e);
        i3.s sVar = (i3.s) y0Var2.i(androidx.compose.ui.platform.m2.f6326k);
        androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var2.i(androidx.compose.ui.platform.m2.f6330o);
        q2.f fVar2 = q2.g.P0;
        fVar2.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVar);
        int i26 = ((((i17 << 3) & 112) << 9) & 7168) | 6;
        if (!(y0Var2.f275858b instanceof j1.e)) {
            j1.l.a();
            throw null;
        }
        y0Var2.X();
        if (y0Var2.L) {
            y0Var2.j(aVar);
        } else {
            y0Var2.i0();
        }
        y0Var2.f275881y = false;
        fVar2.getClass();
        j1.h5.a(y0Var2, s0VarC, q2.f.f332390e);
        fVar2.getClass();
        j1.h5.a(y0Var2, fVar, q2.f.f332389d);
        fVar2.getClass();
        j1.h5.a(y0Var2, sVar, q2.f.f332391f);
        fVar2.getClass();
        j1.h5.a(y0Var2, q4Var, q2.f.f332392g);
        y0Var2.n();
        ((q1.h) qVarA).invoke(new j1.h4(y0Var2), y0Var2, Integer.valueOf((i26 >> 3) & 112));
        y0Var2.U(2058660585);
        y0Var2.U(-2137368960);
        if (((i26 >> 9) & 14 & 11) == 2 && y0Var2.v()) {
            y0Var2.O();
        } else {
            y0Var2.U(1524757375);
            if (((((i17 >> 6) & 112) | 6) & 81) == 16 && y0Var2.v()) {
                y0Var2.O();
            } else {
                e0.a(y0Var, pVar, y0Var2, ((i16 >> 3) & 112) | 8);
            }
            y0Var2.o(false);
        }
        y0Var2.o(false);
        y0Var2.o(false);
        y0Var2.o(true);
        y0Var2.o(false);
        y0Var2.o(false);
        j1.e4 e4VarQ = y0Var2.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new j1(tVar, y0Var, pVar, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(g1.y0 r9, j1.o r10, int r11) {
        /*
            java.lang.String r0 = "manager"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.Object r0 = j1.e1.f275590a
            j1.y0 r10 = (j1.y0) r10
            r0 = -1436003720(0xffffffffaa685278, float:-2.0634351E-13)
            r10.V(r0)
            f1.c5 r0 = r9.f234898d
            r1 = 0
            if (r0 == 0) goto L26
            j1.u2 r0 = r0.f224984l
            j1.p4 r0 = (j1.p4) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 != r2) goto L26
            goto L27
        L26:
            r2 = r1
        L27:
            if (r2 == 0) goto Ld3
            r0 = 1157296644(0x44faf204, float:2007.563)
            r10.U(r0)
            boolean r2 = r10.e(r9)
            java.lang.Object r3 = r10.y()
            java.lang.Object r4 = j1.n.f275719a
            if (r2 != 0) goto L3d
            if (r3 != r4) goto L45
        L3d:
            g1.q0 r3 = new g1.q0
            r3.<init>(r9)
            r10.g0(r3)
        L45:
            r10.o(r1)
            f1.l3 r3 = (f1.l3) r3
            j1.g3 r2 = androidx.compose.ui.platform.m2.f6320e
            java.lang.Object r2 = r10.i(r2)
            i3.f r2 = (i3.f) r2
            java.lang.String r5 = "density"
            kotlin.jvm.internal.o.g(r2, r5)
            c3.v r5 = r9.f234896b
            c3.e0 r6 = r9.j()
            long r6 = r6.f19283b
            int r8 = w2.m1.f388579c
            r8 = 32
            long r6 = r6 >> r8
            int r6 = (int) r6
            c3.t r5 = (c3.t) r5
            r5.getClass()
            f1.c5 r5 = r9.f234898d
            r7 = 0
            if (r5 == 0) goto L72
            f1.d5 r5 = r5.f224979g
            goto L73
        L72:
            r5 = r7
        L73:
            kotlin.jvm.internal.o.d(r5)
            w2.k1 r5 = r5.f225005a
            w2.j1 r8 = r5.f388562a
            w2.d r8 = r8.f388551a
            int r8 = r8.length()
            int r6 = ji5.p.f(r6, r1, r8)
            z1.g r5 = r5.c(r6)
            float r6 = f1.q3.f225257a
            float r2 = r2.Q(r6)
            r6 = 2
            float r6 = (float) r6
            float r2 = r2 / r6
            float r6 = r5.f441013a
            float r6 = r6 + r2
            float r2 = r5.f441016d
            long r5 = z1.f.a(r6, r2)
            v1.p r2 = v1.p.f377778d
            f1.l1 r8 = new f1.l1
            r8.<init>(r3, r7)
            v1.t r2 = l2.x0.a(r2, r3, r8)
            z1.e r3 = new z1.e
            r3.<init>(r5)
            r10.U(r0)
            boolean r0 = r10.e(r3)
            java.lang.Object r3 = r10.y()
            if (r0 != 0) goto Lb9
            if (r3 != r4) goto Lc1
        Lb9:
            f1.m1 r3 = new f1.m1
            r3.<init>(r5)
            r10.g0(r3)
        Lc1:
            r10.o(r1)
            di5.l r3 = (di5.l) r3
            v1.t r3 = u2.s.b(r2, r1, r3)
            r4 = 0
            r0 = 384(0x180, float:5.38E-43)
            r1 = r5
            r5 = r10
            r6 = r0
            f1.g.a(r1, r3, r4, r5, r6)
        Ld3:
            j1.e4 r10 = r10.q()
            if (r10 != 0) goto Lda
            goto Le3
        Lda:
            f1.n1 r0 = new f1.n1
            r0.<init>(r9, r11)
            j1.k3 r10 = (j1.k3) r10
            r10.f275697d = r0
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.p1.c(g1.y0, j1.o, int):void");
    }

    public static final void d(g1.y0 y0Var, boolean z16, j1.o oVar, int i16) {
        d5 d5Var;
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(626339208);
        if (z16) {
            c5 c5Var = y0Var.f234898d;
            w2.k1 k1Var = (c5Var == null || (d5Var = c5Var.f224979g) == null) ? null : d5Var.f225005a;
            if (k1Var != null) {
                if (!w2.m1.b(y0Var.j().f19283b)) {
                    c3.v vVar = y0Var.f234896b;
                    int i17 = (int) (y0Var.j().f19283b >> 32);
                    ((c3.t) vVar).getClass();
                    c3.v vVar2 = y0Var.f234896b;
                    int iC = w2.m1.c(y0Var.j().f19283b);
                    ((c3.t) vVar2).getClass();
                    h3.e eVarA = k1Var.a(i17);
                    h3.e eVarA2 = k1Var.a(Math.max(iC - 1, 0));
                    y0Var2.U(-498396605);
                    c5 c5Var2 = y0Var.f234898d;
                    if (c5Var2 != null && ((Boolean) ((j1.p4) c5Var2.f224982j).getValue()).booleanValue()) {
                        g1.c1.a(true, eVarA, y0Var, y0Var2, i61.d1.CTRL_INDEX);
                    }
                    y0Var2.o(false);
                    c5 c5Var3 = y0Var.f234898d;
                    if (c5Var3 != null && ((Boolean) ((j1.p4) c5Var3.f224983k).getValue()).booleanValue()) {
                        g1.c1.a(false, eVarA2, y0Var, y0Var2, i61.d1.CTRL_INDEX);
                    }
                }
                c5 c5Var4 = y0Var.f234898d;
                if (c5Var4 != null) {
                    if (!kotlin.jvm.internal.o.b(y0Var.f234910p.f19282a.f388478d, y0Var.j().f19282a.f388478d)) {
                        c5Var4.f224981i = false;
                    }
                    if (c5Var4.b()) {
                        if (c5Var4.f224981i) {
                            y0Var.n();
                        } else {
                            y0Var.k();
                        }
                    }
                }
            }
        } else {
            y0Var.k();
        }
        j1.e4 e4VarQ = y0Var2.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new k1(y0Var, z16, i16);
    }

    public static final void e(c5 c5Var, y1.d0 d0Var, boolean z16) {
        c3.q0 q0Var;
        if (!c5Var.b()) {
            d0Var.a();
        } else if (z16 && (q0Var = c5Var.f224976d) != null && kotlin.jvm.internal.o.b((c3.q0) q0Var.f19331a.f19291b.get(), q0Var)) {
            ((zk5.o) ((c3.p0) q0Var.f19332b).f19330j).g(c3.h0.ShowKeyboard);
        }
    }

    public static final void f(c5 c5Var) {
        boolean z16;
        c3.q0 q0Var = c5Var.f224976d;
        if (q0Var != null) {
            di5.l onValueChange = c5Var.f224987o;
            c3.e editProcessor = c5Var.f224975c;
            kotlin.jvm.internal.o.g(editProcessor, "editProcessor");
            kotlin.jvm.internal.o.g(onValueChange, "onValueChange");
            ((a5) onValueChange).invoke(c3.e0.a(editProcessor.f19280a, null, 0L, null, 3, null));
            c3.g0 g0Var = q0Var.f19331a;
            g0Var.getClass();
            AtomicReference atomicReference = g0Var.f19291b;
            while (true) {
                if (atomicReference.compareAndSet(q0Var, null)) {
                    z16 = true;
                    break;
                } else if (atomicReference.get() != q0Var) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                c3.p0 p0Var = (c3.p0) g0Var.f19290a;
                p0Var.f19323c = false;
                p0Var.f19324d = c3.m0.f19312d;
                p0Var.f19325e = c3.n0.f19313d;
                ((zk5.o) p0Var.f19330j).g(c3.h0.StopInput);
            }
        }
        c5Var.f224976d = null;
    }
}

package j1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.chromium.net.NetError;

/* loaded from: classes12.dex */
public final class y0 implements o {
    public int A;
    public t1.m B;
    public final c5 C;
    public boolean D;
    public i4 E;
    public j4 F;
    public n4 G;
    public boolean H;
    public l1.f I;

    /* renamed from: J */
    public d f275857J;
    public final List K;
    public boolean L;
    public int M;
    public int N;
    public final c5 O;
    public int P;
    public boolean Q;
    public boolean R;
    public final g2 S;
    public final c5 T;
    public int U;
    public int V;
    public int W;
    public int X;

    /* renamed from: b */
    public final e f275858b;

    /* renamed from: c */
    public final g1 f275859c;

    /* renamed from: d */
    public final j4 f275860d;

    /* renamed from: e */
    public final Set f275861e;

    /* renamed from: f */
    public List f275862f;

    /* renamed from: g */
    public final List f275863g;

    /* renamed from: h */
    public final p1 f275864h;

    /* renamed from: i */
    public final c5 f275865i;

    /* renamed from: j */
    public c3 f275866j;

    /* renamed from: k */
    public int f275867k;

    /* renamed from: l */
    public final g2 f275868l;

    /* renamed from: m */
    public int f275869m;

    /* renamed from: n */
    public final g2 f275870n;

    /* renamed from: o */
    public int[] f275871o;

    /* renamed from: p */
    public HashMap f275872p;

    /* renamed from: q */
    public boolean f275873q;

    /* renamed from: r */
    public boolean f275874r;

    /* renamed from: s */
    public final List f275875s;

    /* renamed from: t */
    public final g2 f275876t;

    /* renamed from: u */
    public l1.f f275877u;

    /* renamed from: v */
    public final HashMap f275878v;

    /* renamed from: w */
    public boolean f275879w;

    /* renamed from: x */
    public final g2 f275880x;

    /* renamed from: y */
    public boolean f275881y;

    /* renamed from: z */
    public int f275882z;

    public y0(e applier, g1 parentContext, j4 slotTable, Set abandonSet, List changes, List lateChanges, p1 composition) {
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g(parentContext, "parentContext");
        kotlin.jvm.internal.o.g(slotTable, "slotTable");
        kotlin.jvm.internal.o.g(abandonSet, "abandonSet");
        kotlin.jvm.internal.o.g(changes, "changes");
        kotlin.jvm.internal.o.g(lateChanges, "lateChanges");
        kotlin.jvm.internal.o.g(composition, "composition");
        this.f275858b = applier;
        this.f275859c = parentContext;
        this.f275860d = slotTable;
        this.f275861e = abandonSet;
        this.f275862f = changes;
        this.f275863g = lateChanges;
        this.f275864h = composition;
        this.f275865i = new c5();
        this.f275868l = new g2();
        this.f275870n = new g2();
        this.f275875s = new ArrayList();
        this.f275876t = new g2();
        this.f275877u = n1.d.f308068f;
        this.f275878v = new HashMap();
        this.f275880x = new g2();
        this.f275882z = -1;
        this.B = t1.z.i();
        this.C = new c5();
        i4 i4VarG = slotTable.g();
        i4VarG.c();
        this.E = i4VarG;
        j4 j4Var = new j4();
        this.F = j4Var;
        n4 n4VarH = j4Var.h();
        n4VarH.e();
        this.G = n4VarH;
        i4 i4VarG2 = this.F.g();
        try {
            d dVarA = i4VarG2.a(0);
            i4VarG2.c();
            this.f275857J = dVarA;
            this.K = new ArrayList();
            this.O = new c5();
            this.R = true;
            this.S = new g2();
            this.T = new c5();
            this.U = -1;
            this.V = -1;
            this.W = -1;
        } catch (Throwable th6) {
            i4VarG2.c();
            throw th6;
        }
    }

    public static final int M(y0 y0Var, int i16, boolean z16, int i17) {
        i4 i4Var = y0Var.E;
        int[] iArr = i4Var.f275644b;
        if (!((iArr[(i16 * 5) + 1] & 134217728) != 0)) {
            if (!k4.a(iArr, i16)) {
                return k4.f(y0Var.E.f275644b, i16);
            }
            int iH = y0Var.E.h(i16) + i16;
            int iH2 = i16 + 1;
            int iM = 0;
            while (iH2 < iH) {
                boolean zI = y0Var.E.i(iH2);
                if (zI) {
                    y0Var.A();
                    y0Var.O.b(y0Var.E.j(iH2));
                }
                iM += M(y0Var, iH2, zI || z16, zI ? 0 : i17 + iM);
                if (zI) {
                    y0Var.A();
                    y0Var.K();
                }
                iH2 += y0Var.E.h(iH2);
            }
            return iM;
        }
        Object objK = i4Var.k(iArr, i16);
        if (objK == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        }
        s.e.a(objK);
        y0Var.E.g(i16, 0);
        y0Var.E.a(i16);
        int iH3 = y0Var.E.h(i16) + i16;
        List list = y0Var.f275875s;
        Object obj = e1.f275590a;
        ArrayList arrayList = new ArrayList();
        int iD = e1.d(list, i16);
        if (iD < 0) {
            iD = -(iD + 1);
        }
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (iD >= arrayList2.size()) {
                break;
            }
            h2 h2Var = (h2) arrayList2.get(iD);
            if (h2Var.f275625b >= iH3) {
                break;
            }
            arrayList.add(h2Var);
            iD++;
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            h2 h2Var2 = (h2) arrayList.get(i18);
            arrayList3.add(new oh5.l(h2Var2.f275624a, h2Var2.f275626c));
        }
        y0Var.k(Integer.valueOf(i16));
        kotlin.jvm.internal.o.g(null, "content");
        throw null;
    }

    public static final void x(n4 n4Var, e eVar, int i16) {
        while (true) {
            int i17 = n4Var.f275750s;
            if ((i16 > i17 && i16 < n4Var.f275738g) || (i17 == 0 && i16 == 0)) {
                return;
            }
            n4Var.E();
            if (n4Var.r(n4Var.f275750s)) {
                eVar.i();
            }
            n4Var.h();
        }
    }

    public final void A() {
        int i16 = this.X;
        this.X = 0;
        if (i16 > 0) {
            int i17 = this.U;
            if (i17 >= 0) {
                this.U = -1;
                l0 l0Var = new l0(i17, i16);
                C();
                z();
                G(l0Var);
                return;
            }
            int i18 = this.V;
            this.V = -1;
            int i19 = this.W;
            this.W = -1;
            m0 m0Var = new m0(i18, i19, i16);
            C();
            z();
            G(m0Var);
        }
    }

    public final void B(boolean z16) {
        int i16 = z16 ? this.E.f275650h : this.E.f275648f;
        int i17 = i16 - this.P;
        if (!(i17 >= 0)) {
            e1.c("Tried to seek backward".toString());
            throw null;
        }
        if (i17 > 0) {
            G(new n0(i17));
            this.P = i16;
        }
    }

    public final void C() {
        int i16 = this.N;
        if (i16 > 0) {
            this.N = 0;
            G(new o0(i16));
        }
    }

    public final boolean D(k1.b invalidationsRequested) {
        kotlin.jvm.internal.o.g(invalidationsRequested, "invalidationsRequested");
        if (!this.f275862f.isEmpty()) {
            e1.c("Expected applyChanges() to have been called".toString());
            throw null;
        }
        if (!(invalidationsRequested.f285525c > 0) && !(!this.f275875s.isEmpty())) {
            return false;
        }
        l(invalidationsRequested, null);
        return !this.f275862f.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0074 A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #1 {all -> 0x007f, blocks: (B:46:0x0007, B:49:0x0016, B:51:0x0026, B:52:0x002a, B:54:0x0030, B:56:0x003b, B:55:0x0038, B:59:0x0042, B:61:0x0048, B:63:0x0051, B:66:0x0059, B:68:0x0063, B:70:0x0069, B:71:0x006d, B:72:0x006e, B:74:0x0074, B:67:0x005f), top: B:82:0x0007, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E(j1.p1 r10, j1.p1 r11, java.lang.Integer r12, java.util.List r13, di5.a r14) {
        /*
            r9 = this;
            boolean r0 = r9.R
            boolean r1 = r9.D
            int r2 = r9.f275867k
            r3 = 0
            r9.R = r3     // Catch: java.lang.Throwable -> L7f
            r4 = 1
            r9.D = r4     // Catch: java.lang.Throwable -> L7f
            r9.f275867k = r3     // Catch: java.lang.Throwable -> L7f
            int r4 = r13.size()     // Catch: java.lang.Throwable -> L7f
            r5 = r3
        L13:
            r6 = 0
            if (r5 >= r4) goto L3e
            java.lang.Object r7 = r13.get(r5)     // Catch: java.lang.Throwable -> L7f
            oh5.l r7 = (oh5.l) r7     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r8 = r7.f319907d     // Catch: java.lang.Throwable -> L7f
            j1.k3 r8 = (j1.k3) r8     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r7 = r7.f319908e     // Catch: java.lang.Throwable -> L7f
            k1.d r7 = (k1.d) r7     // Catch: java.lang.Throwable -> L7f
            if (r7 == 0) goto L38
            java.util.Iterator r6 = r7.iterator()     // Catch: java.lang.Throwable -> L7f
        L2a:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L7f
            if (r7 == 0) goto L3b
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L7f
            r9.Z(r8, r7)     // Catch: java.lang.Throwable -> L7f
            goto L2a
        L38:
            r9.Z(r8, r6)     // Catch: java.lang.Throwable -> L7f
        L3b:
            int r5 = r5 + 1
            goto L13
        L3e:
            if (r10 == 0) goto L74
            if (r12 == 0) goto L47
            int r12 = r12.intValue()     // Catch: java.lang.Throwable -> L7f
            goto L48
        L47:
            r12 = -1
        L48:
            j1.j1 r10 = (j1.j1) r10     // Catch: java.lang.Throwable -> L7f
            java.lang.String r13 = "block"
            kotlin.jvm.internal.o.g(r14, r13)     // Catch: java.lang.Throwable -> L7f
            if (r11 == 0) goto L6e
            boolean r13 = kotlin.jvm.internal.o.b(r11, r10)     // Catch: java.lang.Throwable -> L7f
            if (r13 != 0) goto L6e
            if (r12 < 0) goto L6e
            j1.j1 r11 = (j1.j1) r11     // Catch: java.lang.Throwable -> L7f
            r10.f275670u = r11     // Catch: java.lang.Throwable -> L7f
            r10.f275671v = r12     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r11 = r14.invoke()     // Catch: java.lang.Throwable -> L68
            r10.f275670u = r6     // Catch: java.lang.Throwable -> L7f
            r10.f275671v = r3     // Catch: java.lang.Throwable -> L7f
            goto L72
        L68:
            r11 = move-exception
            r10.f275670u = r6     // Catch: java.lang.Throwable -> L7f
            r10.f275671v = r3     // Catch: java.lang.Throwable -> L7f
            throw r11     // Catch: java.lang.Throwable -> L7f
        L6e:
            java.lang.Object r11 = r14.invoke()     // Catch: java.lang.Throwable -> L7f
        L72:
            if (r11 != 0) goto L78
        L74:
            java.lang.Object r11 = r14.invoke()     // Catch: java.lang.Throwable -> L7f
        L78:
            r9.R = r0
            r9.D = r1
            r9.f275867k = r2
            return r11
        L7f:
            r10 = move-exception
            r9.R = r0
            r9.D = r1
            r9.f275867k = r2
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.E(j1.p1, j1.p1, java.lang.Integer, java.util.List, di5.a):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00ad A[LOOP:5: B:177:0x0071->B:197:0x00ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x00ab A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F() {
        /*
            Method dump skipped, instructions count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.F():void");
    }

    public final void G(di5.q qVar) {
        this.f275862f.add(qVar);
    }

    public final void H() {
        M(this, this.E.f275648f, false, 0);
        A();
        Object obj = e1.f275590a;
        a1 a1Var = a1.f275529d;
        B(false);
        i4 i4Var = this.E;
        if (i4Var.f275645c > 0) {
            int i16 = i4Var.f275650h;
            g2 g2Var = this.S;
            int i17 = g2Var.f275615b;
            if ((i17 > 0 ? g2Var.f275614a[i17 - 1] : -1) != i16) {
                if (!this.Q && this.R) {
                    J(false, d1.f275583d);
                    this.Q = true;
                }
                d dVarA = i4Var.a(i16);
                g2Var.b(i16);
                J(false, new s0(dVarA));
            }
        }
        G(a1Var);
        int i18 = this.P;
        i4 i4Var2 = this.E;
        this.P = i18 + k4.b(i4Var2.f275644b, i4Var2.f275648f);
    }

    public final void I(int i16, int i17) {
        if (i17 > 0) {
            if (!(i16 >= 0)) {
                e1.c(("Invalid remove index " + i16).toString());
                throw null;
            }
            if (this.U == i16) {
                this.X += i17;
                return;
            }
            A();
            this.U = i16;
            this.X = i17;
        }
    }

    public final void J(boolean z16, di5.q qVar) {
        B(z16);
        G(qVar);
    }

    public final void K() {
        c5 c5Var = this.O;
        if (!c5Var.f275578a.isEmpty()) {
            c5Var.a();
        } else {
            this.N++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(int r7, int r8, int r9) {
        /*
            r6 = this;
            j1.i4 r0 = r6.E
            java.lang.Object r1 = j1.e1.f275590a
            if (r7 != r8) goto L7
            goto L1c
        L7:
            if (r7 == r9) goto L6c
            if (r8 != r9) goto Ld
            goto L6c
        Ld:
            int r1 = r0.l(r7)
            if (r1 != r8) goto L16
            r9 = r8
            goto L6c
        L16:
            int r1 = r0.l(r8)
            if (r1 != r7) goto L1e
        L1c:
            r9 = r7
            goto L6c
        L1e:
            int r1 = r0.l(r7)
            int r2 = r0.l(r8)
            if (r1 != r2) goto L2d
            int r9 = r0.l(r7)
            goto L6c
        L2d:
            r1 = 0
            r2 = r7
            r3 = r1
        L30:
            if (r2 <= 0) goto L3b
            if (r2 == r9) goto L3b
            int r2 = r0.l(r2)
            int r3 = r3 + 1
            goto L30
        L3b:
            r2 = r8
            r4 = r1
        L3d:
            if (r2 <= 0) goto L48
            if (r2 == r9) goto L48
            int r2 = r0.l(r2)
            int r4 = r4 + 1
            goto L3d
        L48:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4c:
            if (r2 >= r9) goto L55
            int r5 = r0.l(r5)
            int r2 = r2 + 1
            goto L4c
        L55:
            int r4 = r4 - r3
            r9 = r8
        L57:
            if (r1 >= r4) goto L60
            int r9 = r0.l(r9)
            int r1 = r1 + 1
            goto L57
        L60:
            if (r5 == r9) goto L6b
            int r5 = r0.l(r5)
            int r9 = r0.l(r9)
            goto L60
        L6b:
            r9 = r5
        L6c:
            if (r7 <= 0) goto L7e
            if (r7 == r9) goto L7e
            boolean r1 = r0.i(r7)
            if (r1 == 0) goto L79
            r6.K()
        L79:
            int r7 = r0.l(r7)
            goto L6c
        L7e:
            r6.m(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.L(int, int, int):void");
    }

    public final void N() {
        i4 i4Var = this.E;
        int i16 = i4Var.f275650h;
        this.f275869m = i16 >= 0 ? k4.f(i4Var.f275644b, i16) : 0;
        this.E.o();
    }

    public void O() {
        if (!(this.f275869m == 0)) {
            e1.c("No nodes can be emitted before calling skipAndEndGroup".toString());
            throw null;
        }
        k3 k3VarT = t();
        if (k3VarT != null) {
            k3VarT.f275695b |= 16;
        }
        if (((ArrayList) this.f275875s).isEmpty()) {
            N();
        } else {
            F();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P(int r25, java.lang.Object r26, boolean r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.P(int, java.lang.Object, boolean, java.lang.Object):void");
    }

    public void Q() {
        P(NetError.ERR_PROXY_AUTH_REQUESTED, null, false, null);
    }

    public final void R(int i16, Object obj) {
        P(i16, obj, false, null);
    }

    public void S() {
        int i16 = 125;
        if (!this.L && (!this.f275881y ? this.E.f() == 126 : this.E.f() == 125)) {
            i16 = 126;
        }
        P(i16, null, true, null);
        this.f275874r = true;
    }

    public final void T(boolean z16, Object obj) {
        if (!z16) {
            if (obj != null && this.E.e() != obj) {
                J(false, new v0(obj));
            }
            this.E.p();
            return;
        }
        i4 i4Var = this.E;
        if (i4Var.f275651i <= 0) {
            if (!k4.d(i4Var.f275644b, i4Var.f275648f)) {
                throw new IllegalArgumentException("Expected a node group".toString());
            }
            i4Var.p();
        }
    }

    public void U(int i16) {
        P(i16, null, false, null);
    }

    public o V(int i16) {
        Object obj;
        k3 k3Var;
        int i17;
        P(i16, null, false, null);
        boolean z16 = this.L;
        c5 c5Var = this.C;
        p1 p1Var = this.f275864h;
        if (z16) {
            k3 k3Var2 = new k3((j1) p1Var);
            c5Var.b(k3Var2);
            g0(k3Var2);
            k3Var2.f275698e = this.B.d();
            k3Var2.f275695b &= -17;
        } else {
            List list = this.f275875s;
            int iD = e1.d(list, this.E.f275650h);
            h2 h2Var = iD >= 0 ? (h2) ((ArrayList) list).remove(iD) : null;
            i4 i4Var = this.E;
            int i18 = i4Var.f275651i;
            Object obj2 = n.f275719a;
            if (i18 > 0 || (i17 = i4Var.f275652j) >= i4Var.f275653k) {
                obj = obj2;
            } else {
                i4Var.f275652j = i17 + 1;
                obj = i4Var.f275646d[i17];
            }
            if (kotlin.jvm.internal.o.b(obj, obj2)) {
                k3Var = new k3((j1) p1Var);
                g0(k3Var);
            } else {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                }
                k3Var = (k3) obj;
            }
            if (h2Var != null) {
                k3Var.f275695b |= 8;
            } else {
                k3Var.f275695b &= -9;
            }
            c5Var.b(k3Var);
            k3Var.f275698e = this.B.d();
            k3Var.f275695b &= -17;
        }
        return this;
    }

    public void W(int i16, Object obj) {
        if (this.E.f() == i16 && !kotlin.jvm.internal.o.b(this.E.e(), obj) && this.f275882z < 0) {
            this.f275882z = this.E.f275648f;
            this.f275881y = true;
        }
        P(i16, null, false, obj);
    }

    public void X() {
        P(125, null, true, null);
        this.f275874r = true;
    }

    public final void Y() {
        Object value;
        j4 j4Var = this.f275860d;
        this.E = j4Var.g();
        P(100, null, false, null);
        g1 g1Var = this.f275859c;
        g1Var.k();
        this.f275877u = g1Var.d();
        boolean z16 = this.f275879w;
        Object obj = e1.f275590a;
        this.f275880x.b(z16 ? 1 : 0);
        this.f275879w = e(this.f275877u);
        this.I = null;
        if (!this.f275873q) {
            this.f275873q = g1Var.c();
        }
        g3 key = u1.b.f368926a;
        l1.f fVar = this.f275877u;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        if (fVar.containsKey(key)) {
            d5 d5Var = (d5) fVar.get(key);
            value = d5Var != null ? d5Var.getValue() : null;
        } else {
            value = key.f275703a.getValue();
        }
        Set set = (Set) value;
        if (set != null) {
            set.add(j4Var);
            g1Var.i(set);
        }
        P(g1Var.e(), null, false, null);
    }

    public final boolean Z(k3 scope, Object obj) {
        kotlin.jvm.internal.o.g(scope, "scope");
        d dVar = scope.f275696c;
        if (dVar == null) {
            return false;
        }
        j4 slots = this.f275860d;
        kotlin.jvm.internal.o.g(slots, "slots");
        int iD = slots.d(dVar);
        if (!this.D || iD < this.E.f275648f) {
            return false;
        }
        List list = this.f275875s;
        int iD2 = e1.d(list, iD);
        k1.d dVar2 = null;
        if (iD2 < 0) {
            int i16 = -(iD2 + 1);
            if (obj != null) {
                dVar2 = new k1.d();
                dVar2.add(obj);
            }
            ((ArrayList) list).add(i16, new h2(scope, iD, dVar2));
        } else if (obj == null) {
            ((h2) ((ArrayList) list).get(iD2)).f275626c = null;
        } else {
            k1.d dVar3 = ((h2) ((ArrayList) list).get(iD2)).f275626c;
            if (dVar3 != null) {
                dVar3.add(obj);
            }
        }
        return true;
    }

    public final void a() {
        g();
        this.f275865i.f275578a.clear();
        this.f275868l.f275615b = 0;
        this.f275870n.f275615b = 0;
        this.f275876t.f275615b = 0;
        this.f275880x.f275615b = 0;
        this.f275878v.clear();
        this.E.c();
        this.M = 0;
        this.A = 0;
        this.f275874r = false;
        this.D = false;
    }

    public final void a0(int i16, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.M = ((Enum) obj).ordinal() ^ Integer.rotateLeft(this.M, 3);
                return;
            } else {
                this.M = obj.hashCode() ^ Integer.rotateLeft(this.M, 3);
                return;
            }
        }
        if (obj2 == null || i16 != 207 || kotlin.jvm.internal.o.b(obj2, n.f275719a)) {
            this.M = i16 ^ Integer.rotateLeft(this.M, 3);
        } else {
            this.M = obj2.hashCode() ^ Integer.rotateLeft(this.M, 3);
        }
    }

    public boolean b(float f16) {
        Object objY = y();
        if (objY instanceof Float) {
            if (f16 == ((Number) objY).floatValue()) {
                return false;
            }
        }
        g0(Float.valueOf(f16));
        return true;
    }

    public final void b0(int i16, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                c0(((Enum) obj).ordinal());
                return;
            } else {
                c0(obj.hashCode());
                return;
            }
        }
        if (obj2 == null || i16 != 207 || kotlin.jvm.internal.o.b(obj2, n.f275719a)) {
            c0(i16);
        } else {
            c0(obj2.hashCode());
        }
    }

    public boolean c(int i16) {
        Object objY = y();
        if ((objY instanceof Integer) && i16 == ((Number) objY).intValue()) {
            return false;
        }
        g0(Integer.valueOf(i16));
        return true;
    }

    public final void c0(int i16) {
        this.M = Integer.rotateRight(Integer.hashCode(i16) ^ this.M, 3);
    }

    public boolean d(long j16) {
        Object objY = y();
        if ((objY instanceof Long) && j16 == ((Number) objY).longValue()) {
            return false;
        }
        g0(Long.valueOf(j16));
        return true;
    }

    public final void d0(int i16, int i17) {
        if (h0(i16) != i17) {
            if (i16 < 0) {
                HashMap map = this.f275872p;
                if (map == null) {
                    map = new HashMap();
                    this.f275872p = map;
                }
                map.put(Integer.valueOf(i16), Integer.valueOf(i17));
                return;
            }
            int[] iArr = this.f275871o;
            if (iArr == null) {
                int i18 = this.E.f275645c;
                int[] iArr2 = new int[i18];
                Arrays.fill(iArr2, 0, i18, -1);
                this.f275871o = iArr2;
                iArr = iArr2;
            }
            iArr[i16] = i17;
        }
    }

    public boolean e(Object obj) {
        if (kotlin.jvm.internal.o.b(y(), obj)) {
            return false;
        }
        g0(obj);
        return true;
    }

    public final void e0(int i16, int i17) {
        int iH0 = h0(i16);
        if (iH0 != i17) {
            int i18 = i17 - iH0;
            c5 c5Var = this.f275865i;
            int size = c5Var.f275578a.size() - 1;
            while (i16 != -1) {
                int iH02 = h0(i16) + i18;
                d0(i16, iH02);
                int i19 = size;
                while (true) {
                    if (-1 < i19) {
                        c3 c3Var = (c3) c5Var.f275578a.get(i19);
                        if (c3Var != null && c3Var.b(i16, iH02)) {
                            size = i19 - 1;
                            break;
                        }
                        i19--;
                    } else {
                        break;
                    }
                }
                if (i16 < 0) {
                    i16 = this.E.f275650h;
                } else if (this.E.i(i16)) {
                    return;
                } else {
                    i16 = this.E.l(i16);
                }
            }
        }
    }

    public boolean f(boolean z16) {
        Object objY = y();
        if ((objY instanceof Boolean) && z16 == ((Boolean) objY).booleanValue()) {
            return false;
        }
        g0(Boolean.valueOf(z16));
        return true;
    }

    public final l1.f f0(l1.f fVar, l1.f fVar2) {
        n1.d dVar = (n1.d) fVar;
        dVar.getClass();
        n1.f fVar3 = new n1.f(dVar);
        fVar3.putAll(fVar2);
        n1.d dVarB = fVar3.b();
        R(204, e1.f275594e);
        e(dVarB);
        e(fVar2);
        o(false);
        return dVarB;
    }

    public final void g() {
        this.f275866j = null;
        this.f275867k = 0;
        this.f275869m = 0;
        this.P = 0;
        this.M = 0;
        this.f275874r = false;
        this.Q = false;
        this.S.f275615b = 0;
        this.C.f275578a.clear();
        this.f275871o = null;
        this.f275872p = null;
    }

    public final void g0(Object obj) {
        boolean z16 = this.L;
        Set set = this.f275861e;
        if (!z16) {
            i4 i4Var = this.E;
            int iG = (i4Var.f275652j - k4.g(i4Var.f275644b, i4Var.f275650h)) - 1;
            if (obj instanceof d4) {
                set.add(obj);
            }
            J(true, new x0(obj, iG));
            return;
        }
        n4 n4Var = this.G;
        if (n4Var.f275744m > 0) {
            n4Var.q(1, n4Var.f275750s);
        }
        Object[] objArr = n4Var.f275734c;
        int i16 = n4Var.f275739h;
        n4Var.f275739h = i16 + 1;
        Object obj2 = objArr[n4Var.g(i16)];
        int i17 = n4Var.f275739h;
        if (!(i17 <= n4Var.f275740i)) {
            e1.c("Writing to an invalid slot".toString());
            throw null;
        }
        n4Var.f275734c[n4Var.g(i17 - 1)] = obj;
        if (obj instanceof d4) {
            G(new w0(obj));
            set.add(obj);
        }
    }

    public final int h(int i16, int i17, int i18) {
        Object objB;
        if (i16 == i17) {
            return i18;
        }
        i4 i4Var = this.E;
        int[] iArr = i4Var.f275644b;
        int i19 = i16 * 5;
        int iHashCode = 0;
        if ((iArr[i19 + 1] & 536870912) != 0) {
            Object objK = i4Var.k(iArr, i16);
            if (objK != null) {
                iHashCode = objK instanceof Enum ? ((Enum) objK).ordinal() : objK.hashCode();
            }
        } else {
            iHashCode = iArr[i19];
            if (iHashCode == 207 && (objB = i4Var.b(iArr, i16)) != null && !kotlin.jvm.internal.o.b(objB, n.f275719a)) {
                iHashCode = objB.hashCode();
            }
        }
        return iHashCode == 126665345 ? iHashCode : Integer.rotateLeft(h(this.E.l(i16), i17, i18), 3) ^ iHashCode;
    }

    public final int h0(int i16) {
        int i17;
        Integer num;
        if (i16 >= 0) {
            int[] iArr = this.f275871o;
            return (iArr == null || (i17 = iArr[i16]) < 0) ? k4.f(this.E.f275644b, i16) : i17;
        }
        HashMap map = this.f275872p;
        if (map == null || (num = (Integer) map.get(Integer.valueOf(i16))) == null) {
            return 0;
        }
        return num.intValue();
    }

    public Object i(l1 key) {
        kotlin.jvm.internal.o.g(key, "key");
        l1.f fVarK = k(null);
        Object obj = e1.f275590a;
        kotlin.jvm.internal.o.g(fVarK, "<this>");
        if (!fVarK.containsKey(key)) {
            return key.f275703a.getValue();
        }
        d5 d5Var = (d5) fVarK.get(key);
        if (d5Var != null) {
            return d5Var.getValue();
        }
        return null;
    }

    public void i0() {
        if (!this.f275874r) {
            e1.c("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
            throw null;
        }
        this.f275874r = false;
        if (!(!this.L)) {
            e1.c("useNode() called while inserting".toString());
            throw null;
        }
        i4 i4Var = this.E;
        this.O.b(i4Var.j(i4Var.f275650h));
    }

    public void j(di5.a factory) {
        kotlin.jvm.internal.o.g(factory, "factory");
        if (!this.f275874r) {
            e1.c("A call to createNode(), emitNode() or useNode() expected was not expected".toString());
            throw null;
        }
        this.f275874r = false;
        if (!this.L) {
            e1.c("createNode() can only be called when inserting".toString());
            throw null;
        }
        int i16 = this.f275868l.f275614a[r0.f275615b - 1];
        n4 n4Var = this.G;
        d dVarB = n4Var.b(n4Var.f275750s);
        this.f275869m++;
        ((ArrayList) this.K).add(new s(factory, dVarB, i16));
        this.T.b(new t(dVarB, i16));
    }

    public final l1.f k(Integer num) {
        l1.f fVar;
        if (num == null && (fVar = this.I) != null) {
            return fVar;
        }
        if (this.L && this.H) {
            int iW = this.G.f275750s;
            while (iW > 0) {
                n4 n4Var = this.G;
                if (n4Var.f275733b[n4Var.m(iW) * 5] == 202) {
                    n4 n4Var2 = this.G;
                    int iM = n4Var2.m(iW);
                    int[] iArr = n4Var2.f275733b;
                    int i16 = iM * 5;
                    int i17 = iArr[i16 + 1];
                    if (kotlin.jvm.internal.o.b((536870912 & i17) != 0 ? n4Var2.f275734c[iArr[i16 + 4] + k4.j(i17 >> 30)] : null, e1.f275592c)) {
                        n4 n4Var3 = this.G;
                        int iM2 = n4Var3.m(iW);
                        Object obj = k4.c(n4Var3.f275733b, iM2) ? n4Var3.f275734c[n4Var3.d(n4Var3.f275733b, iM2)] : n.f275719a;
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                        }
                        l1.f fVar2 = (l1.f) obj;
                        this.I = fVar2;
                        return fVar2;
                    }
                }
                iW = this.G.w(iW);
            }
        }
        i4 i4Var = this.E;
        if (i4Var.f275645c > 0) {
            int iIntValue = num != null ? num.intValue() : i4Var.f275650h;
            while (iIntValue > 0) {
                i4 i4Var2 = this.E;
                int[] iArr2 = i4Var2.f275644b;
                if (iArr2[iIntValue * 5] == 202 && kotlin.jvm.internal.o.b(i4Var2.k(iArr2, iIntValue), e1.f275592c)) {
                    l1.f fVar3 = (l1.f) this.f275878v.get(Integer.valueOf(iIntValue));
                    if (fVar3 == null) {
                        i4 i4Var3 = this.E;
                        Object objB = i4Var3.b(i4Var3.f275644b, iIntValue);
                        if (objB == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                        }
                        fVar3 = (l1.f) objB;
                    }
                    this.I = fVar3;
                    return fVar3;
                }
                iIntValue = this.E.l(iIntValue);
            }
        }
        l1.f fVar4 = this.f275877u;
        this.I = fVar4;
        return fVar4;
    }

    public final void l(k1.b bVar, di5.p pVar) {
        if (!(!this.D)) {
            e1.c("Reentrant composition is not supported".toString());
            throw null;
        }
        this.B = t1.z.i();
        this.f275878v.clear();
        int i16 = bVar.f285525c;
        int i17 = 0;
        while (true) {
            List list = this.f275875s;
            if (i17 >= i16) {
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 1) {
                    ph5.g0.t(arrayList, new a0());
                }
                this.f275867k = 0;
                this.D = true;
                try {
                    Y();
                    Object objY = y();
                    if (objY != pVar && pVar != null) {
                        g0(pVar);
                    }
                    r4.d(new x(this), new y(this), new z(pVar, this, objY));
                    r();
                    this.D = false;
                    ((ArrayList) list).clear();
                    return;
                } catch (Throwable th6) {
                    this.D = false;
                    ((ArrayList) list).clear();
                    a();
                    throw th6;
                }
            }
            Object obj = bVar.f285523a[i17];
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap");
            }
            k1.d dVar = (k1.d) bVar.f285524b[i17];
            k3 k3Var = (k3) obj;
            d dVar2 = k3Var.f275696c;
            if (dVar2 == null) {
                return;
            }
            ((ArrayList) list).add(new h2(k3Var, dVar2.f275579a, dVar));
            i17++;
        }
    }

    public final void m(int i16, int i17) {
        if (i16 <= 0 || i16 == i17) {
            return;
        }
        m(this.E.l(i16), i17);
        if (this.E.i(i16)) {
            this.O.b(this.E.j(i16));
        }
    }

    public void n() {
        this.f275881y = this.f275882z >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0352  */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(boolean r24) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.o(boolean):void");
    }

    public void p() {
        o(false);
        k3 k3VarT = t();
        if (k3VarT != null) {
            int i16 = k3VarT.f275695b;
            if ((i16 & 1) != 0) {
                k3VarT.f275695b = i16 | 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j1.e4 q() {
        /*
            r9 = this;
            j1.c5 r0 = r9.C
            java.util.ArrayList r1 = r0.f275578a
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == 0) goto L14
            java.lang.Object r0 = r0.a()
            j1.k3 r0 = (j1.k3) r0
            goto L15
        L14:
            r0 = r3
        L15:
            if (r0 != 0) goto L18
            goto L1e
        L18:
            int r1 = r0.f275695b
            r1 = r1 & (-9)
            r0.f275695b = r1
        L1e:
            r1 = 0
            if (r0 == 0) goto L6d
            t1.m r4 = r9.B
            int r4 = r4.d()
            k1.a r5 = r0.f275699f
            if (r5 == 0) goto L62
            int r6 = r0.f275695b
            r6 = r6 & 16
            if (r6 == 0) goto L33
            r6 = r2
            goto L34
        L33:
            r6 = r1
        L34:
            if (r6 != 0) goto L62
            int r6 = r5.f285520a
            r7 = r1
        L39:
            if (r7 >= r6) goto L59
            java.lang.Object[] r8 = r5.f285521b
            r8 = r8[r7]
            if (r8 == 0) goto L51
            int[] r8 = r5.f285522c
            r8 = r8[r7]
            if (r8 == r4) goto L49
            r8 = r2
            goto L4a
        L49:
            r8 = r1
        L4a:
            if (r8 == 0) goto L4e
            r6 = r2
            goto L5a
        L4e:
            int r7 = r7 + 1
            goto L39
        L51:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Any"
            r0.<init>(r1)
            throw r0
        L59:
            r6 = r1
        L5a:
            if (r6 == 0) goto L62
            j1.j3 r6 = new j1.j3
            r6.<init>(r0, r4, r5)
            goto L63
        L62:
            r6 = r3
        L63:
            if (r6 == 0) goto L6d
            j1.b0 r4 = new j1.b0
            r4.<init>(r6, r9)
            r9.G(r4)
        L6d:
            if (r0 == 0) goto La7
            int r4 = r0.f275695b
            r5 = r4 & 16
            if (r5 == 0) goto L77
            r5 = r2
            goto L78
        L77:
            r5 = r1
        L78:
            if (r5 != 0) goto La7
            r4 = r4 & r2
            if (r4 == 0) goto L7e
            goto L7f
        L7e:
            r2 = r1
        L7f:
            if (r2 != 0) goto L85
            boolean r2 = r9.f275873q
            if (r2 == 0) goto La7
        L85:
            j1.d r2 = r0.f275696c
            if (r2 != 0) goto La0
            boolean r2 = r9.L
            if (r2 == 0) goto L96
            j1.n4 r2 = r9.G
            int r3 = r2.f275750s
            j1.d r2 = r2.b(r3)
            goto L9e
        L96:
            j1.i4 r2 = r9.E
            int r3 = r2.f275650h
            j1.d r2 = r2.a(r3)
        L9e:
            r0.f275696c = r2
        La0:
            int r2 = r0.f275695b
            r2 = r2 & (-5)
            r0.f275695b = r2
            r3 = r0
        La7:
            r9.o(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.q():j1.e4");
    }

    public final void r() {
        o(false);
        this.f275859c.b();
        o(false);
        if (this.Q) {
            Object obj = e1.f275590a;
            J(false, z0.f275897d);
            this.Q = false;
        }
        C();
        if (!this.f275865i.f275578a.isEmpty()) {
            e1.c("Start/end imbalance".toString());
            throw null;
        }
        if (!(this.S.f275615b == 0)) {
            e1.c("Missed recording an endGroup()".toString());
            throw null;
        }
        g();
        this.E.c();
    }

    public final void s(boolean z16, c3 c3Var) {
        this.f275865i.b(this.f275866j);
        this.f275866j = c3Var;
        this.f275868l.b(this.f275867k);
        if (z16) {
            this.f275867k = 0;
        }
        this.f275870n.b(this.f275869m);
        this.f275869m = 0;
    }

    public final k3 t() {
        if (this.A == 0) {
            c5 c5Var = this.C;
            if (!c5Var.f275578a.isEmpty()) {
                return (k3) c5Var.f275578a.get(r0.size() - 1);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean u() {
        /*
            r3 = this;
            boolean r0 = r3.f275879w
            r1 = 1
            if (r0 != 0) goto L1e
            j1.k3 r0 = r3.t()
            r2 = 0
            if (r0 == 0) goto L19
            int r0 = r0.f275695b
            r0 = r0 & 4
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 != r1) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r1 = r2
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.u():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean v() {
        /*
            r3 = this;
            boolean r0 = r3.L
            r1 = 0
            if (r0 != 0) goto L25
            boolean r0 = r3.f275881y
            if (r0 != 0) goto L25
            boolean r0 = r3.f275879w
            if (r0 != 0) goto L25
            j1.k3 r0 = r3.t()
            r2 = 1
            if (r0 == 0) goto L21
            int r0 = r0.f275695b
            r0 = r0 & 8
            if (r0 == 0) goto L1c
            r0 = r2
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 != 0) goto L21
            r0 = r2
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 == 0) goto L25
            r1 = r2
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.y0.v():boolean");
    }

    public void w(List references) {
        kotlin.jvm.internal.o.g(references, "references");
        List list = this.f275863g;
        List list2 = this.f275862f;
        try {
            this.f275862f = list;
            Object obj = e1.f275590a;
            G(b1.f275561d);
            if (references.size() <= 0) {
                G(j0.f275655d);
                this.P = 0;
                this.f275862f = list2;
                g();
                return;
            }
            oh5.l lVar = (oh5.l) references.get(0);
            t2 t2Var = (t2) lVar.f319907d;
            t2Var.getClass();
            t2Var.getClass();
            throw null;
        } catch (Throwable th6) {
            this.f275862f = list2;
            throw th6;
        }
    }

    public final Object y() {
        Object obj;
        int i16;
        boolean z16 = this.L;
        Object obj2 = n.f275719a;
        if (z16) {
            if (!this.f275874r) {
                return obj2;
            }
            e1.c("A call to createNode(), emitNode() or useNode() expected".toString());
            throw null;
        }
        i4 i4Var = this.E;
        if (i4Var.f275651i > 0 || (i16 = i4Var.f275652j) >= i4Var.f275653k) {
            obj = obj2;
        } else {
            i4Var.f275652j = i16 + 1;
            obj = i4Var.f275646d[i16];
        }
        return this.f275881y ? obj2 : obj;
    }

    public final void z() {
        c5 c5Var = this.O;
        if (!c5Var.f275578a.isEmpty()) {
            ArrayList arrayList = c5Var.f275578a;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i16 = 0; i16 < size; i16++) {
                objArr[i16] = arrayList.get(i16);
            }
            G(new k0(objArr));
            arrayList.clear();
        }
    }
}

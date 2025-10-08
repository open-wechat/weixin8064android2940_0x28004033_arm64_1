package q2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes12.dex */
public final class d1 {

    /* renamed from: a */
    public final w f332372a;

    /* renamed from: b */
    public final j f332373b;

    /* renamed from: c */
    public boolean f332374c;

    /* renamed from: d */
    public final l1 f332375d;

    /* renamed from: e */
    public final k1.i f332376e;

    /* renamed from: f */
    public final long f332377f;

    /* renamed from: g */
    public final List f332378g;

    /* renamed from: h */
    public i3.c f332379h;

    public d1(w root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f332372a = root;
        this.f332373b = new j(false);
        this.f332375d = new l1();
        this.f332376e = new k1.i(new q1[16], 0);
        this.f332377f = 1L;
        this.f332378g = new ArrayList();
    }

    public final void a() {
        k1.i iVar = this.f332376e;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                c1 c1Var = ((w) ((q1) objArr[i17])).I;
                for (p0 p0Var = c1Var.f332368y[4]; p0Var != null; p0Var = p0Var.f332455f) {
                    ((o2.g1) ((a2) p0Var).f332454e).h(c1Var);
                }
                i17++;
            } while (i17 < i16);
        }
        iVar.e();
    }

    public final void b(boolean z16) {
        l1 l1Var = this.f332375d;
        if (z16) {
            l1Var.getClass();
            w rootNode = this.f332372a;
            kotlin.jvm.internal.o.g(rootNode, "rootNode");
            k1.i iVar = l1Var.f332418a;
            iVar.e();
            iVar.b(rootNode);
            rootNode.V = true;
        }
        k1 k1Var = k1.f332414d;
        k1.i iVar2 = l1Var.f332418a;
        iVar2.getClass();
        Object[] objArr = iVar2.f285540d;
        int i16 = iVar2.f285542f;
        kotlin.jvm.internal.o.g(objArr, "<this>");
        Arrays.sort(objArr, 0, i16, k1Var);
        int i17 = iVar2.f285542f;
        if (i17 > 0) {
            int i18 = i17 - 1;
            Object[] objArr2 = iVar2.f285540d;
            do {
                w wVar = (w) objArr2[i18];
                if (wVar.V) {
                    l1Var.a(wVar);
                }
                i18--;
            } while (i18 >= 0);
        }
        iVar2.e();
    }

    public final boolean c(w wVar, i3.c cVar) {
        boolean zO;
        e0 e0Var = e0.NotUsed;
        if (cVar != null) {
            if (wVar.F == e0Var) {
                wVar.b();
            }
            zO = wVar.f332481J.O(cVar.f266494a);
        } else {
            n1 n1Var = wVar.f332481J;
            i3.c cVar2 = n1Var.f332440m ? new i3.c(n1Var.f316015g) : null;
            if (cVar2 != null) {
                if (wVar.F == e0Var) {
                    wVar.b();
                }
                zO = wVar.f332481J.O(cVar2.f266494a);
            } else {
                d0 d0Var = w.f332477p0;
                wVar.getClass();
                zO = false;
            }
        }
        w wVarN = wVar.n();
        if (zO && wVarN != null) {
            e0 e0Var2 = wVar.E;
            if (e0Var2 == e0.InMeasureBlock) {
                i(wVarN, false);
            } else if (e0Var2 == e0.InLayoutBlock) {
                h(wVarN, false);
            }
        }
        return zO;
    }

    public final void d(w layoutNode) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        j jVar = this.f332373b;
        if (jVar.f332405a.isEmpty()) {
            return;
        }
        if (!this.f332374c) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(!layoutNode.X)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        k1.i iVarR = layoutNode.r();
        int i16 = iVarR.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i17 = 0;
            do {
                w wVar = (w) objArr[i17];
                if (wVar.X && jVar.b(wVar)) {
                    g(wVar);
                }
                if (!wVar.X) {
                    d(wVar);
                }
                i17++;
            } while (i17 < i16);
        }
        if (layoutNode.X && jVar.b(layoutNode)) {
            g(layoutNode);
        }
    }

    public final boolean e(di5.a aVar) {
        boolean z16;
        j jVar = this.f332373b;
        w wVar = this.f332372a;
        if (!wVar.x()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!wVar.A) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.f332374c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        boolean z17 = false;
        if (this.f332379h != null) {
            this.f332374c = true;
            try {
                boolean zIsEmpty = jVar.f332405a.isEmpty();
                b2 b2Var = jVar.f332405a;
                if (!zIsEmpty) {
                    z16 = false;
                    while (!b2Var.isEmpty()) {
                        w node = (w) b2Var.first();
                        kotlin.jvm.internal.o.f(node, "node");
                        jVar.b(node);
                        boolean zG = g(node);
                        if (node == wVar && zG) {
                            z16 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.invoke();
                    }
                } else {
                    z16 = false;
                }
                this.f332374c = false;
                z17 = z16;
            } catch (Throwable th6) {
                this.f332374c = false;
                throw th6;
            }
        }
        a();
        return z17;
    }

    public final void f(w layoutNode, long j16) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        w wVar = this.f332372a;
        if (!(!kotlin.jvm.internal.o.b(layoutNode, wVar))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!wVar.x()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!wVar.A) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(!this.f332374c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.f332379h != null) {
            this.f332374c = true;
            try {
                this.f332373b.b(layoutNode);
                c(layoutNode, new i3.c(j16));
                if (layoutNode.Y && layoutNode.A) {
                    layoutNode.G();
                    l1 l1Var = this.f332375d;
                    l1Var.getClass();
                    l1Var.f332418a.b(layoutNode);
                    layoutNode.V = true;
                }
            } finally {
                this.f332374c = false;
            }
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(q2.w r15) {
        /*
            r14 = this;
            boolean r0 = r15.A
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L2f
            boolean r0 = r15.X
            q2.n0 r3 = r15.f332501z
            if (r0 == 0) goto L20
            q2.e0 r0 = r15.E
            q2.e0 r4 = q2.e0.InMeasureBlock
            if (r0 == r4) goto L1e
            r3.c()
            q2.w r0 = r3.f332436h
            if (r0 == 0) goto L1b
            r0 = r1
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto L20
        L1e:
            r0 = r1
            goto L21
        L20:
            r0 = r2
        L21:
            if (r0 != 0) goto L2f
            r3.c()
            q2.w r0 = r3.f332436h
            if (r0 == 0) goto L2c
            r0 = r1
            goto L2d
        L2c:
            r0 = r2
        L2d:
            if (r0 == 0) goto Laf
        L2f:
            boolean r0 = r15.X
            q2.w r3 = r14.f332372a
            if (r0 == 0) goto L43
            if (r15 != r3) goto L3d
            i3.c r0 = r14.f332379h
            kotlin.jvm.internal.o.d(r0)
            goto L3e
        L3d:
            r0 = 0
        L3e:
            boolean r0 = r14.c(r15, r0)
            goto L44
        L43:
            r0 = r2
        L44:
            boolean r4 = r15.Y
            if (r4 == 0) goto L87
            boolean r4 = r15.A
            if (r4 == 0) goto L87
            if (r15 != r3) goto L78
            r7 = 0
            r8 = 0
            q2.e0 r3 = r15.F
            q2.e0 r4 = q2.e0.NotUsed
            if (r3 != r4) goto L59
            r15.c()
        L59:
            o2.k1 r5 = o2.l1.f316007a
            q2.n1 r3 = r15.f332481J
            int r3 = r3.x()
            i3.s r4 = r15.f332499x
            int r12 = o2.l1.f316009c
            i3.s r13 = o2.l1.f316008b
            o2.l1.f316009c = r3
            o2.l1.f316008b = r4
            q2.n1 r6 = r15.f332481J
            r9 = 0
            r10 = 4
            r11 = 0
            o2.l1.e(r5, r6, r7, r8, r9, r10, r11)
            o2.l1.f316009c = r12
            o2.l1.f316008b = r13
            goto L7b
        L78:
            r15.G()
        L7b:
            q2.l1 r3 = r14.f332375d
            r3.getClass()
            k1.i r3 = r3.f332418a
            r3.b(r15)
            r15.V = r1
        L87:
            java.util.List r15 = r14.f332378g
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            boolean r3 = r15.isEmpty()
            r1 = r1 ^ r3
            if (r1 == 0) goto Lae
            int r1 = r15.size()
            r3 = r2
        L97:
            if (r3 >= r1) goto Lab
            java.lang.Object r4 = r15.get(r3)
            q2.w r4 = (q2.w) r4
            boolean r5 = r4.x()
            if (r5 == 0) goto La8
            r14.i(r4, r2)
        La8:
            int r3 = r3 + 1
            goto L97
        Lab:
            r15.clear()
        Lae:
            r2 = r0
        Laf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.d1.g(q2.w):boolean");
    }

    public final boolean h(w layoutNode, boolean z16) {
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        int iOrdinal = layoutNode.f332490o.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return false;
        }
        if (iOrdinal != 2) {
            throw new oh5.j();
        }
        if ((layoutNode.X || layoutNode.Y) && !z16) {
            return false;
        }
        layoutNode.Y = true;
        if (layoutNode.A) {
            w wVarN = layoutNode.n();
            if (!(wVarN != null && wVarN.Y)) {
                if (!(wVarN != null && wVarN.X)) {
                    this.f332373b.a(layoutNode);
                }
            }
        }
        return !this.f332374c;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(q2.w r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "layoutNode"
            kotlin.jvm.internal.o.g(r5, r0)
            q2.c0 r0 = r5.f332490o
            int r0 = r0.ordinal()
            r1 = 0
            if (r0 == 0) goto L62
            r2 = 1
            if (r0 == r2) goto L5b
            r3 = 2
            if (r0 != r3) goto L55
            boolean r0 = r5.X
            if (r0 == 0) goto L1b
            if (r6 != 0) goto L1b
            goto L62
        L1b:
            r5.X = r2
            boolean r6 = r5.A
            if (r6 != 0) goto L3b
            q2.e0 r6 = r5.E
            q2.e0 r0 = q2.e0.InMeasureBlock
            if (r6 == r0) goto L38
            q2.n0 r6 = r5.f332501z
            r6.c()
            q2.w r6 = r6.f332436h
            if (r6 == 0) goto L32
            r6 = r2
            goto L33
        L32:
            r6 = r1
        L33:
            if (r6 == 0) goto L36
            goto L38
        L36:
            r6 = r1
            goto L39
        L38:
            r6 = r2
        L39:
            if (r6 == 0) goto L4f
        L3b:
            q2.w r6 = r5.n()
            if (r6 == 0) goto L47
            boolean r6 = r6.X
            if (r6 != r2) goto L47
            r6 = r2
            goto L48
        L47:
            r6 = r1
        L48:
            if (r6 != 0) goto L4f
            q2.j r6 = r4.f332373b
            r6.a(r5)
        L4f:
            boolean r5 = r4.f332374c
            if (r5 != 0) goto L62
            r1 = r2
            goto L62
        L55:
            oh5.j r5 = new oh5.j
            r5.<init>()
            throw r5
        L5b:
            java.util.List r6 = r4.f332378g
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r6.add(r5)
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.d1.i(q2.w, boolean):boolean");
    }

    public final void j(long j16) {
        i3.c cVar = this.f332379h;
        if (cVar == null ? false : i3.c.b(cVar.f266494a, j16)) {
            return;
        }
        if (!(!this.f332374c)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.f332379h = new i3.c(j16);
        w wVar = this.f332372a;
        wVar.X = true;
        this.f332373b.a(wVar);
    }
}

package com.tencent.mm.xcompat.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public final class n1 {

    /* renamed from: a */
    public final ArrayList f201210a;

    /* renamed from: b */
    public ArrayList f201211b;

    /* renamed from: c */
    public final ArrayList f201212c;

    /* renamed from: d */
    public final List f201213d;

    /* renamed from: e */
    public int f201214e;

    /* renamed from: f */
    public int f201215f;

    /* renamed from: g */
    public m1 f201216g;

    /* renamed from: h */
    public final /* synthetic */ RecyclerView f201217h;

    public n1(RecyclerView recyclerView) {
        this.f201217h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f201210a = arrayList;
        this.f201211b = null;
        this.f201212c = new ArrayList();
        this.f201213d = Collections.unmodifiableList(arrayList);
        this.f201214e = 2;
        this.f201215f = 2;
    }

    public void a(y1 y1Var, boolean z16) {
        int I;
        RecyclerView recyclerView;
        u0 adapter;
        RecyclerView.j(y1Var);
        RecyclerView recyclerView2 = this.f201217h;
        a2 a2Var = recyclerView2.F1;
        View view = y1Var.f201325d;
        if (a2Var != null) {
            z1 z1Var = a2Var.f201074f;
            g4.o1.l(view, z1Var instanceof z1 ? (g4.c) ((WeakHashMap) z1Var.f201351f).remove(view) : null);
        }
        if (z16) {
            recyclerView2.getClass();
            List list = recyclerView2.f201033u;
            if (((ArrayList) list).size() > 0) {
                s.e.a(((ArrayList) list).get(0));
                throw null;
            }
            if (recyclerView2.f201029s != null) {
                l43.q qVar = (l43.q) y1Var;
                if (qVar.f201343y == null || (recyclerView = qVar.f201342x) == null || (adapter = recyclerView.getAdapter()) == null || (I = qVar.f201342x.I(qVar)) == -1 || qVar.f201343y != adapter) {
                    I = -1;
                }
                if (I != -1) {
                    qVar.recycle();
                }
            }
            if (recyclerView2.f201044y1 != null) {
                recyclerView2.f201019m.d(y1Var);
            }
            if (RecyclerView.S1) {
                Objects.toString(y1Var);
            }
        }
        y1Var.f201343y = null;
        y1Var.f201342x = null;
        m1 m1VarB = b();
        m1VarB.getClass();
        int i16 = y1Var.f201330i;
        ArrayList arrayList = m1VarB.a(i16).f201190a;
        if (((l1) m1VarB.f201202a.get(i16)).f201191b <= arrayList.size()) {
            l4.a.a(view);
        } else {
            if (RecyclerView.R1 && arrayList.contains(y1Var)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            y1Var.w();
            arrayList.add(y1Var);
        }
    }

    public m1 b() {
        if (this.f201216g == null) {
            this.f201216g = new m1();
            c();
        }
        return this.f201216g;
    }

    public final void c() {
        if (this.f201216g != null) {
            RecyclerView recyclerView = this.f201217h;
            if (recyclerView.f201029s == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            m1 m1Var = this.f201216g;
            m1Var.f201204c.add(recyclerView.f201029s);
        }
    }

    public final void d(u0 u0Var, boolean z16) {
        m1 m1Var = this.f201216g;
        if (m1Var == null) {
            return;
        }
        Set set = m1Var.f201204c;
        set.remove(u0Var);
        if (set.size() != 0 || z16) {
            return;
        }
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = m1Var.f201202a;
            if (i16 >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((l1) sparseArray.get(sparseArray.keyAt(i16))).f201190a;
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                l4.a.a(((y1) arrayList.get(i17)).f201325d);
            }
            i16++;
        }
    }

    public void e() {
        ArrayList arrayList = this.f201212c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f(size);
        }
        arrayList.clear();
        if (RecyclerView.X1) {
            x xVar = this.f201217h.f201041x1;
            int[] iArr = xVar.f201310c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            xVar.f201311d = 0;
        }
    }

    public void f(int i16) {
        boolean z16 = RecyclerView.R1;
        ArrayList arrayList = this.f201212c;
        y1 y1Var = (y1) arrayList.get(i16);
        if (RecyclerView.S1) {
            Objects.toString(y1Var);
        }
        a(y1Var, true);
        arrayList.remove(i16);
    }

    public void g(View view) {
        y1 y1VarK = RecyclerView.K(view);
        boolean zU = y1VarK.u();
        RecyclerView recyclerView = this.f201217h;
        if (zU) {
            recyclerView.removeDetachedView(view, false);
        }
        if (y1VarK.t()) {
            y1VarK.f201338t.k(y1VarK);
        } else {
            int i16 = y1VarK.f201334p;
            if ((i16 & 32) != 0) {
                y1VarK.f201334p = i16 & (-33);
            }
        }
        h(y1VarK);
        if (recyclerView.S == null || y1VarK.q()) {
            return;
        }
        recyclerView.S.d(y1VarK);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00a3 A[LOOP:1: B:149:0x00a3->B:192:?, LOOP_START, PHI: r5
  0x00a3: PHI (r5v15 int) = (r5v12 int), (r5v16 int) binds: [B:148:0x00a1, B:192:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(com.tencent.mm.xcompat.recyclerview.widget.y1 r13) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.n1.h(com.tencent.mm.xcompat.recyclerview.widget.y1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.view.View r6) {
        /*
            r5 = this;
            com.tencent.mm.xcompat.recyclerview.widget.y1 r6 = com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.K(r6)
            int r0 = r6.f201334p
            r1 = 12
            r1 = r1 & r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Lf
            r1 = r2
            goto L10
        Lf:
            r1 = r3
        L10:
            com.tencent.mm.xcompat.recyclerview.widget.RecyclerView r4 = r5.f201217h
            if (r1 != 0) goto L5f
            r0 = r0 & 2
            if (r0 == 0) goto L1a
            r0 = r2
            goto L1b
        L1a:
            r0 = r3
        L1b:
            if (r0 == 0) goto L5f
            com.tencent.mm.xcompat.recyclerview.widget.b1 r0 = r4.S
            if (r0 == 0) goto L46
            java.util.List r1 = r6.i()
            com.tencent.mm.xcompat.recyclerview.widget.q r0 = (com.tencent.mm.xcompat.recyclerview.widget.q) r0
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L40
            boolean r0 = r0.f201089g
            if (r0 == 0) goto L3a
            boolean r0 = r6.l()
            if (r0 == 0) goto L38
            goto L3a
        L38:
            r0 = r3
            goto L3b
        L3a:
            r0 = r2
        L3b:
            if (r0 == 0) goto L3e
            goto L40
        L3e:
            r0 = r3
            goto L41
        L40:
            r0 = r2
        L41:
            if (r0 == 0) goto L44
            goto L46
        L44:
            r0 = r3
            goto L47
        L46:
            r0 = r2
        L47:
            if (r0 == 0) goto L4a
            goto L5f
        L4a:
            java.util.ArrayList r0 = r5.f201211b
            if (r0 != 0) goto L55
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f201211b = r0
        L55:
            r6.f201338t = r5
            r6.f201339u = r2
            java.util.ArrayList r0 = r5.f201211b
            r0.add(r6)
            goto L92
        L5f:
            boolean r0 = r6.l()
            if (r0 == 0) goto L89
            boolean r0 = r6.r()
            if (r0 == 0) goto L6c
            goto L89
        L6c:
            com.tencent.mm.xcompat.recyclerview.widget.u0 r6 = r4.f201029s
            r6.getClass()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool."
            r0.<init>(r1)
            java.lang.String r1 = r4.B()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L89:
            r6.f201338t = r5
            r6.f201339u = r3
            java.util.ArrayList r0 = r5.f201210a
            r0.add(r6)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.n1.i(android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:396:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0653 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0657  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.xcompat.recyclerview.widget.y1 j(int r24, boolean r25, long r26) {
        /*
            Method dump skipped, instructions count: 1676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.n1.j(int, boolean, long):com.tencent.mm.xcompat.recyclerview.widget.y1");
    }

    public void k(y1 y1Var) {
        if (y1Var.f201339u) {
            this.f201211b.remove(y1Var);
        } else {
            this.f201210a.remove(y1Var);
        }
        y1Var.f201338t = null;
        y1Var.f201339u = false;
        y1Var.f201334p &= -33;
    }

    public void l() {
        g1 g1Var = this.f201217h.f201031t;
        this.f201215f = this.f201214e + (g1Var != null ? g1Var.f201150h : 0);
        ArrayList arrayList = this.f201212c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f201215f; size--) {
            f(size);
        }
    }
}

package com.tencent.mm.xcompat.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import com.tencent.mapsdk.internal.km;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public abstract class e0 extends g1 implements s1 {

    /* renamed from: o */
    public c0 f201116o;

    /* renamed from: p */
    public k0 f201117p;

    /* renamed from: q */
    public boolean f201118q;

    /* renamed from: n */
    public int f201115n = 1;

    /* renamed from: r */
    public boolean f201119r = false;

    /* renamed from: s */
    public final boolean f201120s = true;

    /* renamed from: t */
    public int f201121t = -1;

    /* renamed from: u */
    public int f201122u = Integer.MIN_VALUE;

    /* renamed from: v */
    public LinearLayoutManager$SavedState f201123v = null;

    /* renamed from: w */
    public final a0 f201124w = new a0();

    /* renamed from: x */
    public final b0 f201125x = new b0();

    /* renamed from: y */
    public final int f201126y = 2;

    /* renamed from: z */
    public final int[] f201127z = new int[2];

    public e0(Context context) {
        RecyclerView recyclerView;
        this.f201118q = false;
        Y(1);
        if (this.f201123v == null && (recyclerView = this.f201144b) != null) {
            recyclerView.i(null);
        }
        if (this.f201118q) {
            this.f201118q = false;
            RecyclerView recyclerView2 = this.f201144b;
            if (recyclerView2 != null) {
                recyclerView2.requestLayout();
            }
        }
    }

    public abstract void E(u1 u1Var, int[] iArr);

    public final int F(u1 u1Var) {
        if (h() == 0) {
            return 0;
        }
        J();
        k0 k0Var = this.f201117p;
        boolean z16 = this.f201120s;
        View viewM = M(!z16, true);
        View viewL = L(!z16, true);
        if (h() == 0 || u1Var.b() == 0 || viewM == null || viewL == null) {
            return 0;
        }
        if (!z16) {
            return Math.abs(o(viewM) - o(viewL)) + 1;
        }
        return Math.min(k0Var.j(), k0Var.a(viewL) - k0Var.d(viewM));
    }

    public final int G(u1 u1Var) {
        if (h() == 0) {
            return 0;
        }
        J();
        k0 k0Var = this.f201117p;
        boolean z16 = this.f201120s;
        View viewM = M(!z16, true);
        View viewL = L(!z16, true);
        boolean z17 = this.f201119r;
        if (h() == 0 || u1Var.b() == 0 || viewM == null || viewL == null) {
            return 0;
        }
        int iMax = z17 ? Math.max(0, (u1Var.b() - Math.max(o(viewM), o(viewL))) - 1) : Math.max(0, Math.min(o(viewM), o(viewL)));
        if (z16) {
            return Math.round((iMax * (Math.abs(k0Var.a(viewL) - k0Var.d(viewM)) / (Math.abs(o(viewM) - o(viewL)) + 1))) + (k0Var.i() - k0Var.d(viewM)));
        }
        return iMax;
    }

    public final int H(u1 u1Var) {
        if (h() == 0) {
            return 0;
        }
        J();
        k0 k0Var = this.f201117p;
        boolean z16 = this.f201120s;
        View viewM = M(!z16, true);
        View viewL = L(!z16, true);
        if (h() == 0 || u1Var.b() == 0 || viewM == null || viewL == null) {
            return 0;
        }
        if (!z16) {
            return u1Var.b();
        }
        return (int) (((k0Var.a(viewL) - k0Var.d(viewM)) / (Math.abs(o(viewM) - o(viewL)) + 1)) * u1Var.b());
    }

    public PointF I(int i16) {
        if (h() == 0) {
            return null;
        }
        int i17 = (i16 < o(g(0))) != this.f201119r ? -1 : 1;
        return this.f201115n == 0 ? new PointF(i17, 0.0f) : new PointF(0.0f, i17);
    }

    public void J() {
        if (this.f201116o == null) {
            this.f201116o = new c0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0281  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int K(com.tencent.mm.xcompat.recyclerview.widget.n1 r19, com.tencent.mm.xcompat.recyclerview.widget.c0 r20, com.tencent.mm.xcompat.recyclerview.widget.u1 r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.e0.K(com.tencent.mm.xcompat.recyclerview.widget.n1, com.tencent.mm.xcompat.recyclerview.widget.c0, com.tencent.mm.xcompat.recyclerview.widget.u1, boolean):int");
    }

    public View L(boolean z16, boolean z17) {
        return this.f201119r ? P(0, h(), z16, z17) : P(h() - 1, -1, z16, z17);
    }

    public View M(boolean z16, boolean z17) {
        return this.f201119r ? P(h() - 1, -1, z16, z17) : P(0, h(), z16, z17);
    }

    public int N() {
        View viewP = P(0, h(), false, true);
        if (viewP == null) {
            return -1;
        }
        return o(viewP);
    }

    public View O(int i16, int i17) {
        int i18;
        int i19;
        J();
        if ((i17 > i16 ? (char) 1 : i17 < i16 ? '\uffff' : (char) 0) == 0) {
            return g(i16);
        }
        if (this.f201117p.d(g(i16)) < this.f201117p.i()) {
            i18 = 16644;
            i19 = 16388;
        } else {
            i18 = 4161;
            i19 = 4097;
        }
        return this.f201115n == 0 ? this.f201145c.a(i16, i17, i18, i19) : this.f201146d.a(i16, i17, i18, i19);
    }

    public View P(int i16, int i17, boolean z16, boolean z17) {
        J();
        int i18 = km.f31538e;
        int i19 = z16 ? 24579 : 320;
        if (!z17) {
            i18 = 0;
        }
        return this.f201115n == 0 ? this.f201145c.a(i16, i17, i19, i18) : this.f201146d.a(i16, i17, i19, i18);
    }

    public final int Q(int i16, n1 n1Var, u1 u1Var, boolean z16) {
        int iF;
        int iF2 = this.f201117p.f() - i16;
        if (iF2 <= 0) {
            return 0;
        }
        int i17 = -X(-iF2, n1Var, u1Var);
        int i18 = i16 + i17;
        if (!z16 || (iF = this.f201117p.f() - i18) <= 0) {
            return i17;
        }
        this.f201117p.m(iF);
        return iF + i17;
    }

    public final int R(int i16, n1 n1Var, u1 u1Var, boolean z16) {
        int i17;
        int i18 = i16 - this.f201117p.i();
        if (i18 <= 0) {
            return 0;
        }
        int i19 = -X(i18, n1Var, u1Var);
        int i26 = i16 + i19;
        if (!z16 || (i17 = i26 - this.f201117p.i()) <= 0) {
            return i19;
        }
        this.f201117p.m(-i17);
        return i19 - i17;
    }

    public final View S() {
        return g(this.f201119r ? 0 : h() - 1);
    }

    public final View T() {
        return g(this.f201119r ? h() - 1 : 0);
    }

    public final void U(n1 n1Var, c0 c0Var) {
        if (!c0Var.f201096a || c0Var.f201107l) {
            return;
        }
        int i16 = c0Var.f201102g;
        int i17 = c0Var.f201104i;
        if (c0Var.f201101f == -1) {
            int iH = h();
            if (i16 < 0) {
                return;
            }
            int iE = (this.f201117p.e() - i16) + i17;
            if (this.f201119r) {
                for (int i18 = 0; i18 < iH; i18++) {
                    View viewG = g(i18);
                    if (this.f201117p.d(viewG) < iE || this.f201117p.l(viewG) < iE) {
                        V(n1Var, 0, i18);
                        return;
                    }
                }
                return;
            }
            int i19 = iH - 1;
            for (int i26 = i19; i26 >= 0; i26--) {
                View viewG2 = g(i26);
                if (this.f201117p.d(viewG2) < iE || this.f201117p.l(viewG2) < iE) {
                    V(n1Var, i19, i26);
                    return;
                }
            }
            return;
        }
        if (i16 < 0) {
            return;
        }
        int i27 = i16 - i17;
        int iH2 = h();
        if (!this.f201119r) {
            for (int i28 = 0; i28 < iH2; i28++) {
                View viewG3 = g(i28);
                if (this.f201117p.a(viewG3) > i27 || this.f201117p.k(viewG3) > i27) {
                    V(n1Var, 0, i28);
                    return;
                }
            }
            return;
        }
        int i29 = iH2 - 1;
        for (int i36 = i29; i36 >= 0; i36--) {
            View viewG4 = g(i36);
            if (this.f201117p.a(viewG4) > i27 || this.f201117p.k(viewG4) > i27) {
                V(n1Var, i29, i36);
                return;
            }
        }
    }

    public final void V(n1 n1Var, int i16, int i17) {
        if (i16 == i17) {
            return;
        }
        if (i17 <= i16) {
            while (i16 > i17) {
                View viewG = g(i16);
                x(i16);
                n1Var.g(viewG);
                i16--;
            }
            return;
        }
        while (true) {
            i17--;
            if (i17 < i16) {
                return;
            }
            View viewG2 = g(i17);
            x(i17);
            n1Var.g(viewG2);
        }
    }

    public final void W() {
        if (this.f201115n != 1) {
            RecyclerView recyclerView = this.f201144b;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.y0.d(recyclerView) == 1) {
                this.f201119r = !this.f201118q;
                return;
            }
        }
        this.f201119r = this.f201118q;
    }

    public int X(int i16, n1 n1Var, u1 u1Var) {
        if (h() == 0 || i16 == 0) {
            return 0;
        }
        J();
        this.f201116o.f201096a = true;
        int i17 = i16 > 0 ? 1 : -1;
        int iAbs = Math.abs(i16);
        Z(i17, iAbs, true, u1Var);
        c0 c0Var = this.f201116o;
        int iK = c0Var.f201102g + K(n1Var, c0Var, u1Var, false);
        if (iK < 0) {
            return 0;
        }
        if (iAbs > iK) {
            i16 = i17 * iK;
        }
        this.f201117p.m(-i16);
        this.f201116o.f201105j = i16;
        return i16;
    }

    public void Y(int i16) {
        k0 i0Var;
        RecyclerView recyclerView;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i16);
        }
        if (this.f201123v == null && (recyclerView = this.f201144b) != null) {
            recyclerView.i(null);
        }
        if (i16 != this.f201115n || this.f201117p == null) {
            if (i16 == 0) {
                i0Var = new i0(this);
            } else {
                if (i16 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                i0Var = new j0(this);
            }
            this.f201117p = i0Var;
            this.f201124w.f201066a = i0Var;
            this.f201115n = i16;
            RecyclerView recyclerView2 = this.f201144b;
            if (recyclerView2 != null) {
                recyclerView2.requestLayout();
            }
        }
    }

    public final void Z(int i16, int i17, boolean z16, u1 u1Var) {
        int i18;
        this.f201116o.f201107l = this.f201117p.h() == 0 && this.f201117p.e() == 0;
        this.f201116o.f201101f = i16;
        int[] iArr = this.f201127z;
        iArr[0] = 0;
        iArr[1] = 0;
        E(u1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z17 = i16 == 1;
        c0 c0Var = this.f201116o;
        int i19 = z17 ? iMax2 : iMax;
        c0Var.f201103h = i19;
        if (!z17) {
            iMax = iMax2;
        }
        c0Var.f201104i = iMax;
        if (z17) {
            c0Var.f201103h = i19 + this.f201117p.g();
            View viewS = S();
            c0 c0Var2 = this.f201116o;
            c0Var2.f201100e = this.f201119r ? -1 : 1;
            int iO = o(viewS);
            c0 c0Var3 = this.f201116o;
            c0Var2.f201099d = iO + c0Var3.f201100e;
            c0Var3.f201097b = this.f201117p.a(viewS);
            i18 = this.f201117p.a(viewS) - this.f201117p.f();
        } else {
            View viewT = T();
            this.f201116o.f201103h += this.f201117p.i();
            c0 c0Var4 = this.f201116o;
            c0Var4.f201100e = this.f201119r ? 1 : -1;
            int iO2 = o(viewT);
            c0 c0Var5 = this.f201116o;
            c0Var4.f201099d = iO2 + c0Var5.f201100e;
            c0Var5.f201097b = this.f201117p.d(viewT);
            i18 = (-this.f201117p.d(viewT)) + this.f201117p.i();
        }
        c0 c0Var6 = this.f201116o;
        c0Var6.f201098c = i17;
        if (z16) {
            c0Var6.f201098c = i17 - i18;
        }
        c0Var6.f201102g = i18;
    }

    public final void a0(int i16, int i17) {
        this.f201116o.f201098c = this.f201117p.f() - i17;
        c0 c0Var = this.f201116o;
        c0Var.f201100e = this.f201119r ? -1 : 1;
        c0Var.f201099d = i16;
        c0Var.f201101f = 1;
        c0Var.f201097b = i17;
        c0Var.f201102g = Integer.MIN_VALUE;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.g1
    public boolean b() {
        return this.f201115n == 0;
    }

    public final void b0(int i16, int i17) {
        this.f201116o.f201098c = i17 - this.f201117p.i();
        c0 c0Var = this.f201116o;
        c0Var.f201099d = i16;
        c0Var.f201100e = this.f201119r ? 1 : -1;
        c0Var.f201101f = -1;
        c0Var.f201097b = i17;
        c0Var.f201102g = Integer.MIN_VALUE;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.g1
    public boolean c() {
        return this.f201115n == 1;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.g1
    public View e(int i16) {
        int iH = h();
        if (iH == 0) {
            return null;
        }
        int iO = i16 - o(g(0));
        if (iO >= 0 && iO < iH) {
            View viewG = g(iO);
            if (o(viewG) == i16) {
                return viewG;
            }
        }
        int iH2 = h();
        for (int i17 = 0; i17 < iH2; i17++) {
            View viewG2 = g(i17);
            y1 y1VarK = RecyclerView.K(viewG2);
            if (y1VarK != null && y1VarK.g() == i16 && !y1VarK.y() && (this.f201144b.f201044y1.f201274g || !y1VarK.r())) {
                return viewG2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0067  */
    @Override // com.tencent.mm.xcompat.recyclerview.widget.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View t(android.view.View r7, int r8, com.tencent.mm.xcompat.recyclerview.widget.n1 r9, com.tencent.mm.xcompat.recyclerview.widget.u1 r10) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.e0.t(android.view.View, int, com.tencent.mm.xcompat.recyclerview.widget.n1, com.tencent.mm.xcompat.recyclerview.widget.u1):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:374:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x02a9  */
    /* JADX WARN: Type inference failed for: r3v114 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v68 */
    @Override // com.tencent.mm.xcompat.recyclerview.widget.g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u(com.tencent.mm.xcompat.recyclerview.widget.n1 r19, com.tencent.mm.xcompat.recyclerview.widget.u1 r20) {
        /*
            Method dump skipped, instructions count: 1270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.e0.u(com.tencent.mm.xcompat.recyclerview.widget.n1, com.tencent.mm.xcompat.recyclerview.widget.u1):void");
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.g1
    public void y(int i16) {
        this.f201121t = i16;
        this.f201122u = Integer.MIN_VALUE;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.f201123v;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.f201007d = -1;
        }
        RecyclerView recyclerView = this.f201144b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }
}

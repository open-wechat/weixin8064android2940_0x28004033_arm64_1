package androidx.gridlayout.widget;

import android.util.Pair;
import android.util.Printer;
import android.view.View;
import androidx.gridlayout.widget.GridLayout;
import g4.s1;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import q4.k;
import q4.l;
import q4.m;
import q4.n;
import q4.o;
import q4.p;
import q4.q;
import q4.r;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7228a;

    /* renamed from: d, reason: collision with root package name */
    public q f7231d;

    /* renamed from: f, reason: collision with root package name */
    public q f7233f;

    /* renamed from: h, reason: collision with root package name */
    public q f7235h;

    /* renamed from: j, reason: collision with root package name */
    public int[] f7237j;

    /* renamed from: l, reason: collision with root package name */
    public int[] f7239l;

    /* renamed from: n, reason: collision with root package name */
    public k[] f7241n;

    /* renamed from: p, reason: collision with root package name */
    public int[] f7243p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f7245r;

    /* renamed from: t, reason: collision with root package name */
    public int[] f7247t;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ GridLayout f7251x;

    /* renamed from: b, reason: collision with root package name */
    public int f7229b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f7230c = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7232e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7234g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7236i = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f7238k = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7240m = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f7242o = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f7244q = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f7246s = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f7248u = true;

    /* renamed from: v, reason: collision with root package name */
    public final p f7249v = new p(0);

    /* renamed from: w, reason: collision with root package name */
    public final p f7250w = new p(-100000);

    public a(GridLayout gridLayout, boolean z16) {
        this.f7251x = gridLayout;
        this.f7228a = z16;
    }

    public final String a(List list) {
        StringBuilder sb6;
        String str = this.f7228a ? "x" : "y";
        StringBuilder sb7 = new StringBuilder();
        Iterator it = list.iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (z16) {
                z16 = false;
            } else {
                sb7.append(", ");
            }
            o oVar = kVar.f332907a;
            int i16 = oVar.f332920a;
            int i17 = oVar.f332921b;
            int i18 = kVar.f332908b.f332922a;
            if (i16 < i17) {
                sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(i17);
                sb6.append("-");
                sb6.append(str);
                sb6.append(i16);
                sb6.append(">=");
            } else {
                sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(i16);
                sb6.append("-");
                sb6.append(str);
                sb6.append(i17);
                sb6.append("<=");
                i18 = -i18;
            }
            sb6.append(i18);
            sb7.append(sb6.toString());
        }
        return sb7.toString();
    }

    public final void b(q qVar, boolean z16) {
        for (p pVar : (p[]) qVar.f332925c) {
            pVar.f332922a = Integer.MIN_VALUE;
        }
        n[] nVarArr = (n[]) g().f332925c;
        for (int i16 = 0; i16 < nVarArr.length; i16++) {
            int iD = nVarArr[i16].d(z16);
            p pVar2 = (p) qVar.f332925c[qVar.f332923a[i16]];
            int i17 = pVar2.f332922a;
            if (!z16) {
                iD = -iD;
            }
            pVar2.f332922a = Math.max(i17, iD);
        }
    }

    public final void c(boolean z16) {
        int[] iArr = z16 ? this.f7237j : this.f7239l;
        GridLayout gridLayout = this.f7251x;
        int childCount = gridLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = gridLayout.getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                gridLayout.getClass();
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                boolean z17 = this.f7228a;
                o oVar = (z17 ? layoutParams.f7227b : layoutParams.f7226a).f332928b;
                int i17 = z16 ? oVar.f332920a : oVar.f332921b;
                iArr[i17] = Math.max(iArr[i17], gridLayout.f(childAt, z17, z16));
            }
        }
    }

    public final q d(boolean z16) {
        o oVar;
        l lVar = new l(o.class, p.class);
        r[] rVarArr = (r[]) g().f332924b;
        int length = rVarArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (z16) {
                oVar = rVarArr[i16].f332928b;
            } else {
                o oVar2 = rVarArr[i16].f332928b;
                oVar = new o(oVar2.f332921b, oVar2.f332920a);
            }
            lVar.add(Pair.create(oVar, new p()));
        }
        return lVar.d();
    }

    public k[] e() {
        if (this.f7241n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (this.f7233f == null) {
                this.f7233f = d(true);
            }
            if (!this.f7234g) {
                b(this.f7233f, true);
                this.f7234g = true;
            }
            q qVar = this.f7233f;
            int i16 = 0;
            while (true) {
                o[] oVarArr = (o[]) qVar.f332924b;
                if (i16 >= oVarArr.length) {
                    break;
                }
                k(arrayList, oVarArr[i16], ((p[]) qVar.f332925c)[i16], false);
                i16++;
            }
            if (this.f7235h == null) {
                this.f7235h = d(false);
            }
            if (!this.f7236i) {
                b(this.f7235h, false);
                this.f7236i = true;
            }
            q qVar2 = this.f7235h;
            int i17 = 0;
            while (true) {
                o[] oVarArr2 = (o[]) qVar2.f332924b;
                if (i17 >= oVarArr2.length) {
                    break;
                }
                k(arrayList2, oVarArr2[i17], ((p[]) qVar2.f332925c)[i17], false);
                i17++;
            }
            if (this.f7248u) {
                int i18 = 0;
                while (i18 < f()) {
                    int i19 = i18 + 1;
                    k(arrayList, new o(i18, i19), new p(0), true);
                    i18 = i19;
                }
            }
            int iF = f();
            k(arrayList, new o(0, iF), this.f7249v, false);
            k(arrayList2, new o(iF, 0), this.f7250w, false);
            k[] kVarArrQ = q(arrayList);
            k[] kVarArrQ2 = q(arrayList2);
            Printer printer = GridLayout.f7205o;
            Object[] objArr = (Object[]) Array.newInstance(kVarArrQ.getClass().getComponentType(), kVarArrQ.length + kVarArrQ2.length);
            System.arraycopy(kVarArrQ, 0, objArr, 0, kVarArrQ.length);
            System.arraycopy(kVarArrQ2, 0, objArr, kVarArrQ.length, kVarArrQ2.length);
            this.f7241n = (k[]) objArr;
        }
        if (!this.f7242o) {
            if (this.f7233f == null) {
                this.f7233f = d(true);
            }
            if (!this.f7234g) {
                b(this.f7233f, true);
                this.f7234g = true;
            }
            if (this.f7235h == null) {
                this.f7235h = d(false);
            }
            if (!this.f7236i) {
                b(this.f7235h, false);
                this.f7236i = true;
            }
            this.f7242o = true;
        }
        return this.f7241n;
    }

    public int f() {
        return Math.max(this.f7229b, i());
    }

    public q g() {
        int i16;
        q qVar = this.f7231d;
        boolean z16 = this.f7228a;
        GridLayout gridLayout = this.f7251x;
        if (qVar == null) {
            l lVar = new l(r.class, n.class);
            int childCount = gridLayout.getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) gridLayout.getChildAt(i17).getLayoutParams();
                r rVar = z16 ? layoutParams.f7227b : layoutParams.f7226a;
                lVar.add(Pair.create(rVar, rVar.a(z16).b()));
            }
            this.f7231d = lVar.d();
        }
        if (!this.f7232e) {
            for (n nVar : (n[]) this.f7231d.f332925c) {
                nVar.c();
            }
            int childCount2 = gridLayout.getChildCount();
            for (int i18 = 0; i18 < childCount2; i18++) {
                View childAt = gridLayout.getChildAt(i18);
                GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) childAt.getLayoutParams();
                r rVar2 = z16 ? layoutParams2.f7227b : layoutParams2.f7226a;
                int measuredWidth = childAt.getVisibility() == 8 ? 0 : (z16 ? childAt.getMeasuredWidth() : childAt.getMeasuredHeight()) + gridLayout.e(childAt, z16, true) + gridLayout.e(childAt, z16, false);
                if (rVar2.f332930d == 0.0f) {
                    i16 = 0;
                } else {
                    if (this.f7247t == null) {
                        this.f7247t = new int[gridLayout.getChildCount()];
                    }
                    i16 = this.f7247t[i18];
                }
                int i19 = measuredWidth + i16;
                q qVar2 = this.f7231d;
                n nVar2 = (n) qVar2.f332925c[qVar2.f332923a[i18]];
                nVar2.f332919c = ((rVar2.f332929c == GridLayout.f7213w && rVar2.f332930d == 0.0f) ? 0 : 2) & nVar2.f332919c;
                int iA = rVar2.a(z16).a(childAt, i19, s1.a(gridLayout));
                nVar2.b(iA, i19 - iA);
            }
            this.f7232e = true;
        }
        return this.f7231d;
    }

    public int[] h() {
        boolean z16;
        if (this.f7243p == null) {
            this.f7243p = new int[f() + 1];
        }
        if (!this.f7244q) {
            int[] iArr = this.f7243p;
            boolean z17 = this.f7246s;
            GridLayout gridLayout = this.f7251x;
            float f16 = 0.0f;
            boolean z18 = this.f7228a;
            if (!z17) {
                int childCount = gridLayout.getChildCount();
                int i16 = 0;
                while (true) {
                    if (i16 >= childCount) {
                        z16 = false;
                        break;
                    }
                    View childAt = gridLayout.getChildAt(i16);
                    if (childAt.getVisibility() != 8) {
                        GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                        if ((z18 ? layoutParams.f7227b : layoutParams.f7226a).f332930d != 0.0f) {
                            z16 = true;
                            break;
                        }
                    }
                    i16++;
                }
                this.f7245r = z16;
                this.f7246s = true;
            }
            if (this.f7245r) {
                if (this.f7247t == null) {
                    this.f7247t = new int[gridLayout.getChildCount()];
                }
                Arrays.fill(this.f7247t, 0);
                p(e(), iArr, true);
                int childCount2 = (this.f7249v.f332922a * gridLayout.getChildCount()) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = gridLayout.getChildCount();
                    for (int i17 = 0; i17 < childCount3; i17++) {
                        View childAt2 = gridLayout.getChildAt(i17);
                        if (childAt2.getVisibility() != 8) {
                            GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) childAt2.getLayoutParams();
                            f16 += (z18 ? layoutParams2.f7227b : layoutParams2.f7226a).f332930d;
                        }
                    }
                    int i18 = -1;
                    boolean z19 = true;
                    int i19 = 0;
                    while (i19 < childCount2) {
                        int i26 = (int) ((i19 + childCount2) / 2);
                        m();
                        o(i26, f16);
                        boolean zP = p(e(), iArr, false);
                        if (zP) {
                            i19 = i26 + 1;
                            i18 = i26;
                        } else {
                            childCount2 = i26;
                        }
                        z19 = zP;
                    }
                    if (i18 > 0 && !z19) {
                        m();
                        o(i18, f16);
                        p(e(), iArr, true);
                    }
                }
            } else {
                p(e(), iArr, true);
            }
            if (!this.f7248u) {
                int i27 = iArr[0];
                int length = iArr.length;
                for (int i28 = 0; i28 < length; i28++) {
                    iArr[i28] = iArr[i28] - i27;
                }
            }
            this.f7244q = true;
        }
        return this.f7243p;
    }

    public final int i() {
        if (this.f7230c == Integer.MIN_VALUE) {
            GridLayout gridLayout = this.f7251x;
            int childCount = gridLayout.getChildCount();
            int iMax = -1;
            for (int i16 = 0; i16 < childCount; i16++) {
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) gridLayout.getChildAt(i16).getLayoutParams();
                o oVar = (this.f7228a ? layoutParams.f7227b : layoutParams.f7226a).f332928b;
                int iMax2 = Math.max(iMax, oVar.f332920a);
                int i17 = oVar.f332921b;
                iMax = Math.max(Math.max(iMax2, i17), i17 - oVar.f332920a);
            }
            this.f7230c = Math.max(0, iMax != -1 ? iMax : Integer.MIN_VALUE);
        }
        return this.f7230c;
    }

    public int j(int i16) {
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        p pVar = this.f7250w;
        p pVar2 = this.f7249v;
        if (mode == Integer.MIN_VALUE) {
            pVar2.f332922a = 0;
            pVar.f332922a = -size;
            this.f7244q = false;
            return h()[f()];
        }
        if (mode == 0) {
            pVar2.f332922a = 0;
            pVar.f332922a = -100000;
            this.f7244q = false;
            return h()[f()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        pVar2.f332922a = size;
        pVar.f332922a = -size;
        this.f7244q = false;
        return h()[f()];
    }

    public final void k(List list, o oVar, p pVar, boolean z16) {
        if (oVar.f332921b - oVar.f332920a == 0) {
            return;
        }
        if (z16) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((k) it.next()).f332907a.equals(oVar)) {
                    return;
                }
            }
        }
        list.add(new k(oVar, pVar));
    }

    public void l() {
        this.f7230c = Integer.MIN_VALUE;
        this.f7231d = null;
        this.f7233f = null;
        this.f7235h = null;
        this.f7237j = null;
        this.f7239l = null;
        this.f7241n = null;
        this.f7243p = null;
        this.f7247t = null;
        this.f7246s = false;
        m();
    }

    public void m() {
        this.f7232e = false;
        this.f7234g = false;
        this.f7236i = false;
        this.f7238k = false;
        this.f7240m = false;
        this.f7242o = false;
        this.f7244q = false;
    }

    public void n(int i16) {
        if (i16 == Integer.MIN_VALUE || i16 >= i()) {
            this.f7229b = i16;
        } else {
            GridLayout.g((this.f7228a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(int i16, float f16) {
        Arrays.fill(this.f7247t, 0);
        GridLayout gridLayout = this.f7251x;
        int childCount = gridLayout.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = gridLayout.getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                gridLayout.getClass();
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                float f17 = (this.f7228a ? layoutParams.f7227b : layoutParams.f7226a).f332930d;
                if (f17 != 0.0f) {
                    int iRound = Math.round((i16 * f17) / f16);
                    this.f7247t[i17] = iRound;
                    i16 -= iRound;
                    f16 -= f17;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(q4.k[] r17, int[] r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.gridlayout.widget.a.p(q4.k[], int[], boolean):boolean");
    }

    public final k[] q(List list) {
        m mVar = new m(this, (k[]) list.toArray(new k[list.size()]));
        int length = mVar.f332914c.length;
        for (int i16 = 0; i16 < length; i16++) {
            mVar.a(i16);
        }
        return mVar.f332912a;
    }
}

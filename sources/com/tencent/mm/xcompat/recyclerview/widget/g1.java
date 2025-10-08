package com.tencent.mm.xcompat.recyclerview.widget;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public abstract class g1 {

    /* renamed from: a */
    public f f201143a;

    /* renamed from: b */
    public RecyclerView f201144b;

    /* renamed from: c */
    public final i2 f201145c;

    /* renamed from: d */
    public final i2 f201146d;

    /* renamed from: e */
    public t1 f201147e;

    /* renamed from: f */
    public final boolean f201148f;

    /* renamed from: g */
    public final boolean f201149g;

    /* renamed from: h */
    public int f201150h;

    /* renamed from: i */
    public boolean f201151i;

    /* renamed from: j */
    public int f201152j;

    /* renamed from: k */
    public int f201153k;

    /* renamed from: l */
    public int f201154l;

    /* renamed from: m */
    public int f201155m;

    public g1() {
        e1 e1Var = new e1(this);
        f1 f1Var = new f1(this);
        this.f201145c = new i2(e1Var);
        this.f201146d = new i2(f1Var);
        this.f201148f = true;
        this.f201149g = true;
    }

    public static int d(int i16, int i17, int i18) {
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i17, i18) : size : Math.min(size, Math.max(i17, i18));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int i(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L1a
            if (r7 < 0) goto L11
            goto L1c
        L11:
            if (r7 != r1) goto L2f
            if (r5 == r2) goto L20
            if (r5 == 0) goto L2f
            if (r5 == r3) goto L20
            goto L2f
        L1a:
            if (r7 < 0) goto L1e
        L1c:
            r5 = r3
            goto L31
        L1e:
            if (r7 != r1) goto L22
        L20:
            r7 = r4
            goto L31
        L22:
            if (r7 != r0) goto L2f
            if (r5 == r2) goto L2c
            if (r5 != r3) goto L29
            goto L2c
        L29:
            r7 = r4
            r5 = r6
            goto L31
        L2c:
            r7 = r4
            r5 = r2
            goto L31
        L2f:
            r5 = r6
            r7 = r5
        L31:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.g1.i(int, int, int, int, boolean):int");
    }

    public static boolean s(int i16, int i17, int i18) {
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        if (i18 > 0 && i16 != i18) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i16;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i16;
        }
        return true;
    }

    public void A(int i16, int i17) {
        this.f201154l = View.MeasureSpec.getSize(i16);
        int mode = View.MeasureSpec.getMode(i16);
        this.f201152j = mode;
        if (mode == 0 && !RecyclerView.V1) {
            this.f201154l = 0;
        }
        this.f201155m = View.MeasureSpec.getSize(i17);
        int mode2 = View.MeasureSpec.getMode(i17);
        this.f201153k = mode2;
        if (mode2 != 0 || RecyclerView.V1) {
            return;
        }
        this.f201155m = 0;
    }

    public void B(int i16, int i17) {
        int iH = h();
        if (iH == 0) {
            this.f201144b.p(i16, i17);
            return;
        }
        int i18 = Integer.MIN_VALUE;
        int i19 = Integer.MAX_VALUE;
        int i26 = 0;
        int i27 = Integer.MIN_VALUE;
        int i28 = Integer.MAX_VALUE;
        while (i26 < iH) {
            View viewG = g(i26);
            Rect rect = this.f201144b.f201022p;
            boolean z16 = RecyclerView.R1;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewG.getLayoutParams();
            Rect rect2 = layoutParams.f201048b;
            int i29 = iH;
            rect.set((viewG.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (viewG.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, viewG.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, viewG.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
            int i36 = rect.left;
            if (i36 < i28) {
                i28 = i36;
            }
            int i37 = rect.right;
            if (i37 > i18) {
                i18 = i37;
            }
            int i38 = rect.top;
            if (i38 < i19) {
                i19 = i38;
            }
            int i39 = rect.bottom;
            if (i39 > i27) {
                i27 = i39;
            }
            i26++;
            iH = i29;
        }
        this.f201144b.f201022p.set(i28, i19, i18, i27);
        Rect rect3 = this.f201144b.f201022p;
        int iWidth = rect3.width() + l() + m();
        int iHeight = rect3.height() + n() + k();
        RecyclerView recyclerView = this.f201144b;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        this.f201144b.setMeasuredDimension(d(i16, iWidth, g4.x0.e(recyclerView)), d(i17, iHeight, g4.x0.d(this.f201144b)));
    }

    public void C(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f201144b = null;
            this.f201143a = null;
            this.f201154l = 0;
            this.f201155m = 0;
        } else {
            this.f201144b = recyclerView;
            this.f201143a = recyclerView.f201017i;
            this.f201154l = recyclerView.getWidth();
            this.f201155m = recyclerView.getHeight();
        }
        this.f201152j = 1073741824;
        this.f201153k = 1073741824;
    }

    public void D(t1 t1Var) {
        t1 t1Var2 = this.f201147e;
        if (t1Var2 != null && t1Var != t1Var2 && t1Var2.f201262e) {
            t1Var2.c();
        }
        this.f201147e = t1Var;
        RecyclerView recyclerView = this.f201144b;
        t1Var.getClass();
        x1 x1Var = recyclerView.f201036v1;
        x1Var.f201318m.removeCallbacks(x1Var);
        x1Var.f201314f.abortAnimation();
        t1Var.f201259b = recyclerView;
        t1Var.f201260c = this;
        int i16 = t1Var.f201258a;
        if (i16 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f201044y1.f201268a = i16;
        t1Var.f201262e = true;
        t1Var.f201261d = true;
        t1Var.f201263f = recyclerView.f201031t.e(i16);
        t1Var.f201259b.f201036v1.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.view.View r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.g1.a(android.view.View, int, boolean):void");
    }

    public abstract boolean b();

    public abstract boolean c();

    public abstract View e(int i16);

    public int f(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b.bottom;
    }

    public View g(int i16) {
        f fVar = this.f201143a;
        if (fVar != null) {
            return fVar.d(i16);
        }
        return null;
    }

    public int h() {
        f fVar = this.f201143a;
        if (fVar != null) {
            return fVar.e();
        }
        return 0;
    }

    public int j(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b.left;
    }

    public int k() {
        RecyclerView recyclerView = this.f201144b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public int l() {
        RecyclerView recyclerView = this.f201144b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public int m() {
        RecyclerView recyclerView = this.f201144b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public int n() {
        RecyclerView recyclerView = this.f201144b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int o(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).a();
    }

    public int p(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b.right;
    }

    public int q(View view) {
        return ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b.top;
    }

    public void r(View view, boolean z16, Rect rect) {
        Matrix matrix;
        if (z16) {
            Rect rect2 = ((RecyclerView.LayoutParams) view.getLayoutParams()).f201048b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.f201144b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f201144b.f201027r;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract View t(View view, int i16, n1 n1Var, u1 u1Var);

    public abstract void u(n1 n1Var, u1 u1Var);

    public void v(n1 n1Var) {
        int iH = h();
        while (true) {
            iH--;
            if (iH < 0) {
                return;
            }
            if (!RecyclerView.K(g(iH)).y()) {
                View viewG = g(iH);
                x(iH);
                n1Var.g(viewG);
            }
        }
    }

    public void w(n1 n1Var) {
        ArrayList arrayList;
        int size = n1Var.f201210a.size();
        int i16 = size - 1;
        while (true) {
            arrayList = n1Var.f201210a;
            if (i16 < 0) {
                break;
            }
            View view = ((y1) arrayList.get(i16)).f201325d;
            y1 y1VarK = RecyclerView.K(view);
            if (!y1VarK.y()) {
                y1VarK.x(false);
                if (y1VarK.u()) {
                    this.f201144b.removeDetachedView(view, false);
                }
                b1 b1Var = this.f201144b.S;
                if (b1Var != null) {
                    b1Var.d(y1VarK);
                }
                y1VarK.x(true);
                y1 y1VarK2 = RecyclerView.K(view);
                y1VarK2.f201338t = null;
                y1VarK2.f201339u = false;
                y1VarK2.f201334p &= -33;
                n1Var.h(y1VarK2);
            }
            i16--;
        }
        arrayList.clear();
        ArrayList arrayList2 = n1Var.f201211b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f201144b.invalidate();
        }
    }

    public void x(int i16) {
        if (g(i16) != null) {
            f fVar = this.f201143a;
            int iF = fVar.f(i16);
            r0 r0Var = (r0) fVar.f201129a;
            View childAt = r0Var.f201245a.getChildAt(iF);
            if (childAt == null) {
                return;
            }
            if (fVar.f201130b.f(iF)) {
                fVar.k(childAt);
            }
            r0Var.b(iF);
        }
    }

    public abstract void y(int i16);

    public void z(RecyclerView recyclerView) {
        A(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }
}

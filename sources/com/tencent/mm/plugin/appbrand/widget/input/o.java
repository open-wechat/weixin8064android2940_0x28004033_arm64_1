package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.ca;
import com.tencent.mm.plugin.appbrand.page.fa;
import com.tencent.mm.plugin.appbrand.page.k8;
import com.tencent.mm.plugin.appbrand.page.ld;
import com.tencent.mm.plugin.appbrand.page.md;
import com.tencent.mm.plugin.appbrand.page.te;
import com.tencent.mm.plugin.appbrand.page.z9;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.widget.base.AppBrandViewMotionCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class o extends AbsoluteLayout implements fa, sd1.d, md, k8, ca, ma5.a {

    /* renamed from: d */
    public final List f86316d;

    /* renamed from: e */
    public sd1.g f86317e;

    /* renamed from: f */
    public final AbsoluteLayout f86318f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.appbrand.page.p5 f86319g;

    /* renamed from: h */
    public boolean f86320h;

    /* renamed from: i */
    public int f86321i;

    /* renamed from: m */
    public int f86322m;

    /* renamed from: n */
    public Runnable f86323n;

    public o(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        super(p5Var.getF139119d().getApplicationContext());
        this.f86316d = new LinkedList();
        super.setId(R.id.yq);
        this.f86319g = p5Var;
        this.f86318f = this;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.fa
    public void d(int i16, int i17, int i18, int i19, View view) {
        AbsoluteLayout absoluteLayout = this.f86318f;
        if (absoluteLayout != null) {
            r(false, view.getWidth(), view.getHeight());
            absoluteLayout.scrollTo(i16, i17);
        }
        Iterator it = this.f86316d.iterator();
        while (it.hasNext()) {
            z9 z9Var = (z9) ((ld) it.next());
            float f16 = i16;
            z9Var.f82216d = f16;
            z9Var.f82213a.setX(z9Var.f82214b + f16);
            z9Var.f82213a.setY(z9Var.f82215c + i17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.md
    public void e(ld ldVar) {
        if (ldVar == null) {
            return;
        }
        ((LinkedList) this.f86316d).remove(ldVar);
    }

    public sd1.g getDuplicateDispatch() {
        if (this.f86317e == null) {
            this.f86317e = new sd1.g(this.f86318f);
        }
        return this.f86317e;
    }

    @Override // sd1.c
    public boolean h() {
        if (getChildCount() <= 0) {
            return false;
        }
        for (int i16 = 0; i16 <= getChildCount(); i16++) {
            if (AppBrandViewMotionCompat.d(getChildAt(i16))) {
                return true;
            }
        }
        return false;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        canvas.save();
        canvas.translate(-getScrollX(), -getScrollY());
        if (te.b(this)) {
            te.a(canvas, this, 0.0f, 0.0f);
        } else {
            draw(canvas);
        }
        canvas.restore();
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.k8
    public void i(int i16) {
        setTranslationY(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ca
    public void j(boolean z16, int i16, int i17, int i18, int i19) {
        if (r(z16, i18 - i16, i19 - i17)) {
            Runnable runnable = this.f86323n;
            if (runnable == null) {
                this.f86323n = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.widget.input.o$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f86324d.requestLayout();
                    }
                };
            } else {
                removeCallbacks(runnable);
            }
            post(this.f86323n);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.md
    public void k(ld ldVar) {
        if (ldVar == null) {
            return;
        }
        List list = this.f86316d;
        if (((LinkedList) list).contains(ldVar)) {
            return;
        }
        ((LinkedList) list).add(ldVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m(za zaVar, View view, int i16, int i17, int i18, int i19) {
        if (zaVar == null || zaVar.getWrapperView() == null || view == 0) {
            return false;
        }
        o(zaVar);
        this.f86318f.addView(view, new AbsoluteLayout.LayoutParams(i16, i17, i18, i19));
        ((s4) view).b(this.f86319g);
        return true;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i16, int i17) {
        if (this.f86320h) {
            view.forceLayout();
        }
        super.measureChild(view, i16, i17);
    }

    public final void o(za zaVar) {
        View wrapperView = zaVar.getWrapperView();
        AbsoluteLayout absoluteLayout = this.f86318f;
        if (absoluteLayout.getWidth() == wrapperView.getWidth() && absoluteLayout.getHeight() == wrapperView.getHeight()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = absoluteLayout.getLayoutParams();
        layoutParams.width = wrapperView.getWidth();
        layoutParams.height = wrapperView.getHeight();
        absoluteLayout.setLayoutParams(layoutParams);
    }

    @Override // android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f86320h = (!isLayoutRequested() && i16 == this.f86321i && i17 == this.f86322m) ? false : true;
        this.f86321i = i16;
        this.f86322m = i17;
        super.onMeasure(i16, i17);
        this.f86320h = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(View view) {
        if (view == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputContainer", "removeInput", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputContainer", "removeInput", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l5.b(this).isActive();
        this.f86318f.removeView(view);
        ((s4) view).g(this.f86319g);
    }

    public final boolean r(boolean z16, int i16, int i17) {
        AbsoluteLayout absoluteLayout = this.f86318f;
        if (absoluteLayout == null) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = absoluteLayout.getLayoutParams();
        if (layoutParams == null) {
            absoluteLayout.setLayoutParams(new ViewGroup.LayoutParams(i16, i17));
            return true;
        }
        if (i16 == layoutParams.width && i17 == layoutParams.height) {
            return z16;
        }
        layoutParams.width = i16;
        layoutParams.height = i17;
        absoluteLayout.setLayoutParams(layoutParams);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean s(com.tencent.mm.plugin.appbrand.page.za r6, android.view.View r7, int r8, int r9, int r10, int r11) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L67
            android.view.View r1 = r6.getWrapperView()
            if (r1 == 0) goto L67
            if (r7 != 0) goto Lc
            goto L67
        Lc:
            r1 = 1
            if (r7 != 0) goto L11
        Lf:
            r2 = r0
            goto L28
        L11:
            android.widget.AbsoluteLayout r2 = r5.f86318f
            if (r2 != 0) goto L16
            goto Lf
        L16:
            r3 = r0
        L17:
            int r4 = r2.getChildCount()
            if (r3 >= r4) goto Lf
            android.view.View r4 = r2.getChildAt(r3)
            if (r7 != r4) goto L25
            r2 = r1
            goto L28
        L25:
            int r3 = r3 + 1
            goto L17
        L28:
            if (r2 != 0) goto L2b
            return r0
        L2b:
            r5.o(r6)
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            if (r6 == 0) goto L67
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            boolean r6 = r6 instanceof android.widget.AbsoluteLayout.LayoutParams
            if (r6 != 0) goto L3d
            goto L67
        L3d:
            int r6 = r7.getWidth()
            if (r6 != r8) goto L55
            int r6 = r7.getHeight()
            if (r6 != r9) goto L55
            int r6 = r7.getLeft()
            if (r6 != r10) goto L55
            int r6 = r7.getTop()
            if (r6 == r11) goto L66
        L55:
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            android.widget.AbsoluteLayout$LayoutParams r6 = (android.widget.AbsoluteLayout.LayoutParams) r6
            r6.x = r10
            r6.y = r11
            r6.width = r8
            r6.height = r9
            r7.setLayoutParams(r6)
        L66:
            return r1
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.input.o.s(com.tencent.mm.plugin.appbrand.page.za, android.view.View, int, int, int, int):boolean");
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    @Override // android.widget.AbsoluteLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}

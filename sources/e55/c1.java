package e55;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f218719a;

    /* renamed from: b, reason: collision with root package name */
    public final d55.g f218720b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f218721c;

    /* renamed from: d, reason: collision with root package name */
    public final View f218722d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f218723e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f218724f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f218725g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f218726h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f218727i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f218728j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f218729k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f218730l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f218731m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f218732n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f218733o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f218734p;

    public c1(Activity activity, d55.g oriEdt, ViewGroup editLayout, View view, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(oriEdt, "oriEdt");
        kotlin.jvm.internal.o.g(editLayout, "editLayout");
        this.f218719a = activity;
        this.f218720b = oriEdt;
        this.f218721c = editLayout;
        this.f218722d = view;
        this.f218723e = z16;
        this.f218726h = oh5.h.a(new x0(this));
        this.f218727i = oh5.h.a(new t0(this));
        this.f218728j = oh5.h.a(new b1(this));
        this.f218729k = oh5.h.a(new a1(this));
        this.f218730l = oh5.h.a(new y0(this));
        this.f218731m = oh5.h.a(new w0(this));
        this.f218732n = oh5.h.a(new s0(this));
        this.f218733o = oh5.h.a(new o0(this));
        this.f218734p = oh5.h.a(new q0(this));
    }

    public static final boolean a(c1 c1Var) {
        InputMethodManager inputMethodManager = (InputMethodManager) ((oh5.n) c1Var.f218730l).getValue();
        Boolean boolValueOf = inputMethodManager != null ? Boolean.valueOf(inputMethodManager.showSoftInput(c1Var.f218720b.view(), 0)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void b() {
        d55.g gVar = this.f218720b;
        gVar.getSelectHelper().a();
        if (this.f218723e) {
            gVar.setImeOptions(4);
            gVar.setEnableSendBtn(true);
        }
        gVar.setInputType(131073);
        gVar.setMaxLines(7);
        Object tag = this.f218721c.getTag(R.id.bkw);
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type android.view.View");
        View view = (View) tag;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = c().getLayoutParams();
        layoutParams.width = measuredWidth;
        c().setLayoutParams(layoutParams);
        int[] iArr2 = new int[2];
        gVar.k().getLocationOnScreen(iArr2);
        float translationY = iArr2[1] - d().getTranslationY();
        int left = c().getLeft();
        int top = c().getTop();
        int i16 = measuredHeight + top;
        int i17 = iArr[0] - iArr2[0];
        int iIntValue = ((Number) ((oh5.n) this.f218727i).getValue()).intValue();
        int iH = is4.a.h(this.f218719a, R.dimen.f36490c9);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = d().animate().translationX(i17).translationY(iArr[1] - translationY);
        viewPropertyAnimatorTranslationY.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorTranslationY.setDuration(300L);
        viewPropertyAnimatorTranslationY.start();
        viewPropertyAnimatorTranslationY.setUpdateListener(new i0(this, left, top, measuredWidth + left, i16, iH, iIntValue, 0.5f, 0.0f));
        viewPropertyAnimatorTranslationY.setListener(new j0(this, viewPropertyAnimatorTranslationY));
    }

    public final LinearLayout c() {
        Object value = ((oh5.n) this.f218732n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final View d() {
        Object value = ((oh5.n) this.f218731m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public View e() {
        Object value = ((oh5.n) this.f218726h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void f(ViewGroup viewGroup) {
        d55.g gVar = this.f218720b;
        int selectionStart = gVar.getSelectionStart();
        ViewParent viewParentG = gVar.g();
        ViewGroup viewGroup2 = viewParentG instanceof ViewGroup ? (ViewGroup) viewParentG : null;
        if (viewGroup2 != null) {
            gVar.getSelectHelper().M = true;
            int iIndexOfChild = viewGroup2.indexOfChild(gVar.k());
            ViewGroup.LayoutParams layoutParams = gVar.k().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((LinearLayout.LayoutParams) layoutParams);
            layoutParams2.width = gVar.k().getMeasuredWidth();
            layoutParams2.height = gVar.k().getMeasuredHeight();
            View view = new View(this.f218719a);
            viewGroup2.addView(view, iIndexOfChild, layoutParams2);
            viewGroup2.setTag(R.id.bkw, view);
            viewGroup2.setTag(R.id.bkx, Integer.valueOf(iIndexOfChild));
            viewGroup2.removeView(gVar.k());
            gVar.getSelectHelper().M = false;
        }
        Object tag = viewGroup.getTag(R.id.bkx);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        viewGroup.addView(gVar.k(), num != null ? num.intValue() : -1);
        Object tag2 = viewGroup.getTag(R.id.bkw);
        View view2 = tag2 instanceof View ? (View) tag2 : null;
        if (view2 != null) {
            viewGroup.removeView(view2);
        }
        gVar.j();
        gVar.setSelection(selectionStart);
    }
}

package k3;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.p3;
import androidx.compose.ui.platform.p5;
import com.tencent.mm.R;
import g4.k0;
import g4.m0;
import j1.g1;
import java.util.Map;
import o2.f1;
import t1.r0;

/* loaded from: classes12.dex */
public abstract class o extends ViewGroup implements k0 {

    /* renamed from: d */
    public final k2.e f285893d;

    /* renamed from: e */
    public View f285894e;

    /* renamed from: f */
    public di5.a f285895f;

    /* renamed from: g */
    public boolean f285896g;

    /* renamed from: h */
    public v1.t f285897h;

    /* renamed from: i */
    public di5.l f285898i;

    /* renamed from: m */
    public i3.f f285899m;

    /* renamed from: n */
    public di5.l f285900n;

    /* renamed from: o */
    public androidx.lifecycle.y f285901o;

    /* renamed from: p */
    public h5.f f285902p;

    /* renamed from: q */
    public final r0 f285903q;

    /* renamed from: r */
    public final di5.l f285904r;

    /* renamed from: s */
    public final di5.a f285905s;

    /* renamed from: t */
    public di5.l f285906t;

    /* renamed from: u */
    public final int[] f285907u;

    /* renamed from: v */
    public int f285908v;

    /* renamed from: w */
    public int f285909w;

    /* renamed from: x */
    public final m0 f285910x;

    /* renamed from: y */
    public final q2.w f285911y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, g1 g1Var, k2.e dispatcher) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        this.f285893d = dispatcher;
        if (g1Var != null) {
            Map map = p5.f6372a;
            setTag(R.id.ux, g1Var);
        }
        setSaveFromParentEnabled(false);
        this.f285895f = n.f285892d;
        this.f285897h = v1.p.f377778d;
        this.f285899m = new i3.g(1.0f, 1.0f);
        this.f285903q = new r0(new m(this));
        this.f285904r = new i(this);
        this.f285905s = new l(this);
        this.f285907u = new int[2];
        this.f285908v = Integer.MIN_VALUE;
        this.f285909w = Integer.MIN_VALUE;
        this.f285910x = new m0(this);
        q2.w wVar = new q2.w(false, 1, null);
        l2.g0 g0Var = new l2.g0();
        g0Var.f295178d = new l2.h0(this);
        l2.k0 k0Var = new l2.k0();
        l2.k0 k0Var2 = g0Var.f295179e;
        if (k0Var2 != null) {
            k0Var2.f295199d = null;
        }
        g0Var.f295179e = k0Var;
        k0Var.f295199d = g0Var;
        setOnRequestDisallowInterceptTouchEvent$ui_release(k0Var);
        v1.t tVarA = f1.a(x1.j.a(g0Var, new g(wVar, this)), new h(this, wVar));
        wVar.M(this.f285897h.p(tVarA));
        this.f285898i = new a(wVar, tVarA);
        wVar.K(this.f285899m);
        this.f285900n = new b(wVar);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        wVar.S = new c(this, wVar, h0Var);
        wVar.T = new d(this, h0Var);
        wVar.L(new f(this, wVar));
        this.f285911y = wVar;
    }

    public static final int a(o oVar, int i16, int i17, int i18) {
        oVar.getClass();
        return (i18 >= 0 || i16 == i17) ? View.MeasureSpec.makeMeasureSpec(ji5.p.f(i18, i16, i17), 1073741824) : (i18 != -2 || i17 == Integer.MAX_VALUE) ? (i18 != -1 || i17 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i17, 1073741824) : View.MeasureSpec.makeMeasureSpec(i17, Integer.MIN_VALUE);
    }

    @Override // g4.k0
    public void A(View target, int i16, int i17, int i18, int i19, int i26, int[] consumed) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(consumed, "consumed");
        if (isNestedScrollingEnabled()) {
            float f16 = i16;
            float f17 = -1;
            long jB = this.f285893d.b(z1.f.a(f16 * f17, i17 * f17), z1.f.a(i18 * f17, i19 * f17), i26 == 0 ? 1 : 2);
            consumed[0] = p3.a(z1.e.c(jB));
            consumed[1] = p3.a(z1.e.d(jB));
        }
    }

    @Override // g4.j0
    public boolean C(View child, View target, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
        return ((i16 & 2) == 0 && (i16 & 1) == 0) ? false : true;
    }

    @Override // g4.j0
    public void e(View child, View target, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
        this.f285910x.a(child, target, i16, i17);
    }

    @Override // g4.j0
    public void g(View target, int i16) {
        kotlin.jvm.internal.o.g(target, "target");
        this.f285910x.b(target, i16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f285907u;
        getLocationInWindow(iArr);
        int i16 = iArr[0];
        region.op(i16, iArr[1], i16 + getWidth(), iArr[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    public final i3.f getDensity() {
        return this.f285899m;
    }

    public final q2.w getLayoutNode() {
        return this.f285911y;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.f285894e;
        return (view == null || (layoutParams = view.getLayoutParams()) == null) ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final androidx.lifecycle.y getLifecycleOwner() {
        return this.f285901o;
    }

    public final v1.t getModifier() {
        return this.f285897h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.f285910x;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public final di5.l getOnDensityChanged$ui_release() {
        return this.f285900n;
    }

    public final di5.l getOnModifierChanged$ui_release() {
        return this.f285898i;
    }

    public final di5.l getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f285906t;
    }

    public final h5.f getSavedStateRegistryOwner() {
        return this.f285902p;
    }

    public final di5.a getUpdate() {
        return this.f285895f;
    }

    public final View getView() {
        return this.f285894e;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        this.f285911y.u();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        View view = this.f285894e;
        return view != null ? view.isNestedScrollingEnabled() : super.isNestedScrollingEnabled();
    }

    @Override // g4.j0
    public void j(View target, int i16, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(target, "target");
        if (isNestedScrollingEnabled()) {
            float f16 = i16;
            float f17 = -1;
            this.f285893d.b(z1.f.a(f16 * f17, i17 * f17), z1.f.a(i18 * f17, i19 * f17), i26 == 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f285903q.c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View child, View target) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
        super.onDescendantInvalidated(child, target);
        this.f285911y.u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r0 r0Var = this.f285903q;
        t1.i iVar = r0Var.f360187e;
        if (iVar != null) {
            ((t1.k) iVar).dispose();
        }
        r0Var.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        View view = this.f285894e;
        if (view != null) {
            view.layout(0, 0, i18 - i16, i19 - i17);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        View view = this.f285894e;
        if (view != null) {
            view.measure(i16, i17);
        }
        View view2 = this.f285894e;
        int measuredWidth = view2 != null ? view2.getMeasuredWidth() : 0;
        View view3 = this.f285894e;
        setMeasuredDimension(measuredWidth, view3 != null ? view3.getMeasuredHeight() : 0);
        this.f285908v = i16;
        this.f285909w = i17;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        kotlin.jvm.internal.o.g(target, "target");
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.l.d(this.f285893d.d(), null, null, new j(z16, this, i3.x.a(f16 * (-1.0f), (-1.0f) * f17), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        kotlin.jvm.internal.o.g(target, "target");
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.l.d(this.f285893d.d(), null, null, new k(this, i3.x.a(f16 * (-1.0f), f17 * (-1.0f)), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        di5.l lVar = this.f285906t;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
        super.requestDisallowInterceptTouchEvent(z16);
    }

    @Override // g4.j0
    public void s(View target, int i16, int i17, int[] consumed, int i18) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(consumed, "consumed");
        if (isNestedScrollingEnabled()) {
            float f16 = i16;
            float f17 = -1;
            long jA = z1.f.a(f16 * f17, i17 * f17);
            int i19 = i18 == 0 ? 1 : 2;
            k2.a aVar = this.f285893d.f285725c;
            long jD = aVar != null ? aVar.d(jA, i19) : z1.e.f441007b;
            consumed[0] = p3.a(z1.e.c(jD));
            consumed[1] = p3.a(z1.e.d(jD));
        }
    }

    public final void setDensity(i3.f value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (value != this.f285899m) {
            this.f285899m = value;
            di5.l lVar = this.f285900n;
            if (lVar != null) {
                lVar.invoke(value);
            }
        }
    }

    public final void setLifecycleOwner(androidx.lifecycle.y yVar) {
        if (yVar != this.f285901o) {
            this.f285901o = yVar;
            setTag(R.id.p28, yVar);
        }
    }

    public final void setModifier(v1.t value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (value != this.f285897h) {
            this.f285897h = value;
            di5.l lVar = this.f285898i;
            if (lVar != null) {
                lVar.invoke(value);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(di5.l lVar) {
        this.f285900n = lVar;
    }

    public final void setOnModifierChanged$ui_release(di5.l lVar) {
        this.f285898i = lVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(di5.l lVar) {
        this.f285906t = lVar;
    }

    public final void setSavedStateRegistryOwner(h5.f fVar) {
        if (fVar != this.f285902p) {
            this.f285902p = fVar;
            h5.i.b(this, fVar);
        }
    }

    public final void setUpdate(di5.a value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f285895f = value;
        this.f285896g = true;
        ((l) this.f285905s).invoke();
    }

    public final void setView$ui_release(View view) {
        if (view != this.f285894e) {
            this.f285894e = view;
            removeAllViews();
            if (view != null) {
                addView(view);
                this.f285905s.invoke();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }
}

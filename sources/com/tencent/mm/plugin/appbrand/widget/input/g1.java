package com.tencent.mm.plugin.appbrand.widget.input;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class g1 extends FrameLayout {

    /* renamed from: u */
    public static final LinkedList f86191u = new LinkedList();

    /* renamed from: d */
    public View f86192d;

    /* renamed from: e */
    public View f86193e;

    /* renamed from: f */
    public int f86194f;

    /* renamed from: g */
    public boolean f86195g;

    /* renamed from: h */
    public final WeakReference f86196h;

    /* renamed from: i */
    public int f86197i;

    /* renamed from: m */
    public final int[] f86198m;

    /* renamed from: n */
    public p5 f86199n;

    /* renamed from: o */
    public v5 f86200o;

    /* renamed from: p */
    public he1.a f86201p;

    /* renamed from: q */
    public final WeakHashMap f86202q;

    /* renamed from: r */
    public final Runnable f86203r;

    /* renamed from: s */
    public final Runnable f86204s;

    /* renamed from: t */
    public final Set f86205t;

    public g1(Context context, View view) {
        super(new MutableContextWrapper(context));
        this.f86194f = -1;
        this.f86195g = false;
        this.f86197i = 0;
        this.f86198m = new int[2];
        this.f86202q = new WeakHashMap();
        this.f86203r = new h1(this);
        this.f86204s = new i1(this);
        this.f86205t = new HashSet();
        super.setId(R.id.a0o);
        this.f86193e = view;
        Activity activityA = mt4.a.a(context);
        if (activityA instanceof FragmentActivity) {
            this.f86199n = new p5(activityA);
        }
        if (activityA != null) {
            this.f86196h = new WeakReference(activityA);
        }
    }

    public static g1 d(View view) {
        return (g1) view.getRootView().findViewById(R.id.a0o);
    }

    public static k2 e(View view) {
        g1 g1VarD = d(view);
        if (g1VarD == null) {
            return null;
        }
        if (g1VarD.getOnLayoutListener() == null || !(g1VarD.getOnLayoutListener() instanceof k2)) {
            k2 k2Var = new k2();
            g1VarD.setOnLayoutListener(k2Var);
            p5 p5Var = g1VarD.f86199n;
            if (p5Var != null) {
                k2Var.f86257b = p5Var;
                p5Var.f86354a = new g2(k2Var);
            }
        }
        return (k2) g1VarD.getOnLayoutListener();
    }

    public void a(View view, boolean z16) {
        View view2 = this.f86192d;
        if (view2 != view && view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "addBottomPanel", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "addBottomPanel", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f86192d = null;
        }
        this.f86192d = view;
        if (view.getParent() != this) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            super.addView(view, layoutParams);
        } else {
            view.bringToFront();
        }
        WeakHashMap weakHashMap = this.f86202q;
        l1 l1Var = (l1) weakHashMap.get(this.f86192d);
        if (l1Var == null) {
            l1Var = new l1(null);
            weakHashMap.put(this.f86192d, l1Var);
        }
        l1Var.f86271a = z16;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view == this.f86193e || view == this.f86192d) {
            super.addView(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        return false;
    }

    public final void b() {
        l1 l1Var;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.c(this)) {
            boolean z16 = true;
            boolean z17 = false;
            boolean z18 = false;
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                if (childAt != null && childAt != this.f86193e && (l1Var = (l1) this.f86202q.get(childAt)) != null) {
                    if (!z17 && l1Var.f86272b != 0 && childAt.getVisibility() == 0) {
                        this.f86192d = childAt;
                        post(this.f86203r);
                        z17 = true;
                    }
                    z18 |= l1Var.f86272b == 0;
                    z16 &= childAt.getVisibility() != 0;
                    l1Var.f86272b = childAt.getVisibility();
                }
            }
            if (z17 || (z18 && z16)) {
                post(this.f86204s);
            }
        }
    }

    public void c() {
        View view = this.f86192d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "dismissAllPanels", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "dismissAllPanels", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f86192d = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        l1 l1Var = (l1) this.f86202q.get(this.f86192d);
        if (l1Var != null && l1Var.f86271a && (view = this.f86192d) != null && view.isShown() && motionEvent.getAction() == 0) {
            float rawY = motionEvent.getRawY();
            View view2 = this.f86192d;
            int[] iArr = this.f86198m;
            view2.getLocationOnScreen(iArr);
            float f16 = iArr[1];
            float height = this.f86192d.getHeight() + f16;
            if (rawY < f16 || rawY > height) {
                View view3 = this.f86192d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean f(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            View view = this.f86192d;
            if (view != null && view.isShown()) {
                View view2 = this.f86192d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "onKeyEventChanged", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "onKeyEventChanged", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return true;
            }
            if (ue.p.a(getContext())) {
                return true;
            }
        }
        return dispatchKeyEvent(keyEvent);
    }

    public View getCurrentBottomPanel() {
        return this.f86192d;
    }

    public he1.a getOnLayoutListener() {
        return this.f86201p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 33) {
            if (this.f86200o == null) {
                this.f86200o = new v5(new j1(this));
            }
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f86200o);
            getViewTreeObserver().addOnGlobalLayoutListener(this.f86200o);
        }
        if (i16 >= 30) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIdRootFrameLayout", "attach input root layout above android Q", null);
            g4.n0 n0Var = new g4.n0() { // from class: com.tencent.mm.plugin.appbrand.widget.input.g1$$a
                @Override // g4.n0
                public final g4.v2 a(View view, g4.v2 v2Var) {
                    g1 g1Var = this.f86206a;
                    g1Var.f86195g = true;
                    g1Var.b();
                    he1.a aVar = g1Var.f86201p;
                    if (aVar != null) {
                        ((k2) aVar).f(view, false, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    }
                    g1Var.f86195g = false;
                    return v2Var;
                }
            };
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.d1.u(this, n0Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        he1.a aVar = this.f86201p;
        if (aVar != null) {
            k2 k2Var = (k2) aVar;
            p5 p5Var = k2Var.f86257b;
            if (p5Var != null) {
                p5Var.b();
                p5 p5Var2 = k2Var.f86257b;
                if (p5Var2.f86360g != null) {
                    ComponentCallbacks2 componentCallbacks2 = p5Var2.f86359f;
                    if (componentCallbacks2 instanceof androidx.lifecycle.y) {
                        ((androidx.lifecycle.y) componentCallbacks2).getLifecycle().c(p5Var2.f86360g);
                    }
                }
                k2Var.f86257b.f86354a = null;
            }
            k2Var.f86257b = null;
            k2Var.f86264i.clear();
        }
        this.f86201p = null;
        this.f86199n = null;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 33) {
            this.f86200o.a();
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f86200o);
        }
        if (i16 >= 30) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.d1.u(this, null);
        }
        removeAllViews();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.onLayout(z16, i16, i17, i18, i19);
            return;
        }
        this.f86195g = true;
        b();
        super.onLayout(z16, i16, i17, i18, i19);
        he1.a aVar = this.f86201p;
        if (aVar != null) {
            ((k2) aVar).f(this, z16, i16, i17, i18, i19);
        }
        this.f86195g = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f86194f;
        if (i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f86202q.remove(view);
        if (this.f86192d == view) {
            this.f86192d = null;
        }
    }

    public void setForceHeight(int i16) {
        boolean z16 = i16 != this.f86194f;
        this.f86194f = i16;
        if (z16) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.c(this) && !this.f86195g) {
                requestLayout();
            }
        }
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public void setOnLayoutListener(he1.a aVar) {
        this.f86201p = aVar;
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i16, ViewGroup.LayoutParams layoutParams, boolean z16) {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        if (view == this.f86193e || view == this.f86192d) {
            super.addView(view, i16);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, int i17) {
        if (view == this.f86193e || view == this.f86192d) {
            super.addView(view, i16, i17);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view == this.f86193e || view == this.f86192d) {
            super.addView(view, layoutParams);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (view == this.f86193e || view == this.f86192d) {
            super.addView(view, i16, layoutParams);
        }
    }
}

package com.tencent.mm.plugin.appbrand.page;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.container.AppBrandNativeContainerView;
import com.tencent.mm.plugin.appbrand.jsapi.container.WrapperNativeContainerView;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public class ba implements com.tencent.mm.plugin.appbrand.jsapi.s {

    /* renamed from: a */
    public final ViewGroup f81391a;

    /* renamed from: e */
    public float[] f81395e;

    /* renamed from: f */
    public final View f81396f;

    /* renamed from: g */
    public kd f81397g;

    /* renamed from: h */
    public nb1.k f81398h;

    /* renamed from: j */
    public ab f81400j;

    /* renamed from: k */
    public AppBrandPageFullScreenView f81401k;

    /* renamed from: l */
    public FrameLayout f81402l;

    /* renamed from: m */
    public db f81403m;

    /* renamed from: d */
    public int f81394d = -1;

    /* renamed from: i */
    public int f81399i = -1;

    /* renamed from: b */
    public final com.tencent.mm.sdk.platformtools.q3 f81392b = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: c */
    public final Deque f81393c = new ConcurrentLinkedDeque();

    public ba(ViewGroup viewGroup) {
        this.f81391a = viewGroup;
        this.f81396f = new View(viewGroup.getContext());
    }

    public static void d(ba baVar) {
        baVar.getClass();
        LinkedList linkedList = new LinkedList();
        Iterator it = ((ConcurrentLinkedDeque) baVar.f81393c).iterator();
        while (it.hasNext()) {
            linkedList.add((aa) it.next());
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            baVar.s(((aa) it5.next()).f81354b);
        }
        linkedList.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.s
    public nt0.i2 a(int i16) {
        return nt0.k2.d().e(hashCode() + "#" + i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.s
    public nt0.i2 b(int i16, boolean z16) {
        return nt0.k2.d().c(hashCode() + "#" + i16, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.s
    public boolean c(View view, int i16, int i17, float[] fArr, int i18, boolean z16, boolean z17, boolean z18) {
        t9 t9Var = new t9(this, 1000L, Boolean.FALSE, view, i16, i17, fArr, i18, z16, z17, z18);
        return Thread.currentThread() == Looper.getMainLooper().getThread() ? ((Boolean) t9Var.a(null)).booleanValue() : ((Boolean) t9Var.a(this.f81392b)).booleanValue();
    }

    public boolean e(View view, int i16, int i17, float[] fArr, int i18, boolean z16) {
        return f(view, i16, i17, fArr, i18, z16, false);
    }

    public boolean f(View view, int i16, int i17, float[] fArr, int i18, boolean z16, boolean z17) {
        return c(view, i16, i17, fArr, i18, z16, z17, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(View view, int i16, int i17, float[] fArr, int i18, boolean z16, boolean z17, boolean z18) {
        ConcurrentLinkedDeque concurrentLinkedDeque;
        ViewGroup.LayoutParams layoutParams;
        int i19;
        float f16;
        float f17;
        float f18;
        float f19;
        if (view == null || fArr == null || fArr.length < 5) {
            return false;
        }
        ViewGroup viewGroupN = n(i17, z17, z18);
        if (viewGroupN == 0 || o(i16) != null) {
            return false;
        }
        float f26 = fArr[0];
        float f27 = fArr[1];
        float f28 = fArr[2];
        float f29 = fArr[3];
        float f36 = fArr[4];
        int i26 = Float.isNaN(f36) ? 0 : (int) f36;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams((int) f28, (int) f29);
        ConcurrentLinkedDeque concurrentLinkedDeque2 = (ConcurrentLinkedDeque) this.f81393c;
        Iterator it = concurrentLinkedDeque2.iterator();
        int i27 = 0;
        while (it.hasNext()) {
            aa aaVar = (aa) it.next();
            if (i17 == aaVar.f81355c && i26 >= aaVar.f81356d) {
                i27++;
            }
        }
        if (i27 < 0) {
            i27 = 0;
        }
        int targetViewChildCount = viewGroupN instanceof com.tencent.mm.plugin.appbrand.jsapi.coverview.s0 ? ((com.tencent.mm.plugin.appbrand.jsapi.coverview.s0) viewGroupN).getTargetViewChildCount() : viewGroupN.getChildCount();
        int i28 = i27 > targetViewChildCount ? targetViewChildCount : i27;
        if (i18 >= 0) {
            int i29 = i18 == 0 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i29));
            Collections.reverse(arrayList);
            concurrentLinkedDeque = concurrentLinkedDeque2;
            layoutParams = layoutParams2;
            i19 = i26;
            f16 = f27;
            f17 = f26;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandWebViewCustomViewContainer", "addViewImpl", "(Landroid/view/View;II[FIZZZ)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/AppBrandWebViewCustomViewContainer", "addViewImpl", "(Landroid/view/View;II[FIZZZ)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            concurrentLinkedDeque = concurrentLinkedDeque2;
            layoutParams = layoutParams2;
            i19 = i26;
            f16 = f27;
            f17 = f26;
        }
        viewGroupN.addView(view, i28, layoutParams);
        aa aaVar2 = new aa(view, i16, i17, i19, z16, z17, z18);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "addViewInfo: [%d, %d]", Integer.valueOf(aaVar2.f81354b), Integer.valueOf(aaVar2.f81355c));
        concurrentLinkedDeque.add(aaVar2);
        if (i17 == 0 && (viewGroupN instanceof md) && z16) {
            z9 z9Var = new z9(null);
            z9Var.f82213a = view;
            z9Var.f82214b = f17;
            float f37 = f16;
            z9Var.f82215c = f37;
            ViewGroup viewGroup = this.f81391a;
            z9Var.f82216d = viewGroup.getScrollX();
            float scrollY = viewGroup.getScrollY();
            f18 = f17 + z9Var.f82216d;
            f19 = f37 + scrollY;
            ((md) viewGroupN).k(z9Var);
            aaVar2.f81360h = z9Var;
        } else {
            f18 = f17;
            f19 = f16;
        }
        view.setX(f18);
        view.setY(f19);
        return true;
    }

    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "clear: ", null);
        Deque deque = this.f81393c;
        Iterator it = ((ConcurrentLinkedDeque) deque).iterator();
        while (it.hasNext()) {
            nt0.i2 i2VarA = a(((aa) it.next()).f81354b);
            if (i2VarA != null) {
                i2VarA.h();
            }
        }
        ((ConcurrentLinkedDeque) deque).clear();
    }

    public boolean i(int i16, kd kdVar, int i17) {
        x9 x9Var = new x9(this, 1000L, Boolean.FALSE, i16, kdVar, i17);
        return Thread.currentThread() == Looper.getMainLooper().getThread() ? ((Boolean) x9Var.a(null)).booleanValue() : ((Boolean) x9Var.a(this.f81392b)).booleanValue();
    }

    public boolean j(int i16) {
        y9 y9Var = new y9(this, 1000L, Boolean.FALSE, i16);
        return Thread.currentThread() == Looper.getMainLooper().getThread() ? ((Boolean) y9Var.a(null)).booleanValue() : ((Boolean) y9Var.a(this.f81392b)).booleanValue();
    }

    public final List k(aa aaVar) {
        int i16 = aaVar.f81355c;
        int i17 = aaVar.f81354b;
        if (i16 == i17) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = ((ConcurrentLinkedDeque) this.f81393c).iterator();
        while (it.hasNext()) {
            aa aaVar2 = (aa) it.next();
            if (i17 == aaVar2.f81355c && aaVar.f81355c != aaVar2.f81354b) {
                linkedList.addAll(k(aaVar2));
            }
        }
        linkedList.add(aaVar);
        return linkedList;
    }

    public int l(int i16) {
        aa aaVarP;
        int i17;
        if (i16 == 0 || (aaVarP = p(i16)) == null) {
            return -1;
        }
        View view = (View) aaVarP.f81353a.get();
        if (view instanceof CoverViewContainer) {
            boolean z16 = ((CoverViewContainer) view).f75912o;
            if (z16) {
                return aaVarP.f81354b;
            }
            if (!z16 && (i17 = aaVarP.f81355c) > 0) {
                return l(i17);
            }
        }
        return -1;
    }

    public ViewGroup m() {
        if (this.f81401k == null) {
            AppBrandPageFullScreenView appBrandPageFullScreenView = new AppBrandPageFullScreenView(this.f81391a.getContext());
            this.f81401k = appBrandPageFullScreenView;
            ab abVar = this.f81400j;
            if (abVar != null) {
                abVar.a(appBrandPageFullScreenView);
            }
        }
        return this.f81401k;
    }

    public final ViewGroup n(int i16, boolean z16, boolean z17) {
        ViewGroup viewGroup = this.f81391a;
        if (z17) {
            if (this.f81402l == null) {
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                this.f81402l = frameLayout;
                db dbVar = this.f81403m;
                if (dbVar != null) {
                    jd.s sVar = (jd.s) dbVar;
                    if (frameLayout.getParent() == null) {
                        sVar.f279302a.f279265f.addView(frameLayout, 0, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
            return this.f81402l;
        }
        if (z16) {
            return m();
        }
        if (i16 == 0) {
            return viewGroup;
        }
        aa aaVarP = p(i16);
        if (aaVarP == null) {
            return null;
        }
        View view = (View) aaVarP.f81353a.get();
        if ((view instanceof WrapperNativeContainerView) && (view instanceof com.tencent.mm.plugin.appbrand.jsapi.coverview.t0) && (view instanceof ViewGroup)) {
            return (ViewGroup) ((WrapperNativeContainerView) view).d(AppBrandNativeContainerView.class);
        }
        if ((view instanceof com.tencent.mm.plugin.appbrand.jsapi.coverview.t0) && (view instanceof ViewGroup)) {
            return (ViewGroup) view;
        }
        return null;
    }

    public View o(int i16) {
        aa aaVarP = p(i16);
        if (aaVarP == null) {
            return null;
        }
        return (View) aaVarP.f81353a.get();
    }

    public final aa p(int i16) {
        Iterator it = ((ConcurrentLinkedDeque) this.f81393c).iterator();
        while (it.hasNext()) {
            aa aaVar = (aa) it.next();
            if (aaVar.f81354b == i16) {
                return aaVar;
            }
        }
        return null;
    }

    public boolean q(int i16) {
        aa aaVarP;
        int i17;
        if (i16 == 0 || (aaVarP = p(i16)) == null) {
            return false;
        }
        View view = (View) aaVarP.f81353a.get();
        if (view instanceof CoverViewContainer) {
            boolean z16 = ((CoverViewContainer) view).f75912o;
            if (z16) {
                return true;
            }
            if (!z16 && (i17 = aaVarP.f81355c) > 0) {
                return q(i17);
            }
        }
        return false;
    }

    public boolean r(int i16) {
        u9 u9Var = new u9(this, 1000L, Boolean.FALSE, i16);
        return Thread.currentThread() == Looper.getMainLooper().getThread() ? ((Boolean) u9Var.a(null)).booleanValue() : ((Boolean) u9Var.a(this.f81392b)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean s(int i16) {
        aa aaVarP = p(i16);
        if (aaVarP == null) {
            return false;
        }
        if (i16 == this.f81394d && p(i16) != null) {
            this.f81398h.g();
        }
        u(aaVarP);
        int i17 = aaVarP.f81355c;
        ViewGroup viewGroupN = n(i17, aaVarP.f81358f, aaVarP.f81359g);
        if (viewGroupN == 0) {
            return false;
        }
        t(aaVarP);
        viewGroupN.removeView((View) aaVarP.f81353a.get());
        if (i17 != 0 || !(viewGroupN instanceof md) || !aaVarP.f81357e) {
            return true;
        }
        ((md) viewGroupN).e(aaVarP.f81360h);
        return true;
    }

    public final void t(aa aaVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "removeViewInfo: [%d, %d]", Integer.valueOf(aaVar.f81354b), Integer.valueOf(aaVar.f81355c));
        ((ConcurrentLinkedDeque) this.f81393c).remove(aaVar);
    }

    public final void u(aa aaVar) {
        try {
            Iterator it = k(aaVar).iterator();
            while (it.hasNext()) {
                t((aa) it.next());
            }
        } catch (StackOverflowError unused) {
            LinkedList linkedList = new LinkedList(this.f81393c);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "dumpViewInfoBeforeCrash: oops", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "dumpViewInfoBeforeCrash: root: [id] = %d [parent] = %d", Integer.valueOf(aaVar.f81354b), Integer.valueOf(aaVar.f81355c));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "==================ViewInfoListBegin==================", null);
            Iterator it5 = linkedList.iterator();
            int i16 = -1;
            while (it5.hasNext()) {
                aa aaVar2 = (aa) it5.next();
                i16++;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "dumpViewInfoBeforeCrash: vi#%d [id] = %d [parent] = %d", Integer.valueOf(i16), Integer.valueOf(aaVar2.f81354b), Integer.valueOf(aaVar2.f81355c));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "==================ViewInfoListEnd==================", null);
            com.tencent.mm.sdk.platformtools.m2.c();
            throw new StackOverflowError();
        }
    }

    public void v(ab abVar) {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(abVar != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "setFullScreenViewObtainer fullScreenViewAttacher:%b", objArr);
        this.f81400j = abVar;
        AppBrandPageFullScreenView appBrandPageFullScreenView = this.f81401k;
        if (appBrandPageFullScreenView != null) {
            abVar.a(appBrandPageFullScreenView);
        }
    }

    public boolean w(int i16, float[] fArr, int i17, Boolean bool, Boolean bool2) {
        w9 w9Var = new w9(this, 1000L, Boolean.FALSE, i16, fArr, i17, bool, bool2);
        return Thread.currentThread() == Looper.getMainLooper().getThread() ? ((Boolean) w9Var.a(null)).booleanValue() : ((Boolean) w9Var.a(this.f81392b)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x(int i16, float[] fArr, int i17, Boolean bool, Boolean bool2) {
        if (this.f81399i == i16 || this.f81394d == i16) {
            return true;
        }
        aa aaVarP = p(i16);
        if (aaVarP == null) {
            return false;
        }
        View view = (View) aaVarP.f81353a.get();
        boolean z16 = aaVarP.f81358f;
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : z16;
        int i18 = aaVarP.f81355c;
        ViewGroup viewGroupN = n(i18, zBooleanValue, aaVarP.f81359g);
        if (viewGroupN == 0) {
            return false;
        }
        if (i17 >= 0) {
            int i19 = i17 == 0 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandWebViewCustomViewContainer", "updateViewImpl", "(I[FILjava/lang/Boolean;Ljava/lang/Boolean;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/AppBrandWebViewCustomViewContainer", "updateViewImpl", "(I[FILjava/lang/Boolean;Ljava/lang/Boolean;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (fArr == null || fArr.length < 5) {
            return true;
        }
        float f16 = fArr[0];
        float f17 = fArr[1];
        float f18 = fArr[2];
        float f19 = fArr[3];
        float f26 = fArr[4];
        boolean zIsNaN = Float.isNaN(f26);
        int i26 = aaVarP.f81356d;
        int i27 = zIsNaN ? i26 : (int) f26;
        boolean z17 = aaVarP.f81357e;
        boolean zBooleanValue2 = bool != null ? bool.booleanValue() : z17;
        if (i26 != i27 || z16 != zBooleanValue) {
            t(aaVarP);
            viewGroupN.removeView(view);
            if (view.getParent() != null) {
                if (aaVarP.f81360h != null && (view.getParent() instanceof md)) {
                    ((md) view.getParent()).e(aaVarP.f81360h);
                }
                ((ViewGroup) view.getParent()).removeView(view);
            }
            if (g(view, i16, aaVarP.f81355c, fArr, i17, zBooleanValue2, zBooleanValue, false)) {
                return true;
            }
            u(aaVarP);
            return false;
        }
        z9 z9Var = aaVarP.f81360h;
        if (i18 == 0 && (viewGroupN instanceof md) && zBooleanValue2 != z17) {
            if (zBooleanValue2) {
                if (z9Var == null) {
                    z9Var = new z9(null);
                    z9Var.f82213a = view;
                    aaVarP.f81360h = z9Var;
                }
                ((md) viewGroupN).k(z9Var);
            } else {
                ((md) viewGroupN).e(z9Var);
            }
        }
        if (z9Var != null) {
            z9Var.f82214b = f16;
            z9Var.f82215c = f17;
            ViewGroup viewGroup = this.f81391a;
            z9Var.f82216d = viewGroup.getScrollX();
            float scrollY = viewGroup.getScrollY();
            f16 += z9Var.f82216d;
            f17 += scrollY;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) f18;
        layoutParams.height = (int) f19;
        view.setX(f16);
        view.setY(f17);
        view.requestLayout();
        View view2 = this.f81396f;
        int iIndexOfChild = viewGroupN.indexOfChild(view2);
        if (viewGroupN.indexOfChild(view) != -1 || iIndexOfChild == -1) {
            return true;
        }
        viewGroupN.addView(view, iIndexOfChild);
        viewGroupN.removeView(view2);
        return true;
    }
}

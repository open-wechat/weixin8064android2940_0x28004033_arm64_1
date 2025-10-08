package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class t5 {

    /* renamed from: b */
    public static final /* synthetic */ ki5.v[] f84999b = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(t5.class, "isBlockSplashHideForDebug", "isBlockSplashHideForDebug()Z", 0))};

    /* renamed from: a */
    public static final t5 f84998a = new t5();

    /* renamed from: c */
    public static final ue.s f85000c = new ue.s(Boolean.FALSE);

    public static final int a(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "<this>");
        return fi5.d.b(context.getResources().getDisplayMetrics().density * i16);
    }

    public static final void b(tc tcVar) {
        View view;
        if (tcVar == null || (view = tcVar.getView()) == null) {
            return;
        }
        Animation animation = view.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        view.animate().cancel();
        c(view);
    }

    public static final void c(View view) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandLoadingSplashUtils", "safeDetachFromWindow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/AppBrandLoadingSplashUtils", "safeDetachFromWindow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public static final void d(List order, View splashView) {
        kotlin.jvm.internal.o.g(order, "order");
        kotlin.jvm.internal.o.g(splashView, "splashView");
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("accessibility");
        int i16 = 0;
        if (accessibilityManager != null ? accessibilityManager.isEnabled() : false) {
            ArrayList arrayList = new ArrayList();
            Iterator it = order.iterator();
            while (it.hasNext()) {
                View viewFindViewById = splashView.findViewById(((Number) it.next()).intValue());
                if (viewFindViewById != null) {
                    arrayList.add(viewFindViewById);
                }
            }
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                View view = (View) obj;
                view.setAccessibilityTraversalAfter(-1);
                view.setAccessibilityTraversalBefore(-1);
                if (i16 > 0) {
                    view.setAccessibilityDelegate(new s5((View) arrayList.get(i16 - 1)));
                }
                i16 = i17;
            }
        }
    }
}

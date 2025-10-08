package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f86214d;

    public h1(g1 g1Var) {
        this.f86214d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g1 g1Var = this.f86214d;
        View view = g1Var.f86192d;
        if (view == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIdRootFrameLayout", "hideInactivePanelView, mPanel %s", view.getClass().getSimpleName());
        for (int i16 = 0; i16 < g1Var.getChildCount(); i16++) {
            View childAt = g1Var.getChildAt(i16);
            if (childAt != null && childAt != g1Var.f86193e && childAt != g1Var.f86192d) {
                g1Var.getClass();
                if (childAt != null && childAt.getVisibility() != 8) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "fast_setVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputRootFrameLayout", "fast_setVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
    }
}

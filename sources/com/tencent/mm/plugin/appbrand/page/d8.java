package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class d8 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81489d;

    public d8(h7 h7Var) {
        this.f81489d = h7Var;
    }

    public final void a(View view) {
        h7 h7Var = this.f81489d;
        AppBrandRecentView appBrandRecentView = h7Var.H1;
        if (appBrandRecentView == null || appBrandRecentView.getCount() == 0) {
            return;
        }
        h7Var.H1.f1();
        h7Var.I1.showAsDropDown(view);
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 21, "", com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        h7 h7Var = this.f81489d;
        if (s31.b.a(h7Var.T1())) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        if (h7Var.l2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandTaskView is enable", null);
            if (h7Var.O1.getAndSet(true)) {
                h7.b2(h7Var, view, true, 1);
            } else {
                h7Var.s2(view, 1);
            }
            ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandTaskView is disable", null);
        if (h7Var.N1.getAndSet(true)) {
            a(view);
        } else {
            h7Var.t2();
            AppBrandRecentView appBrandRecentView = h7Var.H1;
            if (appBrandRecentView != null) {
                appBrandRecentView.setRefreshListener(new c8(this, view));
                h7Var.H1.f1();
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

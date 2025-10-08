package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e8 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81509d;

    public e8(h7 h7Var) {
        this.f81509d = h7Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        h7 h7Var = this.f81509d;
        if (s31.b.a(h7Var.T1())) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        if (!h7Var.l2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandTaskView is disable", null);
            ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandTaskView is enable", null);
        if (h7Var.O1.getAndSet(true)) {
            h7.b2(h7Var, view, true, 3);
        } else {
            h7Var.s2(view, 3);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

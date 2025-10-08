package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class r6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f81965d = true;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f81966e = new o6(this);

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f81967f = new p6(this);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p5 f81968g;

    public r6(p5 p5Var) {
        this.f81968g = p5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!this.f81965d) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        p5 p5Var = this.f81968g;
        p5Var.k(new q6(this), ue.p.a(p5Var.getContext()) ? 100 : 0);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

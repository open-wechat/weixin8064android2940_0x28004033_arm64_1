package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.m7;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f86695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f86696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86697f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f86698g;

    public f0(g0 g0Var, e1 e1Var, d1 d1Var, int i16) {
        this.f86698g = g0Var;
        this.f86695d = e1Var;
        this.f86696e = d1Var;
        this.f86697f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/AppBrandRecentTaskView$AppBrandRecentItemViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f86698g;
        e1 e1Var = this.f86695d;
        if (e1Var != null) {
            ((m7) e1Var).a(view, g0Var.f86700d);
        }
        d1 d1Var = this.f86696e;
        if (d1Var != null) {
            ((AppBrandTaskContainer) d1Var).d(4, g0Var.f86700d.f86803a.f71954d, "" + this.f86697f, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandRecentTaskView$AppBrandRecentItemViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

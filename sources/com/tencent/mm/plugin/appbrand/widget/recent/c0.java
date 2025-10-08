package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.m7;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f86674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f86675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86676f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f86677g;

    public c0(d0 d0Var, e1 e1Var, d1 d1Var, int i16) {
        this.f86677g = d0Var;
        this.f86674d = e1Var;
        this.f86675e = d1Var;
        this.f86676f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/AppBrandRecentTaskView$AppBrandRecentIconItemViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f86677g;
        e1 e1Var = this.f86674d;
        if (e1Var != null) {
            ((m7) e1Var).a(view, d0Var.f86684d);
        }
        d1 d1Var = this.f86675e;
        if (d1Var != null) {
            ((AppBrandTaskContainer) d1Var).d(4, d0Var.f86684d.f86803a.f71954d, "" + this.f86676f, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandRecentTaskView$AppBrandRecentIconItemViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

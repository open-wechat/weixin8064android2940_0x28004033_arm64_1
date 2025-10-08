package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandEmbedCapsuleView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f85921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandEmbedCapsuleView f85922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f85923f;

    public i0(k6 k6Var, AppBrandEmbedCapsuleView appBrandEmbedCapsuleView, j0 j0Var) {
        this.f85921d = k6Var;
        this.f85922e = appBrandEmbedCapsuleView;
        this.f85923f = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$embedCapsuleView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f85921d.n();
        this.f85922e.setCloseBtnListener(null);
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = this.f85923f.f85928d;
        if (f0Var != null) {
            f0Var.m(10);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$embedCapsuleView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

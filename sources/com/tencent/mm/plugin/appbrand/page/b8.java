package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.plugin.appbrand.cf;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class b8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81390d;

    public b8(h7 h7Var) {
        this.f81390d = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7Var = this.f81390d;
        cf.b(h7Var.F1, h7Var.f1());
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

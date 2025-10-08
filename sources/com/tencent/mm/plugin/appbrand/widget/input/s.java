package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f86383d;

    public s(p0 p0Var) {
        this.f86383d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputInvokeHandler$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p0 p0Var = this.f86383d;
        d4 d4Var = p0Var.f86341q;
        if (d4Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputInvokeHandler$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (d4Var.hasFocus()) {
            p0Var.B();
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputInvokeHandler$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            if (p0Var.f86341q == view) {
                p0Var.m();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputInvokeHandler$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}

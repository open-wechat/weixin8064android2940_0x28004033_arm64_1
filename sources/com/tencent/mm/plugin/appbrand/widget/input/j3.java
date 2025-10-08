package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class j3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f86246d;

    public j3(t3 t3Var) {
        this.f86246d = t3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        n3 n3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t3 t3Var = this.f86246d;
        if (!t3Var.f86408i && (n3Var = t3Var.f86407h) != null) {
            t3Var.f86408i = true;
            n3Var.a(true);
            t3Var.f86408i = false;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandSoftKeyboardPanel$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

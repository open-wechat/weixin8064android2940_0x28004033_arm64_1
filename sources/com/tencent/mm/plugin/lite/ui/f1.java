package com.tencent.mm.plugin.lite.ui;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppListUI f135748d;

    public f1(WxaLiteAppListUI wxaLiteAppListUI) {
        this.f135748d = wxaLiteAppListUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/ui/WxaLiteAppListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite6249b65249893bb23a2d4347a17db5b9@pay");
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ke(this.f135748d.f135696m, bundle, true, false, null, new e1(this));
        ie0.a.h(this, "com/tencent/mm/plugin/lite/ui/WxaLiteAppListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

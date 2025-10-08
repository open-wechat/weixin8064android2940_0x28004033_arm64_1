package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class b5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f74954d;

    public b5(j5 j5Var) {
        this.f74954d = j5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/WxaCarLicensePlateChooserViewController$initHalfScreenDialog$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j5 j5Var = this.f74954d;
        j5Var.f75142h.f58998j = 2L;
        j5Var.i(j5Var.h(), new h5(j5Var));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/WxaCarLicensePlateChooserViewController$initHalfScreenDialog$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

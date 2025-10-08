package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class h4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f84533d;

    /* renamed from: e */
    public final /* synthetic */ v4 f84534e;

    public h4(v4 v4Var, String str) {
        this.f84534e = v4Var;
        this.f84533d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oq4.l.j(this.f84534e.f85040x.U(), "webview", ".ui.tools.WebViewUI", new Intent().putExtra("rawUrl", this.f84533d).putExtra("forceHideShare", true), null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandSearchUI f84454d;

    public e7(AppBrandSearchUI appBrandSearchUI) {
        this.f84454d = appBrandSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandSearchUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandSearchUI appBrandSearchUI = this.f84454d;
        if (TextUtils.isEmpty(appBrandSearchUI.M4)) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandSearchUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        intent.putExtra("rawUrl", appBrandSearchUI.M4);
        intent.putExtra("geta8key_scene", 41);
        intent.putExtra("show_long_click_popup_menu", false);
        oq4.l.j(view.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandSearchUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

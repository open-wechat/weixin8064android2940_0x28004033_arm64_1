package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class la implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175603d;

    public la(WebViewUI webViewUI) {
        this.f175603d = webViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewUI webViewUI = this.f175603d;
        webViewUI.J8();
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUI.C1;
        if (c3Var != null) {
            c3Var.P0(2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

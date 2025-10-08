package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class i4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewDownloadUI f174781d;

    public i4(WebViewDownloadUI webViewDownloadUI) {
        this.f174781d = webViewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List list = WebViewDownloadUI.K;
        WebViewDownloadUI webViewDownloadUI = this.f174781d;
        webViewDownloadUI.O6(2);
        webViewDownloadUI.N6();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class nb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175814d;

    public nb(WebViewUI webViewUI) {
        this.f175814d = webViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI$48", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewUI webViewUI = this.f175814d;
        MMWebView mMWebView = webViewUI.f173760g;
        if (mMWebView != null && mMWebView.canGoForward()) {
            webViewUI.f173760g.goForward();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$48", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

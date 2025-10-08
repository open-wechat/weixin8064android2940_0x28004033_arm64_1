package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;

/* loaded from: classes.dex */
public class m implements com.tencent.mm.plugin.webview.model.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f173489a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewStubProxyUI f173490b;

    public m(WebViewStubProxyUI webViewStubProxyUI, r3 r3Var) {
        this.f173490b = webViewStubProxyUI;
        this.f173489a = r3Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.h0
    public void a(String str, boolean z16) {
        r3 r3Var = this.f173489a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        WebViewStubProxyUI webViewStubProxyUI = this.f173490b;
        if (z16) {
            if (webViewStubProxyUI.f173416f != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("add_shortcut_status", true);
                try {
                    webViewStubProxyUI.f173416f.f1(54, bundle);
                } catch (Exception e16) {
                    m2.e("MicroMsg.WebViewStubProxyUI", "notify add shortcut status failed: " + e16.getMessage(), null);
                }
            }
            e1.o(webViewStubProxyUI, R.string.la9, R.string.f46545yv, false, new l(this));
            return;
        }
        co.a.makeText(webViewStubProxyUI.getContext(), webViewStubProxyUI.getContext().getString(R.string.la8), 0).show();
        if (webViewStubProxyUI.f173416f != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("add_shortcut_status", false);
            try {
                webViewStubProxyUI.f173416f.f1(54, bundle2);
            } catch (Exception e17) {
                m2.e("MicroMsg.WebViewStubProxyUI", "notify add shortcut status failed: " + e17.getMessage(), null);
            }
        }
        webViewStubProxyUI.finish();
    }
}

package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class tc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f176730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ed f176731e;

    public tc(ed edVar, Bundle bundle) {
        this.f176731e = edVar;
        this.f176730d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        ed edVar = this.f176731e;
        WebViewUI webViewUI = edVar.f174070e;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        boolean z16 = this.f176730d.getBoolean("key_current_info_show");
        Bundle bundle = (Bundle) ((HashMap) ed.f174065s).get(edVar.f(edVar.f174073h));
        if (bundle != null) {
            bundle.putBoolean("key_current_info_show", z16);
        }
        if (z16 || edVar.i(bundle)) {
            edVar.q();
        } else {
            edVar.g();
        }
    }
}

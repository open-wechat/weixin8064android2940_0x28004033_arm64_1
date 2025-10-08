package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class c0 implements com.tencent.mm.plugin.webview.model.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewStubService f173471a;

    public c0(WebViewStubService webViewStubService) {
        this.f173471a = webViewStubService;
    }

    @Override // com.tencent.mm.plugin.webview.model.k0
    public void a(Bundle bundle) {
        try {
            Iterator it = ((ArrayList) this.f173471a.f173432i).iterator();
            while (it.hasNext()) {
                ((WebViewStubCallbackWrapper) it.next()).f173737d.callback(121000, bundle);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebViewStubService", e16, "finderFeedInfUpdateEvent exception", new Object[0]);
        }
    }
}

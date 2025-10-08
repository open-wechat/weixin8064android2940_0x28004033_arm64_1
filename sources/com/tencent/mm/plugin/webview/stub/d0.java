package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d0 implements com.tencent.mm.plugin.webview.model.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewStubService f173473a;

    public d0(WebViewStubService webViewStubService) {
        this.f173473a = webViewStubService;
    }

    @Override // com.tencent.mm.plugin.webview.model.l0
    public void a(int i16, Bundle bundle) {
        try {
            Iterator it = ((ArrayList) this.f173473a.f173432i).iterator();
            while (it.hasNext()) {
                ((WebViewStubCallbackWrapper) it.next()).f173737d.callback(i16 == 1 ? 121002 : 121001, bundle);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebViewStubService", e16, "onExitFinderFullscreenEvent exception", new Object[0]);
        }
    }
}

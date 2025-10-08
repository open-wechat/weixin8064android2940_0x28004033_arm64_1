package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class e0 extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f173474d = new byte[0];

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewStubService f173475e;

    public e0(WebViewStubService webViewStubService) {
        this.f173475e = webViewStubService;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        synchronized (this.f173474d) {
            try {
                String strJ = z8.j();
                Bundle bundle = new Bundle();
                bundle.putString("webview_network_type", strJ);
                Iterator it = ((ArrayList) this.f173475e.f173432i).iterator();
                while (it.hasNext()) {
                    ((WebViewStubCallbackWrapper) it.next()).f173737d.callback(90, bundle);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewStubService", "notify network change failed :%s", e16.getMessage());
            }
        }
    }
}

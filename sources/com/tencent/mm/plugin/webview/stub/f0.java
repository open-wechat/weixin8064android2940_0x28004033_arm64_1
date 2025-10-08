package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class f0 implements l44.g0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubService f173477d;

    public f0(WebViewStubService webViewStubService) {
        this.f173477d = webViewStubService;
    }

    @Override // l44.g0
    public void onDataChanged() {
        try {
            Iterator it = ((ArrayList) this.f173477d.f173432i).iterator();
            while (it.hasNext()) {
                ((WebViewStubCallbackWrapper) it.next()).f173737d.callback(256, new Bundle());
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewStubService", "notify network change failed :%s", e16.getMessage());
        }
    }
}

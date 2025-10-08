package com.tencent.mm.plugin.webview.stub;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f173482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewStubService f173483e;

    public i0(WebViewStubService webViewStubService, Intent intent) {
        this.f173483e = webViewStubService;
        this.f173482d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewStubService webViewStubService = this.f173483e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f173482d);
        Collections.reverse(arrayList);
        ie0.a.d(webViewStubService, arrayList.toArray(), "com/tencent/mm/plugin/webview/stub/WebViewStubService$16", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        webViewStubService.startActivity((Intent) arrayList.get(0));
        ie0.a.f(webViewStubService, "com/tencent/mm/plugin/webview/stub/WebViewStubService$16", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}

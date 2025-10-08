package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class s extends d3 {

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f128726b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f128727c;

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f128728d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.webview.stub.b f128729e = new com.tencent.mm.plugin.webview.stub.b();

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void b(int i16, String reqUrl, int i17, int i18, String errMsg) {
        Runnable runnable;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        super.b(i16, reqUrl, i17, i18, errMsg);
        m2.j("Finder.WebViewController", "reason:" + i16 + " reqUrl:" + reqUrl + " errType:" + i17 + " errCode:" + i18 + " :" + errMsg + ": String) ", null);
        WeakReference weakReference = this.f128728d;
        if (weakReference == null || (runnable = (Runnable) weakReference.get()) == null) {
            return;
        }
        runnable.run();
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        yb0.m2 m2Var;
        yb0.m2 m2Var2;
        try {
            WeakReference weakReference = this.f128727c;
            if (weakReference == null || (m2Var = (yb0.m2) weakReference.get()) == null) {
                return;
            }
            com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).e0();
            com.tencent.mm.plugin.webview.stub.b bVar = this.f128729e;
            WeakReference weakReference2 = this.f128727c;
            v0VarE0.Re(bVar, (weakReference2 == null || (m2Var2 = (yb0.m2) weakReference2.get()) == null) ? 0 : ((com.tencent.mm.plugin.webview.core.q0) m2Var2).V());
        } catch (Throwable th6) {
            m2.n("Finder.WebViewController", th6, "initWebViewController exception", new Object[0]);
        }
    }
}

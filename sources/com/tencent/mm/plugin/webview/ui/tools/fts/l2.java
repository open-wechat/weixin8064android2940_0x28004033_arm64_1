package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes3.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f174470d;

    public l2(m2 m2Var) {
        this.f174470d = m2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174470d.f174502e.f174560n.f173806x0;
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onFocusSearchInput fail, not ready", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onFocusSearchInput success, ready", null);
            com.tencent.mm.sdk.platformtools.x3.h(new gj4.g1(mVar, gj4.x2.c("onFocusSearchInput", null, mVar.f247439q, mVar.f247440r)));
        }
    }
}

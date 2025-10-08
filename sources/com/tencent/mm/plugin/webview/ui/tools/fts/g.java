package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.Map;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f174396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174397e;

    public g(BaseSOSWebViewUI baseSOSWebViewUI, Map map) {
        this.f174397e = baseSOSWebViewUI;
        this.f174396d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174397e;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.e9().f0(this.f174396d);
        }
    }
}

package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.Map;

/* loaded from: classes6.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f174403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174404e;

    public g1(FTSBaseWebViewUI fTSBaseWebViewUI, Map map) {
        this.f174404e = fTSBaseWebViewUI;
        this.f174403d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174404e.f173806x0;
        if (mVar != null) {
            mVar.f0(this.f174403d);
        }
    }
}

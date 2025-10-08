package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.Map;

/* loaded from: classes6.dex */
public class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f174357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174358e;

    public c4(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, Map map) {
        this.f174358e = fTSWeAppBaseWebViewUI;
        this.f174357d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174358e.f173806x0;
        if (mVar != null) {
            mVar.f0(this.f174357d);
        }
    }
}

package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174371d;

    public e(BaseSOSWebViewUI baseSOSWebViewUI) {
        this.f174371d = baseSOSWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174371d;
        if (baseSOSWebViewUI.e9() != null) {
            HashMap map = new HashMap();
            map.put("isFromVoice", Boolean.valueOf(baseSOSWebViewUI.P3));
            baseSOSWebViewUI.e9().k0(baseSOSWebViewUI.R9(), baseSOSWebViewUI.N9(), baseSOSWebViewUI.Q9(), map);
        }
    }
}

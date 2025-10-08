package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174521d;

    public o(BaseSOSWebViewUI baseSOSWebViewUI) {
        this.f174521d = baseSOSWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174521d;
        if (baseSOSWebViewUI.e9() != null) {
            HashMap map = new HashMap();
            map.put("isFromVoice", Boolean.valueOf(baseSOSWebViewUI.P3));
            baseSOSWebViewUI.e9().k0(baseSOSWebViewUI.R9(), baseSOSWebViewUI.N9(), baseSOSWebViewUI.Q9(), map);
        }
    }
}

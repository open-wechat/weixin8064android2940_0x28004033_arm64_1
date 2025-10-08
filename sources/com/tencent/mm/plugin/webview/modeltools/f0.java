package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.plugin.webview.model.c4;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.z9;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f173197a;

    /* renamed from: b, reason: collision with root package name */
    public long f173198b = 0;

    public f0(WebViewUI webViewUI) {
        this.f173197a = new WeakReference(webViewUI);
    }

    public void a(String str) {
        WeakReference weakReference = this.f173197a;
        if (weakReference.get() == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f173198b < 200) {
            return;
        }
        this.f173198b = jCurrentTimeMillis;
        WebViewClipBoardHelper$ClipBoardDataWrapper webViewClipBoardHelper$ClipBoardDataWrapper = new WebViewClipBoardHelper$ClipBoardDataWrapper();
        webViewClipBoardHelper$ClipBoardDataWrapper.f173181d = ((WebViewUI) weakReference.get()).l7();
        webViewClipBoardHelper$ClipBoardDataWrapper.f173182e = str != null ? str.length() : 0;
        webViewClipBoardHelper$ClipBoardDataWrapper.f173183f = ((WebViewUI) weakReference.get()).getIntent().getIntExtra("from_scence", 0);
        webViewClipBoardHelper$ClipBoardDataWrapper.f173184g = ((WebViewUI) weakReference.get()).getIntent().getStringExtra("geta8key_username");
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, webViewClipBoardHelper$ClipBoardDataWrapper, e0.class, null);
        c4.f172774g.a(vk4.a0.f383976n);
    }
}

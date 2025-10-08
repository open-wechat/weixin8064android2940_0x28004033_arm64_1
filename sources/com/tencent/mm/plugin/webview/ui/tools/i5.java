package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class i5 implements vk4.r {

    /* renamed from: a */
    public final /* synthetic */ z4 f174782a;

    public i5(z4 z4Var) {
        this.f174782a = z4Var;
    }

    @Override // vk4.r
    public void a(String str) {
        z4 z4Var = this.f174782a;
        if (z4Var.q()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "onCaptureFinish:" + str, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        z4.f177511x = jCurrentTimeMillis;
        z4Var.f177522j.put(str, Long.valueOf(jCurrentTimeMillis));
        MMWebView mMWebView = z4Var.f177527o.getController().f171880a;
        if (mMWebView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "onCaptureFinish webView is null", null);
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new WebViewLongClickHelper$ScanImageData(str, z4.f177511x, z4Var.f177527o.c(), z4Var.f177527o.b(), mMWebView.getMeasuredWidth(), mMWebView.getMeasuredHeight()), x5.class, new w5(new WeakReference(z4Var), str));
            z4Var.f177525m = Long.valueOf(System.currentTimeMillis());
        }
    }
}

package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class w0 implements vk4.r {

    /* renamed from: a */
    public final /* synthetic */ n1 f128738a;

    public w0(n1 n1Var) {
        this.f128738a = n1Var;
    }

    @Override // vk4.r
    public void a(String str) {
        n1 n1Var = this.f128738a;
        if (n1Var.h()) {
            return;
        }
        m2.j("MicroMsg.WebViewLongClickHelper", "onCaptureFinish:" + str, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        n1.f128696p = jCurrentTimeMillis;
        n1Var.f128707j.put(str, Long.valueOf(jCurrentTimeMillis));
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new WebViewLongClickHelper$ScanImageData(str, n1.f128696p, n1Var.f().getTouchX().floatValue(), n1Var.f().getTouchY().floatValue(), n1Var.f().getWebView().getMeasuredWidth(), n1Var.f().getWebView().getMeasuredHeight()), k1.class, new j1(new WeakReference(n1Var), str));
        n1Var.f128710m = Long.valueOf(System.currentTimeMillis());
    }
}

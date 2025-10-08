package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.ui.widget.MMWebView;
import wq4.ev3;

/* loaded from: classes6.dex */
public final class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f172757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vk4.a0 f172758e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ev3 f172759f;

    public b4(c4 c4Var, vk4.a0 a0Var, ev3 ev3Var) {
        this.f172757d = c4Var;
        this.f172758e = a0Var;
        this.f172759f = ev3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String url;
        try {
            c4 c4Var = this.f172757d;
            r3 r3Var = c4Var.f172779d;
            if (r3Var != null) {
                vk4.a0 a0Var = this.f172758e;
                ev3 ev3Var = this.f172759f;
                r3Var.f173016a = a0Var.f383979d;
                MMWebView mMWebView = c4Var.f172778c;
                if (mMWebView == null || (url = mMWebView.getUrl()) == null) {
                    url = "";
                }
                r3Var.f173024i = url;
                r3Var.f173023h = ev3Var;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewEventReporter", "reportWebViewEvent eventType: " + a0Var + ", %s", c4Var.f172779d);
                r3 r3Var2 = c4Var.f172779d;
                kotlin.jvm.internal.o.d(r3Var2);
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(new q3(r3Var2).f66557f, a4.f172738a);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewEventReporter", th6, "reportEvent exception", new Object[0]);
        }
    }
}

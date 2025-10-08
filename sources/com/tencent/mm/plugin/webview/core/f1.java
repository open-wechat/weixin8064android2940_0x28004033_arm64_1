package com.tencent.mm.plugin.webview.core;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final f1 f171801d = new f1();

    public f1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        long jBa = 2;
        if (e0Var != null) {
            jBa = ((oy1.e) e0Var).Ba(iw1.d0.clicfg_webview_page_error_report_rate_v2, 2L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPageErrorMonitor", "WebPageErrorMonitor sample rate= " + jBa, null);
        return Long.valueOf(jBa);
    }
}

package c81;

import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes6.dex */
public final class c1 implements com.tencent.mm.plugin.appbrand.jsapi.webview.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f20671a;

    public c1(r1 r1Var) {
        this.f20671a = r1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.m
    public void a(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(i16, i17);
        try {
            r1 r1Var = this.f20671a;
            k6 k6Var = r1Var.f20759d;
            com.tencent.mm.plugin.appbrand.report.s0.i(r1Var.getAppId(), k6Var.a0().L, k6Var.f70472o.f72851g, i16, i17, 1);
        } catch (NullPointerException unused) {
        }
    }
}

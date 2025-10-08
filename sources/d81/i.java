package d81;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes6.dex */
public final class i implements com.tencent.mm.plugin.appbrand.jsapi.webview.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f208951a;

    public i(n nVar) {
        this.f208951a = nVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.m
    public void a(int i16, int i17) {
        g0.INSTANCE.y(this.f208951a.getId(), i17);
        try {
            k6 rt5 = this.f208951a.getRt();
            s0.i(this.f208951a.getAppId(), rt5.a0().L, rt5.f70472o.f72851g, this.f208951a.getId(), i17, 1);
        } catch (NullPointerException unused) {
        }
    }
}

package c81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f20689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(r1 r1Var) {
        super(0);
        this.f20689d = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ib1.g gVar;
        String str = com.tencent.mm.plugin.appbrand.jsapi.webview.j.NAME;
        h7 h7Var = this.f20689d.f20760e;
        boolean zA = false;
        if (h7Var != null) {
            AppBrandRuntime runtime = h7Var.getRuntime();
            ge.n nVar = runtime instanceof ge.n ? (ge.n) runtime : null;
            if (nVar != null && (gVar = nVar.O1) != null) {
                zA = gVar.a(h7Var, com.tencent.mm.plugin.appbrand.jsapi.webview.j.class);
            }
            m2.j("Luggage.EnableAutoplayPolicy", "enableAutoPlay appId:" + h7Var.getAppId() + " isSupport:" + zA, null);
        } else {
            m2.s("Luggage.EnableAutoplayPolicy", "enableAutoPlay fail, component is null", null);
        }
        return Boolean.valueOf(zA);
    }
}

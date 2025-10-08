package c61;

import com.tencent.mm.plugin.appbrand.jsapi.s1;
import com.tencent.mm.plugin.appbrand.utils.z4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import ph5.c1;
import rd5.t0;

/* loaded from: classes8.dex */
public abstract class e extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g, reason: collision with root package name */
    public final String f19780g;

    /* renamed from: h, reason: collision with root package name */
    public final String f19781h;

    /* renamed from: i, reason: collision with root package name */
    public final String f19782i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.l f19783m;

    public e(String techName, String function, String resultKey, di5.l retConverter) {
        kotlin.jvm.internal.o.g(techName, "techName");
        kotlin.jvm.internal.o.g(function, "function");
        kotlin.jvm.internal.o.g(resultKey, "resultKey");
        kotlin.jvm.internal.o.g(retConverter, "retConverter");
        this.f19780g = techName;
        this.f19781h = function;
        this.f19782i = resultKey;
        this.f19783m = retConverter;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.AbsJsApiNFCTechGetAsync", "invoke, env is null", null);
            return;
        }
        s1 s1Var = (s1) uc.f.a(s1.class);
        if (s1Var != null && !((z4) s1Var).a()) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13019, "fail:user is not authorized", c1.h(new oh5.l("errCode", 13019))));
            return;
        }
        d61.w wVarA = d61.w.f208347c.a(lVar);
        m2.j("MicroMsg.AppBrand.AbsJsApiNFCTechGetAsync", "invoke, appId: " + lVar.getAppId(), null);
        String techName = this.f19780g;
        String function = this.f19781h;
        d dVar = new d(lVar, i16, this);
        kotlin.jvm.internal.o.g(techName, "techName");
        kotlin.jvm.internal.o.g(function, "function");
        ((t0) t0.f344539d).h(new d61.o(wVarA, dVar, techName, function, null), "NFC-IO");
    }
}

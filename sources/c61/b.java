package c61;

import com.tencent.mm.plugin.appbrand.jsapi.s1;
import com.tencent.mm.plugin.appbrand.utils.z4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public abstract class b extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g, reason: collision with root package name */
    public final di5.q f19770g;

    public b(di5.q function) {
        kotlin.jvm.internal.o.g(function, "function");
        this.f19770g = function;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.AbsJsApiNFCConnectClose", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.AppBrand.AbsJsApiNFCConnectClose", "invoke, data is null", null);
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13011, "fail:invalid parameter", c1.h(new oh5.l("errCode", 13011))));
            return;
        }
        s1 s1Var = (s1) uc.f.a(s1.class);
        if (s1Var != null && !((z4) s1Var).a()) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13019, "fail:user is not authorized", c1.h(new oh5.l("errCode", 13019))));
            return;
        }
        d61.w wVarA = d61.w.f208347c.a(lVar);
        lVar.getAppId();
        jSONObject.toString();
        try {
            String string = jSONObject.getString("tech");
            kotlin.jvm.internal.o.d(string);
            this.f19770g.invoke(wVarA, string, new a(lVar, i16, this));
        } catch (Exception unused) {
            m2.s("MicroMsg.AppBrand.AbsJsApiNFCConnectClose", "parse tech failed", null);
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13011, "fail:invalid parameter", c1.h(new oh5.l("errCode", 13011))));
        }
    }
}

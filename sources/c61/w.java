package c61;

import com.tencent.mm.plugin.appbrand.jsapi.s1;
import com.tencent.mm.plugin.appbrand.utils.z4;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import rd5.t0;

/* loaded from: classes8.dex */
public final class w extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 792;
    public static final String NAME = "NFCTransceive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiNFCTransceive", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.AppBrand.JsApiNFCTransceive", "invoke, data is null", null);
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
            try {
                Object obj = jSONObject.get("data");
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.nio.ByteBuffer");
                byte[] bArrA = zc1.h.a((ByteBuffer) obj);
                kotlin.jvm.internal.o.d(bArrA);
                kotlin.jvm.internal.o.d(string);
                v vVar = new v(lVar, i16, this);
                kotlin.jvm.internal.o.f(Arrays.toString(bArrA), "toString(...)");
                ((t0) t0.f344539d).h(new d61.u(wVarA, vVar, string, bArrA), "NFC-IO");
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.JsApiNFCTransceive", "parse data failed since " + e16, null);
                lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13011, "fail:invalid parameter", c1.h(new oh5.l("errCode", 13011))));
            }
        } catch (Exception unused) {
            m2.s("MicroMsg.AppBrand.JsApiNFCTransceive", "parse tech failed", null);
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13011, "fail:invalid parameter", c1.h(new oh5.l("errCode", 13011))));
        }
    }
}

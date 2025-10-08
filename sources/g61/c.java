package g61;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends f {
    public static final int CTRL_INDEX = 635;
    public static final String NAME = "loadPaySpeechDialectConfig";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.OfflineVoice.JsApiLoadPaySpeechDialectConfig", "invoke JsApiLoadPaySpeechDialectConfig!", null);
        if (lVar == null) {
            m2.e("MicroMsg.OfflineVoice.JsApiLoadPaySpeechDialectConfig", "fail:component is null", null);
        } else if (lVar.getF139119d() != null) {
            d0.d(z9.f182649a, null, a.class, new b(this, lVar, i16));
        } else {
            m2.e("MicroMsg.OfflineVoice.JsApiLoadPaySpeechDialectConfig", "fail:context is null", null);
            lVar.a(i16, o("fail"));
        }
    }
}

package x61;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 168;
    public static final String NAME = "setClipboardData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString("data");
        if (x8.K0(strOptString)) {
            lVar.a(i16, o("fail"));
            return;
        }
        m2.j("MicroMsg.JsApiSetClipboardData", "stevyang dataStr %s", strOptString);
        try {
            com.tencent.mm.sdk.platformtools.b0.d(lVar.getF139119d(), MimeTypes.BASE_TYPE_TEXT, strOptString, null);
            lVar.a(i16, o("ok"));
            C(lVar, strOptString);
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiSetClipboardData", "setPrimaryClip get exception:%s", e16);
            lVar.a(i16, o("fail:internal error"));
        }
    }

    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
    }
}

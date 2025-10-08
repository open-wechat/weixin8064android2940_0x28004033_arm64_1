package m61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 105;
    private static final String NAME = "showToast";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 == null) {
            m2.s("MicroMsg.JsApiShowToast", "invoke JsApi JsApiShowToast failed, current page view is null.", null);
            t8Var.a(i16, o("fail"));
            return;
        }
        m2.j("MicroMsg.JsApiShowToast", "showToast:%s, callbackId:%d", jSONObject, Integer.valueOf(i16));
        int iOptInt = jSONObject.optInt(d4.COL_ID, -1);
        int iOptInt2 = jSONObject.optInt("duration", 1500);
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObject.optString("icon", oa.b.SUCCESS);
        String strOptString3 = jSONObject.optString("image");
        p5VarL0.p(new w(this, t8Var, x8.K0(strOptString2) && x8.K0(strOptString3), p5VarL0, iOptInt, iOptInt2, strOptString, i16, jSONObject.optBoolean("mask"), strOptString2, strOptString3));
    }
}

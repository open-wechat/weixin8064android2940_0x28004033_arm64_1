package m61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 639;
    private static final String NAME = "updateToast";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiUpdateToast", "updateToast: %s", jSONObject);
        if (t8Var == null) {
            m2.s("Luggage.JsApiUpdateToast", "env is null, return", null);
            return;
        }
        p5 p5VarL0 = t8Var.l0();
        kotlin.jvm.internal.o.f(p5VarL0, "getCurrentPageView(...)");
        kotlin.jvm.internal.o.d(jSONObject);
        int iOptInt = jSONObject.optInt(d4.COL_ID, -1);
        if (iOptInt != -1) {
            t8Var.getRuntime().g1(new d0(p5VarL0, t8Var, i16, this, iOptInt, jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE)));
            return;
        }
        m2.s("Luggage.JsApiUpdateToast", "invalid id, return", null);
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str, jSONObject2));
    }
}

package m61;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1416;
    private static final String NAME = "updateModal";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiUpdateModal", "updateModal data:" + jSONObject, null);
        if (t8Var == null) {
            m2.s("Luggage.JsApiUpdateModal", "env is null, return", null);
            return;
        }
        int iOptInt = jSONObject != null ? jSONObject.optInt(d4.COL_ID, -1) : -1;
        if (iOptInt != -1) {
            kotlin.jvm.internal.o.d(jSONObject);
            t8Var.p(new b0(t8Var, iOptInt, i16, this, jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE), jSONObject.optString("content", ""), jSONObject.optString("placeholderText"), jSONObject.optString("confirmText", t8Var.getF139119d().getString(R.string.gpa)), jSONObject.optString("cancelText", t8Var.getF139119d().getString(R.string.gp9))));
            return;
        }
        m2.s("Luggage.JsApiUpdateModal", "invalid id, return", null);
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        String str2 = str != null ? str : "";
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str2, jSONObject2));
    }
}

package m61;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 104;
    private static final String NAME = "showModal";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [int] */
    /* JADX WARN: Type inference failed for: r17v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v12, types: [int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void A(t8 t8Var, JSONObject jSONObject, int i16) {
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 == null) {
            if (t8Var.getRuntime() == null || t8Var.getRuntime().q0() || t8Var.getRuntime().o0()) {
                m2.s("MicroMsg.JsApiShowModal", "invoke failed with appId[%s] callbackId[%d], current page view is null.", t8Var.getAppId(), Integer.valueOf(i16));
                t8Var.a(i16, o("fail:page don't exist"));
                return;
            } else {
                m2.s("MicroMsg.JsApiShowModal", "invoke with appId[%s] callbackId[%d] runtime !initialized, retry", t8Var.getAppId(), Integer.valueOf(i16));
                t8Var.getRuntime().e1(new i(this, t8Var, i16, jSONObject));
                return;
            }
        }
        int iOptInt = jSONObject.optInt(d4.COL_ID, -1);
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObject.optString("confirmText", t8Var.getF139119d().getString(R.string.gpa));
        String strOptString3 = jSONObject.optString("cancelText", t8Var.getF139119d().getString(R.string.gp9));
        boolean zOptBoolean = jSONObject.optBoolean("showCancel", true);
        boolean zOptBoolean2 = jSONObject.optBoolean("editable", false);
        String appId = t8Var.getAppId();
        ue.z zVar = ue.y.f372556b;
        String strL = "";
        try {
            if (zVar != null ? zVar.i(appId) : false) {
                String strOptString4 = jSONObject.optString("confirmColorDark", "");
                ?? color = a3.f181960a.getResources().getColor(R.color.f35572fp);
                try {
                    color = zc1.z.l(strOptString4);
                } catch (Exception unused) {
                }
                String strOptString5 = jSONObject.optString("cancelColorDark", "");
                a3.f181960a.getResources().getColor(R.color.f35552f5);
                strL = zc1.z.l(strOptString5);
                zVar = color;
            } else {
                String strOptString6 = jSONObject.optString("confirmColor", "");
                ?? color2 = a3.f181960a.getResources().getColor(R.color.f35572fp);
                try {
                    color2 = zc1.z.l(strOptString6);
                } catch (Exception unused2) {
                }
                String strOptString7 = jSONObject.optString("cancelColor", "");
                a3.f181960a.getResources().getColor(R.color.f35552f5);
                strL = zc1.z.l(strOptString7);
                zVar = color2;
            }
        } catch (Exception unused3) {
        }
        ?? r16 = zVar;
        String strOptString8 = jSONObject.optString("content");
        boolean zOptBoolean3 = jSONObject.optBoolean("upper", false);
        m2.j("MicroMsg.JsApiShowModal", "showModal appId[%s] title[%s] content[%s] upper[%b]", t8Var.getAppId(), strOptString, strOptString8, Boolean.valueOf(zOptBoolean3));
        t8Var.p(new j(this, t8Var, p5VarL0, zOptBoolean3, strOptString, strOptString8, zOptBoolean2, strOptString2, iOptInt, i16, zOptBoolean, strOptString3, r16, strL, jSONObject));
    }
}

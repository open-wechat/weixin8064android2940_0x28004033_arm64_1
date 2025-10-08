package j61;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 418;
    public static final String NAME = "setTabBarItem";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        try {
            int i17 = jSONObject.getInt(oa.b.INDEX);
            q1 q1Var = new q1(this, t8Var, i16, jSONObject.optString("iconPath", ""), i17, jSONObject.optString(MimeTypes.BASE_TYPE_TEXT, null), jSONObject.optString("selectedIconPath", ""));
            if (t8Var.getRuntime().o1()) {
                t8Var.getRuntime().e1(q1Var);
            } else {
                q1Var.run();
            }
        } catch (Exception unused) {
            t8Var.a(i16, o("fail:invalid data"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}

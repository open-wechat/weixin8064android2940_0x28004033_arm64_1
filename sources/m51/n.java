package m51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.m1;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes8.dex */
public final class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 77;
    private static final String NAME = "setKeyboardValue";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        Integer numValueOf;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        p5 p5VarA = pf.a(yVar);
        if (p5VarA == null || !p5VarA.isRunning()) {
            yVar.a(i16, o("fail current page not available"));
            return;
        }
        try {
            String string = jSONObject.getString("value");
            try {
                numValueOf = Integer.valueOf(jSONObject.getInt("cursor"));
            } catch (Exception unused) {
                numValueOf = null;
            }
            Map map = q1.f86370d;
            k0.b(new m1(p5VarA, string, numValueOf));
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
        } catch (Exception unused2) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar.a(i16, u(str2, jSONObject3));
        }
    }
}

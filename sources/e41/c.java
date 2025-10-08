package e41;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 174;
    private static final String NAME = "closeBluetoothAdapter";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(116);
        String appId = lVar.getAppId();
        m2.j("MicroMsg.JsApiCloseBluetoothAdapter", "appId:%s closeBluetoothAdapter!", appId);
        k41.m mVarA = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.a(appId);
        m2.j("MicroMsg.JsApiCloseBluetoothAdapter", "result:%s", mVarA);
        if (mVarA.f286164a != 0) {
            lVar.a(i16, q(mVarA.f286165b, mVarA.f286166c, null));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(118);
            return;
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str, jSONObject2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(117);
    }
}

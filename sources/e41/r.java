package e41;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ String f218434a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218435b;

    /* renamed from: c */
    public final /* synthetic */ int f218436c;

    /* renamed from: d */
    public final /* synthetic */ s f218437d;

    public r(s sVar, String str, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218437d = sVar;
        this.f218434a = str;
        this.f218435b = lVar;
        this.f218436c = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) throws JSONException {
        m2.j("MicroMsg.JsApiNotifyBLECharacteristicValueChanged", "appId:%s notifyBLECharacteristicValueChanged result:%s", this.f218434a, mVar);
        int i16 = mVar.f286164a;
        s sVar = this.f218437d;
        int i17 = this.f218436c;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218435b;
        if (i16 != 0) {
            new HashMap().put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, sVar.q(mVar.f286165b, mVar.f286166c, null));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(43);
            return;
        }
        new HashMap().put("errCode", 0);
        sVar.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i17, sVar.u(str, jSONObject));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(42);
    }
}

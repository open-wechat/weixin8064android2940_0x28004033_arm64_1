package e81;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class k implements f81.c {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f219743a;

    /* renamed from: b */
    public final /* synthetic */ m f219744b;

    public k(m mVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f219744b = mVar;
        this.f219743a = lVar;
    }

    @Override // f81.c
    public void a(f81.h hVar) {
        if (!hVar.a()) {
            m2.s("MicroMsg.JsApiStartWifi", "onConnect, wifiItem is invalid", null);
            return;
        }
        try {
            c cVar = new c();
            HashMap map = new HashMap();
            map.put("wifi", hVar.b());
            cVar.p(this.f219743a);
            cVar.f76781h = 0;
            cVar.t(map);
            cVar.m();
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiStartWifi", "onConnect error", null);
            m2.n("MicroMsg.JsApiStartWifi", e16, "", new Object[0]);
        }
    }

    @Override // f81.c
    public void b(f81.h hVar) {
        if (!hVar.a()) {
            m2.s("MicroMsg.JsApiStartWifi", "onConnectAcceptIncomplete, wifiItem is invalid", null);
            return;
        }
        try {
            d dVar = new d();
            HashMap map = new HashMap();
            map.put("wifi", hVar.b());
            dVar.p(this.f219743a);
            dVar.f76781h = 0;
            dVar.t(map);
            dVar.m();
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiStartWifi", "onConnectAcceptIncomplete error", null);
            m2.n("MicroMsg.JsApiStartWifi", e16, "", new Object[0]);
        }
    }

    @Override // f81.c
    public void h() throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f219743a;
        this.f219744b.getClass();
        try {
            c cVar = new c();
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("SSID", "");
            jSONObject.put("BSSID", "");
            map.put("wifi", jSONObject);
            cVar.p(lVar);
            cVar.f76781h = 0;
            cVar.t(map);
            cVar.m();
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiStartWifi", "mWiFiEventReceiver is error", null);
            m2.n("MicroMsg.JsApiStartWifi", e16, "", new Object[0]);
        }
    }
}

package xz2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import u51.s;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: e, reason: collision with root package name */
    public static i f428510e;

    /* renamed from: a, reason: collision with root package name */
    public final a f428511a = new a();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f428512b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final h f428513c = new h();

    /* renamed from: d, reason: collision with root package name */
    public final Set f428514d;

    public i() {
        HashSet hashSet = new HashSet(128);
        this.f428514d = hashSet;
        ((u41.h) ((com.tencent.mm.plugin.lite.api.i) n0.c(com.tencent.mm.plugin.lite.api.i.class))).getClass();
        hashSet.add(JsApiGenRedPackageCover.NAME);
    }

    public static i b() {
        if (f428510e == null) {
            synchronized (i.class) {
                f428510e = new i();
            }
        }
        return f428510e;
    }

    public void a(int i16, String str) {
        HashMap map = this.f428512b;
        if (!map.containsKey(Integer.valueOf(i16))) {
            m2.e("WxaLiteApp.LiteAppJsApiService", "[-] callbackJsApi: can not find callback with id: %s. data: %s", Integer.valueOf(i16), str);
            return;
        }
        qc.c cVar = (qc.c) map.get(Integer.valueOf(i16));
        String str2 = cVar.f335426d;
        if (str2.equals(s.NAME) || str2.equals(u5.NAME) || str2.equals(a4.NAME)) {
            LiteAppCenter.jsApiCallback(cVar.f335424b, cVar.f335423a, cVar.f335425c, cVar.f335426d, i16, str, false, cVar.f335428f);
        } else {
            String str3 = "";
            boolean z16 = false;
            if (((HashSet) this.f428514d).contains(cVar.f335426d)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.getInt("errno") == 0) {
                        cVar.f(jSONObject, false);
                    } else {
                        cVar.c(jSONObject.has("errMsg") ? jSONObject.getString("errMsg") : "", jSONObject, false);
                    }
                    z16 = true;
                } catch (Throwable th6) {
                    m2.n("WxaLiteApp.LiteAppJsApiService", th6, "[-] Fail to parse json data: %s", str);
                }
            }
            if (!z16) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("result", true);
                    jSONObject2.put("errMsg", "");
                    if (str != null) {
                        str3 = str;
                    }
                    jSONObject2.put("data", new JSONObject(str3));
                } catch (JSONException e16) {
                    m2.e("WxaLiteApp.LiteAppJsApiService", "exception " + e16.toString(), null);
                }
                LiteAppCenter.jsApiCallback(cVar.f335424b, cVar.f335423a, cVar.f335425c, cVar.f335426d, i16, jSONObject2.toString(), false, cVar.f335428f);
            }
        }
        map.remove(Integer.valueOf(i16));
    }
}

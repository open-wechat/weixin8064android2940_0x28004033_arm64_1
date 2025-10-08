package qc;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f335423a;

    /* renamed from: b, reason: collision with root package name */
    public final String f335424b;

    /* renamed from: c, reason: collision with root package name */
    public final long f335425c;

    /* renamed from: d, reason: collision with root package name */
    public final String f335426d;

    /* renamed from: e, reason: collision with root package name */
    public final long f335427e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f335428f;

    /* renamed from: g, reason: collision with root package name */
    public final int f335429g;

    public c(long j16, String str, long j17, String str2, long j18, int i16, boolean z16) {
        this.f335423a = j16;
        this.f335424b = str;
        this.f335425c = j17;
        this.f335426d = str2;
        this.f335427e = j18;
        this.f335429g = i16;
        this.f335428f = z16;
    }

    public void a() throws JSONException {
        if (this.f335427e < 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", false);
            jSONObject.put("data", new JSONObject());
            jSONObject.put("errMsg", "");
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.LiteAppJsApiCallback", e16.toString(), new Object[0]);
        }
        LiteAppCenter.jsApiCallback(this.f335424b, this.f335423a, this.f335425c, this.f335426d, this.f335427e, jSONObject.toString(), false, this.f335428f);
        LiteAppCenter.executingJsapiMap.remove(Integer.valueOf(this.f335429g));
    }

    public void b(String str) throws JSONException {
        c(str, null, false);
    }

    public void c(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (this.f335427e < 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("result", false);
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            } else {
                jSONObject2.put("data", new JSONObject());
            }
            if (str != null) {
                jSONObject2.put("errMsg", str);
            } else {
                jSONObject2.put("errMsg", "");
            }
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.LiteAppJsApiCallback", e16.toString(), new Object[0]);
        }
        LiteAppCenter.jsApiCallback(this.f335424b, this.f335423a, this.f335425c, this.f335426d, this.f335427e, jSONObject2.toString(), z16, this.f335428f);
        if (z16) {
            return;
        }
        LiteAppCenter.executingJsapiMap.remove(Integer.valueOf(this.f335429g));
    }

    public void d() throws JSONException {
        if (this.f335427e < 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", true);
            jSONObject.put("errMsg", "");
            jSONObject.put("data", new JSONObject());
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.LiteAppJsApiCallback", e16.toString(), new Object[0]);
        }
        LiteAppCenter.jsApiCallback(this.f335424b, this.f335423a, this.f335425c, this.f335426d, this.f335427e, jSONObject.toString(), false, this.f335428f);
        LiteAppCenter.executingJsapiMap.remove(Integer.valueOf(this.f335429g));
    }

    public void e(Map map) throws JSONException {
        if (this.f335427e < 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", true);
            jSONObject.put("errMsg", "");
            if (map != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
                jSONObject.put("data", jSONObject2);
            } else {
                jSONObject.put("data", new JSONObject());
            }
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.LiteAppJsApiCallback", e16.toString(), new Object[0]);
        }
        LiteAppCenter.jsApiCallback(this.f335424b, this.f335423a, this.f335425c, this.f335426d, this.f335427e, jSONObject.toString(), false, this.f335428f);
        LiteAppCenter.executingJsapiMap.remove(Integer.valueOf(this.f335429g));
    }

    public void f(JSONObject jSONObject, boolean z16) throws JSONException {
        if (this.f335427e < 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("result", true);
            jSONObject2.put("errMsg", "");
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            } else {
                jSONObject2.put("data", new JSONObject());
            }
        } catch (JSONException e16) {
            rc.c.b("WxaLiteApp.LiteAppJsApiCallback", e16.toString(), new Object[0]);
        }
        LiteAppCenter.jsApiCallback(this.f335424b, this.f335423a, this.f335425c, this.f335426d, this.f335427e, jSONObject2.toString(), z16, this.f335428f);
        if (z16) {
            return;
        }
        LiteAppCenter.executingJsapiMap.remove(Integer.valueOf(this.f335429g));
    }
}

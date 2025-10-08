package bd0;

import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class q1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14412a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14413b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14414c;

    /* renamed from: d, reason: collision with root package name */
    public String f14415d;

    /* renamed from: e, reason: collision with root package name */
    public String f14416e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f14417f;

    /* renamed from: g, reason: collision with root package name */
    public HashMap f14418g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14419h = false;

    public q1(String str, String str2, String str3, HashMap map) {
        this.f14412a = str;
        this.f14413b = str2;
        this.f14414c = str3;
        this.f14417f = map;
    }

    public String a() {
        String str = this.f14414c;
        boolean zIsEmpty = str.isEmpty();
        String str2 = this.f14412a;
        if (zIsEmpty || str.equals("/")) {
            return str2;
        }
        return str2 + "/" + str;
    }

    public String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("plugin", this.f14412a);
            jSONObject.put("entry", this.f14413b);
            jSONObject.put(TencentExtraKeys.LOCATION_KEY_ROUTE, this.f14414c);
            jSONObject.put("engineId", this.f14415d);
            jSONObject.put("paramsKey", this.f14416e);
            if (this.f14418g != null) {
                jSONObject.put("initParams", new JSONObject(this.f14418g));
            }
            jSONObject.put("parentPageType", 0);
            jSONObject.put("isInitRoute", this.f14419h);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public String toString() {
        return b();
    }
}

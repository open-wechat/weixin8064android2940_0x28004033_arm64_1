package ko3;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f292753a;

    /* renamed from: b, reason: collision with root package name */
    public final r4 f292754b;

    /* renamed from: c, reason: collision with root package name */
    public final int f292755c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f292756d;

    /* renamed from: e, reason: collision with root package name */
    public final int f292757e;

    /* renamed from: f, reason: collision with root package name */
    public final int f292758f;

    /* renamed from: g, reason: collision with root package name */
    public final int f292759g;

    public n(String uin, r4 mmkv) {
        o.g(uin, "uin");
        o.g(mmkv, "mmkv");
        this.f292753a = uin;
        this.f292754b = mmkv;
        this.f292755c = 1800000;
        this.f292756d = new ArrayList();
        this.f292757e = 3600000;
        this.f292758f = 28800000;
        this.f292759g = 17;
    }

    public final long a() {
        long jC = kc.c();
        return jC - ((TimeZone.getDefault().getRawOffset() + jC) % 86400000);
    }

    public final String b() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (m mVar : this.f292756d) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("disable", mVar.f292751a);
            jSONObject.put("time", mVar.f292752b);
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        o.f(string, "toString(...)");
        return string;
    }
}

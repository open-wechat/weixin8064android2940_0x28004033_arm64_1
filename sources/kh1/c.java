package kh1;

import com.tencent.mm.sdk.platformtools.z2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: c */
    public static final b f289462c = new b(null);

    /* renamed from: a */
    public final String f289463a;

    /* renamed from: b */
    public final String f289464b;

    public c(String deviceId, String accessMode) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        kotlin.jvm.internal.o.g(accessMode, "accessMode");
        this.f289463a = deviceId;
        this.f289464b = accessMode;
    }

    public static final byte[] a(c cVar) throws JSONException {
        cVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceId", cVar.f289463a);
        jSONObject.put("accessMode", cVar.f289464b);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strA = z2.a("wechat-microMsg".concat(string));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data", string).put("digest", strA);
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        byte[] bytes = string2.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return bytes;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f289463a, cVar.f289463a) && kotlin.jvm.internal.o.b(this.f289464b, cVar.f289464b);
    }

    public int hashCode() {
        return (this.f289463a.hashCode() * 31) + this.f289464b.hashCode();
    }

    public String toString() {
        return "DeviceMeta(deviceId=" + this.f289463a + ", accessMode=" + this.f289464b + ')';
    }
}

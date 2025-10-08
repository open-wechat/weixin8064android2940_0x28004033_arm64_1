package m42;

import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final k f302212a;

    /* renamed from: b, reason: collision with root package name */
    public final int f302213b;

    public a(k id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f302212a = id6;
        this.f302213b = i16;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(d4.COL_ID, this.f302212a.f302348d);
        jSONObject.put("time_stamp", this.f302213b);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f302212a == aVar.f302212a && this.f302213b == aVar.f302213b;
    }

    public int hashCode() {
        return (this.f302212a.hashCode() * 31) + Integer.hashCode(this.f302213b);
    }

    public String toString() {
        return "ActionSeqInfo(id=" + this.f302212a + ", timeStamp=" + this.f302213b + ')';
    }
}

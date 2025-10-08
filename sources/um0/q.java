package um0;

import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes10.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f374276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f374277b;

    /* renamed from: c, reason: collision with root package name */
    public final int f374278c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f374279d;

    public q(int i16, int i17, int i18, Integer num) {
        this.f374276a = i16;
        this.f374277b = i17;
        this.f374278c = i18;
        this.f374279d = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f374276a == qVar.f374276a && this.f374277b == qVar.f374277b && this.f374278c == qVar.f374278c && kotlin.jvm.internal.o.b(this.f374279d, qVar.f374279d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f374276a) * 31) + Integer.hashCode(this.f374277b)) * 31) + Integer.hashCode(this.f374278c)) * 31;
        Integer num = this.f374279d;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("colorRange", this.f374276a);
        jSONObject.put("colorStandard", this.f374277b);
        jSONObject.put("colorTransfer", this.f374278c);
        Integer num = this.f374279d;
        if (num != null) {
            jSONObject.put("ffmpegColorPrimaries", num.intValue());
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}

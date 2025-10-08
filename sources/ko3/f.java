package ko3;

import gl.d4;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import ni5.k1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: f, reason: collision with root package name */
    public static final e f292729f = new e(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f292730a;

    /* renamed from: b, reason: collision with root package name */
    public final int f292731b;

    /* renamed from: c, reason: collision with root package name */
    public final lo3.f f292732c;

    /* renamed from: d, reason: collision with root package name */
    public long f292733d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f292734e;

    public f(String sessionId, int i16, lo3.f callback, long j16, boolean z16) {
        o.g(sessionId, "sessionId");
        o.g(callback, "callback");
        this.f292730a = sessionId;
        this.f292731b = i16;
        this.f292732c = callback;
        this.f292733d = j16;
        this.f292734e = z16;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(d4.COL_ID, this.f292730a);
        jSONObject.put("i", this.f292731b);
        ki5.d dVarA = i0.a(this.f292732c.getClass());
        o.g(dVarA, "<this>");
        jSONObject.put("cb", ((k1) dVarA).f311700e.getName());
        jSONObject.put("t", this.f292733d);
        jSONObject.put("o", this.f292734e);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return o.b(this.f292730a, fVar.f292730a) && this.f292731b == fVar.f292731b && o.b(this.f292732c, fVar.f292732c) && this.f292733d == fVar.f292733d && this.f292734e == fVar.f292734e;
    }

    public int hashCode() {
        return (((((((this.f292730a.hashCode() * 31) + Integer.hashCode(this.f292731b)) * 31) + this.f292732c.hashCode()) * 31) + Long.hashCode(this.f292733d)) * 31) + Boolean.hashCode(this.f292734e);
    }

    public String toString() {
        return "MTimerTask(sessionId=" + this.f292730a + ", interval=" + this.f292731b + ", callback=" + this.f292732c + ", time=" + this.f292733d + ", offline=" + this.f292734e + ')';
    }
}

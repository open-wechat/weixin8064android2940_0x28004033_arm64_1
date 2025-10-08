package ph4;

import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f327390a;

    /* renamed from: b, reason: collision with root package name */
    public final String f327391b;

    public d(int i16, String logBuffer) {
        o.g(logBuffer, "logBuffer");
        this.f327390a = i16;
        this.f327391b = logBuffer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f327390a == dVar.f327390a && o.b(this.f327391b, dVar.f327391b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f327390a) * 31) + this.f327391b.hashCode();
    }

    public String toString() {
        String string = new JSONObject(c1.j(new l("logid", Integer.valueOf(this.f327390a)), new l("log_buffer", this.f327391b))).toString();
        o.f(string, "toString(...)");
        return string;
    }
}

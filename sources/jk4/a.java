package jk4;

import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f280674a;

    /* renamed from: b, reason: collision with root package name */
    public final String f280675b;

    public a(int i16, String logBuffer) {
        kotlin.jvm.internal.o.g(logBuffer, "logBuffer");
        this.f280674a = i16;
        this.f280675b = logBuffer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f280674a == aVar.f280674a && kotlin.jvm.internal.o.b(this.f280675b, aVar.f280675b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f280674a) * 31) + this.f280675b.hashCode();
    }

    public String toString() {
        String string = new JSONObject(c1.j(new oh5.l("logid", Integer.valueOf(this.f280674a)), new oh5.l("log_buffer", this.f280675b))).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}

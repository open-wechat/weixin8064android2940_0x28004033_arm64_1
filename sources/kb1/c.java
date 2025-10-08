package kb1;

/* loaded from: classes8.dex */
public final class c implements com.tencent.mm.plugin.appbrand.utils.a {

    /* renamed from: d, reason: collision with root package name */
    public final a0 f288043d;

    /* renamed from: e, reason: collision with root package name */
    public final r f288044e;

    /* renamed from: f, reason: collision with root package name */
    public final String f288045f;

    public c(a0 context, r rVar, String key) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(key, "key");
        this.f288043d = context;
        this.f288044e = rVar;
        this.f288045f = key;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f288043d, cVar.f288043d) && kotlin.jvm.internal.o.b(this.f288044e, cVar.f288044e) && kotlin.jvm.internal.o.b(this.f288045f, cVar.f288045f);
    }

    public int hashCode() {
        int iHashCode = this.f288043d.hashCode() * 31;
        r rVar = this.f288044e;
        return ((iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31) + this.f288045f.hashCode();
    }

    public String toString() {
        return "Task(context=" + this.f288043d + ", callback=" + this.f288044e + ", key=" + this.f288045f + ')';
    }
}

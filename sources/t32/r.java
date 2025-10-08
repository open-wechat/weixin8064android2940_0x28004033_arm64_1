package t32;

/* loaded from: classes9.dex */
public final class r {

    /* renamed from: a */
    public final String f360494a;

    /* renamed from: b */
    public final String f360495b;

    /* renamed from: c */
    public final long f360496c;

    /* renamed from: d */
    public final String f360497d;

    /* renamed from: e */
    public final long f360498e;

    public r(String source, String sql, long j16, String currentThread, long j17) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(sql, "sql");
        kotlin.jvm.internal.o.g(currentThread, "currentThread");
        this.f360494a = source;
        this.f360495b = sql;
        this.f360496c = j16;
        this.f360497d = currentThread;
        this.f360498e = j17;
    }

    public final void a() {
        if (this.f360496c >= 16 || wk5.n0.y(this.f360494a, "reportSize", true) || wk5.n0.y(this.f360494a, "enterFinderConversationPage", true)) {
            ((rd5.t0) rd5.t0.f344539d).a(new q(this));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f360494a, rVar.f360494a) && kotlin.jvm.internal.o.b(this.f360495b, rVar.f360495b) && this.f360496c == rVar.f360496c && kotlin.jvm.internal.o.b(this.f360497d, rVar.f360497d) && this.f360498e == rVar.f360498e;
    }

    public int hashCode() {
        return (((((((this.f360494a.hashCode() * 31) + this.f360495b.hashCode()) * 31) + Long.hashCode(this.f360496c)) * 31) + this.f360497d.hashCode()) * 31) + Long.hashCode(this.f360498e);
    }

    public String toString() {
        return "source:" + this.f360494a + ", sql:" + this.f360495b + ", duration:" + this.f360496c + ", currentThread:" + this.f360497d + ", tableSize:" + this.f360498e;
    }
}

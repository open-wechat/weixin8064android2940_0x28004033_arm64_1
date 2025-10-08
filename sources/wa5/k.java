package wa5;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f390247a;

    /* renamed from: b, reason: collision with root package name */
    public final j f390248b;

    /* renamed from: c, reason: collision with root package name */
    public final i f390249c;

    public k(String tag, i level, j pipeline, int i16, kotlin.jvm.internal.i iVar) {
        level = (i16 & 2) != 0 ? i.f390243f : level;
        pipeline = (i16 & 4) != 0 ? a.f390228a : pipeline;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
        this.f390247a = tag;
        this.f390248b = pipeline;
        this.f390249c = level;
    }

    public final void a(di5.a lazyMsg) {
        kotlin.jvm.internal.o.g(lazyMsg, "lazyMsg");
        b(i.f390242e, lazyMsg);
    }

    public final void b(i level, di5.a lazyMsg) {
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(lazyMsg, "lazyMsg");
        if (level.compareTo(this.f390249c) >= 0) {
            ((a) this.f390248b).a(level, this.f390247a, (String) lazyMsg.invoke(), null);
        }
    }

    public final void c(i level, String msg) {
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (level.compareTo(this.f390249c) >= 0) {
            ((a) this.f390248b).a(level, this.f390247a, msg, null);
        }
    }

    public final void d(di5.a lazyMsg) {
        kotlin.jvm.internal.o.g(lazyMsg, "lazyMsg");
        b(i.f390241d, lazyMsg);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f390247a, ((k) obj).f390247a);
    }

    public int hashCode() {
        return this.f390247a.hashCode();
    }

    public String toString() {
        return "Logger(tag='" + this.f390247a + "', level=" + this.f390249c + ", pipeline=" + this.f390248b + ')';
    }
}

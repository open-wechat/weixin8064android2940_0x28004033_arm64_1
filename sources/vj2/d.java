package vj2;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f383391a;

    /* renamed from: b, reason: collision with root package name */
    public final hi3.m f383392b;

    public d(long j16, hi3.m followContext) {
        kotlin.jvm.internal.o.g(followContext, "followContext");
        this.f383391a = j16;
        this.f383392b = followContext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.record.improve.cgi.ShootComposingTemplateManager.TabCacheKey");
        d dVar = (d) obj;
        return this.f383391a == dVar.f383391a && kotlin.jvm.internal.o.b(this.f383392b, dVar.f383392b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f383391a) * 31) + this.f383392b.hashCode();
    }

    public String toString() {
        return "TabCacheKey(tabId=" + this.f383391a + ", followContext=" + this.f383392b + ')';
    }
}

package vj2;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f383395a;

    /* renamed from: b, reason: collision with root package name */
    public final hi3.m f383396b;

    public f(int i16, hi3.m followContext) {
        kotlin.jvm.internal.o.g(followContext, "followContext");
        this.f383395a = i16;
        this.f383396b = followContext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(f.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.record.improve.cgi.ShootComposingTemplateManager.TabListCacheKey");
        f fVar = (f) obj;
        return this.f383395a == fVar.f383395a && kotlin.jvm.internal.o.b(this.f383396b, fVar.f383396b);
    }

    public int hashCode() {
        return (this.f383395a * 31) + this.f383396b.hashCode();
    }
}

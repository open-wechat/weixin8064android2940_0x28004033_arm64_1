package lj5;

/* loaded from: classes14.dex */
public final class y implements gk5.j {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f298492a;

    /* renamed from: b, reason: collision with root package name */
    public final x f298493b;

    public y(k0 kotlinClassFinder, x deserializedDescriptorResolver) {
        kotlin.jvm.internal.o.g(kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.o.g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f298492a = kotlinClassFinder;
        this.f298493b = deserializedDescriptorResolver;
    }

    @Override // gk5.j
    public gk5.i a(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        x xVar = this.f298493b;
        kotlin.jvm.internal.o.g(xVar.c().f248010c, "<this>");
        q0 q0VarA = l0.a(this.f298492a, classId, rj5.g.f346667g);
        if (q0VarA == null) {
            return null;
        }
        kotlin.jvm.internal.o.b(((yi5.g) q0VarA).a(), classId);
        return xVar.g(q0VarA);
    }
}

package cj5;

/* loaded from: classes14.dex */
public final class j extends g1 {

    /* renamed from: m */
    public static final j f24303m = new j();

    /* JADX WARN: Multi-variable type inference failed */
    public static final ti5.n0 a(ti5.n0 functionDescriptor) {
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        j jVar = f24303m;
        sj5.g name = ((wi5.v) functionDescriptor).getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        if (jVar.b(name)) {
            return (ti5.n0) ak5.f.b(functionDescriptor, false, h.f24293d, 1, null);
        }
        return null;
    }

    public final boolean b(sj5.g gVar) {
        kotlin.jvm.internal.o.g(gVar, "<this>");
        return g1.f24286f.contains(gVar);
    }
}

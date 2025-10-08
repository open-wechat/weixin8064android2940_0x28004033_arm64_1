package u2;

/* loaded from: classes12.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f369085a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f369086b;

    public n0(String name, di5.p mergePolicy) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(mergePolicy, "mergePolicy");
        this.f369085a = name;
        this.f369086b = mergePolicy;
    }

    public final void a(o0 thisRef, ki5.v property, Object obj) {
        kotlin.jvm.internal.o.g(thisRef, "thisRef");
        kotlin.jvm.internal.o.g(property, "property");
        ((k) thisRef).g(this, obj);
    }

    public String toString() {
        return "SemanticsPropertyKey: " + this.f369085a;
    }

    public /* synthetic */ n0(String str, di5.p pVar, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? m0.f369084d : pVar);
    }
}

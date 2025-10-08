package dk5;

/* loaded from: classes14.dex */
public final class o extends a {

    /* renamed from: b, reason: collision with root package name */
    public final jk5.x f212253b;

    public o(jk5.c0 storageManager, di5.a getScope) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(getScope, "getScope");
        this.f212253b = ((jk5.u) storageManager).b(new n(getScope));
    }

    @Override // dk5.a
    public s i() {
        return (s) ((jk5.o) this.f212253b).invoke();
    }
}

package fm3;

/* loaded from: classes9.dex */
public final class n implements ta4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f231826a;

    public n(v vVar) {
        this.f231826a = vVar;
    }

    @Override // ta4.a
    public final int getCurrentPosition() {
        k kVar = this.f231826a.f231853c;
        if (kVar != null) {
            return (int) kVar.b();
        }
        return 0;
    }
}

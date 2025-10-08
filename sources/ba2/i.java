package ba2;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f13762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar) {
        super(0);
        this.f13762d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f13762d;
        i72.r0 r0Var = (i72.r0) nVar.f13811h.getController(i72.r0.class);
        if (r0Var != null) {
            i72.r0.S3(r0Var, "", true, false, new h(nVar), 4, null);
        }
        return oh5.f0.f319900a;
    }
}

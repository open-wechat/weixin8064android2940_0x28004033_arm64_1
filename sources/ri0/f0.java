package ri0;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f346153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j0 j0Var, b bVar) {
        super(0);
        this.f346152d = j0Var;
        this.f346153e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f346152d.f346182p;
        if (j1Var != null) {
            j1Var.y(this.f346153e);
        }
        return oh5.f0.f319900a;
    }
}

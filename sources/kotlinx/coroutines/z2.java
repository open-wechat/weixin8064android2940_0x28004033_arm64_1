package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class z2 extends kotlinx.coroutines.internal.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f293364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f293365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(kotlinx.coroutines.internal.t tVar, b3 b3Var, Object obj) {
        super(tVar);
        this.f293364d = b3Var;
        this.f293365e = obj;
    }

    @Override // kotlinx.coroutines.internal.d
    public Object i(Object obj) {
        if (this.f293364d.J() == this.f293365e) {
            return null;
        }
        return kotlinx.coroutines.internal.n.f293158a;
    }
}

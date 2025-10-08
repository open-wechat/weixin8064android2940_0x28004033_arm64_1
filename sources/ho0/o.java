package ho0;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f263568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar) {
        super(0);
        this.f263568d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        eo0.j jVar = (eo0.j) ((oh5.n) this.f263568d.f263593d).getValue();
        if (jVar == null) {
            return null;
        }
        return new ko0.m(jVar);
    }
}

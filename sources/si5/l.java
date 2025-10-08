package si5;

/* loaded from: classes14.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f356716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(0);
        this.f356716d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f356716d;
        di5.a aVar = oVar.f356722f;
        if (aVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        k kVar = (k) aVar.invoke();
        oVar.f356722f = null;
        return kVar;
    }
}

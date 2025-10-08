package w0;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f388036e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j1.u2 u2Var, di5.a aVar) {
        super(0);
        this.f388035d = u2Var;
        this.f388036e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(((Boolean) this.f388035d.getValue()).booleanValue() || ((Boolean) this.f388036e.invoke()).booleanValue());
    }
}

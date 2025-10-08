package po0;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f329185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f329186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var, di5.a aVar) {
        super(2);
        this.f329185d = c0Var;
        this.f329186e = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        c0.a(this.f329185d, (String) obj, iIntValue);
        this.f329186e.invoke();
        return oh5.f0.f319900a;
    }
}

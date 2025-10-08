package n53;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f308968d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(k kVar) {
        super(2);
        this.f308968d = kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f308968d.D(iIntValue, errMsg);
        return oh5.f0.f319900a;
    }
}

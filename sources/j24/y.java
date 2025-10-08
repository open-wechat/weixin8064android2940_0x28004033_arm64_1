package j24;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f276448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(di5.q qVar) {
        super(3);
        this.f276448d = qVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        this.f276448d.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

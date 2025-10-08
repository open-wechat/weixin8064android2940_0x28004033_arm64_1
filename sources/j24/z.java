package j24;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f276454d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.p pVar) {
        super(2);
        this.f276454d = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        this.f276454d.invoke(Integer.valueOf(iIntValue), Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

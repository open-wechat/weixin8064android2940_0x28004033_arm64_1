package kp0;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f293384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var) {
        super(2);
        this.f293384d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        r data = (r) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        f0.K(this.f293384d, iIntValue, data);
        return oh5.f0.f319900a;
    }
}

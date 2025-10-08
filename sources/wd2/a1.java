package wd2;

/* loaded from: classes2.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(x3 x3Var) {
        super(2);
        this.f390792d = x3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        x3 x3Var = this.f390792d;
        d05.e.launchUI$default(x3Var, null, null, new z0(x3Var, iIntValue, (String) obj, null), 3, null);
        return oh5.f0.f319900a;
    }
}

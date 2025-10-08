package cc2;

/* loaded from: classes.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f22708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(p8 p8Var, x4 x4Var, us4.n nVar) {
        super(2);
        this.f22707d = p8Var;
        this.f22708e = x4Var;
        this.f22709f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y62.l9 l9Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = this.f22707d.f22515a;
        StringBuilder sb6 = new StringBuilder("modifyAnchorStatusFlag: succ=");
        sb6.append(zBooleanValue);
        sb6.append(", isAnchorLiving=");
        x4 x4Var = this.f22708e;
        sb6.append(x4Var.k());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (zBooleanValue && (l9Var = (y62.l9) x4Var.f209953a.e(y62.l9.class)) != null) {
            l9Var.P3();
        }
        this.f22709f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

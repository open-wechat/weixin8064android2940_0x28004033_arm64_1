package cc2;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f22076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22077f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p8 p8Var, d dVar, us4.n nVar) {
        super(2);
        this.f22075d = p8Var;
        this.f22076e = dVar;
        this.f22077f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y62.l9 l9Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = this.f22075d.f22515a;
        StringBuilder sb6 = new StringBuilder("modifyAnchorStatusFlag: succ=");
        sb6.append(zBooleanValue);
        sb6.append(", isAnchorLiving=");
        d dVar = this.f22076e;
        sb6.append(dVar.k());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (zBooleanValue && dVar.k() && (l9Var = (y62.l9) dVar.f209953a.e(y62.l9.class)) != null) {
            l9Var.P3();
        }
        this.f22077f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

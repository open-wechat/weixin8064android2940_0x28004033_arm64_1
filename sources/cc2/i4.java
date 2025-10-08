package cc2;

/* loaded from: classes.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(p8 p8Var, boolean z16, us4.n nVar) {
        super(2);
        this.f22313d = p8Var;
        this.f22314e = z16;
        this.f22315f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f22313d.f22515a, "check: " + this.f22314e + ", succ: " + zBooleanValue, null);
        this.f22315f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

package cc2;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p8 p8Var, boolean z16, us4.n nVar) {
        super(2);
        this.f22343d = p8Var;
        this.f22344e = z16;
        this.f22345f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f22343d.f22515a, "check: " + this.f22344e + ", succ: " + zBooleanValue, null);
        this.f22345f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

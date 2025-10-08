package rg2;

/* loaded from: classes9.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f345740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f345741f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(z1 z1Var, long j16, boolean z16) {
        super(1);
        this.f345739d = z1Var;
        this.f345740e = j16;
        this.f345741f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f345739d.f345877h = false;
        qh2.o.f337059a.e(4, System.currentTimeMillis() - this.f345740e, this.f345741f);
        return oh5.f0.f319900a;
    }
}

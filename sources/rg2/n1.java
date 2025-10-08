package rg2;

/* loaded from: classes9.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f345757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f345758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(z1 z1Var, long j16, boolean z16) {
        super(1);
        this.f345756d = z1Var;
        this.f345757e = j16;
        this.f345758f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f345756d.f345879i = false;
        qh2.o.f337059a.e(3, System.currentTimeMillis() - this.f345757e, this.f345758f);
        return oh5.f0.f319900a;
    }
}

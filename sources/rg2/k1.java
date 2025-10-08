package rg2;

/* loaded from: classes9.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f345729f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f345730g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(z1 z1Var, int i16, long j16, boolean z16) {
        super(1);
        this.f345727d = z1Var;
        this.f345728e = i16;
        this.f345729f = j16;
        this.f345730g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f345727d.f345879i = false;
        qh2.o.f337059a.e(this.f345728e, System.currentTimeMillis() - this.f345729f, this.f345730g);
        return oh5.f0.f319900a;
    }
}

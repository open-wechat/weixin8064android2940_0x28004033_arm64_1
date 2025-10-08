package sg1;

/* loaded from: classes10.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f355862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f355863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f355864f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(int i16, x0 x0Var, long j16) {
        super(1);
        this.f355862d = i16;
        this.f355863e = x0Var;
        this.f355864f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (this.f355862d == 7817) {
            i0.f355844k = "";
        }
        com.tencent.wechat.aff.migration.g gVar = this.f355863e.f355973b;
        if (gVar != null) {
            gVar.N(this.f355864f, 3, -1, "Coroutine Scope cancelled", new byte[0]);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }
}

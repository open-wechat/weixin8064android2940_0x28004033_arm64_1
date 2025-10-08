package sg1;

/* loaded from: classes10.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f355950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355951e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(x0 x0Var, long j16) {
        super(1);
        this.f355950d = x0Var;
        this.f355951e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.wechat.aff.migration.g gVar = this.f355950d.f355973b;
        if (gVar != null) {
            gVar.W(this.f355951e, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }
}

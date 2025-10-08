package y62;

/* loaded from: classes9.dex */
public final class mp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.h f431278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f431279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp(er erVar, qb2.h hVar, String str) {
        super(0);
        this.f431277d = erVar;
        this.f431278e = hVar;
        this.f431279f = str;
    }

    @Override // di5.a
    public Object invoke() {
        er erVar = this.f431277d;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = erVar.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            ld2.u.o(k0Var, null, null, new lp(erVar, this.f431278e, this.f431279f, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

package y62;

import wq4.pp2;

/* loaded from: classes9.dex */
public final class cr extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ er f430395b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(er erVar, Class cls) {
        super(cls);
        this.f430395b = erVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        pp2 result = (pp2) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        String str = er.V;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "onPollingSuccess", null);
        er erVar = this.f430395b;
        ((zd2.v0) erVar.business(zd2.v0.class)).Y2 = true;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = erVar.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            ld2.u.o(k0Var, kotlinx.coroutines.p1.f293216c, null, new br(erVar, result, null), 2, null);
        }
    }
}

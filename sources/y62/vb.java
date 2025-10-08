package y62;

/* loaded from: classes3.dex */
public final class vb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ xb f431974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(xb xbVar) {
        super(0);
        this.f431974d = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.plugin.d5 d5Var;
        xb xbVar = this.f431974d;
        ((zd2.v0) xbVar.business(zd2.v0.class)).f444204q2 = false;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = xbVar.f208501e;
        if (kcVar != null && (d5Var = (com.tencent.mm.plugin.finder.live.plugin.d5) kcVar.getPlugin(com.tencent.mm.plugin.finder.live.plugin.d5.class)) != null) {
            com.tencent.mm.plugin.finder.live.view.kc kcVar2 = xbVar.f208501e;
            d5Var.t1(kcVar2 instanceof aj0.c ? (aj0.c) kcVar2 : null);
        }
        return oh5.f0.f319900a;
    }
}

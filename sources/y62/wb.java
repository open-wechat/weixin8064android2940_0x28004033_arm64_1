package y62;

/* loaded from: classes3.dex */
public final class wb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ xb f432059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(xb xbVar) {
        super(0);
        this.f432059d = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.plugin.s3 s3Var;
        zk2.d dVar;
        xb xbVar = this.f432059d;
        ((zd2.v0) xbVar.business(zd2.v0.class)).f444204q2 = false;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = xbVar.f208501e;
        if (kcVar != null && (s3Var = (com.tencent.mm.plugin.finder.live.plugin.s3) kcVar.getPlugin(com.tencent.mm.plugin.finder.live.plugin.s3.class)) != null && (dVar = s3Var.f108211x) != null) {
            dVar.r();
        }
        return oh5.f0.f319900a;
    }
}

package gv;

import io.flutter.embedding.engine.plugins.FlutterPlugin;

/* loaded from: classes8.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z1 f256355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(z1 z1Var) {
        super(0);
        this.f256355d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        z1 z1Var = this.f256355d;
        z1.aa(z1Var);
        ((lk0.c0) ((lk0.i) bv4.n0.c(lk0.i.class))).da("MagicBrandService", z1Var.fa());
        ((lk0.c0) ((lk0.i) bv4.n0.c(lk0.i.class))).da("MagicAdBrandService", z1Var.da());
        if (((ou.d1) ((ey.n) bv4.n0.c(ey.n.class))).Sa()) {
            lk0.i iVar = (lk0.i) bv4.n0.c(lk0.i.class);
            FlutterPlugin flutterPlugin = (FlutterPlugin) ((oh5.n) z1Var.f256362h).getValue();
            kotlin.jvm.internal.o.e(flutterPlugin, "null cannot be cast to non-null type com.tencent.mm.magicbrush.plugin.flutter.IMagicSclHandler");
            ((lk0.c0) iVar).da("MagicEcsTimelineSubscribe", (lk0.j) flutterPlugin);
        }
        return (lk0.i) bv4.n0.c(lk0.i.class);
    }
}

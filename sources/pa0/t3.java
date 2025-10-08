package pa0;

/* loaded from: classes9.dex */
public final class t3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f326078d;

    public t3(a4 a4Var) {
        this.f326078d = a4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        kotlin.jvm.internal.o.d(aVar);
        a4 a4Var = this.f326078d;
        a4Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new y3(aVar));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRedDotFeatureService", "handleTingSquareRedDot path: " + aVar.f99561e + ", result: " + aVar, null);
        a4.aa(a4Var, aVar);
    }
}

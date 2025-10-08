package s72;

/* loaded from: classes3.dex */
public final class j implements ia2.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f353021a;

    public j(k kVar) {
        this.f353021a = kVar;
    }

    @Override // ia2.f
    public void onAnimationEnd() {
        k kVar = this.f353021a;
        kotlinx.coroutines.x0 x0Var = kVar.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new h(kVar, null), 3, null);
        }
    }

    @Override // ia2.f
    public void onAnimationStart() {
        k kVar = this.f353021a;
        com.tencent.mm.sdk.platformtools.m2.j(kVar.f353049e, "onAnimationStart status:" + kVar.f353057p, null);
        kotlinx.coroutines.x0 x0Var = kVar.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new i(kVar, null), 3, null);
        }
    }
}

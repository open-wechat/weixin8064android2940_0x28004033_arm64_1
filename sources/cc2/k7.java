package cc2;

/* loaded from: classes.dex */
public final class k7 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f22388a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p8 f22389b;

    public k7(e8 e8Var, p8 p8Var) {
        this.f22388a = e8Var;
        this.f22389b = p8Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        this.f22388a.f22206g = null;
        dc2.e eVar = this.f22389b.f22529h;
        if (eVar != null) {
            eVar.d();
        }
    }
}

package cc2;

/* loaded from: classes.dex */
public final class g7 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f22276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p8 f22277b;

    public g7(e8 e8Var, p8 p8Var) {
        this.f22276a = e8Var;
        this.f22277b = p8Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        this.f22276a.f22204e = null;
        dc2.e eVar = this.f22277b.f22529h;
        if (eVar != null) {
            eVar.d();
        }
    }
}

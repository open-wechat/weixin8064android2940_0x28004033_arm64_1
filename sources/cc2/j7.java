package cc2;

/* loaded from: classes.dex */
public final class j7 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f22362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p8 f22363b;

    public j7(e8 e8Var, p8 p8Var) {
        this.f22362a = e8Var;
        this.f22363b = p8Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        this.f22362a.f22205f = null;
        dc2.e eVar = this.f22363b.f22529h;
        if (eVar != null) {
            eVar.d();
        }
    }
}

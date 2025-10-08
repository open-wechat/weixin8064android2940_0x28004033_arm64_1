package cc2;

/* loaded from: classes.dex */
public final class i8 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22339a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l8 f22340b;

    public i8(p8 p8Var, l8 l8Var) {
        this.f22339a = p8Var;
        this.f22340b = l8Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        p8 p8Var = this.f22339a;
        aj0.c cVar = p8Var.f22523e;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.V2, null, 2, null);
        }
        this.f22340b.f22424d = null;
        dc2.e eVar = p8Var.f22529h;
        if (eVar != null) {
            eVar.d();
        }
    }
}

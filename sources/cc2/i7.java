package cc2;

/* loaded from: classes.dex */
public final class i7 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22338e;

    public i7(e8 e8Var, p8 p8Var) {
        this.f22337d = e8Var;
        this.f22338e = p8Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        this.f22337d.f22203d = null;
        dc2.e eVar = this.f22338e.f22529h;
        if (eVar != null) {
            eVar.d();
        }
    }
}

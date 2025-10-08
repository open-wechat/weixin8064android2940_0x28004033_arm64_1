package y62;

/* loaded from: classes.dex */
public final class o4 implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f431391a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u4 f431392b;

    public o4(di5.a aVar, u4 u4Var) {
        this.f431391a = aVar;
        this.f431392b = u4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        di5.a aVar = this.f431391a;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f431392b.f431881m = null;
    }
}

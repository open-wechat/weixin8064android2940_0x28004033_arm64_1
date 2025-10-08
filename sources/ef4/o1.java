package ef4;

/* loaded from: classes.dex */
public final class o1 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a */
    public final /* synthetic */ p1 f221044a;

    public o1(p1 p1Var) {
        this.f221044a = p1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        p1 p1Var = this.f221044a;
        af4.g gVar = p1Var.f221061d;
        if (gVar != null) {
            gVar.a(p1Var);
        }
    }
}

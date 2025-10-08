package ef4;

/* loaded from: classes.dex */
public final class n1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ p1 f221038a;

    public n1(p1 p1Var) {
        this.f221038a = p1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f221038a.f221059b;
        if (o3Var != null) {
            o3Var.z();
        } else {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
    }
}

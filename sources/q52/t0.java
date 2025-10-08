package q52;

/* loaded from: classes6.dex */
public final class t0 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f333277a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f333278b;

    public t0(com.tencent.mm.ui.widget.picker.b0 b0Var, u0 u0Var) {
        this.f333277a = b0Var;
        this.f333278b = u0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f333277a;
        b0Var.d();
        if (z16) {
            int iB = b0Var.b();
            u0 u0Var = this.f333278b;
            u0Var.f333291j = iB;
            u0Var.d();
            u0Var.f333298q = u0Var.b();
            di5.l lVar = u0Var.f333293l;
            if (lVar != null) {
                lVar.invoke(u0Var.f333298q);
            }
        }
    }
}

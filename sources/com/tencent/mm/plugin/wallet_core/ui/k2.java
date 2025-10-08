package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class k2 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f170338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f170339b;

    public k2(l2 l2Var, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f170339b = l2Var;
        this.f170338a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f170338a;
        if (z16) {
            l2 l2Var = this.f170339b;
            l2Var.f170366d.G.setText((String) obj);
            l2Var.f170366d.R1 = b0Var.b();
            l2Var.f170366d.L6();
        }
        b0Var.d();
    }
}

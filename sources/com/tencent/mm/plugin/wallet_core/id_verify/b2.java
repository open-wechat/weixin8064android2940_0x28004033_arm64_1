package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class b2 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f169322a;

    /* renamed from: b */
    public final /* synthetic */ c2 f169323b;

    public b2(c2 c2Var, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f169323b = c2Var;
        this.f169322a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f169322a;
        if (z16) {
            this.f169323b.f169328d.B.f169454u.setValue(Integer.valueOf(b0Var.b()));
        }
        b0Var.d();
    }
}

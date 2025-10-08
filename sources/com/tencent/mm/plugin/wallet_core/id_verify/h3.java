package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class h3 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f169369a;

    /* renamed from: b */
    public final /* synthetic */ i3 f169370b;

    public h3(i3 i3Var, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f169370b = i3Var;
        this.f169369a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        if (z16) {
            this.f169370b.f169374d.B.f169441e.setValue((String) obj);
        }
        this.f169369a.d();
    }
}

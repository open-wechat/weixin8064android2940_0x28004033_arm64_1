package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes.dex */
public class b0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.t1 f148319a;

    public b0(c0 c0Var, com.tencent.mm.ui.widget.dialog.t1 t1Var) {
        this.f148319a = t1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemindCollectionDialog", "onDialogClick() bOk:%s", Boolean.valueOf(z16));
        com.tencent.mm.ui.widget.dialog.t1 t1Var = this.f148319a;
        if (t1Var != null) {
            t1Var.a(z16, str);
        }
    }
}

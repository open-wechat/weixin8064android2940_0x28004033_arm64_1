package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class n implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ String f148521a;

    /* renamed from: b */
    public final /* synthetic */ PersonalPayRemittanceUI f148522b;

    public n(PersonalPayRemittanceUI personalPayRemittanceUI, String str) {
        this.f148522b = personalPayRemittanceUI;
        this.f148521a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "click error dialog", null);
        com.tencent.mm.ui.u2 u2Var = com.tencent.mm.ui.u2.FAIL;
        int i16 = PersonalPayRemittanceUI.f147781u;
        this.f148522b.M6(u2Var, this.f148521a);
    }
}

package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes7.dex */
public final class jc implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pc f121723a;

    public jc(pc pcVar) {
        this.f121723a = pcVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectCoverHelper", "ITEM_ID_CLEAR_PHOTO bOk\uff1a" + z16, null);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectCoverHelper", "ITEM_ID_CLEAR_PHOTO \u53d6\u6d88", null);
            return;
        }
        pc pcVar = this.f121723a;
        pcVar.d();
        oc ocVar = new oc(pcVar);
        sf2.w5 w5Var = pcVar.f121921c;
        w5Var.getClass();
        d05.e.launch$default(w5Var, null, null, new sf2.t5(w5Var, ocVar, null), 3, null);
    }
}

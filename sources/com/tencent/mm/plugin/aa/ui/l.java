package com.tencent.mm.plugin.aa.ui;

import android.content.Context;

/* loaded from: classes7.dex */
public class l implements com.tencent.mm.ui.tools.j4 {

    /* renamed from: a */
    public final /* synthetic */ AAImagPreviewUI f68516a;

    public l(AAImagPreviewUI aAImagPreviewUI) {
        this.f68516a = aAImagPreviewUI;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f68516a, 1, false);
        i1Var.f198461i = new j(this);
        i1Var.f198469q = new k(this);
        i1Var.u();
    }
}

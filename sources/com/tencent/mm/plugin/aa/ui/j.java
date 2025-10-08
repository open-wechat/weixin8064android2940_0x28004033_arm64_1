package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class j implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f68495d;

    public j(l lVar) {
        this.f68495d = lVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.a(1, R.string.gai);
        l lVar = this.f68495d;
        AAImagPreviewUI aAImagPreviewUI = lVar.f68516a;
        if (aAImagPreviewUI.f68251f == 1) {
            g4Var.d(2, aAImagPreviewUI.getContext().getResources().getColor(R.color.f35373ac), lVar.f68516a.getString(R.string.g_y));
        }
    }
}

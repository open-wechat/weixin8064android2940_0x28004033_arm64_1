package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;

/* loaded from: classes9.dex */
public class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PreviewHdHeadImg f152055d;

    public u2(PreviewHdHeadImg previewHdHeadImg) {
        this.f152055d = previewHdHeadImg;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = PreviewHdHeadImg.f150786m;
        PreviewHdHeadImg previewHdHeadImg = this.f152055d;
        previewHdHeadImg.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) previewHdHeadImg, 1, false);
        i1Var.f198461i = new v2(previewHdHeadImg);
        i1Var.f198469q = new w2(previewHdHeadImg);
        i1Var.u();
    }
}

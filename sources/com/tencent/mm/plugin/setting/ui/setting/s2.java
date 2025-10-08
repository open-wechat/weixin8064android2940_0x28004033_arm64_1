package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes9.dex */
public class s2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PreviewHdHeadImg f151996d;

    public s2(PreviewHdHeadImg previewHdHeadImg) {
        this.f151996d = previewHdHeadImg;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = PreviewHdHeadImg.f150786m;
        PreviewHdHeadImg previewHdHeadImg = this.f151996d;
        previewHdHeadImg.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) previewHdHeadImg, 1, false);
        i1Var.f198461i = new v2(previewHdHeadImg);
        i1Var.f198469q = new w2(previewHdHeadImg);
        i1Var.u();
        return true;
    }
}

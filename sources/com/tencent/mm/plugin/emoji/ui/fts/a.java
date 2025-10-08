package com.tencent.mm.plugin.emoji.ui.fts;

import bv4.n0;
import com.tencent.mm.ui.widget.dialog.y0;
import sb0.w2;
import tb0.z0;

/* loaded from: classes10.dex */
public class a implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEmojiDetailPageUI f92581d;

    public a(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92581d = fTSEmojiDetailPageUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        z0 z0Var = (z0) n0.c(z0.class);
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92581d;
        ((w2) z0Var).aa(fTSEmojiDetailPageUI.f92575v, fTSEmojiDetailPageUI.f92576w, fTSEmojiDetailPageUI.f92578y, 6, 0, 0, fTSEmojiDetailPageUI.f92577x);
        fTSEmojiDetailPageUI.f92568o = null;
    }
}

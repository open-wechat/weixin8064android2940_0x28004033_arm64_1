package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;
import tw4.o4;

/* loaded from: classes3.dex */
public final class r3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultUI f150281d;

    public r3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150281d = scanTranslationResultUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        ScanTranslationResultUI scanTranslationResultUI = this.f150281d;
        g4Var.g(32769, scanTranslationResultUI.getString(R.string.lwe), R.raw.translate_off_regular);
        g4Var.g(32770, scanTranslationResultUI.getString(R.string.lwf), R.raw.language_transfer_regular);
        g4Var.g(32771, scanTranslationResultUI.getString(R.string.lwh), R.raw.icons_outlined_feedback_error);
        g4Var.g(32772, scanTranslationResultUI.getString(R.string.lwi), R.raw.icons_outlined_download);
    }
}

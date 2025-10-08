package com.tencent.mm.plugin.scanner.ui;

/* loaded from: classes3.dex */
public class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TranslationResultUI f150459d;

    public z3(TranslationResultUI translationResultUI) {
        this.f150459d = translationResultUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TranslationResultUI translationResultUI = this.f150459d;
        translationResultUI.f150145o = com.tencent.mm.sdk.platformtools.x.F(translationResultUI.f150144n.field_resultFile, null);
        if (translationResultUI.f150145o != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new y3(this));
        }
    }
}

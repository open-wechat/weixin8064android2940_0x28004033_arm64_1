package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f1 f174374d;

    public e1(f1 f1Var) {
        this.f174374d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f174374d;
        FTSEditTextView ftsEditText = f1Var.f174389e.f174232o4.getFtsEditText();
        FTSBaseWebViewUI fTSBaseWebViewUI = f1Var.f174389e;
        ftsEditText.o(fTSBaseWebViewUI.f174232o4.getFtsEditText().getRecommendSearchHint(), null, q35.n.SetText, false, false);
        fTSBaseWebViewUI.f174232o4.getFtsEditText().d();
        fTSBaseWebViewUI.f174232o4.getFtsEditText().h();
    }
}

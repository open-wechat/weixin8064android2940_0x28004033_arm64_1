package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class a4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b4 f174317d;

    public a4(b4 b4Var) {
        this.f174317d = b4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f174317d;
        FTSEditTextView ftsEditText = b4Var.f174349e.f174277o4.getFtsEditText();
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = b4Var.f174349e;
        ftsEditText.o(fTSWeAppBaseWebViewUI.f174277o4.getFtsEditText().getRecommendSearchHint(), null, q35.n.SetText, false, false);
        fTSWeAppBaseWebViewUI.f174277o4.getFtsEditText().d();
        fTSWeAppBaseWebViewUI.f174277o4.getFtsEditText().h();
    }
}

package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174633d;

    public v(BaseSOSWebViewUI baseSOSWebViewUI) {
        this.f174633d = baseSOSWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174633d;
        int visibility = baseSOSWebViewUI.f174193s4.getSearchBarCancelTextContainer().getVisibility();
        View searchBarCancelTextContainer = baseSOSWebViewUI.f174193s4.getSearchBarCancelTextContainer();
        searchBarCancelTextContainer.postDelayed(new a0(baseSOSWebViewUI, visibility, searchBarCancelTextContainer), 0L);
    }
}

package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174315d;

    public a2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174315d = fTSSOSHomeWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174315d;
        View view = fTSSOSHomeWebViewUI.f174191q4;
        if (view != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            View cancelTextView = fTSSOSHomeWebViewUI.f174193s4.getCancelTextView();
            View searchBarCancelTextContainer = fTSSOSHomeWebViewUI.f174193s4.getSearchBarCancelTextContainer();
            if (cancelTextView.getWidth() == 0 || searchBarCancelTextContainer.getWidth() == 0 || cancelTextView.getVisibility() != 0 || searchBarCancelTextContainer.getVisibility() != 0) {
                layoutParams.rightMargin = (int) fTSSOSHomeWebViewUI.getResources().getDimension(R.dimen.f36543dn);
            } else {
                layoutParams.rightMargin = Math.max(Math.max((int) fTSSOSHomeWebViewUI.getResources().getDimension(R.dimen.f36543dn), searchBarCancelTextContainer.getWidth()), cancelTextView.getWidth());
            }
            layoutParams.leftMargin = (int) fTSSOSHomeWebViewUI.getResources().getDimension(R.dimen.f36506cn);
            fTSSOSHomeWebViewUI.f174191q4.setLayoutParams(layoutParams);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "searchInputBackground right Margin is 8A = %d, cancelTextView.getWidth() = %d,%d, CancelTextContainer() = %d,%d", Integer.valueOf((int) fTSSOSHomeWebViewUI.getResources().getDimension(R.dimen.f36543dn)), Integer.valueOf(cancelTextView.getWidth()), Integer.valueOf(cancelTextView.getVisibility()), Integer.valueOf(searchBarCancelTextContainer.getWidth()), Integer.valueOf(searchBarCancelTextContainer.getVisibility()));
        }
    }
}

package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes13.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174444d;

    public j2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174444d = fTSSOSHomeWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174444d;
        String str = fTSSOSHomeWebViewUI.f174290r3;
        String str2 = fTSSOSHomeWebViewUI.f174245a5;
        int i16 = fTSSOSHomeWebViewUI.K3;
        String string = (fTSSOSHomeWebViewUI.f174193s4.getClearBtn() == null || fTSSOSHomeWebViewUI.f174193s4.getClearBtn().getVisibility() != 0) ? "" : "1";
        ImageView imageView = fTSSOSHomeWebViewUI.f174198x4;
        if (imageView != null && imageView.getVisibility() == 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(x8.K0(string) ? "" : "#");
            sb6.append("2");
            string = sb6.toString();
        }
        if (fTSSOSHomeWebViewUI.f174193s4.getSearchDone() != null && fTSSOSHomeWebViewUI.f174193s4.getSearchDone().getVisibility() == 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(x8.K0(string) ? "" : "#");
            sb7.append("3");
            string = sb7.toString();
        }
        TextView textView = fTSSOSHomeWebViewUI.L4;
        if (textView != null && textView.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "getFeatureInfo, show hide searchtitle.", null);
        } else if (fTSSOSHomeWebViewUI.f174193s4.getSearchBarCancelTextContainer() != null && fTSSOSHomeWebViewUI.f174193s4.getSearchBarCancelTextContainer().getVisibility() == 0 && fTSSOSHomeWebViewUI.f174193s4.getCancelTextView() != null && fTSSOSHomeWebViewUI.f174193s4.getCancelTextView().getVisibility() == 0) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(string);
            sb8.append(x8.K0(string) ? "" : "#");
            sb8.append(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
            string = sb8.toString();
        }
        BaseSOSWebViewUI.L9(str, str2, "", 2, i16, 1, string, 0L, "");
    }
}

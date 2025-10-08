package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174390d;

    public f2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174390d = fTSSOSHomeWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174390d;
        if (x8.K0(fTSSOSHomeWebViewUI.O3)) {
            fTSSOSHomeWebViewUI.f174203b4.put("query", fTSSOSHomeWebViewUI.N9());
        } else {
            fTSSOSHomeWebViewUI.f174203b4.put("query", fTSSOSHomeWebViewUI.O3);
        }
        fTSSOSHomeWebViewUI.f174203b4.put("exittype", "5");
        fTSSOSHomeWebViewUI.V9();
        fTSSOSHomeWebViewUI.x9();
        fTSSOSHomeWebViewUI.la(PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

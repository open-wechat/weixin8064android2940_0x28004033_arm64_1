package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174432d;

    public i2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174432d = fTSSOSHomeWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FTSSOSHomeWebViewUI.f174244y5;
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174432d;
        if (fTSSOSHomeWebViewUI.f173762g3 == -3) {
            fTSSOSHomeWebViewUI.hideVKB();
            fTSSOSHomeWebViewUI.T4.postDelayed(new h2(this), 300L);
        } else {
            FTSSOSHomeWebViewUI.ea(fTSSOSHomeWebViewUI);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

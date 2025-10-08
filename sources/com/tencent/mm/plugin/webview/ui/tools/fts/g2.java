package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import com.tencent.mm.plugin.websearch.widget.SOSEditTextView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174405d;

    public g2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174405d = fTSSOSHomeWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174405d;
        if (fTSSOSHomeWebViewUI.C4) {
            ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        SOSEditTextView sOSEditTextView = fTSSOSHomeWebViewUI.f174193s4;
        if (sOSEditTextView != null) {
            sOSEditTextView.m();
            fTSSOSHomeWebViewUI.f174193s4.r();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

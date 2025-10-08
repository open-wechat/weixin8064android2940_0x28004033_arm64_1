package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174659d;

    public x1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174659d = fTSSOSHomeWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FTSSOSHomeWebViewUI.f174244y5;
        this.f174659d.ja();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

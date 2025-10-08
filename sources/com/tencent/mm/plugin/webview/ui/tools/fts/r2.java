package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FTSSOSMoreWebViewUI f174578d;

    public r2(FTSSOSMoreWebViewUI fTSSOSMoreWebViewUI) {
        this.f174578d = fTSSOSMoreWebViewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FTSSOSMoreWebViewUI fTSSOSMoreWebViewUI = this.f174578d;
        fTSSOSMoreWebViewUI.f174193s4.d();
        fTSSOSMoreWebViewUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}

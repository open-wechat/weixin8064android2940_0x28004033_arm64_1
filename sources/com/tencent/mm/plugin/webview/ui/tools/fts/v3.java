package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class v3 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174642d;

    public v3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI) {
        this.f174642d = fTSWeAppBaseWebViewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = this.f174642d;
        fTSWeAppBaseWebViewUI.hideVKB();
        fTSWeAppBaseWebViewUI.x9();
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}

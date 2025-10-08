package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class x implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174654d;

    public x(BaseSOSWebViewUI baseSOSWebViewUI) {
        this.f174654d = baseSOSWebViewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174654d;
        baseSOSWebViewUI.f174193s4.getEditText().clearFocus();
        baseSOSWebViewUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}

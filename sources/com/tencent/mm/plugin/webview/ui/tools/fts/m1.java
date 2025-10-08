package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class m1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f174500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174501e;

    public m1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI, View view) {
        this.f174501e = fTSSOSHomeWebViewUI;
        this.f174500d = view;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        gt4.j jVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f174501e.x9();
        q2 q2Var = this.f174501e.X4;
        if (q2Var != null && (jVar = q2Var.f255857e) != null) {
            jVar.sendMessage(Message.obtain(q2Var.f255857e, 15, motionEvent));
        }
        boolean zOnTouchEvent = this.f174500d.onTouchEvent(motionEvent);
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}

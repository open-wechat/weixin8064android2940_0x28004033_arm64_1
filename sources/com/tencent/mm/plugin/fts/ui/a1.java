package com.tencent.mm.plugin.fts.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129692d;

    public a1(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129692d = fTSBaseVoiceSearchUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129692d;
        fTSBaseVoiceSearchUI.U.a();
        fTSBaseVoiceSearchUI.hideVKB();
        fTSBaseVoiceSearchUI.getClass();
        boolean z16 = !fTSBaseVoiceSearchUI.f129621x0;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}

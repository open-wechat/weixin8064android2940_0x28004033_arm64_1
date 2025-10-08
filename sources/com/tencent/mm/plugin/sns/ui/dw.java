package com.tencent.mm.plugin.sns.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class dw implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUI f158437d;

    public dw(SnsWsFoldDetailUI snsWsFoldDetailUI) {
        this.f158437d = snsWsFoldDetailUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int actionMasked = motionEvent.getActionMasked();
        SnsWsFoldDetailUI snsWsFoldDetailUI = this.f158437d;
        if (actionMasked == 0) {
            int i16 = SnsWsFoldDetailUI.E;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            l1 l1Var = snsWsFoldDetailUI.f157902i;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            l1Var.g();
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            l1 l1Var2 = snsWsFoldDetailUI.f157902i;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            l1Var2.f159699n.d();
        } else if (actionMasked == 1) {
            snsWsFoldDetailUI.d1();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$3");
        return false;
    }
}

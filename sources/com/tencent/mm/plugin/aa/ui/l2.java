package com.tencent.mm.plugin.aa.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68518d;

    public l2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        this.f68518d = launchAAByPersonAmountSelectUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68518d;
        boolean z16 = launchAAByPersonAmountSelectUI.f68306q;
        if (!z16) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (z16) {
            launchAAByPersonAmountSelectUI.f68302m.setTextColor(launchAAByPersonAmountSelectUI.getResources().getColor(R.color.vo));
        } else {
            launchAAByPersonAmountSelectUI.a7();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}

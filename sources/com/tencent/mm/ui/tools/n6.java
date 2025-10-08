package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n6 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ PressImageView f197299d;

    public n6(PressImageView pressImageView) {
        this.f197299d = pressImageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/PressImageView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        PressImageView pressImageView = this.f197299d;
        if (action == 0) {
            view.setPressed(true);
            view.invalidate();
            pressImageView.f196896d.removeCallbacks(pressImageView.f196897e);
        } else if (action == 1 || action == 3) {
            pressImageView.f196896d.post(pressImageView.f196897e);
        }
        boolean z16 = (pressImageView.isClickable() || pressImageView.isLongClickable()) ? false : true;
        ie0.a.i(z16, this, "com/tencent/mm/ui/tools/PressImageView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}

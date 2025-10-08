package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class w5 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MaskImageButton f197486d;

    public w5(MaskImageButton maskImageButton) {
        this.f197486d = maskImageButton;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/MaskImageButton$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        MaskImageButton maskImageButton = this.f197486d;
        if (action == 0) {
            view.setPressed(true);
            view.invalidate();
            maskImageButton.f196863f.removeCallbacks(maskImageButton.f196864g);
        } else if (action == 1 || action == 3) {
            maskImageButton.f196863f.post(maskImageButton.f196864g);
        }
        boolean z16 = (maskImageButton.isClickable() || maskImageButton.isLongClickable()) ? false : true;
        ie0.a.i(z16, this, "com/tencent/mm/ui/tools/MaskImageButton$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}

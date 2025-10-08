package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class j6 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ PressAlphaImageView f197179d;

    public j6(PressAlphaImageView pressAlphaImageView) {
        this.f197179d = pressAlphaImageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/PressAlphaImageView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        PressAlphaImageView pressAlphaImageView = this.f197179d;
        if (action == 0) {
            float f16 = pressAlphaImageView.f196895r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(f16));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/tools/PressAlphaImageView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/tools/PressAlphaImageView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else if (action == 1 || action == 3) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/tools/PressAlphaImageView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/tools/PressAlphaImageView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        boolean z16 = (pressAlphaImageView.isClickable() || pressAlphaImageView.isLongClickable()) ? false : true;
        ie0.a.i(z16, this, "com/tencent/mm/ui/tools/PressAlphaImageView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}

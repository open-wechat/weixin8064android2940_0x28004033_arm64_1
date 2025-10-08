package com.tencent.mm.ui.tools;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f197041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f197042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Float f197043f;

    public b4(int i16, int i17, Float f16) {
        this.f197041d = i16;
        this.f197042e = i17;
        this.f197043f = f16;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/LinkPressedUtil$setPressedBGSelector$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        boolean z16 = false;
        if (action == 0) {
            if (view != null) {
                view.setBackgroundColor(com.tencent.mm.sdk.platformtools.a3.a(this.f197042e));
            }
            Float f16 = this.f197043f;
            if (f16 != null) {
                f16.floatValue();
                double dDoubleValue = Double.valueOf(f16.floatValue()).doubleValue();
                Float f17 = (dDoubleValue > 0.0d ? 1 : (dDoubleValue == 0.0d ? 0 : -1)) >= 0 && (dDoubleValue > 1.0d ? 1 : (dDoubleValue == 1.0d ? 0 : -1)) <= 0 ? f16 : null;
                if (f17 != null) {
                    f17.floatValue();
                    if (view != null) {
                        float fFloatValue = f16.floatValue();
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(Float.valueOf(fFloatValue));
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/tools/LinkPressedUtil", "press", "(Landroid/view/View;ILjava/lang/Float;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                        ie0.a.f(view, "com/tencent/mm/ui/tools/LinkPressedUtil", "press", "(Landroid/view/View;ILjava/lang/Float;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                }
            }
        } else if (action == 1 || action == 3) {
            if (view != null) {
                view.setBackgroundColor(com.tencent.mm.sdk.platformtools.a3.a(this.f197041d));
            }
            if (view != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/tools/LinkPressedUtil", "depress", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/ui/tools/LinkPressedUtil", "depress", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        if (!view.isClickable() && !view.isLongClickable()) {
            z16 = true;
        }
        ie0.a.i(z16, this, "com/tencent/mm/ui/tools/LinkPressedUtil$setPressedBGSelector$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}

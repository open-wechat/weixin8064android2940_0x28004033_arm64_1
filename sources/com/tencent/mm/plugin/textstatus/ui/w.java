package com.tencent.mm.plugin.textstatus.ui;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongTextView f164409d;

    public w(LongTextView longTextView) {
        this.f164409d = longTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector mGestureDetector = this.f164409d.getMGestureDetector();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(mGestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = mGestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(mGestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$2$1$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}

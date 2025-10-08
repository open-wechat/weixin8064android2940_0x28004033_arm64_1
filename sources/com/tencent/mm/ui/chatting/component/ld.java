package com.tencent.mm.ui.chatting.component;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ld implements GestureDetector.OnDoubleTapListener {

    /* renamed from: d */
    public final /* synthetic */ LoadableTextView f187738d;

    public ld(LoadableTextView loadableTextView) {
        this.f187738d = loadableTextView;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/LoadableTextView$gestureDetector$2$1", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/component/LoadableTextView$gestureDetector$2$1", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        LoadableTextView loadableTextView = this.f187738d;
        di5.p pVar = loadableTextView.f186925i;
        if (pVar != null) {
            return ((Boolean) pVar.invoke(loadableTextView, e16)).booleanValue();
        }
        return false;
    }
}

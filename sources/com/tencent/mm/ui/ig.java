package com.tencent.mm.ui;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class ig extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public boolean f195751d;

    /* renamed from: e */
    public final /* synthetic */ ProfileDispatchTouchEventLayout f195752e;

    public ig(ProfileDispatchTouchEventLayout profileDispatchTouchEventLayout) {
        this.f195752e = profileDispatchTouchEventLayout;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        String str = this.f195752e.f185458d;
        ie0.a.i(true, this, "com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        String str = this.f195752e.f185458d;
        return super.onDoubleTapEvent(e16);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        ProfileDispatchTouchEventLayout profileDispatchTouchEventLayout = this.f195752e;
        String str = profileDispatchTouchEventLayout.f185458d;
        this.f195751d = false;
        profileDispatchTouchEventLayout.f185461g = 0.0f;
        profileDispatchTouchEventLayout.f185462h = 0.0f;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        View backPreviewContent = this.f195752e.getBackPreviewContent();
        if (backPreviewContent != null) {
            backPreviewContent.dispatchTouchEvent(e16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        ProfileDispatchTouchEventLayout profileDispatchTouchEventLayout = this.f195752e;
        float f18 = profileDispatchTouchEventLayout.f185462h + f16;
        profileDispatchTouchEventLayout.f185462h = f18;
        profileDispatchTouchEventLayout.f185461g += f17;
        this.f195751d = Math.abs(f18) <= Math.abs(profileDispatchTouchEventLayout.f185461g) && Math.abs(profileDispatchTouchEventLayout.f185461g) > profileDispatchTouchEventLayout.f185459e;
        return this.f195751d || ((Math.abs(profileDispatchTouchEventLayout.f185461g) > Math.abs(profileDispatchTouchEventLayout.f185462h) ? 1 : (Math.abs(profileDispatchTouchEventLayout.f185461g) == Math.abs(profileDispatchTouchEventLayout.f185462h) ? 0 : -1)) <= 0 && (Math.abs(profileDispatchTouchEventLayout.f185462h) > profileDispatchTouchEventLayout.f185460f ? 1 : (Math.abs(profileDispatchTouchEventLayout.f185462h) == profileDispatchTouchEventLayout.f185460f ? 0 : -1)) > 0);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        String str = this.f195752e.f185458d;
        ie0.a.i(true, this, "com/tencent/mm/ui/ProfileDispatchTouchEventLayout$ProfileGestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }
}

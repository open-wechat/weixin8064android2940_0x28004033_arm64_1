package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.ui.base.CustomViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class MusicViewPager extends CustomViewPager {

    /* renamed from: d, reason: collision with root package name */
    public GestureDetector f141905d;

    public MusicViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f141905d = new GestureDetector(getContext(), new r0(this, null));
        setScroller(new q0(this, getContext()));
    }

    @Override // com.tencent.mm.ui.base.CustomViewPager, com.tencent.mm.ui.mogic.WxViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        GestureDetector gestureDetector = this.f141905d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/music/ui/MusicViewPager", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/music/ui/MusicViewPager", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}

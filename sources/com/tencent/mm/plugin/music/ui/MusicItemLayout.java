package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class MusicItemLayout extends LinearLayout {

    /* renamed from: d */
    public GestureDetector f141883d;

    public MusicItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f141883d = new GestureDetector(getContext(), new p(this, null));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v vVar = (v) getTag();
        if (!(vVar.f141982j == 2)) {
            if (!(vVar.f141979g.getX() <= motionEvent.getX() && motionEvent.getX() <= vVar.f141979g.getX() + ((float) vVar.f141979g.getMeasuredWidth()) && vVar.f141979g.getY() <= motionEvent.getY() && motionEvent.getY() <= vVar.f141979g.getY() + ((float) vVar.f141979g.getMeasuredHeight()))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f141883d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/music/ui/MusicItemLayout", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/music/ui/MusicItemLayout", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    public MusicItemLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f141883d = new GestureDetector(getContext(), new p(this, null));
    }
}

package com.tencent.mm.plugin.finder.view;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public interface p0 {
    boolean onDown(MotionEvent motionEvent);

    boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17);

    void onLongPress(MotionEvent motionEvent);

    boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17);

    void onShowPress(MotionEvent motionEvent);

    boolean onSingleTapUp(MotionEvent motionEvent);
}

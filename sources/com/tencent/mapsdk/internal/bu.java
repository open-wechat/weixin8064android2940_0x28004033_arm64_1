package com.tencent.mapsdk.internal;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes11.dex */
public interface bu {
    void a();

    void a(float f16);

    void a(Object obj, int i16, int i17);

    void b();

    void c();

    void d();

    boolean e();

    int getMapHeight();

    int getMapWidth();

    View getView();

    void onSizeChanged(int i16, int i17, int i18, int i19);

    boolean onTouchEvent(MotionEvent motionEvent);

    void setMapOpaque(boolean z16);

    void setZOrderMediaOverlay(boolean z16);
}

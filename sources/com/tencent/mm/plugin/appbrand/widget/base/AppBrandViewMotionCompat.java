package com.tencent.mm.plugin.appbrand.widget.base;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import sd1.c;

/* loaded from: classes8.dex */
public final class AppBrandViewMotionCompat {

    /* renamed from: a, reason: collision with root package name */
    public static MotionEvent.PointerCoords[] f85802a;

    /* renamed from: b, reason: collision with root package name */
    public static MotionEvent.PointerProperties[] f85803b;

    /* renamed from: c, reason: collision with root package name */
    public static int[] f85804c;

    public static boolean a(View view) {
        return view.getVisibility() == 0 || view.getAnimation() != null;
    }

    public static boolean b(ViewGroup viewGroup, float f16, float f17, View view, PointF pointF) {
        float[] fArr = {0.0f, 0.0f};
        fArr[0] = f16 + (viewGroup.getScrollX() - view.getLeft());
        fArr[1] = f17 + (viewGroup.getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.invert(matrix);
            matrix.mapPoints(fArr);
        }
        float f18 = fArr[0];
        boolean z16 = f18 >= 0.0f && fArr[1] >= 0.0f && f18 < ((float) (view.getRight() - view.getLeft())) && fArr[1] < ((float) (view.getBottom() - view.getTop()));
        if (z16 && pointF != null) {
            pointF.set(fArr[0], fArr[1]);
        }
        return z16;
    }

    public static MotionEvent c(MotionEvent motionEvent, int i16) {
        int i17;
        int i18;
        MotionEvent.PointerCoords[] pointerCoordsArr;
        MotionEvent motionEvent2 = motionEvent;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("Should be called on main-thread");
        }
        int pointerCount = motionEvent.getPointerCount();
        MotionEvent.PointerCoords[] pointerCoordsArr2 = f85802a;
        if (pointerCoordsArr2 == null || pointerCoordsArr2.length < pointerCount) {
            int length = pointerCoordsArr2 != null ? pointerCoordsArr2.length : 8;
            while (length < pointerCount) {
                length *= 2;
            }
            MotionEvent.PointerCoords[] pointerCoordsArr3 = new MotionEvent.PointerCoords[length];
            for (int i19 = 0; i19 < length; i19++) {
                pointerCoordsArr3[i19] = new MotionEvent.PointerCoords();
            }
            f85802a = pointerCoordsArr3;
            MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[length];
            for (int i26 = 0; i26 < length; i26++) {
                pointerPropertiesArr[i26] = new MotionEvent.PointerProperties();
            }
            f85803b = pointerPropertiesArr;
            f85804c = new int[length];
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr2 = f85803b;
        MotionEvent.PointerCoords[] pointerCoordsArr4 = f85802a;
        int[] iArr = f85804c;
        int action = motionEvent.getAction();
        int i27 = action & 255;
        int i28 = (65280 & action) >> 8;
        int i29 = -1;
        int i36 = 0;
        for (int i37 = 0; i37 < pointerCount; i37++) {
            motionEvent2.getPointerProperties(i37, pointerPropertiesArr2[i36]);
            if (((1 << pointerPropertiesArr2[i36].id) & i16) != 0) {
                if (i37 == i28) {
                    i29 = i36;
                }
                iArr[i36] = i37;
                i36++;
            }
        }
        if (i36 == 0) {
            throw new IllegalArgumentException("idBits did not match any ids in the event");
        }
        if (i27 == 5 || i27 == 6) {
            action = i29 < 0 ? 2 : i36 == 1 ? i27 == 5 ? 0 : 1 : i27 | (i29 << 8);
        }
        int i38 = action;
        int historySize = motionEvent.getHistorySize();
        MotionEvent motionEventObtain = null;
        int i39 = 0;
        while (i39 <= historySize) {
            int i46 = i39 == historySize ? Integer.MIN_VALUE : i39;
            for (int i47 = 0; i47 < i36; i47++) {
                motionEvent2.getHistoricalPointerCoords(iArr[i47], i46, pointerCoordsArr4[i47]);
            }
            long historicalEventTime = motionEvent2.getHistoricalEventTime(i46);
            if (i39 == 0) {
                i17 = i39;
                i18 = i36;
                pointerCoordsArr = pointerCoordsArr4;
                motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i38, i36, pointerPropertiesArr2, pointerCoordsArr4, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
                motionEventObtain.offsetLocation(motionEventObtain.getX() - motionEventObtain.getRawX(), motionEventObtain.getY() - motionEventObtain.getRawY());
            } else {
                i17 = i39;
                i18 = i36;
                pointerCoordsArr = pointerCoordsArr4;
                motionEventObtain.addBatch(historicalEventTime, pointerCoordsArr, 0);
            }
            i39 = i17 + 1;
            pointerCoordsArr4 = pointerCoordsArr;
            i36 = i18;
            motionEvent2 = motionEvent;
        }
        return motionEventObtain;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(View view) {
        return view != 0 && (view instanceof c) && ((c) view).h();
    }

    public static boolean dispatchTransformedTouchEvent(ViewGroup viewGroup, MotionEvent motionEvent, boolean z16, View view, int i16) {
        MotionEvent motionEventC;
        if (viewGroup == null || motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (z16 || action == 3) {
            motionEvent.setAction(3);
            if (view == null) {
                return false;
            }
            boolean zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
            motionEvent.setAction(action);
            return zDispatchTouchEvent;
        }
        int pointerCount = motionEvent.getPointerCount();
        int pointerId = 0;
        for (int i17 = 0; i17 < pointerCount; i17++) {
            pointerId |= 1 << motionEvent.getPointerId(i17);
        }
        int i18 = i16 & pointerId;
        if (i18 == 0) {
            return false;
        }
        if (i18 != pointerId) {
            try {
                motionEventC = c(motionEvent, i18);
            } catch (IllegalArgumentException e16) {
                m2.s("MicroMsg.AppBrandViewMotionCompat", "dispatchTransformedTouchEvent e=%s", e16.getMessage());
                return false;
            }
        } else {
            if (view == null || view.getMatrix().isIdentity()) {
                if (view == null) {
                    return false;
                }
                float scrollX = viewGroup.getScrollX() - view.getLeft();
                float scrollY = viewGroup.getScrollY() - view.getTop();
                motionEvent.offsetLocation(scrollX, scrollY);
                boolean zDispatchTouchEvent2 = view.dispatchTouchEvent(motionEvent);
                motionEvent.offsetLocation(-scrollX, -scrollY);
                return zDispatchTouchEvent2;
            }
            motionEventC = MotionEvent.obtain(motionEvent);
        }
        if (view == null) {
            return false;
        }
        motionEventC.offsetLocation(viewGroup.getScrollX() - view.getLeft(), viewGroup.getScrollY() - view.getTop());
        if (!view.getMatrix().isIdentity()) {
            Matrix matrix = view.getMatrix();
            matrix.invert(matrix);
            motionEventC.transform(matrix);
        }
        boolean zDispatchTouchEvent3 = view.dispatchTouchEvent(motionEventC);
        motionEventC.recycle();
        return zDispatchTouchEvent3;
    }
}

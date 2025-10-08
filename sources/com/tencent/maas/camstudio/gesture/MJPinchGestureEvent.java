package com.tencent.maas.camstudio.gesture;

import com.tencent.maas.camstudio.gesture.MJGestureEvent;
import com.tencent.maas.camstudio.o;

/* loaded from: classes6.dex */
public class MJPinchGestureEvent extends MJGestureEvent {

    /* renamed from: c, reason: collision with root package name */
    public final float f29458c;

    public MJPinchGestureEvent(MJGestureEvent.MJGesturePhase mJGesturePhase, float f16) {
        super(o.Pinch, mJGesturePhase);
        this.f29458c = f16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MJPinchGestureEvent(int i16, float f16) {
        MJGestureEvent.MJGesturePhase mJGesturePhase;
        o oVar = o.Pinch;
        MJGestureEvent.MJGesturePhase[] mJGesturePhaseArrValues = MJGestureEvent.MJGesturePhase.values();
        int length = mJGesturePhaseArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 < length) {
                mJGesturePhase = mJGesturePhaseArrValues[i17];
                if (mJGesturePhase.f29457d == i16) {
                    break;
                } else {
                    i17++;
                }
            } else {
                mJGesturePhase = MJGestureEvent.MJGesturePhase.Ended;
                break;
            }
        }
        super(oVar, mJGesturePhase);
        this.f29458c = f16;
    }
}

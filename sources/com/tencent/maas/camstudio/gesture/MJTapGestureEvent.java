package com.tencent.maas.camstudio.gesture;

import com.tencent.maas.base.Vec2;
import com.tencent.maas.camstudio.gesture.MJGestureEvent;
import com.tencent.maas.camstudio.o;

/* loaded from: classes6.dex */
public class MJTapGestureEvent extends MJGestureEvent {

    /* renamed from: c, reason: collision with root package name */
    public final Vec2 f29459c;

    public MJTapGestureEvent(MJGestureEvent.MJGesturePhase mJGesturePhase, Vec2 vec2) {
        super(o.Tap, mJGesturePhase);
        this.f29459c = vec2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MJTapGestureEvent(int i16, Vec2 vec2) {
        MJGestureEvent.MJGesturePhase mJGesturePhase;
        o oVar = o.Tap;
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
        this.f29459c = vec2;
    }
}

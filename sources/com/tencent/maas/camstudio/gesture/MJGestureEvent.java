package com.tencent.maas.camstudio.gesture;

import com.tencent.maas.camstudio.o;

/* loaded from: classes6.dex */
public abstract class MJGestureEvent {

    /* renamed from: a, reason: collision with root package name */
    public final o f29451a;

    /* renamed from: b, reason: collision with root package name */
    public final MJGesturePhase f29452b;

    public enum MJGesturePhase {
        Began(0),
        Changed(1),
        Ended(2);


        /* renamed from: d, reason: collision with root package name */
        public final int f29457d;

        MJGesturePhase(int i16) {
            this.f29457d = i16;
        }
    }

    public MJGestureEvent(o oVar, MJGesturePhase mJGesturePhase) {
        this.f29451a = oVar;
        this.f29452b = mJGesturePhase;
    }
}

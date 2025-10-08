package com.tencent.maas.moviecomposing;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes12.dex */
public class FrameRate {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29827a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29828b;

    /* renamed from: c, reason: collision with root package name */
    public final MJTime f29829c;

    /* renamed from: d, reason: collision with root package name */
    public final f f29830d;

    private FrameRate(boolean z16, float f16, MJTime mJTime, int i16) {
        f fVar;
        this.f29827a = z16;
        this.f29828b = f16;
        this.f29829c = mJTime;
        f[] fVarArrValues = f.values();
        int length = fVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                fVar = f.FRAMERATE15;
                break;
            }
            fVar = fVarArrValues[i17];
            if (fVar.f29935d == i16) {
                break;
            } else {
                i17++;
            }
        }
        this.f29830d = fVar;
    }

    public String toString() {
        return "FrameRate{isNull=" + this.f29827a + ", numericValue=" + this.f29828b + ", frameDuration=" + this.f29829c + ", type=" + this.f29830d + '}';
    }
}

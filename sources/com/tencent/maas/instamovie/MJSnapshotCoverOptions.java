package com.tencent.maas.instamovie;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public class MJSnapshotCoverOptions {

    /* renamed from: a, reason: collision with root package name */
    public final int f29617a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTime f29618b;

    /* renamed from: c, reason: collision with root package name */
    public final float f29619c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29620d;

    public float getClarityThreshold() {
        return this.f29620d;
    }

    public float getDarknessRatioThreshold() {
        return this.f29619c;
    }

    public MJTime getMaxDuration() {
        return this.f29618b;
    }

    public int getSnapshotSampleRate() {
        return this.f29617a;
    }

    public String toString() {
        return "MJSnapshotCoverOptions{snapshotSampleRate=" + this.f29617a + ", maxDuration=" + this.f29618b + ", darknessRatioThreshold=" + this.f29619c + ", clarityThreshold=" + this.f29620d + '}';
    }

    private MJSnapshotCoverOptions(f fVar) {
        fVar.getClass();
        this.f29617a = 2;
        this.f29618b = fVar.f29640a;
        this.f29619c = fVar.f29641b;
        this.f29620d = fVar.f29642c;
    }
}

package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.animation.Interpolator;

/* loaded from: classes14.dex */
public class r1 {

    /* renamed from: a, reason: collision with root package name */
    public int f201246a;

    /* renamed from: b, reason: collision with root package name */
    public int f201247b;

    /* renamed from: d, reason: collision with root package name */
    public int f201249d = -1;

    /* renamed from: f, reason: collision with root package name */
    public boolean f201251f = false;

    /* renamed from: c, reason: collision with root package name */
    public int f201248c = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public Interpolator f201250e = null;

    public r1(int i16, int i17) {
        this.f201246a = i16;
        this.f201247b = i17;
    }

    public void a(RecyclerView recyclerView) {
        int i16 = this.f201249d;
        if (i16 >= 0) {
            this.f201249d = -1;
            recyclerView.M(i16);
            this.f201251f = false;
        } else if (this.f201251f) {
            Interpolator interpolator = this.f201250e;
            if (interpolator != null && this.f201248c < 1) {
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }
            int i17 = this.f201248c;
            if (i17 < 1) {
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            recyclerView.f201036v1.c(this.f201246a, this.f201247b, i17, interpolator);
            this.f201251f = false;
        }
    }
}

package com.tencent.mm.plugin.appbrand.report.quality;

/* loaded from: classes8.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public int f83145a;

    /* renamed from: b, reason: collision with root package name */
    public int f83146b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f83147c;

    /* renamed from: d, reason: collision with root package name */
    public int f83148d;

    public k1(int i16) {
    }

    public void a(int i16) {
        this.f83147c++;
        this.f83145a += i16;
        int i17 = this.f83146b;
        if (i16 > i17) {
            i17 = i16;
        }
        this.f83146b = i17;
        this.f83148d = i16;
    }
}

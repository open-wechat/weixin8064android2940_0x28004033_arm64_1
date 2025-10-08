package com.tencent.mm.ui;

/* loaded from: classes6.dex */
public abstract class j2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f195808a;

    /* renamed from: b, reason: collision with root package name */
    public long f195809b;

    public j2(long j16, int i16, kotlin.jvm.internal.i iVar) {
        this.f195808a = (i16 & 1) != 0 ? 1000L : j16;
    }

    public final boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = jCurrentTimeMillis - this.f195809b < this.f195808a;
        this.f195809b = jCurrentTimeMillis;
        return z16;
    }
}

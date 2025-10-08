package com.tencent.mm.modelimage;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f66984a;

    /* renamed from: b, reason: collision with root package name */
    public final String f66985b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f66986c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f66987d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f66988e;

    public m0(String str, String str2, String[] strArr, long j16, long j17) {
        this.f66987d = new long[]{j16, j17};
        AtomicLong atomicLong = new AtomicLong(0L);
        this.f66988e = atomicLong;
        this.f66984a = str2;
        this.f66985b = str;
        this.f66986c = strArr;
        atomicLong.set(j16);
    }
}

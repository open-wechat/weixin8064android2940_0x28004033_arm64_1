package com.tencent.mm.booter;

import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class a1 {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f60387e = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public final long f60388a;

    /* renamed from: b, reason: collision with root package name */
    public final long f60389b;

    /* renamed from: c, reason: collision with root package name */
    public final int f60390c = f60387e.getAndIncrement();

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f60391d = oh5.h.b(oh5.i.f319903d, z0.f60697d);

    public a1(long j16, long j17) {
        this.f60388a = j16;
        this.f60389b = j17;
    }

    public final LinkedList a() {
        return (LinkedList) this.f60391d.getValue();
    }

    public String toString() {
        return "DisorderSyncNumFixUp(id=" + this.f60390c + ", bgn=" + this.f60388a + ", end=" + this.f60389b + ", handledList=" + a() + ')';
    }
}

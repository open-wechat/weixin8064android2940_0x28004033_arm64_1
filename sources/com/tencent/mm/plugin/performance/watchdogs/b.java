package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public long f144202a;

    /* renamed from: b, reason: collision with root package name */
    public long f144203b;

    /* renamed from: c, reason: collision with root package name */
    public double f144204c;

    /* renamed from: d, reason: collision with root package name */
    public long f144205d;

    public final void a(di5.a getter) {
        kotlin.jvm.internal.o.g(getter, "getter");
        long jLongValue = ((Number) getter.invoke()).longValue();
        long j16 = this.f144202a + jLongValue;
        this.f144202a = j16;
        long j17 = this.f144203b + 1;
        this.f144203b = j17;
        this.f144204c = j16 / j17;
        this.f144205d = Math.max(this.f144205d, jLongValue);
    }
}

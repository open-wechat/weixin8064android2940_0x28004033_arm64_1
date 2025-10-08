package com.tencent.matrix.lifecycle.owners;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final Long[] f34157a;

    /* renamed from: b, reason: collision with root package name */
    public Long[] f34158b;

    /* renamed from: c, reason: collision with root package name */
    public final long f34159c;

    public g0(long j16) {
        this.f34159c = j16;
        Long[] lArr = {13L, 21L};
        this.f34157a = lArr;
        Object[] objArrCopyOf = Arrays.copyOf(lArr, lArr.length);
        kotlin.jvm.internal.o.f(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        this.f34158b = (Long[]) objArrCopyOf;
    }

    public final long a() {
        long jLongValue = this.f34158b[0].longValue() + this.f34158b[1].longValue();
        Long[] lArr = this.f34158b;
        lArr[0] = lArr[1];
        lArr[1] = Long.valueOf(jLongValue);
        return Math.min(jLongValue, this.f34159c);
    }
}

package com.tencent.mm.wexnet;

import com.tencent.mm.plugin.appbrand.jsruntime.g1;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f200995a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f200996b;

    /* renamed from: c, reason: collision with root package name */
    public final g1 f200997c;

    public r(int i16, int[] dataShape, g1 dataHolder) {
        kotlin.jvm.internal.o.g(dataShape, "dataShape");
        kotlin.jvm.internal.o.g(dataHolder, "dataHolder");
        this.f200995a = i16;
        this.f200996b = dataShape;
        this.f200997c = dataHolder;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f200995a == rVar.f200995a && kotlin.jvm.internal.o.b(this.f200996b, rVar.f200996b) && kotlin.jvm.internal.o.b(this.f200997c, rVar.f200997c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f200995a) * 31) + Arrays.hashCode(this.f200996b)) * 31) + this.f200997c.hashCode();
    }

    public String toString() {
        return "SharedTensorCpuB(dateType=" + this.f200995a + ", dataShape=" + Arrays.toString(this.f200996b) + ", dataHolder=" + this.f200997c + ')';
    }
}

package com.tencent.mm.plugin.appbrand.widget.recent;

import java.util.Arrays;

/* loaded from: classes3.dex */
public class d2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f86690a;

    public d2(Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        this.f86690a = args;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.widget.recent.QueryCacheConfig");
        return Arrays.equals(this.f86690a, ((d2) obj).f86690a);
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        return ph5.z.Y(this.f86690a, null, null, null, 0, null, c2.f86680d, 31, null);
    }
}

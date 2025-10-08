package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class d6 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f71108a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f71109b;

    public d6(Object obj, int[] versionArray) {
        kotlin.jvm.internal.o.g(versionArray, "versionArray");
        this.f71108a = obj;
        this.f71109b = versionArray;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(d6.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.SEMVER.matchHighestVersion.SortUnit<T of com.tencent.mm.plugin.appbrand.appcache.SEMVER.matchHighestVersion>");
        return kotlin.jvm.internal.o.b(this.f71108a, ((d6) obj).f71108a);
    }

    public int hashCode() {
        Object obj = this.f71108a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "SortUnit(item=" + this.f71108a + ", versionArray=" + Arrays.toString(this.f71109b) + ')';
    }
}

package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.Map;

/* loaded from: classes6.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f89112a;

    /* renamed from: b, reason: collision with root package name */
    public final String f89113b;

    /* renamed from: c, reason: collision with root package name */
    public final String f89114c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f89115d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f89116e;

    /* renamed from: f, reason: collision with root package name */
    public final int f89117f;

    public z1(String host, String rawUrl, String prefetchUrl, boolean z16, Map map, int i16, int i17, kotlin.jvm.internal.i iVar) {
        map = (i17 & 16) != 0 ? null : map;
        i16 = (i17 & 32) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(rawUrl, "rawUrl");
        kotlin.jvm.internal.o.g(prefetchUrl, "prefetchUrl");
        this.f89112a = host;
        this.f89113b = rawUrl;
        this.f89114c = prefetchUrl;
        this.f89115d = z16;
        this.f89116e = map;
        this.f89117f = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return kotlin.jvm.internal.o.b(this.f89112a, z1Var.f89112a) && kotlin.jvm.internal.o.b(this.f89113b, z1Var.f89113b) && kotlin.jvm.internal.o.b(this.f89114c, z1Var.f89114c) && this.f89115d == z1Var.f89115d && kotlin.jvm.internal.o.b(this.f89116e, z1Var.f89116e) && this.f89117f == z1Var.f89117f;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f89112a.hashCode() * 31) + this.f89113b.hashCode()) * 31) + this.f89114c.hashCode()) * 31) + Boolean.hashCode(this.f89115d)) * 31;
        Map map = this.f89116e;
        return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + Integer.hashCode(this.f89117f);
    }

    public String toString() {
        return "PrefetchAction(host=" + this.f89112a + ", rawUrl=" + this.f89113b + ", prefetchUrl=" + this.f89114c + ", checkCacheOnly=" + this.f89115d + ", prefetchHeader=" + this.f89116e + ", bizScene=" + this.f89117f + ')';
    }
}

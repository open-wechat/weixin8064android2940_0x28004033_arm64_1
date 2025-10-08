package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes3.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f78364a;

    public r2(int i16) {
        this.f78364a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r2) && this.f78364a == ((r2) obj).f78364a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f78364a);
    }

    public String toString() {
        return "VideoInfo(durationS=" + this.f78364a + ')';
    }
}

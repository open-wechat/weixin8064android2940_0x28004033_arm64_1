package com.tencent.mm.plugin.lite.jsapi.comms;

/* loaded from: classes3.dex */
public final class d6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f135022a;

    public d6(int i16) {
        this.f135022a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d6) && this.f135022a == ((d6) obj).f135022a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f135022a);
    }

    public String toString() {
        return "VideoInfo(durationS=" + this.f135022a + ')';
    }
}

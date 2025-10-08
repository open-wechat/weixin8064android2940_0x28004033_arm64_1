package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class ae {

    /* renamed from: a, reason: collision with root package name */
    public final String f81366a;

    /* renamed from: b, reason: collision with root package name */
    public final String f81367b;

    /* renamed from: c, reason: collision with root package name */
    public final int f81368c;

    /* renamed from: d, reason: collision with root package name */
    public final long f81369d;

    public ae(String str, int i16, long j16) {
        this.f81366a = str;
        this.f81367b = ue.a0.a(str);
        this.f81368c = i16;
        this.f81369d = j16;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ae) && ((ae) obj).f81368c == this.f81368c;
    }

    public int hashCode() {
        return this.f81368c;
    }
}

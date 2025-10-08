package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public final class yc {

    /* renamed from: a, reason: collision with root package name */
    public final int f85126a;

    /* renamed from: b, reason: collision with root package name */
    public final int f85127b;

    /* renamed from: c, reason: collision with root package name */
    public final int f85128c;

    /* renamed from: d, reason: collision with root package name */
    public final int f85129d;

    public yc(int i16, int i17, int i18, int i19) {
        this.f85126a = i16;
        this.f85127b = i17;
        this.f85128c = i18;
        this.f85129d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc)) {
            return false;
        }
        yc ycVar = (yc) obj;
        return this.f85126a == ycVar.f85126a && this.f85127b == ycVar.f85127b && this.f85128c == ycVar.f85128c && this.f85129d == ycVar.f85129d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f85126a) * 31) + Integer.hashCode(this.f85127b)) * 31) + Integer.hashCode(this.f85128c)) * 31) + Integer.hashCode(this.f85129d);
    }

    public String toString() {
        return "Padding(left=" + this.f85126a + ", top=" + this.f85127b + ", right=" + this.f85128c + ", bottom=" + this.f85129d + ')';
    }
}

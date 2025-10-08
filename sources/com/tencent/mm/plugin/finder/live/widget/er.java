package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class er {

    /* renamed from: a, reason: collision with root package name */
    public final int f111712a;

    /* renamed from: b, reason: collision with root package name */
    public final String f111713b;

    /* renamed from: c, reason: collision with root package name */
    public final String f111714c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f111715d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f111716e;

    /* renamed from: f, reason: collision with root package name */
    public final String f111717f;

    public er(int i16, String title, String desc, boolean z16, boolean z17, String str, int i17, kotlin.jvm.internal.i iVar) {
        z17 = (i17 & 16) != 0 ? true : z17;
        str = (i17 & 32) != 0 ? null : str;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f111712a = i16;
        this.f111713b = title;
        this.f111714c = desc;
        this.f111715d = z16;
        this.f111716e = z17;
        this.f111717f = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er)) {
            return false;
        }
        er erVar = (er) obj;
        return this.f111712a == erVar.f111712a && kotlin.jvm.internal.o.b(this.f111713b, erVar.f111713b) && kotlin.jvm.internal.o.b(this.f111714c, erVar.f111714c) && this.f111715d == erVar.f111715d && this.f111716e == erVar.f111716e && kotlin.jvm.internal.o.b(this.f111717f, erVar.f111717f);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f111712a) * 31) + this.f111713b.hashCode()) * 31) + this.f111714c.hashCode()) * 31) + Boolean.hashCode(this.f111715d)) * 31) + Boolean.hashCode(this.f111716e)) * 31;
        String str = this.f111717f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LiveSubMode(subMode=" + this.f111712a + ", title=" + this.f111713b + ", desc=" + this.f111714c + ", isChosen=" + this.f111715d + ", enable=" + this.f111716e + ", reddotPath=" + this.f111717f + ')';
    }
}

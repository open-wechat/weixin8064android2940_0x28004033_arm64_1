package kr4;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f293803a;

    /* renamed from: b, reason: collision with root package name */
    public final int f293804b;

    /* renamed from: c, reason: collision with root package name */
    public int f293805c;

    public h(String pageName, int i16) {
        o.g(pageName, "pageName");
        this.f293803a = pageName;
        this.f293804b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f293803a, hVar.f293803a) && this.f293804b == hVar.f293804b;
    }

    public int hashCode() {
        return (this.f293803a.hashCode() * 31) + Integer.hashCode(this.f293804b);
    }

    public String toString() {
        return "PageDelayInfo(pageName=" + this.f293803a + ", pageHashCode=" + this.f293804b + ')';
    }
}

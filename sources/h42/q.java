package h42;

import c75.v0;
import sf2.j5;

/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final j5 f258958a;

    /* renamed from: b, reason: collision with root package name */
    public final int f258959b;

    /* renamed from: c, reason: collision with root package name */
    public v0 f258960c;

    public q(j5 feed, int i16, v0 v0Var, int i17, kotlin.jvm.internal.i iVar) {
        v0Var = (i17 & 4) != 0 ? null : v0Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f258958a = feed;
        this.f258959b = i16;
        this.f258960c = v0Var;
    }

    public final int a() {
        return this.f258959b;
    }

    public final j5 b() {
        return this.f258958a;
    }

    public final v0 c() {
        return this.f258960c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f258958a, qVar.f258958a) && this.f258959b == qVar.f258959b && kotlin.jvm.internal.o.b(this.f258960c, qVar.f258960c);
    }

    public int hashCode() {
        int iHashCode = ((this.f258958a.hashCode() * 31) + Integer.hashCode(this.f258959b)) * 31;
        v0 v0Var = this.f258960c;
        return iHashCode + (v0Var == null ? 0 : v0Var.hashCode());
    }

    public String toString() {
        return "FlowScrollEventFeedData(feed=" + this.f258958a + ", dataPos=" + this.f258959b + ", showInfo=" + this.f258960c + ')';
    }
}

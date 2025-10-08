package f73;

import sf2.j5;

/* loaded from: classes14.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final j5 f226491a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f226492b;

    /* renamed from: c, reason: collision with root package name */
    public r0 f226493c;

    /* renamed from: d, reason: collision with root package name */
    public final q0 f226494d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f226495e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f226496f;

    /* renamed from: g, reason: collision with root package name */
    public final s0 f226497g;

    /* renamed from: h, reason: collision with root package name */
    public final s0 f226498h;

    /* renamed from: i, reason: collision with root package name */
    public final s0 f226499i;

    public p0(j5 feed, o0 feedContext, r0 feedPlayInfo, q0 feedLifeTimeMs, boolean z16, boolean z17, s0 stageOneLoadLife, s0 stageTwoLoadLife, s0 stagePreRenderLoadLife) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(feedContext, "feedContext");
        kotlin.jvm.internal.o.g(feedPlayInfo, "feedPlayInfo");
        kotlin.jvm.internal.o.g(feedLifeTimeMs, "feedLifeTimeMs");
        kotlin.jvm.internal.o.g(stageOneLoadLife, "stageOneLoadLife");
        kotlin.jvm.internal.o.g(stageTwoLoadLife, "stageTwoLoadLife");
        kotlin.jvm.internal.o.g(stagePreRenderLoadLife, "stagePreRenderLoadLife");
        this.f226491a = feed;
        this.f226492b = feedContext;
        this.f226493c = feedPlayInfo;
        this.f226494d = feedLifeTimeMs;
        this.f226495e = z16;
        this.f226496f = z17;
        this.f226497g = stageOneLoadLife;
        this.f226498h = stageTwoLoadLife;
        this.f226499i = stagePreRenderLoadLife;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return kotlin.jvm.internal.o.b(this.f226491a, p0Var.f226491a) && kotlin.jvm.internal.o.b(this.f226492b, p0Var.f226492b) && kotlin.jvm.internal.o.b(this.f226493c, p0Var.f226493c) && kotlin.jvm.internal.o.b(this.f226494d, p0Var.f226494d) && this.f226495e == p0Var.f226495e && this.f226496f == p0Var.f226496f && kotlin.jvm.internal.o.b(this.f226497g, p0Var.f226497g) && kotlin.jvm.internal.o.b(this.f226498h, p0Var.f226498h) && kotlin.jvm.internal.o.b(this.f226499i, p0Var.f226499i);
    }

    public int hashCode() {
        return (((((((((((((((this.f226491a.hashCode() * 31) + this.f226492b.hashCode()) * 31) + this.f226493c.hashCode()) * 31) + this.f226494d.hashCode()) * 31) + Boolean.hashCode(this.f226495e)) * 31) + Boolean.hashCode(this.f226496f)) * 31) + this.f226497g.hashCode()) * 31) + this.f226498h.hashCode()) * 31) + this.f226499i.hashCode();
    }

    public String toString() {
        o0 o0Var = this.f226492b;
        return o0Var.f226471d != -1 ? o0Var.toString() : j42.w.h(this.f226491a, false, 1, null);
    }
}

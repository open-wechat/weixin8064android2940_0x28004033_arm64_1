package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes11.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    public String f144363a;

    /* renamed from: b, reason: collision with root package name */
    public long f144364b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f144365c;

    /* renamed from: d, reason: collision with root package name */
    public String f144366d;

    public boolean equals(Object obj) {
        return (obj instanceof z0) && this.f144364b == ((z0) obj).f144364b;
    }

    public int hashCode() {
        return (int) this.f144364b;
    }

    public String toString() {
        return String.format("name=%s tid=%s state=%s isHandlerThread=%s", this.f144363a, Long.valueOf(this.f144364b), this.f144366d, Boolean.valueOf(this.f144365c));
    }
}

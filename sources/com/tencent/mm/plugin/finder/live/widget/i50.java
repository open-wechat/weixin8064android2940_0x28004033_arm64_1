package com.tencent.mm.plugin.finder.live.widget;

import wq4.hl4;

/* loaded from: classes.dex */
public final class i50 {

    /* renamed from: a, reason: collision with root package name */
    public final hl4 f112057a;

    /* renamed from: b, reason: collision with root package name */
    public final String f112058b;

    /* renamed from: c, reason: collision with root package name */
    public final String f112059c;

    public i50(hl4 type, String title, String desc) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f112057a = type;
        this.f112058b = title;
        this.f112059c = desc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i50)) {
            return false;
        }
        i50 i50Var = (i50) obj;
        return this.f112057a == i50Var.f112057a && kotlin.jvm.internal.o.b(this.f112058b, i50Var.f112058b) && kotlin.jvm.internal.o.b(this.f112059c, i50Var.f112059c);
    }

    public int hashCode() {
        return (((this.f112057a.hashCode() * 31) + this.f112058b.hashCode()) * 31) + this.f112059c.hashCode();
    }

    public String toString() {
        return "Type(type=" + this.f112057a + ", title=" + this.f112058b + ", desc=" + this.f112059c + ')';
    }
}

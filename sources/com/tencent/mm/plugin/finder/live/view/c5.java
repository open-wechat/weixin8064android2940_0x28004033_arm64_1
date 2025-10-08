package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class c5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f109823a;

    /* renamed from: b, reason: collision with root package name */
    public final String f109824b;

    /* renamed from: c, reason: collision with root package name */
    public final String f109825c;

    public c5(int i16, String title, String iconPath) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(iconPath, "iconPath");
        this.f109823a = i16;
        this.f109824b = title;
        this.f109825c = iconPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5)) {
            return false;
        }
        c5 c5Var = (c5) obj;
        return this.f109823a == c5Var.f109823a && kotlin.jvm.internal.o.b(this.f109824b, c5Var.f109824b) && kotlin.jvm.internal.o.b(this.f109825c, c5Var.f109825c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f109823a) * 31) + this.f109824b.hashCode()) * 31) + this.f109825c.hashCode();
    }

    public String toString() {
        return "MakeupSubEffectInfo(makeupSubType=" + this.f109823a + ", title=" + this.f109824b + ", iconPath=" + this.f109825c + ')';
    }
}

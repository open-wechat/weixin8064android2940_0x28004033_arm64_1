package com.tencent.mm.plugin.game.ui;

/* loaded from: classes5.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f133340a;

    /* renamed from: b, reason: collision with root package name */
    public final String f133341b;

    public v0(String id6, String text) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(text, "text");
        this.f133340a = id6;
        this.f133341b = text;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return kotlin.jvm.internal.o.b(this.f133340a, v0Var.f133340a) && kotlin.jvm.internal.o.b(this.f133341b, v0Var.f133341b);
    }

    public int hashCode() {
        return (this.f133340a.hashCode() * 31) + this.f133341b.hashCode();
    }

    public String toString() {
        return "FeatureItem(id=" + this.f133340a + ", text=" + this.f133341b + ')';
    }
}

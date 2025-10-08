package com.tencent.mm.plugin.game.ui;

/* loaded from: classes5.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f132976a;

    /* renamed from: b, reason: collision with root package name */
    public final String f132977b;

    /* renamed from: c, reason: collision with root package name */
    public final String f132978c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f132979d;

    public i2(String id6, String title, String str, boolean z16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        this.f132976a = id6;
        this.f132977b = title;
        this.f132978c = str;
        this.f132979d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return kotlin.jvm.internal.o.b(this.f132976a, i2Var.f132976a) && kotlin.jvm.internal.o.b(this.f132977b, i2Var.f132977b) && kotlin.jvm.internal.o.b(this.f132978c, i2Var.f132978c) && this.f132979d == i2Var.f132979d;
    }

    public int hashCode() {
        int iHashCode = ((this.f132976a.hashCode() * 31) + this.f132977b.hashCode()) * 31;
        String str = this.f132978c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f132979d);
    }

    public String toString() {
        return "SwitchItem(id=" + this.f132976a + ", title=" + this.f132977b + ", subtitle=" + this.f132978c + ", checked=" + this.f132979d + ')';
    }
}

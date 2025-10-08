package com.tencent.mm.plugin.finder.view;

import java.util.List;

/* loaded from: classes.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public final int f124782a;

    /* renamed from: b, reason: collision with root package name */
    public final List f124783b;

    public p4(int i16, List data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f124782a = i16;
        this.f124783b = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4)) {
            return false;
        }
        p4 p4Var = (p4) obj;
        return this.f124782a == p4Var.f124782a && kotlin.jvm.internal.o.b(this.f124783b, p4Var.f124783b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f124782a) * 31) + this.f124783b.hashCode();
    }

    public String toString() {
        return "DrawerResultData(commentCount=" + this.f124782a + ", data=" + this.f124783b + ')';
    }
}

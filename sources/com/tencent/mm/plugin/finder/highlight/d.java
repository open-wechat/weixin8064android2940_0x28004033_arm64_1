package com.tencent.mm.plugin.finder.highlight;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.v51;

/* loaded from: classes9.dex */
public final class d implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final v51 f105592d;

    public d(v51 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f105592d = info;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.o.b(d.class, obj.getClass())) {
            return false;
        }
        v51 v51Var = this.f105592d;
        int integer = v51Var.getInteger(0);
        v51 v51Var2 = ((d) obj).f105592d;
        return integer == v51Var2.getInteger(0) && v51Var.getInteger(1) == v51Var2.getInteger(1) && kotlin.jvm.internal.o.b(v51Var.getString(2), v51Var2.getString(2)) && kotlin.jvm.internal.o.b(v51Var.getString(3), v51Var2.getString(3));
    }

    @Override // c75.c
    public long getItemId() {
        return super.hashCode();
    }

    @Override // c75.c
    public int h() {
        return d.class.getName().hashCode();
    }

    public int hashCode() {
        return super.hashCode();
    }
}

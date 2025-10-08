package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class db {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f124031a;

    /* renamed from: b, reason: collision with root package name */
    public final tw4.h4 f124032b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f124033c;

    public db(boolean z16, tw4.h4 h4Var, boolean z17) {
        this.f124031a = z16;
        this.f124032b = h4Var;
        this.f124033c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db)) {
            return false;
        }
        db dbVar = (db) obj;
        return this.f124031a == dbVar.f124031a && kotlin.jvm.internal.o.b(this.f124032b, dbVar.f124032b) && this.f124033c == dbVar.f124033c;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f124031a) * 31;
        tw4.h4 h4Var = this.f124032b;
        return ((iHashCode + (h4Var == null ? 0 : h4Var.hashCode())) * 31) + Boolean.hashCode(this.f124033c);
    }

    public String toString() {
        return "CustomTopMemuConfig(isShowTopMenuItem=" + this.f124031a + ", topMemuItem=" + this.f124032b + ", wxContactFirst=" + this.f124033c + ')';
    }
}

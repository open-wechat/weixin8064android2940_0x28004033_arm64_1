package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import wq4.jl;

/* loaded from: classes4.dex */
public final class a extends pb3.a {

    /* renamed from: d */
    public final jl f89189d;

    /* renamed from: e */
    public final boolean f89190e;

    /* renamed from: f */
    public final boolean f89191f;

    public a(jl authorizeItem, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(authorizeItem, "authorizeItem");
        this.f89189d = authorizeItem;
        this.f89190e = z16;
        this.f89191f = z17;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        a other = (a) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (this.f89190e) {
            return false;
        }
        jl jlVar = this.f89189d;
        int i16 = jlVar.f402499f;
        jl jlVar2 = other.f89189d;
        return (i16 == jlVar2.f402499f) && jlVar.f402498e.equals(jlVar2.f402498e);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        a other = (a) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f89190e ? 1 : 0;
    }

    @Override // pb3.d
    public String v() {
        String str = this.f89189d.f402500g;
        return str == null ? "" : str;
    }
}

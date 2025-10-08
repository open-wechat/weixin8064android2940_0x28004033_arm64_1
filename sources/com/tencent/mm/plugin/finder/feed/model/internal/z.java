package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.List;

/* loaded from: classes2.dex */
public final class z extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f102205a;

    /* renamed from: b, reason: collision with root package name */
    public final List f102206b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f102207c;

    public z(a0 a0Var, List oldList, List newList) {
        kotlin.jvm.internal.o.g(oldList, "oldList");
        kotlin.jvm.internal.o.g(newList, "newList");
        this.f102207c = a0Var;
        this.f102205a = oldList;
        this.f102206b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return this.f102207c.areContentsTheSame((r0) this.f102205a.get(i16), (r0) this.f102206b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return this.f102207c.areItemsTheSame((r0) this.f102205a.get(i16), (r0) this.f102206b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        return this.f102207c.getChangePayload((r0) this.f102205a.get(i16), (r0) this.f102206b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f102206b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f102205a.size();
    }
}

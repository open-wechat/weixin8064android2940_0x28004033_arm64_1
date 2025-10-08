package com.tencent.mm.plugin.finder.live.plugin;

import java.util.List;

/* loaded from: classes3.dex */
public final class sf extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vf f108259a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f108260b;

    public sf(vf vfVar, List list) {
        this.f108259a = vfVar;
        this.f108260b = list;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        qb2.fd fdVar = (qb2.fd) ph5.n0.Y(this.f108260b, i17);
        return ((fdVar instanceof qb2.kd) && ((qb2.kd) fdVar).y()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return kotlin.jvm.internal.o.b(ph5.n0.Y(this.f108259a.F.f318257m, i16), ph5.n0.Y(this.f108260b, i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f108260b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f108259a.F.f318257m.size();
    }
}

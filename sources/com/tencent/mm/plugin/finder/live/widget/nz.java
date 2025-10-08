package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class nz implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f112652d;

    public nz(oz ozVar) {
        this.f112652d = ozVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        oz ozVar = this.f112652d;
        ozVar.f112767d.setOnClickListener(new mz(((zd2.v0) ozVar.f112769f.P0(zd2.v0.class)).C2, ozVar));
        if (kotlin.jvm.internal.o.b(Boolean.valueOf(ozVar.f112770g), bool)) {
            return;
        }
        e72.d0 d0Var = (e72.d0) ozVar.f112769f.T0(e72.d0.class);
        if (d0Var != null) {
            d0Var.P3("FinderLiveVisitorGameEntranceWidget", false);
        }
        kotlin.jvm.internal.o.d(bool);
        ozVar.f112770g = bool.booleanValue();
    }
}

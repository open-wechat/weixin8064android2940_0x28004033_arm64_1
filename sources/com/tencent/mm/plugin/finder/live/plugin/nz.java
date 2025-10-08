package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class nz implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f107657d;

    public nz(oz ozVar) {
        this.f107657d = ozVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oz ozVar = this.f107657d;
        if (((zd2.e0) ozVar.P0(zd2.e0.class)).D3()) {
            ozVar.t1();
        } else if (ozVar.C1()) {
            ozVar.u1();
        } else {
            ozVar.v1();
        }
    }
}

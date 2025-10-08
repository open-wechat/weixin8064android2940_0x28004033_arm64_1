package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class cv implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ev f106277d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f106278e;

    public cv(ev evVar, ViewGroup viewGroup) {
        this.f106277d = evVar;
        this.f106278e = viewGroup;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.f fVar = (zd2.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoForViewPlugin", "onVideoPlayStateChange: " + fVar, null);
        int i16 = fVar == null ? -1 : bv.f106169a[fVar.ordinal()];
        ev evVar = this.f106277d;
        if (i16 == 1) {
            evVar.K0(evVar.f106572t);
        } else {
            if (i16 != 2) {
                return;
            }
            evVar.f106572t = this.f106278e.getVisibility();
            evVar.K0(8);
        }
    }
}

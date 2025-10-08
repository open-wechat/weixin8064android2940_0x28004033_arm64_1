package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.view.FinderMaxSizeLayout;

/* loaded from: classes3.dex */
public final class oe implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107720d;

    public oe(vf vfVar) {
        this.f107720d = vfVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        vf vfVar = this.f107720d;
        if (!vfVar.v0()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[commentHeightChange] reInitHeight change", null);
            ((zd2.t4) vfVar.S0().a(zd2.t4.class)).A.postValue(null);
        } else {
            int i16 = FinderMaxSizeLayout.f109750n;
            vfVar.f108695w.b((int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 0.3d), true);
        }
    }
}

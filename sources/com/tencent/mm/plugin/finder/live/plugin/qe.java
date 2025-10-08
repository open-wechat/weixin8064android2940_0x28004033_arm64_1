package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class qe implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f107979d;

    public qe(vf vfVar) {
        this.f107979d = vfVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[liveBubbleShowStatusLiveData] " + ((Boolean) obj), null);
        this.f107979d.F.notifyDataSetChanged();
    }
}

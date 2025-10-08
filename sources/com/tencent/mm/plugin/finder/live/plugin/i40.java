package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class i40 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f106956d;

    public i40(v40 v40Var) {
        this.f106956d = v40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        v40 v40Var = this.f106956d;
        com.tencent.mm.sdk.platformtools.m2.j(v40Var.f108630s, "[liveBubbleShowStatusLiveData] " + bool, null);
        v40Var.E1(Boolean.valueOf(bool.booleanValue() ^ true));
    }
}

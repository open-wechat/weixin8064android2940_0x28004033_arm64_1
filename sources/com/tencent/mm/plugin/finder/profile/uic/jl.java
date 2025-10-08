package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class jl implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kl f117012a;

    public jl(kl klVar) {
        this.f117012a = klVar;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingProfileFragmentUIC", "OpenLiteApp fail", null);
        tw4.u7.makeText(this.f117012a.getActivity(), R.string.ggb, 0).show();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingProfileFragmentUIC", "OpenLiteApp success", null);
    }
}

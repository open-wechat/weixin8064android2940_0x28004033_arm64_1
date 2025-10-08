package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes6.dex */
public final class bc extends com.tencent.mm.network.r0 {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePrecheckLicenseUI f103967d;

    public bc(FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI) {
        this.f103967d = finderLivePrecheckLicenseUI;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "licenseLoadUrl onNetworkChange status:" + i16 + '!', null);
        FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI = this.f103967d;
        finderLivePrecheckLicenseUI.U6(finderLivePrecheckLicenseUI.f103620z);
    }
}

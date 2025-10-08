package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.Button;

/* loaded from: classes6.dex */
public final class cc implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePrecheckLicenseUI f104008d;

    public cc(FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI) {
        this.f104008d = finderLivePrecheckLicenseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI = this.f104008d;
        finderLivePrecheckLicenseUI.A--;
        finderLivePrecheckLicenseUI.W6();
        if (finderLivePrecheckLicenseUI.A > 0) {
            return true;
        }
        Button button = finderLivePrecheckLicenseUI.f103615u;
        if (button == null) {
            return false;
        }
        button.setEnabled(true);
        return false;
    }
}

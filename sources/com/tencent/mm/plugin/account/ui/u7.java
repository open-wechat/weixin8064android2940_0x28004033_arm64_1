package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.MMFBAuthUI;

/* loaded from: classes11.dex */
public final class u7 implements com.tencent.mm.ui.mmfb.sdk.k {

    /* renamed from: a */
    public final /* synthetic */ MMFBAuthUI f69857a;

    public u7(MMFBAuthUI mMFBAuthUI, MMFBAuthUI.AnonymousClass1 anonymousClass1) {
        this.f69857a = mMFBAuthUI;
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void b(Bundle bundle) {
        MMFBAuthUI mMFBAuthUI = this.f69857a;
        mMFBAuthUI.f69146n = mMFBAuthUI.f69140e.f196073a;
        rg0.j1.u().d().w(65830, mMFBAuthUI.f69146n);
        if (mMFBAuthUI.f69140e.f196074b != 0) {
            rg0.j1.u().d().w(65832, Long.valueOf(mMFBAuthUI.f69140e.f196074b));
        }
        mMFBAuthUI.M6();
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void c(com.tencent.mm.ui.mmfb.sdk.h hVar) {
        hVar.getMessage();
        String message = hVar.getMessage();
        MMFBAuthUI mMFBAuthUI = this.f69857a;
        tw4.e1.r(mMFBAuthUI, message, mMFBAuthUI.getString(R.string.bdd));
        String[] strArr = MMFBAuthUI.f69139r;
        mMFBAuthUI.N6(false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 3L, 1L, false);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void d(com.tencent.mm.ui.mmfb.sdk.n nVar) {
        String str = nVar.f196079e;
        String message = nVar.getMessage();
        MMFBAuthUI mMFBAuthUI = this.f69857a;
        tw4.e1.r(mMFBAuthUI, message, mMFBAuthUI.getString(R.string.bdd));
        String[] strArr = MMFBAuthUI.f69139r;
        mMFBAuthUI.N6(false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 2L, 1L, false);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void onCancel() {
        String[] strArr = MMFBAuthUI.f69139r;
        this.f69857a.N6(false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 4L, 1L, false);
    }
}

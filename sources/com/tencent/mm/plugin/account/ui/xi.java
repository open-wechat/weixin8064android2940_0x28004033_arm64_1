package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class xi implements com.tencent.mm.ui.mmfb.sdk.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WelcomeActivity f69961a;

    public xi(WelcomeActivity welcomeActivity) {
        this.f69961a = welcomeActivity;
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void b(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WelcomeActivity", "facebook login success", null);
        String[] strArr = WelcomeActivity.f69382i;
        WelcomeActivity welcomeActivity = this.f69961a;
        welcomeActivity.getClass();
        rg0.j1.e().g(new wi(welcomeActivity));
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void c(com.tencent.mm.ui.mmfb.sdk.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WelcomeActivity", "facebook-android login error! %s", hVar.getMessage());
        WelcomeActivity welcomeActivity = this.f69961a;
        tw4.e1.r(welcomeActivity, welcomeActivity.getString(R.string.c88), "");
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void d(com.tencent.mm.ui.mmfb.sdk.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WelcomeActivity", "facebook-android login error! %s", nVar.getMessage());
        WelcomeActivity welcomeActivity = this.f69961a;
        tw4.e1.r(welcomeActivity, welcomeActivity.getString(R.string.c88), "");
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void onCancel() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WelcomeActivity", "facebook login cancel", null);
    }
}

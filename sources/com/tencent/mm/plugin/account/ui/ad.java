package com.tencent.mm.plugin.account.ui;

import android.content.Intent;

/* loaded from: classes13.dex */
public class ad implements com.tencent.mm.ui.rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileVerifyUI f69413a;

    public ad(MobileVerifyUI mobileVerifyUI) {
        this.f69413a = mobileVerifyUI;
    }

    @Override // com.tencent.mm.ui.rc
    public void a(int i16, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileVerifyUI", "onActivityResult() called with: resultCode = [" + i16 + "], data = [" + intent + "]", null);
        if (i16 == -1) {
            MobileVerifyUI mobileVerifyUI = this.f69413a;
            if (intent != null) {
                mobileVerifyUI.f69229r = intent.getStringExtra("INTENT_KEY_LANGUAGE_CODE");
            }
            int i17 = MobileVerifyUI.C;
            mobileVerifyUI.f69219e.a();
            mobileVerifyUI.f69233v.a(id.DoSend);
        }
    }
}

package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class ja implements com.tencent.mm.ui.rc {

    /* renamed from: a */
    public final /* synthetic */ v9 f69635a;

    public ja(v9 v9Var) {
        this.f69635a = v9Var;
    }

    @Override // com.tencent.mm.ui.rc
    public void a(int i16, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileInputIndepPassLoginLogic", "onActivityResult() called with: resultCode = [" + i16 + "], data = [" + intent + "]", null);
        if (i16 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("INTENT_KEY_LANGUAGE_CODE") : "zh-TW";
            v9 v9Var = this.f69635a;
            v9Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileInputIndepPassLoginLogic", "requestVoicePhone() called with: diaLang = [" + stringExtra + "]", null);
            qu0.g gVar = new qu0.g(v9Var.f69893g, 16, "", 1, stringExtra, 3);
            rg0.j1.d().g(gVar);
            MobileInputUI mobileInputUI = v9Var.f69890d;
            mobileInputUI.f69186o = tw4.e1.P(mobileInputUI, mobileInputUI.getString(R.string.yv), v9Var.f69890d.getString(R.string.zq), true, true, new ka(v9Var, gVar));
        }
    }
}

package com.tencent.mm.pluginsdk.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;

@tw4.a(3)
/* loaded from: classes9.dex */
public abstract class AutoLoginActivity extends MMActivity {
    public boolean K6() {
        dr.d0 d0Var = (dr.d0) bv4.n0.c(dr.d0.class);
        Intent intent = getIntent();
        Class<?> cls = getClass();
        ((cr.a) d0Var).getClass();
        if (rg0.j1.b().n() && !rg0.m.s()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AccountSdkFeatureService", "not login", null);
        Intent intent2 = new Intent(this, cls);
        intent2.putExtras(intent);
        intent2.addFlags(67108864);
        intent2.setDataAndType(intent.getData(), intent.getType());
        intent2.setAction(intent.getAction());
        Intent intent3 = new Intent();
        intent3.putExtras(intent);
        oq4.l.C(this, "account", "com.tencent.mm.plugin.account.ui.SimpleLoginUI", intent3, intent2);
        return true;
    }

    public final void L6(int i16) {
        if (i16 == -1) {
            M6(p.LOGIN_OK, getIntent());
            return;
        }
        if (i16 == 0) {
            K6();
            return;
        }
        if (i16 == 1) {
            M6(p.LOGIN_CANCEL, getIntent());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoLoginActivity", "onNewIntent, should not reach here, resultCode = " + i16, null);
        M6(p.LOGIN_FAIL, getIntent());
    }

    public abstract void M6(p pVar, Intent intent);

    public abstract boolean N6(Intent intent);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitleVisibility(8);
        Intent intent = getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoLoginActivity", "onCreate intent is null", null);
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoLoginActivity", "onCreate, intent action = " + intent.getAction(), null);
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "wizard_activity_result_code", -2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoLoginActivity", "onCreate, resultCode = " + iG, null);
        if (iG != -2) {
            L6(iG);
            return;
        }
        if (!N6(intent)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoLoginActivity", "preLogin fail, no need to process", null);
            finish();
        } else if (!K6()) {
            M6(p.LOGIN_OK, intent);
        } else {
            finish();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoLoginActivity", "not login, go to SimpleLogin", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        super.onNewIntent(intent);
        setIntent(intent);
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "wizard_activity_result_code", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoLoginActivity", "onNewIntent, resultCode = " + iG, null);
        L6(iG);
    }
}

package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMWizardActivity;

@tw4.a(7)
/* loaded from: classes7.dex */
public class AppBrandRedirectUI extends MMActivity {

    /* renamed from: e */
    public int f84181e = 0;

    /* renamed from: f */
    public boolean f84182f = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        cv0.a aVarA;
        super.onCreate(bundle);
        com.tencent.mm.ui.n9.e(getWindow());
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "onCreate", null);
        setResult(0);
        if (getIntent().getIntExtra("key_from_scene", -1) != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("AppBrandRedirectUI", "from scene is illegal, finish activity", null);
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "start to bind phone number", null);
        Intent intent = new Intent();
        intent.setClassName(this, "com.tencent.mm.plugin.account.bind.ui.BindMContactUI");
        intent.putExtra("WizardRootClass", getClass().getName());
        intent.putExtra("bind_scene", 5);
        String simCountryIso = ((TelephonyManager) getContext().getSystemService("phone")).getSimCountryIso();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(simCountryIso) && (aVarA = cv0.b.a(simCountryIso)) != null) {
            intent.putExtra("country_name", aVarA.f206380c);
            intent.putExtra("couttry_code", aVarA.f206379b);
        }
        MMWizardActivity.O6(this, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.e("AppBrandRedirectUI", "onKeyDown KEYCODE_BACK, result cancel, finishUI", null);
            setResult(0);
            finish();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "onNewIntent", null);
        super.onNewIntent(intent);
        if (intent != null) {
            int intExtra = intent.getIntExtra("wizard_activity_result_code", 0);
            this.f84181e = intExtra;
            setResult(intExtra);
            com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "result:%d, finish activity", Integer.valueOf(this.f84181e));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "intent is null", null);
            setResult(0);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "onResume", null);
        if (!this.f84182f) {
            this.f84182f = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandRedirectUI", "onResume, RESULT_CANCELED  finish activity", null);
        setResult(0);
        finish();
    }
}

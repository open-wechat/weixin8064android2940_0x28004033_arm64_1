package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.dz;
import wq4.yu4;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletResetPwdAdapterUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public String f168924e = "";

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentViewVisibility(8);
        String stringExtra = getIntent().getStringExtra("reset_pwd_token");
        this.f168924e = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletResetPwdAdapterUI", "token_by_resetPwd %s", stringExtra);
        addSceneEndListener(580);
        if (getIntent() == null) {
            setResult(0);
            finish();
        } else {
            jf4.d dVar = new jf4.d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), 13, "setWCPayPassword", getIntent().getIntExtra("pay_channel", 0));
            dVar.setProcessName("RemittanceProcess");
            doSceneForceProgress(dVar);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(580);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        int intExtra = intent.getIntExtra("RESET_PWD_USER_ACTION", 0);
        if (intExtra == 1) {
            setResult(-1);
            finish();
        } else if (intExtra == 2) {
            setResult(-1000);
            finish();
        } else {
            setResult(0);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            setResult(-1000);
            tw4.e1.S(this, str);
            finish();
            return true;
        }
        if (!(n1Var instanceof jf4.d)) {
            return false;
        }
        jf4.d dVar = (jf4.d) n1Var;
        mq4.x.f306284a = dVar.K();
        Bundle bundle = new Bundle();
        bundle.putString("kreq_token", this.f168924e);
        yu4 yu4Var = ((dz) dVar.f279658e.f66621b.f66604a).f397778g;
        if (yu4Var != null) {
            bundle.putString("key_pwd_title", yu4Var.f415540d);
            bundle.putString("key_pwd_desc", yu4Var.f415541e);
        }
        com.tencent.mm.wallet_core.a.j(this, we4.m.class, bundle, null);
        return true;
    }
}

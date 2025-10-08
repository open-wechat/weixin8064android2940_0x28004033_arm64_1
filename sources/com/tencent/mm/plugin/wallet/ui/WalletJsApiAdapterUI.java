package com.tencent.mm.plugin.wallet.ui;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.pay.c0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import jf4.d;
import mq4.p;
import mq4.x;
import oq4.l;
import rg0.j1;
import tw4.a;
import tw4.e1;
import ye4.i;
import ye4.j;

@a(7)
/* loaded from: classes10.dex */
public class WalletJsApiAdapterUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public String f169118e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f169119f = "";

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            setResult(-1);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iIntValue;
        super.onCreate(bundle);
        setContentViewVisibility(8);
        if (getIntent().getIntExtra("from_hk", 0) == 1 && (iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue()) != 8) {
            m2.j("MicroMsg.WalletJsApiAdapterUI", "user wallet region is %s, not HK, show tips and ret fail", Integer.valueOf(iIntValue));
            r1 r1Var = new r1(getContext());
            r1Var.g(getContext().getString(R.string.hei));
            r1Var.l(new i(this));
            r1Var.n(getContext().getString(R.string.kl_));
            r1Var.o();
            return;
        }
        this.f169118e = getIntent().getStringExtra("intent_jump_package");
        this.f169119f = getIntent().getStringExtra("intent_jump_ui");
        addSceneEndListener(580);
        if (getIntent() == null) {
            setResult(0);
            finish();
            return;
        }
        int intExtra = getIntent().getIntExtra("source_type", 1);
        m2.j("MicroMsg.WalletJsApiAdapterUI", "do check jsapi: %s", Integer.valueOf(intExtra));
        d dVar = intExtra == 1 ? new d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), getIntent().getIntExtra("jsapi_scene", 0), "openWCPayCardList", getIntent().getIntExtra("pay_channel", 0)) : intExtra == 2 ? new d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getIntExtra("jsapi_scene", 0), getIntent().getStringExtra("wxapp_username"), getIntent().getStringExtra("wxapp_path"), getIntent().getStringExtra("command_word"), getIntent().getIntExtra("pay_channel", 0)) : null;
        if (dVar != null) {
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
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.WalletJsApiAdapterUI", "onSceneEnd errType %s errCode %s errMsg %s scene %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (i16 != 0 || i17 != 0) {
            setResult(-1000);
            e1.S(this, str);
            finish();
            return true;
        }
        if (!(n1Var instanceof d)) {
            return false;
        }
        x.f306284a = ((d) n1Var).K();
        if (!x8.K0(this.f169119f) && this.f169119f.equals(c0.NAME)) {
            ((p) n0.c(p.class)).startHKOfflinePrePayFromJsApi(this, getIntent().getStringExtra("packageExt"));
            setResult(-1);
            finish();
        } else if (!x8.K0(this.f169119f) && this.f169119f.equals("requestHKCashier")) {
            ((p) n0.c(p.class)).requestHKCashierNotify(this, getIntent().getStringExtra("packageExt"));
            setResult(-1);
            finish();
        } else if (!x8.K0(this.f169119f) && this.f169119f.equals(s.NAME)) {
            ((p) n0.c(p.class)).startGetEncryptHKPasswd(getIntent().getStringExtra("packageExt"), new j(this));
        } else if (x8.K0(this.f169118e) || x8.K0(this.f169119f)) {
            setResult(-1);
            finish();
        } else {
            Intent intent = new Intent();
            intent.putExtra("intent_finish_self", true);
            l.n(this, this.f169118e, this.f169119f, intent, 1);
        }
        return true;
    }
}

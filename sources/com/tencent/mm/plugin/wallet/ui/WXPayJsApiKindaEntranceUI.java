package com.tencent.mm.plugin.wallet.ui;

import android.os.Bundle;
import com.tencent.kinda.framework.jsapi.IPCInvoke_KindaJSInvoke;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.pa;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import rd5.t0;
import tw4.a;
import ye4.e;
import ye4.f;
import ye4.h;

@a(7)
/* loaded from: classes7.dex */
public class WXPayJsApiKindaEntranceUI extends WalletBaseUI {

    /* renamed from: e */
    public boolean f169113e = false;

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
        if (getIntent() == null) {
            setResult(0);
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("jsapiName");
        if (stringExtra.equals(pa.NAME)) {
            d0.d(z9.f182649a, getIntent().getExtras(), IPCInvoke_KindaJSInvoke.class, new e(this));
        } else if (stringExtra.equals("requestKidsPayRechargePayment")) {
            d0.d(z9.f182649a, getIntent().getExtras(), IPCInvoke_KindaJSInvoke.class, new f(this));
        } else if (!stringExtra.equals("requestSnsPayment")) {
            finish();
        } else {
            d0.d(z9.f182649a, getIntent().getExtras(), IPCInvoke_KindaJSInvoke.class, new f(this));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f169113e = false;
        ((t0) t0.f344539d).A("WXPayJsApiKindaEntranceUIObserver");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f169113e = true;
        ((t0) t0.f344539d).k(new h(this), 6000L, "WXPayJsApiKindaEntranceUIObserver");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}

package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.wallet.api.JsApiRequestWCPayRealnameVerifyParameter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.dz;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletRealNameProcessProxyUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public String f169206e;

    /* renamed from: f, reason: collision with root package name */
    public String f169207f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f169208g = new IListener<WalletRealNameResultNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.WalletRealNameProcessProxyUI.1
        {
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = (WalletRealNameResultNotifyEvent) iEvent;
            WalletRealNameProcessProxyUI walletRealNameProcessProxyUI = WalletRealNameProcessProxyUI.this;
            walletRealNameProcessProxyUI.f169208g.dead();
            int i16 = walletRealNameResultNotifyEvent.f52314g.f214693a;
            if (i16 == -1 || i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "WalletRealNameProcessProxyUI finish", null);
                int i17 = walletRealNameResultNotifyEvent.f52314g.f214693a;
                if (i17 == -1) {
                    walletRealNameProcessProxyUI.setResult(-1);
                } else if (i17 == 0) {
                    walletRealNameProcessProxyUI.setResult(0);
                }
                walletRealNameProcessProxyUI.finish();
            }
            return false;
        }
    };

    public void L6(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "goRealNameUI", null);
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "goRealNameUI, param is null", null);
            bundle = new Bundle();
        }
        bundle.putString("key_realname_scene", this.f169207f);
        bundle.putString("key_realname_sessionid", this.f169206e);
        bundle.putString("realname_verify_process_jump_plugin", "wallet_core");
        bundle.putString("realname_verify_process_jump_activity", ".id_verify.WalletRealNameProcessProxyUI");
        bundle.putBoolean("process_finish_stay_orgpage", false);
        bundle.putParcelable("JsApiRequestWCPayRealnameVerifyParameter", (JsApiRequestWCPayRealnameVerifyParameter) getIntent().getParcelableExtra("JSAPI_TYPE_TINYAPP_PARAMETER"));
        bundle.putInt("realname_verify_process_from_scene", getIntent().getIntExtra("realname_verify_process_from_scene", 10));
        com.tencent.mm.wallet_core.a.j(this, a.class, bundle, new w0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        int intExtra;
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "on create", null);
        addSceneEndListener(580);
        this.f169208g.alive();
        Bundle input = getInput();
        if (input != null) {
            intExtra = input.getInt("realname_scene", 0);
            string = input.getString("JSAPI_TYPE", "");
        } else {
            string = "";
            intExtra = 0;
        }
        if (intExtra == 0) {
            intExtra = getIntent().getIntExtra("realname_scene", 0);
        }
        if (string.equals("JSAPI_TYPE_TINYAPP")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "from tiny app jsapi, do NetSceneCheckPayJsapi", null);
            doSceneForceProgress(new jf4.d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), 8, getIntent().getStringExtra("wxapp_username"), getIntent().getStringExtra("wxapp_path"), getIntent().getStringExtra("command_word"), 0));
        } else {
            if (intExtra != 1) {
                L6(input);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "from jsapi, do NetSceneCheckPayJsapi", null);
            if (getIntent() == null) {
                tw4.e1.F(this, x8.K0("") ? getString(R.string.l0g) : "", null, false, new x0(this));
            } else {
                doSceneForceProgress(new jf4.d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), getInput().getInt("realname_scene") == 2 ? 12 : 8, "idCardRealnameVerify", getIntent().getIntExtra("pay_channel", 0)));
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(580);
        this.f169208g.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "onNewIntent", null);
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null && extras.getBoolean("key_is_realname_verify_process") && extras.getInt("realname_verify_process_ret", 0) == -1) {
            setResult(-1);
        } else {
            setResult(0);
        }
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof jf4.d)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletRealNameProcessProxyUI", "NetSceneCheckPayJsapi resp,errType = " + i16 + ",errCode=" + i17, null);
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        jf4.d dVar = (jf4.d) n1Var;
        mq4.x.f306284a = dVar.K();
        com.tencent.mm.protobuf.f fVar = dVar.f279658e.f66621b.f66604a;
        this.f169206e = ((dz) fVar).f397782n;
        this.f169207f = ((dz) fVar).f397783o;
        L6(getInput());
        return true;
    }
}

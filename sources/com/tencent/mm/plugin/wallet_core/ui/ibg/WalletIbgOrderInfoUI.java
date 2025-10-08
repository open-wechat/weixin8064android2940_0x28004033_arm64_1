package com.tencent.mm.plugin.wallet_core.ui.ibg;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.zh;
import kf4.c;
import mq4.p;
import tw4.a;

@a(3)
/* loaded from: classes10.dex */
public class WalletIbgOrderInfoUI extends WalletBaseUI {

    /* renamed from: o, reason: collision with root package name */
    public static Orders f170310o;

    /* renamed from: e, reason: collision with root package name */
    public String f170311e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f170312f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f170313g = null;

    /* renamed from: h, reason: collision with root package name */
    public String f170314h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f170315i = null;

    /* renamed from: m, reason: collision with root package name */
    public String f170316m = null;

    /* renamed from: n, reason: collision with root package name */
    public String f170317n = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d2d;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            if (i16 == 1) {
                JsapiResultEvent jsapiResultEvent = new JsapiResultEvent();
                zh zhVar = jsapiResultEvent.f51796g;
                zhVar.f214742a = 25;
                zhVar.f214743b = -1;
                zhVar.f214744c = new Intent();
                jsapiResultEvent.e();
            }
            setResult(-1);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1565);
        this.f170311e = getIntent().getStringExtra("appId");
        this.f170312f = getIntent().getStringExtra("nonceStr");
        this.f170313g = getIntent().getStringExtra("timeStamp");
        this.f170314h = getIntent().getStringExtra("packageExt");
        this.f170315i = getIntent().getStringExtra("paySignature");
        this.f170316m = getIntent().getStringExtra("signtype");
        this.f170317n = getIntent().getStringExtra("url");
        Bundle bundle2 = new Bundle();
        bundle2.putString("appid", this.f170311e);
        bundle2.putString(AppMeasurement.Param.TIMESTAMP, this.f170313g);
        bundle2.putString("nonce_str", this.f170312f);
        bundle2.putString("package", this.f170314h);
        bundle2.putString("sign_type", this.f170316m);
        bundle2.putString("pay_sign", this.f170315i);
        bundle2.putString("webview_url", this.f170317n);
        if (((p) n0.c(p.class)).startPayIBGJsGetSuccPageUseCase(this, bundle2)) {
            return;
        }
        doSceneForceProgress(new c(this.f170311e, this.f170312f, this.f170313g, this.f170314h, this.f170315i, this.f170316m, this.f170317n));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1565);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        m2.j("MicroMsg.WalletIbgOrderInfoUI", "onSceneEnd, errType: %s, errCode: %s, errMsg: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (n1Var instanceof c) {
            removeSceneEndListener(1565);
            if (i16 == 0 && i17 == 0) {
                c cVar = (c) n1Var;
                Orders orders = cVar.f289123f;
                f170310o = orders;
                int i18 = cVar.f289124g;
                m2.j("MicroMsg.WalletIbgOrderInfoUI", "gotoIbgOrderInfoUI, useNewPage: %s, orders: %s", Integer.valueOf(i18), orders);
                if (i18 == 1) {
                    Intent intent = new Intent(this, (Class<?>) WalletIbgOrderInfoNewUI.class);
                    intent.putExtra("key_orders", orders);
                    startActivityForResult(intent, 1);
                } else {
                    Intent intent2 = new Intent(this, (Class<?>) WalletIbgOrderInfoOldUI.class);
                    intent2.putExtra("key_orders", orders);
                    startActivityForResult(intent2, 2);
                }
                return true;
            }
            setResult(0);
            finish();
        }
        setResult(0);
        finish();
        return false;
    }
}

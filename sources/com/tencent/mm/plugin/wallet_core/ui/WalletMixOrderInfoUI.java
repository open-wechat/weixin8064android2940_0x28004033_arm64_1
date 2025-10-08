package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetPaidOrderDetailEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.events.WebViewCloseWindowEvent;
import com.tencent.mm.autogen.events.WebViewWillCloseWindowEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.j10;
import dl.r10;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hq;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletMixOrderInfoUI extends WalletBaseUI {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f169969w = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f169970e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f169971f;

    /* renamed from: g, reason: collision with root package name */
    public hq f169972g;

    /* renamed from: h, reason: collision with root package name */
    public int f169973h;

    /* renamed from: r, reason: collision with root package name */
    public int f169980r;

    /* renamed from: u, reason: collision with root package name */
    public final IListener f169983u;

    /* renamed from: v, reason: collision with root package name */
    public final IListener f169984v;

    /* renamed from: i, reason: collision with root package name */
    public String f169974i = null;

    /* renamed from: m, reason: collision with root package name */
    public String f169975m = null;

    /* renamed from: n, reason: collision with root package name */
    public String f169976n = null;

    /* renamed from: o, reason: collision with root package name */
    public String f169977o = null;

    /* renamed from: p, reason: collision with root package name */
    public String f169978p = null;

    /* renamed from: q, reason: collision with root package name */
    public String f169979q = null;

    /* renamed from: s, reason: collision with root package name */
    public String f169981s = null;

    /* renamed from: t, reason: collision with root package name */
    public String f169982t = null;

    public WalletMixOrderInfoUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f169983u = new IListener<WebViewCloseWindowEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletMixOrderInfoUI.3
            {
                this.__eventId = -704562821;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "WebViewCloseWindowEvent mean canceled by user", null);
                WalletMixOrderInfoUI walletMixOrderInfoUI = WalletMixOrderInfoUI.this;
                if (walletMixOrderInfoUI.f169971f) {
                    WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
                    String str = walletMixOrderInfoUI.f169974i;
                    r10 r10Var = walletPayResultEvent.f52306g;
                    r10Var.f213972d = str;
                    r10Var.f213971c = 0;
                    walletPayResultEvent.e();
                    walletMixOrderInfoUI.finish();
                }
                return false;
            }
        };
        this.f169984v = new IListener<WalletGetPaidOrderDetailEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletMixOrderInfoUI.4
            {
                this.__eventId = -1345618028;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                WalletGetPaidOrderDetailEvent walletGetPaidOrderDetailEvent = (WalletGetPaidOrderDetailEvent) iEvent;
                if (!(walletGetPaidOrderDetailEvent instanceof WalletGetPaidOrderDetailEvent)) {
                    return false;
                }
                dead();
                j10 j10Var = walletGetPaidOrderDetailEvent.f52298g;
                String str = j10Var.f213215a;
                WalletMixOrderInfoUI walletMixOrderInfoUI = WalletMixOrderInfoUI.this;
                walletMixOrderInfoUI.f169975m = str;
                walletMixOrderInfoUI.f169976n = j10Var.f213216b;
                walletMixOrderInfoUI.f169977o = j10Var.f213217c;
                walletMixOrderInfoUI.f169978p = j10Var.f213218d;
                walletMixOrderInfoUI.f169979q = j10Var.f213219e;
                int i16 = j10Var.f213220f;
                walletMixOrderInfoUI.f169980r = i16;
                walletMixOrderInfoUI.f169981s = j10Var.f213221g;
                walletMixOrderInfoUI.f169982t = j10Var.f213222h;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "WalletGetPaidOrderDetailEvent callback\uff1aprepayId:%s, payScene\uff1a%s, reqKey:%s", walletMixOrderInfoUI.f169974i, Integer.valueOf(i16), walletMixOrderInfoUI.f169979q);
                if (walletMixOrderInfoUI.N6(1)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "startOverseaWalletSuccPageUseCase is true, go kinda", null);
                } else {
                    if (walletMixOrderInfoUI.f169980r == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(walletMixOrderInfoUI.f169974i) && (com.tencent.mm.sdk.platformtools.x8.K0(walletMixOrderInfoUI.f169979q) || walletMixOrderInfoUI.f169979q.equals(walletMixOrderInfoUI.f169974i))) {
                        walletMixOrderInfoUI.doSceneForceProgress(new nf4.a(walletMixOrderInfoUI.f169975m, walletMixOrderInfoUI.f169976n, walletMixOrderInfoUI.f169977o, walletMixOrderInfoUI.f169978p, walletMixOrderInfoUI.f169979q, walletMixOrderInfoUI.f169980r, walletMixOrderInfoUI.f169981s, walletMixOrderInfoUI.f169982t));
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    if (z16) {
                        walletMixOrderInfoUI.f169971f = false;
                        walletMixOrderInfoUI.L6(walletMixOrderInfoUI, walletMixOrderInfoUI.getString(R.string.ktc), 0);
                    }
                }
                return true;
            }
        };
    }

    public final void L6(Context context, String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "showErrorAlert", null);
        if (!this.f169970e) {
            WebViewWillCloseWindowEvent webViewWillCloseWindowEvent = new WebViewWillCloseWindowEvent();
            webViewWillCloseWindowEvent.f52335g.f214203a = i16;
            webViewWillCloseWindowEvent.e();
        }
        com.tencent.mm.ui.widget.dialog.g0 g0VarF = tw4.e1.F(context, str, "", false, new c5(this, i16));
        if (g0VarF != null) {
            g0VarF.setCancelable(false);
        }
    }

    public final void M6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        com.tencent.mm.wallet_core.ui.r1.X(getContext(), intent, 1);
        this.f169983u.alive();
    }

    public final boolean N6(int i16) {
        Bundle bundle = new Bundle();
        bundle.putString("appid", this.f169975m);
        bundle.putString(AppMeasurement.Param.TIMESTAMP, this.f169976n);
        bundle.putString("nonce_str", this.f169977o);
        bundle.putString("package", this.f169978p);
        bundle.putInt("input_pay_scene", this.f169980r);
        bundle.putString("sign_type", this.f169981s);
        bundle.putString("pay_sign", this.f169982t);
        bundle.putString("req_key", this.f169979q);
        bundle.putInt("origin_pay_scene", i16);
        bundle.putString("order_id", this.f169974i);
        bundle.putInt("retry_max_count", this.f169972g.f400957e);
        bundle.putInt("retry_interval_seconds", this.f169972g.f400956d);
        bundle.putString("retry_default_wording", this.f169972g.f400958f);
        return ((mq4.p) bv4.n0.c(mq4.p.class)).startOverseaWalletSuccPageUseCase(this, bundle);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "finish", null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d2d;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == 0 && this.f169971f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "onActivityResult, mIsPending is true", null);
            this.f169984v.dead();
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            String str = this.f169974i;
            r10 r10Var = walletPayResultEvent.f52306g;
            r10Var.f213972d = str;
            r10Var.f213971c = 0;
            walletPayResultEvent.e();
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        hq hqVar = new hq();
        this.f169972g = hqVar;
        hqVar.f400957e = intent.getIntExtra("max_count", 3);
        this.f169972g.f400956d = intent.getIntExtra("inteval_time", 4);
        this.f169972g.f400958f = intent.getStringExtra("default_wording");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f169972g.f400958f)) {
            this.f169972g.f400958f = getString(R.string.kkk);
        }
        this.f169973h = this.f169972g.f400957e;
        boolean booleanExtra = intent.getBooleanExtra("is_jsapi_offline_pay", false);
        this.f169970e = booleanExtra;
        this.f169971f = true;
        if (!booleanExtra) {
            String stringExtra = intent.getStringExtra("pay_gate_url");
            boolean booleanExtra2 = intent.getBooleanExtra("need_dialog", false);
            String stringExtra2 = intent.getStringExtra("dialog_text");
            String stringExtra3 = intent.getStringExtra("prepayId");
            this.f169974i = stringExtra3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", " prepayId:%s \uff0cneed_dialog:%s", stringExtra3, Boolean.valueOf(booleanExtra2));
            if (booleanExtra2) {
                tw4.e1.t(this, stringExtra2, "", new a5(this, stringExtra), new b5(this)).setCancelable(false);
            } else {
                M6(stringExtra);
            }
            this.f169984v.alive();
            return;
        }
        this.f169975m = getIntent().getStringExtra("appId");
        this.f169976n = getIntent().getStringExtra("timeStamp");
        this.f169977o = getIntent().getStringExtra("nonceStr");
        this.f169978p = getIntent().getStringExtra("packageExt");
        this.f169979q = getIntent().getStringExtra("reqKey");
        this.f169980r = getIntent().getIntExtra("payScene", -1);
        this.f169981s = getIntent().getStringExtra("signtype");
        this.f169982t = getIntent().getStringExtra("paySignature");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "start query offline walletmix succ page, prepayId:%s, payScene\uff1a%s, reqKey:%s", this.f169974i, Integer.valueOf(this.f169980r), this.f169979q);
        if (N6(2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", "startOverseaWalletSuccPageUseCase is true, go kinda", null);
        } else if (this.f169980r == 2 && com.tencent.mm.sdk.platformtools.x8.K0(this.f169974i)) {
            doSceneForceProgress(new nf4.a(this.f169975m, this.f169976n, this.f169977o, this.f169978p, this.f169979q, this.f169980r, this.f169981s, this.f169982t));
        } else {
            L6(this, getString(R.string.ktc), 0);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f169984v.dead();
        this.f169983u.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof nf4.a)) {
            return false;
        }
        if (i16 == 0 && i17 == 0) {
            this.f169971f = false;
            WebViewWillCloseWindowEvent webViewWillCloseWindowEvent = new WebViewWillCloseWindowEvent();
            webViewWillCloseWindowEvent.f52335g.f214203a = -1;
            webViewWillCloseWindowEvent.e();
            Orders orders = ((nf4.a) n1Var).f310964e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletMixOrderInfoUI", " go to WalletMixOrderInfoProxyUI", null);
            Intent intent = new Intent(this, (Class<?>) WalletMixOrderInfoProxyUI.class);
            intent.putExtra("key_orders", orders);
            intent.putExtra("prepayId", this.f169974i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletMixOrderInfoUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/wallet_core/ui/WalletMixOrderInfoUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            setResult(-1);
            finish();
        } else {
            int i18 = this.f169973h;
            if (i18 != 0) {
                this.f169973h = i18 - 1;
                doSceneForceProgress(new nf4.a(this.f169975m, this.f169976n, this.f169977o, this.f169978p, this.f169974i, this.f169980r, this.f169981s, this.f169982t), this.f169972g.f400956d);
            } else {
                this.f169971f = false;
                if (str.isEmpty()) {
                    str = this.f169972g.f400958f;
                }
                L6(this, str, 0);
            }
        }
        return true;
    }
}

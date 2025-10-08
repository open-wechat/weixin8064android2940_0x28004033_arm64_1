package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletCloseProgressEvent;
import com.tencent.mm.autogen.events.WalletPayResultForAppbrandGameEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.model.b1;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.wxmm.v2helper;
import dl.s10;
import java.util.ArrayList;
import nt0.w1;
import rg0.j1;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletIapUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f171063t = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f171067h;

    /* renamed from: m, reason: collision with root package name */
    public d f171069m;

    /* renamed from: n, reason: collision with root package name */
    public e f171070n;

    /* renamed from: o, reason: collision with root package name */
    public Dialog f171071o;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f171072p;

    /* renamed from: q, reason: collision with root package name */
    public final f f171073q;

    /* renamed from: r, reason: collision with root package name */
    public final f f171074r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f171075s;

    /* renamed from: e, reason: collision with root package name */
    public boolean f171064e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f171065f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f171066g = 1003;

    /* renamed from: i, reason: collision with root package name */
    public String f171068i = "0";

    public WalletIapUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f171072p = new IListener<WalletPayResultForAppbrandGameEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_index.ui.WalletIapUI.1
            {
                this.__eventId = -1513748107;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletPayResultForAppbrandGameEvent walletPayResultForAppbrandGameEvent = (WalletPayResultForAppbrandGameEvent) iEvent;
                Integer numValueOf = Integer.valueOf(walletPayResultForAppbrandGameEvent.f52307g.f214042b);
                s10 s10Var = walletPayResultForAppbrandGameEvent.f52307g;
                m2.j("MicroMsg.WalletIapUI", "walletPayResultListener onPayEnd payResult:%s, reqKey:%s,  comeFrom:%s,requestCode:%d", numValueOf, s10Var.f214043c, Integer.valueOf(s10Var.f214044d), Integer.valueOf(s10Var.f214045e));
                if (!x8.K0(s10Var.f214043c) && s10Var.f214043c.equalsIgnoreCase("key_from_scene_appbrandgame") && s10Var.f214044d == 1) {
                    Intent intent = s10Var.f214041a;
                    WalletIapUI walletIapUI = WalletIapUI.this;
                    if (intent == null || intent.getExtras() == null || s10Var.f214041a.getExtras().get("key_total_fee") == null) {
                        m2.j("MicroMsg.WalletIapUI", "no payAmount", null);
                    } else {
                        String string = s10Var.f214041a.getExtras().get("key_total_fee").toString();
                        walletIapUI.f171068i = string;
                        m2.j("MicroMsg.WalletIapUI", "has payAmount:%s", string);
                    }
                    d dVar = walletIapUI.f171069m;
                    if (dVar == null || !dVar.c(walletIapUI, s10Var.f214045e, s10Var.f214042b, s10Var.f214041a)) {
                        m2.e("MicroMsg.WalletIapUI", "havn't handle user action", null);
                        Intent intent2 = new Intent();
                        eg4.f fVarA = eg4.f.a(6);
                        intent2.putExtra("key_err_code", fVarA.f221201a);
                        intent2.putExtra("key_err_msg", fVarA.f221202b);
                        intent2.putExtra("key_launch_ts", c.f171102m);
                        walletIapUI.setResult(-1, intent2);
                        walletIapUI.finish();
                    }
                } else {
                    m2.j("MicroMsg.WalletIapUI", "FuncId %s,is not current request key || comeFrom:%s is not FINISH", "key_from_scene_appbrandgame", Integer.valueOf(s10Var.f214044d));
                }
                return true;
            }
        };
        this.f171073q = new y(this);
        this.f171074r = new z(this);
        this.f171075s = new IListener<WalletCloseProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_index.ui.WalletIapUI.4
            {
                this.__eventId = -917791906;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.WalletIapUI", "payListener callback to close progress", null);
                if (!(((WalletCloseProgressEvent) iEvent) instanceof WalletCloseProgressEvent)) {
                    m2.f("MicroMsg.WalletIapUI", "mismatched event", null);
                    return false;
                }
                int i16 = WalletIapUI.f171063t;
                WalletIapUI.this.K6();
                return true;
            }
        };
    }

    public final void K6() {
        m2.j("MicroMsg.WalletIapUI", "hideLoadingDialog!", null);
        Dialog dialog = this.f171071o;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f171071o.dismiss();
        this.f171071o = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.WalletIapUI", "finish", null);
        K6();
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.WalletIapUI", "onActivityResult resultCode : " + i17, null);
        if (intent == null || intent.getExtras() == null || intent.getExtras().get("key_total_fee") == null) {
            m2.j("MicroMsg.WalletIapUI", "no payAmount", null);
        } else {
            String string = intent.getExtras().get("key_total_fee").toString();
            this.f171068i = string;
            m2.j("MicroMsg.WalletIapUI", "has payAmount:%s", string);
        }
        d dVar = this.f171069m;
        if (dVar == null || !dVar.c(this, i16, i17, intent)) {
            m2.e("MicroMsg.WalletIapUI", "havn't handle user action", null);
            Intent intent2 = new Intent();
            eg4.f fVarA = eg4.f.a(6);
            intent2.putExtra("key_err_code", fVarA.f221201a);
            intent2.putExtra("key_err_msg", fVarA.f221202b);
            intent2.putExtra("key_launch_ts", c.f171102m);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.WalletIapUI", "onCreate", null);
        oj.g0(this);
        j1.i();
        j1.n().f345592b.a(v2helper.EMethodOutputVolumeGainEnable, this);
        j1.i();
        j1.n().f345592b.a(414, this);
        j1.i();
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.z.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z.CTRL_INDEX, this);
        if (getIntent().getIntExtra("key_action_type", 200001) == 200001) {
            m2.j("MicroMsg.WalletIapUI", "showLoadingDialog!", null);
            this.f171071o = b2.d(this, getString(R.string.f46576zq), true, new a0(this));
        }
        this.f171067h = getIntent().getBooleanExtra("key_is_mini_program", false);
        if (getIntent().getBooleanExtra("key_request_fullscreen", false)) {
            getWindow().addFlags(1024);
        }
        e eVar = new e();
        this.f171070n = eVar;
        eVar.f171128n = this.f171067h;
        if (getIntent().getBooleanExtra("key_force_google", false) || w1.z()) {
            this.f171069m = new c(this, this.f171070n, this.f171074r);
        } else {
            this.f171069m = new y0(this.f171070n, this.f171075s);
        }
        this.f171070n.f171127m = this.f171069m.a();
        this.f171072p.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.WalletIapUI", "onDestroy", null);
        K6();
        if (this.f171066g == 1003) {
            this.f171066g = 1001;
        }
        String stringExtra = getIntent() != null ? getIntent().getStringExtra("key_appid") : "";
        int i16 = !(this.f171069m instanceof y0) ? 1 : 0;
        long jF = (long) (x8.F(this.f171068i, 0.0d) * 100.0d);
        m2.j("MicroMsg.WalletIapUI", "reportPaymentState report(%s), isMiniProgram : %b, appid %s, walletType %s, currentScene %s, currentState %s, payAmount %s, payamount %s", 15751, Boolean.valueOf(this.f171067h), stringExtra, Integer.valueOf(i16), Integer.valueOf(this.f171065f), Integer.valueOf(this.f171066g), this.f171068i, Long.valueOf(jF));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(15751, Integer.valueOf(!this.f171067h ? 1 : 0), stringExtra, Integer.valueOf(i16), Integer.valueOf(this.f171065f), Integer.valueOf(this.f171066g), this.f171068i, Long.valueOf(jF));
        g0Var.idkeyStat(1044L, this.f171066g - 1000, 1L, false);
        int i17 = this.f171066g;
        if (i17 == 1001) {
            g0Var.idkeyStat(1044L, this.f171065f + 4, 1L, false);
        } else if (i17 == 1002) {
            g0Var.idkeyStat(1044L, this.f171065f + 8, 1L, false);
        }
        d dVar = this.f171069m;
        if (dVar != null) {
            dVar.b(this);
        }
        j1.i();
        j1.n().f345592b.s(v2helper.EMethodOutputVolumeGainEnable, this);
        j1.i();
        j1.n().f345592b.s(414, this);
        j1.i();
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.z.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z.CTRL_INDEX, this);
        this.f171072p.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        m2.j("MicroMsg.WalletIapUI", "onNewIntent", null);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n1 jVar;
        int i16;
        m2.j("MicroMsg.WalletIapUI", "onResume", null);
        super.onResume();
        m2.j("MicroMsg.WalletIapUI", "Handler jump", null);
        if (this.f171064e) {
            return;
        }
        this.f171064e = true;
        Intent intent = getIntent();
        if (intent.getIntExtra("key_action_type", 200001) == 200002) {
            m2.j("MicroMsg.WalletIapUI", "start to restore the purchase!", null);
            this.f171065f = 3;
            this.f171069m.e(this, true);
            return;
        }
        m2.j("MicroMsg.WalletIapUI", "start to doScene!", null);
        e eVar = this.f171070n;
        String stringExtra = intent.getStringExtra("key_product_id");
        eVar.f171126l = stringExtra;
        ((ArrayList) eVar.f171125k).add(stringExtra);
        this.f171070n.f171122h = intent.getStringExtra("key_price");
        this.f171070n.f171123i = intent.getStringExtra("key_currency_type");
        String stringExtra2 = intent.getStringExtra("key_ext_info");
        this.f171070n.f171119e = intent.getIntExtra("key_count", 1);
        String stringExtra3 = intent.getStringExtra("key_appid");
        String stringExtra4 = intent.getStringExtra("key_desc");
        String stringExtra5 = intent.getStringExtra("key_busiid");
        this.f171070n.f171129o = intent.getStringExtra("key_virtual_pay_sign");
        this.f171070n.f171130p = intent.getStringExtra("key_attach");
        this.f171070n.f171131q = intent.getStringExtra("key_extInfo");
        this.f171070n.f171132r = intent.getIntExtra("key_wxAppScene", -1);
        this.f171070n.f171133s = intent.getIntExtra("key_wxAppRawScene", -1);
        e eVar2 = this.f171070n;
        int iA = this.f171069m.a();
        if (eVar2.f171128n) {
            try {
                jVar = new eg4.j(iA, stringExtra3, eVar2.f171122h, stringExtra4, eVar2.f171119e, eVar2.f171123i, 13, stringExtra5, eVar2.f171129o, eVar2.f171130p, eVar2.f171131q);
            } catch (NumberFormatException e16) {
                m2.n("MicroMsg.IapData", e16, "NetSceneGetAndroidIapPackage Error priceLevel:" + eVar2.f171122h, new Object[0]);
                jVar = null;
            }
            i16 = -1;
        } else {
            String str = eVar2.f171126l;
            String str2 = eVar2.f171122h;
            String str3 = eVar2.f171123i;
            int i17 = eVar2.f171119e;
            i16 = -1;
            jVar = new b1(str, str2, str3, i17, iA, stringExtra2);
        }
        if (jVar != null) {
            j1.i();
            j1.n().f345592b.g(jVar);
            return;
        }
        m2.e("MicroMsg.WalletIapUI", "getPrepareNetScene error netScene is null", null);
        this.f171066g = 1002;
        eg4.f fVarA = eg4.f.a(8);
        Intent intent2 = new Intent();
        intent2.putExtra("key_err_code", fVarA.f221201a);
        intent2.putExtra("key_err_msg", fVarA.f221202b);
        setResult(i16, intent2);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.n1 r20) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_index.ui.WalletIapUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}

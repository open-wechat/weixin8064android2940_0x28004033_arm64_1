package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.kinda.gen.VoidBoolStringI32StringCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.JSAPIPayEndResultEvent;
import com.tencent.mm.autogen.events.WalletCloseProgressEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.events.WalletPayResultForAppbrandGameEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.r10;
import dl.s10;
import dl.sh;
import nt0.w1;
import rg0.j1;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletBrandUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: g */
    public o f171047g;

    /* renamed from: i */
    public WalletJsapiData f171049i;

    /* renamed from: n */
    public int f171051n;

    /* renamed from: p */
    public int f171053p;

    /* renamed from: v */
    public final IListener f171059v;

    /* renamed from: w */
    public final IListener f171060w;

    /* renamed from: e */
    public boolean f171045e = false;

    /* renamed from: f */
    public Dialog f171046f = null;

    /* renamed from: h */
    public n1 f171048h = null;

    /* renamed from: m */
    public final int f171050m = hashCode() & 65535;

    /* renamed from: o */
    public String f171052o = "";

    /* renamed from: q */
    public VoidBoolStringI32StringCallback f171054q = null;

    /* renamed from: r */
    public VoidCallback f171055r = null;

    /* renamed from: s */
    public boolean f171056s = false;

    /* renamed from: t */
    public int f171057t = 0;

    /* renamed from: u */
    public Intent f171058u = null;

    /* renamed from: com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI$2 */
    public class AnonymousClass2 extends IListener<WalletPayResultEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
            r10 r10Var = walletPayResultEvent.f52306g;
            if (r10Var.f213973e) {
                m2.s("MicroMsg.WalletBrandUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                return false;
            }
            Intent intent = r10Var.f213969a;
            if (intent != null && intent.getIntExtra("payScene", 0) == 8) {
                m2.s("MicroMsg.WalletBrandUI", "WalletPayResultEvent is from kinda offline pay", null);
                return false;
            }
            r10 r10Var2 = walletPayResultEvent.f52306g;
            int i16 = r10Var2.f213974f;
            WalletBrandUI walletBrandUI = WalletBrandUI.this;
            if (i16 == 2) {
                m2.j("MicroMsg.WalletBrandUI", "comeFrom walletmix, finish", null);
                walletBrandUI.setResult(r10Var2.f213971c, r10Var2.f213969a);
                walletBrandUI.finish();
            }
            m2.j("MicroMsg.WalletBrandUI", "onPayEnd payResult:%s, reqKey:%s,  comeFrom:%s", Integer.valueOf(r10Var2.f213971c), r10Var2.f213972d, Integer.valueOf(r10Var2.f213974f));
            o oVar = walletBrandUI.f171047g;
            if (oVar != null) {
                m2.j("MicroMsg.WalletBrandUI", "onPayEnd getGenPrepayFuncId:%d, getGenPrepayReqKey:%s,appbrandScene:%s", Integer.valueOf(oVar.a()), walletBrandUI.f171047g.c(), walletBrandUI.f171052o);
            }
            if (walletBrandUI.f171047g.a() != 398) {
                walletBrandUI.setResult(r10Var2.f213971c, r10Var2.f213969a);
                if (r10Var2.f213974f != 2) {
                    walletBrandUI.M6(r10Var2.f213971c, r10Var2.f213969a);
                }
                walletBrandUI.finish();
            } else if (x8.K0(r10Var2.f213972d) || !r10Var2.f213972d.equalsIgnoreCase(walletBrandUI.f171047g.c()) || r10Var2.f213974f != 1) {
                m2.j("MicroMsg.WalletBrandUI", "FuncId %d,is not current request key || comeFrom:%s is not FINISH", Integer.valueOf(walletBrandUI.f171047g.a()), Integer.valueOf(r10Var2.f213974f));
                if (!x8.K0(r10Var2.f213972d) && r10Var2.f213972d.equalsIgnoreCase(walletBrandUI.f171047g.c()) && r10Var2.f213971c == 0) {
                    walletBrandUI.finish();
                }
            } else if (x8.K0(walletBrandUI.f171052o) || !walletBrandUI.f171052o.equalsIgnoreCase("key_from_scene_appbrandgame")) {
                walletBrandUI.setResult(r10Var2.f213971c, r10Var2.f213969a);
                walletBrandUI.M6(r10Var2.f213971c, r10Var2.f213969a);
                walletBrandUI.finish();
            } else {
                walletBrandUI.L6(r10Var2.f213971c, r10Var2.f213969a);
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI$3 */
    public class AnonymousClass3 extends IListener<WalletCloseProgressEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -917791906;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletBrandUI walletBrandUI = WalletBrandUI.this;
            Dialog dialog = walletBrandUI.f171046f;
            if (dialog == null) {
                return true;
            }
            dialog.dismiss();
            walletBrandUI.f171046f = null;
            return true;
        }
    }

    public WalletBrandUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f171059v = new IListener<WalletPayResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 520089918;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
                r10 r10Var = walletPayResultEvent.f52306g;
                if (r10Var.f213973e) {
                    m2.s("MicroMsg.WalletBrandUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                    return false;
                }
                Intent intent = r10Var.f213969a;
                if (intent != null && intent.getIntExtra("payScene", 0) == 8) {
                    m2.s("MicroMsg.WalletBrandUI", "WalletPayResultEvent is from kinda offline pay", null);
                    return false;
                }
                r10 r10Var2 = walletPayResultEvent.f52306g;
                int i16 = r10Var2.f213974f;
                WalletBrandUI walletBrandUI = WalletBrandUI.this;
                if (i16 == 2) {
                    m2.j("MicroMsg.WalletBrandUI", "comeFrom walletmix, finish", null);
                    walletBrandUI.setResult(r10Var2.f213971c, r10Var2.f213969a);
                    walletBrandUI.finish();
                }
                m2.j("MicroMsg.WalletBrandUI", "onPayEnd payResult:%s, reqKey:%s,  comeFrom:%s", Integer.valueOf(r10Var2.f213971c), r10Var2.f213972d, Integer.valueOf(r10Var2.f213974f));
                o oVar = walletBrandUI.f171047g;
                if (oVar != null) {
                    m2.j("MicroMsg.WalletBrandUI", "onPayEnd getGenPrepayFuncId:%d, getGenPrepayReqKey:%s,appbrandScene:%s", Integer.valueOf(oVar.a()), walletBrandUI.f171047g.c(), walletBrandUI.f171052o);
                }
                if (walletBrandUI.f171047g.a() != 398) {
                    walletBrandUI.setResult(r10Var2.f213971c, r10Var2.f213969a);
                    if (r10Var2.f213974f != 2) {
                        walletBrandUI.M6(r10Var2.f213971c, r10Var2.f213969a);
                    }
                    walletBrandUI.finish();
                } else if (x8.K0(r10Var2.f213972d) || !r10Var2.f213972d.equalsIgnoreCase(walletBrandUI.f171047g.c()) || r10Var2.f213974f != 1) {
                    m2.j("MicroMsg.WalletBrandUI", "FuncId %d,is not current request key || comeFrom:%s is not FINISH", Integer.valueOf(walletBrandUI.f171047g.a()), Integer.valueOf(r10Var2.f213974f));
                    if (!x8.K0(r10Var2.f213972d) && r10Var2.f213972d.equalsIgnoreCase(walletBrandUI.f171047g.c()) && r10Var2.f213971c == 0) {
                        walletBrandUI.finish();
                    }
                } else if (x8.K0(walletBrandUI.f171052o) || !walletBrandUI.f171052o.equalsIgnoreCase("key_from_scene_appbrandgame")) {
                    walletBrandUI.setResult(r10Var2.f213971c, r10Var2.f213969a);
                    walletBrandUI.M6(r10Var2.f213971c, r10Var2.f213969a);
                    walletBrandUI.finish();
                } else {
                    walletBrandUI.L6(r10Var2.f213971c, r10Var2.f213969a);
                }
                return true;
            }
        };
        this.f171060w = new IListener<WalletCloseProgressEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -917791906;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletBrandUI walletBrandUI = WalletBrandUI.this;
                Dialog dialog = walletBrandUI.f171046f;
                if (dialog == null) {
                    return true;
                }
                dialog.dismiss();
                walletBrandUI.f171046f = null;
                return true;
            }
        };
    }

    public final boolean K6() {
        String strSubstring;
        com.tencent.mm.wallet_core.b.a().getClass();
        String str = this.f171049i.f181674i;
        boolean z16 = false;
        if (str != null) {
            int iIndexOf = str.indexOf("prepay_id=");
            if (iIndexOf == -1 || (strSubstring = str.substring(iIndexOf + 10)) == null) {
                strSubstring = null;
            } else {
                int iIndexOf2 = strSubstring.indexOf("&");
                if (iIndexOf2 != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf2);
                }
            }
            z16 = true;
            if (strSubstring == null) {
                return true;
            }
            m2.j("MicroMsg.WalletBrandUI", "isPrefixDisableKinda: %s", strSubstring);
            if (strSubstring.startsWith("tax_")) {
                m2.j("MicroMsg.WalletBrandUI", "prepay_id starts With tax_", null);
                com.tencent.mm.wallet_core.b.a().getClass();
                m2.j("MicroMsg.WalletBrandUI", "open KindaTaxPaySwitch", null);
            }
            m2.j("MicroMsg.WalletBrandUI", "isPrefixDisableKinda :%s", Boolean.FALSE);
        }
        return z16;
    }

    public final void L6(int i16, Intent intent) {
        m2.j("MicroMsg.WalletBrandUI", "sendMiniAppPayResult result:%d", Integer.valueOf(i16));
        WalletPayResultForAppbrandGameEvent walletPayResultForAppbrandGameEvent = new WalletPayResultForAppbrandGameEvent();
        s10 s10Var = walletPayResultForAppbrandGameEvent.f52307g;
        s10Var.f214041a = intent;
        s10Var.f214044d = 1;
        s10Var.f214043c = "key_from_scene_appbrandgame";
        s10Var.f214042b = i16;
        s10Var.f214045e = this.f171053p;
        walletPayResultForAppbrandGameEvent.e();
    }

    public void M6(int i16, Intent intent) {
        m2.j("MicroMsg.WalletBrandUI", "sendPaySuccessAheadCallbackResult result:%d", Integer.valueOf(i16));
        WalletJsapiData walletJsapiData = this.f171049i;
        if (walletJsapiData == null || walletJsapiData.V == null) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        if (intent.getExtras() == null) {
            intent.putExtras(new Bundle());
        }
        this.f171049i.V.b(i16, intent.getExtras());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.WalletBrandUI", "onFinish", null);
        super.finish();
        if (getIntent().getBooleanExtra("needResultEvent", false)) {
            m2.j("MicroMsg.WalletBrandUI", "publish jsapi pay end event", null);
            JSAPIPayEndResultEvent jSAPIPayEndResultEvent = new JSAPIPayEndResultEvent();
            int intExtra = getIntent().getIntExtra("requestCode", 0);
            sh shVar = jSAPIPayEndResultEvent.f51789g;
            shVar.f214095c = intExtra;
            shVar.f214093a = this.f171058u;
            shVar.f214094b = this.f171057t;
            jSAPIPayEndResultEvent.e();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.WalletBrandUI", "onActivityResultresultCode : " + i17 + " requestCode: " + i16, null);
        if (i17 == -1 && i16 == 1) {
            m2.j("MicroMsg.WalletBrandUI", "get result to callback? " + intent.getStringExtra("test"), null);
        }
        if (!this.f171056s || i16 != 4 || intent == null) {
            finish();
            return;
        }
        m2.j("MicroMsg.WalletBrandUI", "onActivityResult For Face Action,resultCode : " + i17, null);
        boolean z16 = false;
        int intExtra = intent.getIntExtra("err_code", 0);
        int intExtra2 = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        int intExtra3 = intent.getIntExtra("countFace", 0);
        long longExtra = intent.getLongExtra("totalTime", 0L);
        int intExtra4 = intent.getIntExtra("err_type", 6);
        m2.j("MicroMsg.WalletBrandUI", "errCode\uff1a " + intExtra, null);
        m2.j("MicroMsg.WalletBrandUI", "scene\uff1a " + intExtra2, null);
        m2.j("MicroMsg.WalletBrandUI", "countFace\uff1a " + intExtra3, null);
        m2.j("MicroMsg.WalletBrandUI", "totalTime\uff1a " + longExtra, null);
        m2.j("MicroMsg.WalletBrandUI", "errorType\uff1a " + intExtra4, null);
        if (i17 == -1) {
            if (this.f171054q == null || intent.getExtras() == null) {
                return;
            }
            this.f171054q.call(false, intent.getExtras().getString("token"), intExtra, "");
            this.f171054q = null;
            return;
        }
        if (this.f171054q != null && intent.getExtras() != null) {
            String string = intent.getExtras().getString("click_other_verify_btn");
            if (!x8.K0(string) && string.equalsIgnoreCase("yes")) {
                z16 = true;
            }
            m2.j("MicroMsg.WalletBrandUI", "isClickOtherVerify: %s", string);
            if (z16) {
                m2.j("MicroMsg.WalletBrandUI", "check face failed, click other verify", null);
                this.f171054q.call(true, "", intExtra, "");
                this.f171054q = null;
            }
        }
        if (i17 == 0) {
            m2.j("MicroMsg.WalletBrandUI", "resultCode\uff1aRESULT_CANCELED", null);
            VoidCallback voidCallback = this.f171055r;
            if (voidCallback != null) {
                voidCallback.call();
                this.f171055r = null;
            }
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f171049i = (WalletJsapiData) getIntent().getParcelableExtra("WalletJsapiData");
        if (getWindow() != null) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setStatusBarColor(0);
        }
        if (this.f171049i == null) {
            m2.s("MicroMsg.WalletBrandUI", "no jsapi data", null);
            finish();
            return;
        }
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).da();
        jd5.b.b();
        WalletJsapiData walletJsapiData = this.f171049i;
        String str = walletJsapiData.F;
        if (str != null) {
            this.f171052o = str;
        }
        this.f171051n = walletJsapiData.f181682t;
        if (this.f171052o.equalsIgnoreCase("key_from_scene_appbrandgame")) {
            WalletJsapiData walletJsapiData2 = this.f171049i;
            this.f171053p = walletJsapiData2.f181683u;
            walletJsapiData2.f181683u = 0;
        }
        com.tencent.mm.wallet_core.model.n1.f200594a = System.currentTimeMillis();
        int i16 = this.f171049i.A;
        m2.j("MicroMsg.WalletBrandUI", "onCreate appbrandScene:%s,payScene:%d,requestCode:%d", this.f171052o, Integer.valueOf(this.f171051n), Integer.valueOf(this.f171053p));
        if (w1.J()) {
            m2.j("MicroMsg.WalletBrandUI", "hy: do pay with payu", null);
            this.f171047g = new u(this);
        } else if (i16 == 2) {
            m2.j("MicroMsg.WalletBrandUI", "hy: do pay with h5", null);
            this.f171047g = new l(this);
        } else if (i16 == 3) {
            m2.j("MicroMsg.WalletBrandUI", "do pay with mall", null);
            this.f171047g = new x(this);
        } else if (i16 == 4) {
            m2.j("MicroMsg.WalletBrandUI", "do pay with component", null);
            this.f171047g = new t(this);
        } else if (K6()) {
            m2.j("MicroMsg.WalletBrandUI", "do pay with kinda", null);
            this.f171047g = new r(this);
        } else {
            m2.j("MicroMsg.WalletBrandUI", "hy: do pay with tenpay", null);
            this.f171047g = new w(this);
        }
        this.f171059v.alive();
        this.f171060w.alive();
        if (this.f171047g instanceof r) {
            m2.j("MicroMsg.WalletBrandUI", "onCreate: do pay with kinda", null);
        } else {
            j1.i();
            j1.n().f345592b.a(this.f171047g.a(), this);
        }
        m2.j("MicroMsg.WalletBrandUI", "onCreate " + hashCode(), null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.WalletBrandUI", "onDestroy", null);
        super.onDestroy();
        if (this.f171047g instanceof r) {
            m2.j("MicroMsg.WalletBrandUI", "onDestroy: do pay with kinda", null);
        } else {
            j1.i();
            j1.n().f345592b.s(this.f171047g.a(), this);
        }
        this.f171059v.dead();
        this.f171060w.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        m2.j("MicroMsg.WalletBrandUI", "onNewIntent", null);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        m2.j("MicroMsg.WalletBrandUI", "onRestoreInstanceState " + hashCode(), null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.WalletBrandUI", "onResume", null);
        super.onResume();
        m2.j("MicroMsg.WalletBrandUI", "Handler jump intercept = %b,taskid = %d,parentName = %s", Boolean.valueOf(this.f171045e), Integer.valueOf(getTaskId()), getCallingActivity());
        if (this.f171045e) {
            return;
        }
        this.f171045e = true;
        this.f171048h = this.f171047g.b();
        Dialog dialog = this.f171046f;
        if (dialog != null) {
            dialog.dismiss();
            this.f171046f = null;
        }
        if (K6() || this.f171049i.A == 4) {
            return;
        }
        this.f171046f = b2.j(this, true, false, new k(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m2.j("MicroMsg.WalletBrandUI", "onSaveInstanceState " + hashCode(), null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.WalletBrandUI", "hy: brandui on scene end. errType: %d, errCode: %d, errMsg:%s scene %s _scene %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var, this.f171048h);
        if (n1Var.getType() == this.f171047g.a() && n1Var == this.f171048h) {
            this.f171047g.onSceneEnd(i16, i17, str, n1Var);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Dialog dialog = this.f171046f;
        if (dialog != null) {
            dialog.dismiss();
            this.f171046f = null;
        }
    }
}

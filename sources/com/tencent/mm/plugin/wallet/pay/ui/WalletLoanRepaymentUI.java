package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.n8;
import com.tencent.mm.plugin.wallet_core.ui.z4;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import dl.ei;
import java.util.HashMap;
import pb0.a3;
import rf4.t1;
import wq4.dz;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletLoanRepaymentUI extends WalletBaseUI {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f168653x = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f168654e;

    /* renamed from: f, reason: collision with root package name */
    public String f168655f;

    /* renamed from: g, reason: collision with root package name */
    public String f168656g;

    /* renamed from: h, reason: collision with root package name */
    public String f168657h;

    /* renamed from: i, reason: collision with root package name */
    public String f168658i;

    /* renamed from: m, reason: collision with root package name */
    public String f168659m;

    /* renamed from: n, reason: collision with root package name */
    public String f168660n;

    /* renamed from: o, reason: collision with root package name */
    public n8 f168661o;

    /* renamed from: p, reason: collision with root package name */
    public String f168662p;

    /* renamed from: q, reason: collision with root package name */
    public double f168663q;

    /* renamed from: s, reason: collision with root package name */
    public String f168665s;

    /* renamed from: t, reason: collision with root package name */
    public String f168666t;

    /* renamed from: u, reason: collision with root package name */
    public String f168667u;

    /* renamed from: v, reason: collision with root package name */
    public int f168668v;

    /* renamed from: r, reason: collision with root package name */
    public String f168664r = "CNY";

    /* renamed from: w, reason: collision with root package name */
    public final IListener f168669w = new IListener<KindaBindCardEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet.pay.ui.WalletLoanRepaymentUI.8
        {
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletLoanRepaymentUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletLoanRepaymentUI walletLoanRepaymentUI = WalletLoanRepaymentUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletLoanRepaymentUI", "KindaBindCardEvent bindCard Succ", null);
                    walletLoanRepaymentUI.doSceneProgress(new qe4.c(walletLoanRepaymentUI.f168665s), true);
                } else {
                    m2.j("MicroMsg.WalletLoanRepaymentUI", "KindaBindCardEvent bindCard Cancel", null);
                    t1 t1VarIa = ((a3) bv4.n0.c(a3.class)).Ia();
                    if (t1VarIa.c()) {
                        Bankcard bankcardB = t1VarIa.b();
                        if (bankcardB == null || !x8.K0(bankcardB.field_forbidWord)) {
                            int i16 = WalletLoanRepaymentUI.f168653x;
                            walletLoanRepaymentUI.M6();
                        } else {
                            walletLoanRepaymentUI.N6(bankcardB, walletLoanRepaymentUI.f168663q, walletLoanRepaymentUI.f168664r);
                        }
                    } else {
                        walletLoanRepaymentUI.setResult(0, null);
                    }
                }
            }
            walletLoanRepaymentUI.f168669w.dead();
            return true;
        }
    };

    public void L6() {
        Bundle bundle = new Bundle();
        bundle.putInt("key_bind_scene", 8);
        boolean z16 = true;
        bundle.putBoolean("key_need_bind_response", true);
        bundle.putString("kreq_token", this.f168665s);
        if (com.tencent.mm.wallet_core.b.a().b()) {
            this.f168669w.alive();
            com.tencent.mm.wallet_core.model.n1.d(6, bundle.getInt("key_bind_scene"));
            com.tencent.mm.wallet_core.model.i1.b(bundle.getInt("key_bind_scene"));
            ((mq4.p) bv4.n0.c(mq4.p.class)).startBindCardUseCase(this, bundle);
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.wallet_core.a.j(this, le4.a.class, bundle, new t(this));
    }

    public final void M6() {
        m2.j("MicroMsg.WalletLoanRepaymentUI", "to change a bankcard", null);
        startActivityForResult(new Intent(this, (Class<?>) WalletChangeLoanRepayBankcardUI.class), 1);
    }

    public final void N6(Bankcard bankcard, double d16, String str) {
        n8 n8Var;
        o oVar = new o(this);
        p pVar = new p(this, bankcard);
        q qVar = new q(this);
        this.f168667u = bankcard.field_bindSerial;
        String str2 = this.f168662p;
        HashMap map = n8.f170485l1;
        if (isFinishing()) {
            n8Var = null;
        } else {
            n8 n8Var2 = new n8(this, R.style.f50318wh);
            n8Var2.u(qVar);
            n8Var2.setOnCancelListener(qVar);
            n8Var2.setCancelable(true);
            n8Var2.f170491h.setText(str2);
            n8Var2.s(r1.n(d16, str), d16);
            n8Var2.f170486J = true;
            String str3 = bankcard.field_desc;
            n8Var2.l(bankcard);
            n8Var2.x(!TextUtils.isEmpty(str3));
            n8Var2.o(str3, pVar, false);
            n8Var2.f170502u = oVar;
            n8Var2.show();
            tw4.e1.a(this, n8Var2);
            n8Var = n8Var2;
        }
        this.f168661o = n8Var;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 != -1) {
            t1 t1VarIa = ((a3) bv4.n0.c(a3.class)).Ia();
            if (!t1VarIa.c()) {
                m2.e("MicroMsg.WalletLoanRepaymentUI", "onActivityResult hasRepaymentBankcard is false", null);
                return;
            }
            Bankcard bankcardB = t1VarIa.b();
            if (bankcardB == null || !x8.K0(bankcardB.field_forbidWord)) {
                finish();
                return;
            } else {
                N6(bankcardB, this.f168663q, this.f168664r);
                return;
            }
        }
        int intExtra = intent.getIntExtra("ret", -1000);
        if (intExtra == -1003) {
            m2.j("MicroMsg.WalletLoanRepaymentUI", "to bind a new card", null);
            L6();
        } else {
            if (intExtra != 0) {
                m2.e("MicroMsg.WalletLoanRepaymentUI", "activity return unknow error", null);
                return;
            }
            m2.j("MicroMsg.WalletLoanRepaymentUI", "change card ok", null);
            Bankcard bankcardA = ((a3) bv4.n0.c(a3.class)).Ia().a(intent.getStringExtra("bindSerial"));
            if (bankcardA != null) {
                N6(bankcardA, this.f168663q, this.f168664r);
            } else {
                m2.e("MicroMsg.WalletLoanRepaymentUI", "bankcard is null by getBankcardBySerialNo", null);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f168659m = intent.getStringExtra("appId");
        this.f168654e = intent.getStringExtra("timeStamp");
        this.f168655f = intent.getStringExtra("nonceStr");
        this.f168656g = intent.getStringExtra("packageExt");
        this.f168657h = intent.getStringExtra("signtype");
        this.f168658i = intent.getStringExtra("paySignature");
        this.f168660n = intent.getStringExtra("url");
        this.f168668v = intent.getIntExtra("pay_channel", 0);
        addSceneEndListener(580);
        doSceneForceProgress(new jf4.d(this.f168659m, this.f168654e, this.f168655f, this.f168656g, this.f168657h, this.f168658i, this.f168660n, 7, "getWebPayCheckoutCounterRequst", this.f168668v));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(580);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Bundle extras = intent.getExtras();
        m2.j("MicroMsg.WalletLoanRepaymentUI", "onNewIntent", null);
        if (extras.containsKey("intent_bind_end")) {
            m2.j("MicroMsg.WalletLoanRepaymentUI", "back from bind card", null);
            doSceneProgress(new qe4.c(this.f168665s), true);
        } else {
            if (!extras.containsKey("jsapi_verifycode_process_end")) {
                m2.j("MicroMsg.WalletLoanRepaymentUI", "need to deal with,finish", null);
                finish();
                return;
            }
            m2.j("MicroMsg.WalletLoanRepaymentUI", "back from verify code", null);
            Intent intent2 = new Intent();
            intent2.putExtra("token", intent.getStringExtra("token"));
            intent2.putExtra("bind_serial", this.f168667u);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.d) {
                jf4.d dVar = (jf4.d) n1Var;
                mq4.x.f306284a = dVar.K();
                this.f168665s = ((dz) dVar.f279658e.f66621b.f66604a).f397777f;
                com.tencent.mm.wallet_core.b.a().getClass();
                ((mq4.p) bv4.n0.c(mq4.p.class)).startWeBankLoanPay(this, this.f168665s, dVar.K(), new n(this));
                return true;
            }
            if (n1Var instanceof qe4.c) {
                qe4.c cVar = (qe4.c) n1Var;
                this.f168664r = cVar.f336353e;
                this.f168663q = cVar.f336352d;
                this.f168662p = cVar.f336354f;
                t1 t1VarIa = ((a3) bv4.n0.c(a3.class)).Ia();
                if (t1VarIa.c()) {
                    Bankcard bankcardB = t1VarIa.b();
                    if (bankcardB == null || !x8.K0(bankcardB.field_forbidWord)) {
                        M6();
                    } else {
                        N6(bankcardB, this.f168663q, this.f168664r);
                    }
                } else {
                    tw4.e1.z(this, getResources().getString(R.string.kni), "", getString(R.string.f49328kv1), getString(R.string.f46319sg), new r(this), new s(this));
                }
                return true;
            }
            if (n1Var instanceof jf4.y) {
                jf4.y yVar = (jf4.y) n1Var;
                if (yVar.f279759e == 0) {
                    m2.j("MicroMsg.WalletLoanRepaymentUI", "need free sms", null);
                    Bundle bundle = new Bundle();
                    bundle.putString("key_pwd1", this.f168666t);
                    bundle.putString("key_jsapi_token", this.f168665s);
                    bundle.putString("key_relation_key", yVar.f279761g);
                    bundle.putInt("key_verify_scene", 8);
                    bundle.putString("key_mobile", yVar.f279760f);
                    com.tencent.mm.wallet_core.a.j(this, z4.class, bundle, null);
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("token", yVar.f279758d);
                    intent.putExtra("bind_serial", this.f168667u);
                    setResult(-1, intent);
                    finish();
                }
                return true;
            }
        }
        return false;
    }
}

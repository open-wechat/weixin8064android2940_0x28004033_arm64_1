package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.math.RoundingMode;
import wq4.cf5;
import wq4.sp;

@tw4.a(3)
/* loaded from: classes10.dex */
public class PersonalPayRemittanceUI extends WalletBaseUI {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f147781u = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f147782e;

    /* renamed from: f, reason: collision with root package name */
    public String f147783f;

    /* renamed from: g, reason: collision with root package name */
    public long f147784g;

    /* renamed from: h, reason: collision with root package name */
    public String f147785h;

    /* renamed from: i, reason: collision with root package name */
    public String f147786i;

    /* renamed from: m, reason: collision with root package name */
    public String f147787m;

    /* renamed from: n, reason: collision with root package name */
    public String f147788n;

    /* renamed from: o, reason: collision with root package name */
    public String f147789o;

    /* renamed from: p, reason: collision with root package name */
    public String f147790p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f147791q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f147792r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f147793s = true;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f147794t = new IListener<BusiF2fPaySuccEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.remittance.ui.PersonalPayRemittanceUI.1
        {
            this.__eventId = -1359897903;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0106  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r19) throws java.lang.ClassNotFoundException {
            /*
                Method dump skipped, instructions count: 273
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.PersonalPayRemittanceUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    };

    public static void L6(PersonalPayRemittanceUI personalPayRemittanceUI) {
        personalPayRemittanceUI.addSceneEndListener(5003);
        personalPayRemittanceUI.doSceneProgress(new com.tencent.mm.plugin.remittance.model.e0(personalPayRemittanceUI.f147785h, personalPayRemittanceUI.f147786i, personalPayRemittanceUI.f147784g, personalPayRemittanceUI.f147788n), false);
    }

    public final void M6(Enum r46, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "setActivityResultData result :%s , errmsg : %s", r46, str);
        Intent intent = new Intent();
        intent.putExtra("key_result_pay_result", r46);
        intent.putExtra("key_result_error_msg", str);
        setResult(-1, intent);
        finish();
    }

    public final void N6(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "showErrorDialog,errMsg:%s", str);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        r1Var.t("");
        r1Var.g(str);
        r1Var.a(false);
        r1Var.m(R.string.ke6);
        r1Var.l(new n(this, str2));
        r1Var.o();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = r1Var.f198589c;
        if (g0Var != null) {
            this.f147792r = g0Var;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f147791q;
        if (o3Var != null) {
            o3Var.z();
            this.f147791q = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        M6(com.tencent.mm.ui.u2.CANCEL, "");
        super.onBackPressed();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onCreate\uff08\uff09", null);
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.f147782e = getIntent().getStringExtra("key_app_id");
        String stringExtra = getIntent().getStringExtra("out_prepay_id");
        this.f147783f = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "app_id:%s\uff0cout_prepay_id\uff1a%s", this.f147782e, stringExtra);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f147783f)) {
            M6(com.tencent.mm.ui.u2.FAIL, "out_prepay_id is empty");
        }
        addSceneEndListener(4912);
        doSceneProgress(new com.tencent.mm.plugin.remittance.model.h0(this.f147782e, this.f147783f), true);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onDestroy()", null);
        super.onDestroy();
        this.f147794t.dead();
        removeSceneEndListener(4912);
        removeSceneEndListener(4304);
        removeSceneEndListener(5003);
        removeSceneEndListener(5047);
        removeSceneEndListener(4587);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onPause()", null);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onResume()", null);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "on Scene End\uff1aerrType %s , errCode\uff1a%s\uff0cerrMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.h0) {
            hideProgress();
            hideLoading();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "scene instanceof NetSceneC2CRequestPayment", null);
            if (i16 == 0 && i17 == 0) {
                cf5 cf5Var = ((com.tencent.mm.plugin.remittance.model.h0) n1Var).f147541f;
                if (cf5Var == null) {
                    cf5Var = new cf5();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "NetSceneC2CRequestPayment on SceneEnd ok\uff0cretcode:%s, retMsg\uff1a%s", Integer.valueOf(cf5Var.f396365d), cf5Var.f396366e);
                if (cf5Var.f396365d == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "showHalfDialog\uff1ares.title\uff1a%s,res.head_img\uff1a%s\uff0cres.rcvr_info\uff1a%s\uff0cres.total_amount\uff1a%s\uff0cres.ok_button_wording\uff1a%s", cf5Var.f396367f, cf5Var.f396368g, cf5Var.f396369h, Long.valueOf(cf5Var.f396370i), cf5Var.f396371m);
                    this.f147791q = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 2, 3);
                    View viewInflate = View.inflate(getContext(), R.layout.c9i, null);
                    ((ImageView) viewInflate.findViewById(R.id.aa_)).setOnClickListener(new l(this));
                    TextView textView = (TextView) viewInflate.findViewById(R.id.b4q);
                    textView.setText(cf5Var.f396367f);
                    View viewInflate2 = View.inflate(getContext(), R.layout.c9h, null);
                    oj.o0(textView.getPaint(), 0.8f);
                    this.f147791q.r(viewInflate);
                    CdnImageView cdnImageView = (CdnImageView) viewInflate2.findViewById(R.id.b4n);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(cf5Var.f396368g)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "res.head_img == null", null);
                    } else {
                        cdnImageView.setRoundCorner(true);
                        cdnImageView.setRoundCornerRate(0.1f);
                        cdnImageView.setUrl(cf5Var.f396368g);
                        this.f147790p = cf5Var.f396368g;
                    }
                    ((TextView) viewInflate2.findViewById(R.id.b4p)).setText(cf5Var.f396369h);
                    this.f147789o = cf5Var.f396369h;
                    TextView textView2 = (TextView) viewInflate2.findViewById(R.id.b4o);
                    this.f147784g = cf5Var.f396370i;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(getString(R.string.i0r));
                    sb6.append(com.tencent.mm.wallet_core.ui.r1.j("" + cf5Var.f396370i, "100", 2, RoundingMode.HALF_UP));
                    textView2.setText(sb6.toString());
                    this.f147791q.j(viewInflate2);
                    this.f147791q.w(cf5Var.f396371m);
                    this.f147791q.v(0);
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f147791q;
                    o3Var.F = new m(this);
                    o3Var.A();
                } else {
                    N6(cf5Var.f396366e, "request payment fail.");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "NetSceneF2FMinniProgramConfirm on SceneEnd faile show error dialog ", null);
                N6(str, "request payment fail.");
            }
            return true;
        }
        if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.g0)) {
            if (n1Var instanceof com.tencent.mm.plugin.remittance.model.e0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "scene instanceof NetScenePersonalPayCancelPay", null);
            }
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "scene instanceof NetSceneC2CPlaceOrder", null);
        if (i16 == 0 && i17 == 0) {
            sp spVar = ((com.tencent.mm.plugin.remittance.model.g0) n1Var).f147516f;
            if (spVar == null) {
                spVar = new sp();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "NetSceneC2CPlaceOrder on SceneEnd ok\uff0cretcode:%s, retMsg\uff1a%s", Integer.valueOf(spVar.f410057d), spVar.f410058e);
            if (spVar.f410057d != 0) {
                hideProgress();
                hideLoading();
                N6(spVar.f410058e, "place order fail.");
            } else {
                if (spVar.f410059f != null) {
                    hideProgress();
                    hideLoading();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "response.jump_remind != null", null);
                    com.tencent.mm.ui.widget.dialog.o3 o3Var2 = this.f147791q;
                    if (o3Var2 != null) {
                        o3Var2.z();
                        this.f147791q = null;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("key_result_pay_result", com.tencent.mm.ui.u2.FAIL);
                    intent.putExtra("key_result_error_msg", "intercept by jump remind");
                    setResult(-1, intent);
                    com.tencent.mm.wallet_core.model.p0 p0VarD = com.tencent.mm.wallet_core.model.p0.d(spVar.f410059f);
                    p0VarD.f200614j = false;
                    p0VarD.g(this, new k(this));
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "startPay", null);
                this.f147785h = spVar.f410060g;
                this.f147786i = spVar.f410062i;
                this.f147788n = spVar.f410064n;
                String str2 = spVar.f410061h;
                this.f147787m = str2;
                PayInfo payInfo = new PayInfo();
                payInfo.f181654m = str2;
                payInfo.L = 1;
                payInfo.f181649e = 65;
                payInfo.f181651g = getIntent().getIntExtra("payChannel", 0);
                Bundle bundle = new Bundle();
                payInfo.f181662u = bundle;
                bundle.putString("cashier_desc", spVar.f410063m);
                payInfo.f181662u.putString("personalpay_order_id", spVar.f410060g);
                payInfo.f181662u.putString("trans_id", spVar.f410062i);
                payInfo.f181662u.putString("placeorder_ext", spVar.f410064n);
                ((mq4.p) bv4.n0.c(mq4.p.class)).startSNSPay(this, payInfo);
            }
        } else {
            hideProgress();
            hideLoading();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "NetSceneC2CPlaceOrder on SceneEnd faile show error dialog ", null);
            N6(str, "place order fail.");
        }
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        com.tencent.mm.ui.widget.dialog.o3 o3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onWindowFocusChanged", null);
        if (this.f147793s && (o3Var = this.f147791q) != null && !o3Var.h()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onWindowFocusChanged\uff1amHalfBottomDialog isShowHalfDialog %s, finish Activity", Boolean.valueOf(this.f147791q.h()));
            this.f147791q = null;
            M6(com.tencent.mm.ui.u2.CANCEL, "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 3, this.f147782e, 0);
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f147792r;
        if (g0Var != null && !g0Var.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "onWindowFocusChanged isShowing:%s,finish Activity", Boolean.valueOf(this.f147792r.isShowing()));
            this.f147792r = null;
            M6(com.tencent.mm.ui.u2.FAIL, "dialog fail");
        }
        super.onWindowFocusChanged(z16);
    }
}

package com.tencent.mm.plugin.walletlock.fingerprint.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.plugin.walletlock.model.f;
import com.tencent.mm.plugin.walletlock.model.l;
import com.tencent.mm.plugin.walletlock.model.m;
import com.tencent.mm.plugin.walletlock.ui.a;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.m10;
import gd5.s;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import oy1.e;
import rg0.j1;
import tw4.e1;
import v55.c1;
import v55.y;
import wg4.h;
import wg4.j;
import wg4.n;
import xg4.b;
import xg4.c;
import xg4.d;
import xg4.g;
import xg4.i;
import xg4.k;
import xg4.o;
import xg4.p;
import z00.q;

/* loaded from: classes10.dex */
public class FingerprintWalletLockUI extends MMActivity implements a {
    public static final /* synthetic */ int D = 0;

    /* renamed from: e */
    public TextView f171256e;

    /* renamed from: f */
    public TextView f171257f;

    /* renamed from: g */
    public TextView f171258g;

    /* renamed from: h */
    public TextView f171259h;

    /* renamed from: i */
    public Animation f171260i;

    /* renamed from: m */
    public String f171261m;

    /* renamed from: n */
    public String f171262n;

    /* renamed from: o */
    public String f171263o;

    /* renamed from: p */
    public String f171264p;

    /* renamed from: q */
    public h f171265q;

    /* renamed from: r */
    public n f171266r;

    /* renamed from: s */
    public f f171267s;

    /* renamed from: t */
    public String f171268t = "-1";

    /* renamed from: u */
    public int f171269u = 0;

    /* renamed from: v */
    public ProgressDialog f171270v = null;

    /* renamed from: w */
    public g0 f171271w = null;

    /* renamed from: x */
    public String f171272x = null;

    /* renamed from: y */
    public boolean f171273y = false;

    /* renamed from: z */
    public boolean f171274z = false;
    public boolean A = true;
    public int B = -1;
    public int C = -1;

    public static void K6(FingerprintWalletLockUI fingerprintWalletLockUI, int i16, String str) {
        fingerprintWalletLockUI.getClass();
        m2.j("MicroMsg.FingerprintWalletLockUI", "onAuthenFailed errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        m.c(fingerprintWalletLockUI.C, 2, 1);
        fingerprintWalletLockUI.T6(str);
    }

    public static void L6(FingerprintWalletLockUI fingerprintWalletLockUI, int i16, String str) {
        fingerprintWalletLockUI.getClass();
        m2.e("MicroMsg.FingerprintWalletLockUI", "onAuthenError errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        wg4.a.f391910a = -1L;
        fingerprintWalletLockUI.M6();
        if (i16 == 3) {
            m.c(fingerprintWalletLockUI.C, 2, 2);
            wg4.a.f(System.currentTimeMillis(), 0L);
            fingerprintWalletLockUI.f171256e.setText(R.string.knw);
            fingerprintWalletLockUI.f171256e.setTextColor(fingerprintWalletLockUI.getResources().getColor(R.color.a2y));
            return;
        }
        if (i16 == 8) {
            fingerprintWalletLockUI.V6();
        } else {
            fingerprintWalletLockUI.T6(str);
        }
    }

    public final void M6() {
        N6();
        g0 g0Var = this.f171271w;
        if (g0Var == null || !g0Var.isShowing()) {
            return;
        }
        this.f171271w.dismiss();
    }

    public final void N6() {
        ProgressDialog progressDialog = this.f171270v;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f171270v.dismiss();
    }

    public final void O6() {
        com.tencent.mm.plugin.walletlock.model.n.INSTANCE.h();
    }

    public final void P6(int i16, int i17, String str) {
        m2.j("MicroMsg.FingerprintWalletLockUI", "finish with result, resultCode: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        release();
        Intent intent = new Intent();
        intent.putExtra("key_err_code", i17);
        intent.putExtra("key_err_msg", str);
        setResult(i16, intent);
        finish();
        if (i17 == 4 || i17 == 0) {
            WalletLockProtectEvent walletLockProtectEvent = new WalletLockProtectEvent();
            int i18 = i17 == 4 ? 5 : 6;
            m10 m10Var = walletLockProtectEvent.f52301g;
            m10Var.f213567a = i18;
            m10Var.f213568b = this;
            walletLockProtectEvent.e();
        }
    }

    public final void Q6() {
        this.A = false;
        x3.i(new b(this), 200L);
        Intent intent = (Intent) getIntent().getParcelableExtra("page_intent");
        if (intent == null) {
            m2.j("MicroMsg.FingerprintWalletLockUI", "Protected page's intent not found, finish myself only.", null);
            return;
        }
        m2.j("MicroMsg.FingerprintWalletLockUI", "go to protected page", null);
        com.tencent.mm.plugin.walletlock.model.n nVar = com.tencent.mm.plugin.walletlock.model.n.INSTANCE;
        nVar.j(true);
        nVar.k(true);
        intent.addFlags(131072);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/fingerprint/ui/FingerprintWalletLockUI", "goToProtectedPage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/walletlock/fingerprint/ui/FingerprintWalletLockUI", "goToProtectedPage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    public final void R6() {
        m2.j("MicroMsg.FingerprintWalletLockUI", "currentAction: %s", this.f171263o);
        if (x8.K0(this.f171263o)) {
            finish();
        }
        String str = this.f171263o;
        str.getClass();
        switch (str) {
            case "next_action.goto_protected_page":
                wg4.a.f391910a = SystemClock.elapsedRealtime();
                Q6();
                break;
            case "action.verify_pattern":
            case "action.switch_on_pattern":
                this.f171267s = new p(this, this);
                this.f171268t = "-1";
                if (this.f171266r == null) {
                    this.f171266r = new n();
                }
                boolean z16 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_soter_adopt_to_android12_by_device, 0) == 1 || c1.f378898a.i(y.RepairerConfig_Pay_UseBiometricPrompt_Int, 0) == 1;
                m2.j("MicroMsg.FingerprintWalletLockUI", "use biometric prompt: %s", Boolean.valueOf(z16));
                if (!z16) {
                    this.f171266r.a(this.f171267s);
                    break;
                } else {
                    z00.n nVar = new z00.n();
                    if (this.B == 1) {
                        nVar.f440921a = getString(R.string.ko8);
                        nVar.f440922b = getString(R.string.ko7);
                        nVar.f440923c = getString(R.string.sg);
                    } else {
                        nVar.f440921a = getString(R.string.ko8);
                        nVar.f440923c = getString(R.string.sg);
                    }
                    this.f171266r.b(this.f171267s, nVar);
                    break;
                }
            case "next_action.switch_on_pattern":
                s sVar = l.instance.f171338e;
                if (sVar != null) {
                    String str2 = sVar.f237640j;
                    String str3 = sVar.f237641k;
                    if (this.f171265q != null) {
                        this.f171270v = e1.P(this, "", getString(R.string.ko0), false, false, null);
                        h hVar = this.f171265q;
                        xg4.e eVar = new xg4.e(this);
                        String str4 = this.f171264p;
                        wg4.f fVar = (wg4.f) hVar;
                        fVar.getClass();
                        m2.j("MicroMsg.FingerprintLockOpenDelegate", "do open fingerprint lock", null);
                        fVar.f391916e = eVar;
                        j1.d().g(new j(str2, str3, str4));
                        break;
                    }
                } else {
                    T6(getString(R.string.knu));
                    break;
                }
                break;
        }
    }

    public final void S6(String str) {
        if (x8.K0(str)) {
            str = getString(R.string.kny);
        }
        M6();
        g0 g0VarF = e1.F(this, str, "", true, new c(this));
        this.f171271w = g0VarF;
        g0VarF.setCanceledOnTouchOutside(false);
    }

    public final void T6(String str) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (iCurrentTimeMillis - this.f171269u > 1) {
            this.f171269u = iCurrentTimeMillis;
            M6();
            TextView textView = this.f171256e;
            if (textView != null) {
                textView.setText(str);
                this.f171256e.setTextColor(getResources().getColor(R.color.a2y));
                this.f171256e.setVisibility(4);
                if (this.f171260i == null) {
                    this.f171260i = AnimationUtils.loadAnimation(getContext(), R.anim.bl);
                }
                this.f171256e.startAnimation(this.f171260i);
                x3.i(new d(this), this.f171260i.getDuration());
            }
        }
    }

    public final void U6() {
        if (this.f171261m.equals("action.verify_pattern")) {
            this.f171256e.setText(R.string.knz);
            this.f171256e.setTextColor(getResources().getColor(R.color.a0c));
            this.f171259h.setVisibility(0);
        } else {
            this.f171256e.setText(R.string.knt);
            this.f171256e.setTextColor(getResources().getColor(R.color.a0c));
            this.f171259h.setVisibility(8);
        }
    }

    public final void V6() {
        N6();
        f0 f0Var = new f0(this);
        m2.j("MicroMsg.FingerprintWalletLockUI", "mAuthType: %d", Integer.valueOf(this.B));
        if (this.B == 2) {
            f0Var.d(R.string.ko5);
            f0Var.f(R.string.koc);
            f0Var.f198396b.E = new xg4.l(this);
            f0Var.e(R.string.sg);
            f0Var.f198396b.F = new k(this);
        } else {
            f0Var.d(R.string.ko4);
            String string = getString(R.string.x1);
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.f198338v = string;
            aVar.E = new xg4.m(this);
        }
        g0 g0VarA = f0Var.a();
        this.f171271w = g0VarA;
        g0VarA.setCanceledOnTouchOutside(false);
        this.f171271w.show();
    }

    public final void W6(int i16) {
        Intent intent = new Intent();
        if (i16 == 1) {
            intent.putExtra("action", "action.touchlock_verify_by_paypwd");
        } else if (i16 == 2) {
            intent.putExtra("action", "action.touchlock_need_verify_paypwd");
            intent.putExtra("key_wallet_lock_input_new_fp_tips", getString(R.string.ko3));
        }
        intent.putExtra("key_wallet_lock_type", 2);
        oq4.l.n(this, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, i16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        release();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.baj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        this.f171256e = (TextView) findViewById(R.id.g65);
        this.f171257f = (TextView) findViewById(R.id.kr7);
        this.f171258g = (TextView) findViewById(R.id.g60);
        this.f171259h = (TextView) findViewById(R.id.g62);
        this.f171257f.setOnClickListener(new g(this));
        this.f171258g.setOnClickListener(new xg4.h(this));
        this.f171259h.setOnClickListener(new i(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.FingerprintWalletLockUI", "data is null", null);
            return;
        }
        int intExtra = intent.getIntExtra("key_err_code", -1);
        m2.j("MicroMsg.FingerprintWalletLockUI", "onActivityResult errCode: %d", Integer.valueOf(intExtra));
        if (i16 == 1) {
            if (intExtra == 0) {
                Q6();
                m2.j("MicroMsg.WalletLockReportManager", "idkey report fingerprintlock verify by passwd success", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(713L, 2L, 1L, false);
                return;
            } else {
                if (intExtra == -1) {
                    this.A = false;
                    S6(getString(R.string.koi));
                    return;
                }
                return;
            }
        }
        if (i16 == 2) {
            if (intExtra == 0) {
                wg4.a.a(this.f171268t);
                wg4.a.f391910a = SystemClock.elapsedRealtime();
                Q6();
                return;
            } else {
                if (intExtra == -1) {
                    this.A = false;
                    S6(getString(R.string.koi));
                    return;
                }
                return;
            }
        }
        if (i16 == 3) {
            if (intExtra == 0) {
                Q6();
                return;
            } else {
                O6();
                P6(-1, intExtra, "user cancel when set wallet lock");
                return;
            }
        }
        if (i16 == 4) {
            if (intExtra == 0) {
                Q6();
                return;
            } else if (intExtra == -1) {
                this.A = false;
                S6(getString(R.string.ko1));
                return;
            } else {
                O6();
                P6(-1, intExtra, "user cancel when open gesture");
                return;
            }
        }
        if (i16 == 5) {
            if (intExtra == 0) {
                ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().k(0);
                yg4.i.f436637a = -1L;
                wg4.a.f391910a = -1L;
                co.a.makeText(this, getString(R.string.knl), 0).show();
                Q6();
                return;
            }
            if (intExtra == -1) {
                this.A = false;
                S6(getString(R.string.knm));
            } else if (intExtra == 4) {
                O6();
                P6(-1, intExtra, "user cancel when close wallet lock");
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.FingerprintWalletLockUI", "onBackPressed", null);
        O6();
        P6(0, 4, "user click back button");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.FingerprintWalletLockUI", "onCreate %d", Long.valueOf(System.currentTimeMillis()));
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        initView();
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("action");
        this.f171261m = stringExtra;
        this.f171263o = stringExtra;
        this.f171262n = intent.getStringExtra("next_action");
        this.f171264p = intent.getStringExtra("token");
        this.f171272x = intent.getStringExtra("key_pay_passwd");
        this.C = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        m2.j("MicroMsg.FingerprintWalletLockUI", "mAction: %s, mNextAction: %s", this.f171261m, this.f171262n);
        if (!this.f171261m.equals("action.verify_pattern")) {
            if (this.f171261m.equals("action.switch_on_pattern")) {
                this.B = 1;
            }
        } else {
            this.B = 2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            m.f171340a = jCurrentTimeMillis;
            m2.j("MicroMsg.WalletLockReportManager", "wallet lock report create session: %d", Long.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.FingerprintWalletLockUI", "FingerprintWalletLockUI onPause", null);
        M6();
        release();
        this.A = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.FingerprintWalletLockUI", "needResume: %b", Boolean.valueOf(this.A));
        if (this.A) {
            this.f171265q = new wg4.f();
            this.f171266r = new n();
            this.f171274z = false;
            qd5.m.c().b();
            this.f171270v = e1.P(this, "", getString(R.string.zq), false, false, null);
            U6();
            if (this.f171261m.equals("action.switch_on_pattern")) {
                this.f171273y = false;
            } else {
                this.f171273y = true;
            }
            m2.j("MicroMsg.FingerprintWalletLockUI", "start prepare, time: %d, isOffline: %b", Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(this.f171273y));
            l lVar = l.instance;
            boolean z16 = i14.g0.c() && dd5.a.n(a3.f181960a);
            if (lVar.i() && !z16) {
                m2.j("MicroMsg.FingerprintWalletLockUI", "user opend fingerprint lock but device not support soter, isSupportFingerprintLock: %b", Boolean.valueOf(z16));
                if (yg4.j.g()) {
                    m2.j("MicroMsg.FingerprintWalletLockUI", "user opened gesture, then switch to gesture", null);
                    ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().k(1);
                    lVar.l(true);
                    finish();
                    Intent intent = new Intent(this, (Class<?>) GestureGuardLogicUI.class);
                    intent.addFlags(131072);
                    intent.putExtra("action", "action.verify_pattern");
                    intent.putExtra("next_action", "next_action.goto_protected_page");
                    intent.putExtra("page_intent", (Intent) getIntent().getParcelableExtra("page_intent"));
                    intent.setPackage(a3.f181961b);
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_WALLETLOCK_IS_AUTO_JUMP_TO_GESTURE_WHEN_NOT_SUPPORT_FINGERPRINT_BOOLEAN_SYNC;
                    boolean zO = r2VarD.o(y2Var, false);
                    if (!zO) {
                        intent.putExtra("verify_title", getString(R.string.kog));
                        j1.u().d().x(y2Var, Boolean.TRUE);
                        j1.u().d().i(true);
                    }
                    m2.j("MicroMsg.FingerprintWalletLockUI", "start gesture protect ui, isShowed: %b", Boolean.valueOf(zO));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/fingerprint/ui/FingerprintWalletLockUI", "startGestureProtect", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/walletlock/fingerprint/ui/FingerprintWalletLockUI", "startGestureProtect", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12097, 8, 0, Long.valueOf(System.currentTimeMillis()));
                } else {
                    m2.j("MicroMsg.FingerprintWalletLockUI", "show not support fingerprint dialog", null);
                    N6();
                    com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                    aVar.f198335s = c05.b.a(this).getString(R.string.ko6);
                    aVar.f198338v = c05.b.a(this).getString(R.string.kod);
                    aVar.E = new o(this);
                    aVar.G = new xg4.n(this);
                    g0 g0Var = new g0(this, R.style.wd);
                    g0Var.e(aVar);
                    a0 a0Var = aVar.f198329m;
                    if (a0Var != null) {
                        a0Var.a(g0Var.f198412r);
                    }
                    this.f171271w = g0Var;
                    g0Var.setCanceledOnTouchOutside(false);
                    this.f171271w.u(getString(R.string.knj), false, new xg4.a(this));
                    this.f171271w.show();
                }
            } else if (dd5.a.p(this)) {
                Bundle bundle = new Bundle();
                bundle.putString("key_pay_passwd", this.f171272x);
                bundle.putBoolean("key_fp_lock_offline_mode", this.f171273y);
                ((wg4.f) this.f171265q).a(this, new xg4.j(this), bundle);
            } else {
                V6();
            }
            m2.j("MicroMsg.FingerprintWalletLockUI", "onResume end: %d", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void release() {
        m2.j("MicroMsg.FingerprintWalletLockUI", "fingerprint lock ui release isCancelled: %b", Boolean.valueOf(this.f171274z));
        if (this.f171274z) {
            return;
        }
        this.f171274z = true;
        n nVar = this.f171266r;
        if (nVar != null) {
            m2.j("MicroMsg.SoterFingerprintAuthManager", "release fingerprint auth", null);
            q qVar = nVar.f391932a;
            if (qVar != null) {
                ((e14.m) qVar).a();
            }
        }
        h hVar = this.f171265q;
        if (hVar != null) {
            wg4.f fVar = (wg4.f) hVar;
            fVar.f391915d = null;
            fVar.f391916e = null;
            fVar.f391919h = true;
            j1.d().s(1967, fVar);
            j1.d().s(1548, fVar);
        }
        qd5.m.c().b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(yg4.b.class);
    }
}

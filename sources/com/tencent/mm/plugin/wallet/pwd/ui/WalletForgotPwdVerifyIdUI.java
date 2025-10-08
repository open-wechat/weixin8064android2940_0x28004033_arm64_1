package com.tencent.mm.plugin.wallet.pwd.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletForgotPwdVerifyIdUI extends WalletBaseUI implements View.OnLayoutChangeListener {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f168867v = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMEditText f168868e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f168869f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f168870g;

    /* renamed from: h, reason: collision with root package name */
    public WalletFormView f168871h;

    /* renamed from: i, reason: collision with root package name */
    public Button f168872i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f168873m;

    /* renamed from: n, reason: collision with root package name */
    public View f168874n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f168875o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup.MarginLayoutParams f168876p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup.MarginLayoutParams f168877q;

    /* renamed from: r, reason: collision with root package name */
    public View f168878r;

    /* renamed from: s, reason: collision with root package name */
    public int f168879s = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f168880t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f168881u = false;

    public static void L6(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " haveIdentityText\uff1a" + walletForgotPwdVerifyIdUI.f168881u, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " haveNameText\uff1a" + walletForgotPwdVerifyIdUI.f168880t, null);
        if (walletForgotPwdVerifyIdUI.f168881u && walletForgotPwdVerifyIdUI.f168880t) {
            walletForgotPwdVerifyIdUI.f168872i.setEnabled(true);
        } else {
            walletForgotPwdVerifyIdUI.f168872i.setEnabled(false);
        }
    }

    public final void M6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " setChangParams()", null);
        new q3().postDelayed(new p0(this), 100L);
    }

    public final void N6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "updateView", null);
        int i16 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_cre_type;
        String str = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_cre_name;
        this.f168868e.setHint(getString(R.string.kjl, com.tencent.mm.wallet_core.ui.r1.A(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_true_name)));
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletForgotPwdVerifyIdUI", "creName is null", null);
        } else {
            this.f168869f.setText(str);
        }
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "no need tenpay keyboard", null);
        } else {
            z95.p.e(this.f168871h);
            setEditFocusListener(this.f168871h, 1, false, false, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        we4.g gVar;
        super.finish();
        getIntent().putExtra("process_id", we4.h.class.hashCode());
        we4.h hVar = (we4.h) com.tencent.mm.wallet_core.a.g(this);
        if (hVar == null || (gVar = hVar.f391523d) == null) {
            return;
        }
        gVar.run(-1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d6m;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "onCreate", null);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitleVisibility(8);
        this.f168878r = findViewById(R.id.m7o);
        this.f168879s = getWindowManager().getDefaultDisplay().getHeight() / 3;
        this.f168878r.addOnLayoutChangeListener(this);
        if (!getInput().getBoolean("key_is_force_bind", false)) {
            doSceneProgress(new jf4.e0(null, 6));
            setContentViewVisibility(4);
        }
        this.f168868e = (MMEditText) findViewById(R.id.k3m);
        this.f168869f = (TextView) findViewById(R.id.f41761h84);
        this.f168871h = (WalletFormView) findViewById(R.id.f41760h83);
        this.f168872i = (Button) findViewById(R.id.kao);
        this.f168873m = (TextView) findViewById(R.id.ld8);
        this.f168874n = findViewById(R.id.m7g);
        this.f168870g = (TextView) findViewById(R.id.obc);
        this.f168875o = (LinearLayout) findViewById(R.id.k3o);
        this.f168871h.setEnabled(false);
        this.f168871h.setFocusable(false);
        this.f168872i.setOnClickListener(new n0(this));
        this.f168873m.setOnClickListener(new o0(this));
        N6();
        setTenpayKBStateListener(new s0(this));
        this.f168868e.setOnFocusChangeListener(new t0(this));
        this.f168868e.addTextChangedListener(new q0(this));
        this.f168871h.b(new r0(this));
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i29 != 0 && i19 != 0 && i29 - i19 > this.f168879s) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " up", null);
            M6();
        } else {
            if (i29 == 0 || i19 == 0 || i19 - i29 <= this.f168879s) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " down", null);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " errCode: %s errMsg: %s  scene: %s", Integer.valueOf(i17), str, n1Var);
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.e0) {
                N6();
                setContentViewVisibility(0);
            } else if (n1Var instanceof xe4.w) {
                xe4.w wVar = (xe4.w) n1Var;
                getInput().putInt("key_is_support_face", wVar.f422939g);
                getInput().putInt("key_face_action_scene", wVar.f422940h);
                getInput().putString("key_face_action_package", wVar.f422941i);
                getInput().putString("key_face_action_package_sign", wVar.f422943n);
                if (wVar.f422942m == 1) {
                    com.tencent.mm.wallet_core.model.p1.c().getClass();
                    if (com.tencent.mm.wallet_core.model.j.b().f(com.tencent.mm.wallet_core.model.p1.b())) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "already install cert, go to next process", null);
                        getProcess().o(this, 0, getInput());
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "checkInstallCert, crt not installed", null);
                        com.tencent.mm.wallet_core.model.i iVar = com.tencent.mm.wallet_core.model.p1.c().f200624f;
                        doSceneForceProgress(new com.tencent.mm.wallet_core.model.t0(wVar.f422936d, wVar.f422937e, wVar.f422938f, iVar));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "verify realname info finish, go to next process", null);
                    getProcess().o(this, 0, getInput());
                }
            } else if (n1Var instanceof com.tencent.mm.wallet_core.model.t0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", "install cert finish, go to next process", null);
                getProcess().o(this, 0, getInput());
            }
        }
        return false;
    }
}

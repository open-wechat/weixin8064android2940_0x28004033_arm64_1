package com.tencent.mm.plugin.wallet.pwd.ui;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.wallet_core.ui.WalletPreferenceUI;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;

@tw4.a(0)
/* loaded from: classes10.dex */
public class WalletBiometricPaySettingsUI extends WalletPreferenceUI {

    /* renamed from: h, reason: collision with root package name */
    public Preference f168812h;

    /* renamed from: i, reason: collision with root package name */
    public Preference f168813i;

    /* renamed from: m, reason: collision with root package name */
    public Preference f168814m;

    /* renamed from: n, reason: collision with root package name */
    public Preference f168815n;

    /* renamed from: o, reason: collision with root package name */
    public ResultReceiver f168816o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f168817p = false;

    /* renamed from: q, reason: collision with root package name */
    public int f168818q = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f168819r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f168820s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f168821t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f168822u;

    /* renamed from: v, reason: collision with root package name */
    public fq2.a f168823v;

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    public boolean N6(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    public final void O6() {
        if (this.f168818q == 1) {
            Q6(this.f168814m, false);
            Q6(this.f168815n, false);
        } else {
            Q6(this.f168813i, false);
        }
        Q6(this.f168812h, true);
    }

    public final boolean P6(Preference preference) {
        return preference.H == R.layout.c0s;
    }

    public final void Q6(Preference preference, boolean z16) {
        preference.H = z16 ? R.layout.c0s : R.layout.c0t;
    }

    public final void R6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "show enroll biometric guide: %s", Integer.valueOf(i16));
        String string = getString(R.string.kur);
        if (i16 == 1) {
            string = getString(R.string.kut);
        }
        tw4.e1.x(this, string, "", getString(R.string.kuq), new k(this));
    }

    public final void S6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "start open process: %s", Integer.valueOf(i16));
        Bundle bundle = new Bundle();
        bundle.putInt("open_scene", 1);
        bundle.putInt("key_open_biometric_type", i16);
        com.tencent.mm.wallet_core.a.k(this, FingerprintManagerProxy.FINGERPRINT_SERVICE, "FingerprintAuth", bundle, null);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50489cz;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) getPreferenceScreen();
        Preference preferenceH = h0Var.h("biometric_pay_close");
        this.f168812h = preferenceH;
        preferenceH.M(8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "fingerprint: %s, faceid: %s", Boolean.valueOf(((cq2.a) this.f168823v).a()), Boolean.valueOf(((cq2.a) this.f168823v).b()));
        int i16 = this.f168818q;
        if (i16 == 2 || i16 == 3) {
            Preference preference = new Preference(this);
            this.f168813i = preference;
            preference.J("key_single_open");
            this.f168813i.R(R.string.kgs);
            Preference preference2 = this.f168813i;
            preference2.f186195v = false;
            h0Var.d(preference2, 0);
            this.f168813i.M(8);
            return;
        }
        if (i16 == 1) {
            Preference preference3 = new Preference(this);
            this.f168815n = preference3;
            preference3.J("key_faceid_open");
            this.f168815n.R(R.string.kgt);
            h0Var.d(this.f168815n, 0);
            Preference preference4 = new Preference(this);
            this.f168814m = preference4;
            preference4.J("key_fingerprint_open");
            this.f168814m.R(R.string.kgu);
            h0Var.d(this.f168814m, 1);
            this.f168815n.M(8);
            this.f168814m.M(8);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ze4.a.b() && ze4.a.c()) {
            this.f168818q = 1;
        } else if (ze4.a.c()) {
            this.f168818q = 2;
        } else if (ze4.a.b()) {
            this.f168818q = 3;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletBiometricPaySettingsUI", "device not support biometric pay!", null);
            finish();
        }
        int i16 = this.f168818q;
        if (i16 == 1) {
            setMMTitle(R.string.kgr);
        } else if (i16 == 2) {
            setMMTitle(R.string.kuf);
        } else {
            setMMTitle(R.string.kue);
        }
        setBackBtn(new g(this));
        this.f168816o = (ResultReceiver) getIntent().getParcelableExtra("key_should_update_result_receiver");
        this.f168823v = (fq2.a) rg0.j1.s(fq2.a.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "biometric mode: %s", Integer.valueOf(this.f168818q));
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ResultReceiver resultReceiver;
        super.onPause();
        if (!this.f168817p || (resultReceiver = this.f168816o) == null) {
            return;
        }
        resultReceiver.send(0, null);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "click key: %s", preference.f186190q);
        this.f168822u = P6(this.f168812h);
        if (this.f168818q == 1) {
            this.f168820s = P6(this.f168815n);
            this.f168821t = P6(this.f168814m);
        } else {
            this.f168819r = P6(this.f168813i);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "is checked: %s", Boolean.valueOf(P6(preference)));
        if (P6(preference)) {
            return false;
        }
        this.f168817p = true;
        if ("biometric_pay_close".equals(preference.f186190q)) {
            String string = getString(R.string.f_g);
            if (((cq2.a) this.f168823v).b()) {
                string = getString(R.string.c8s);
            }
            tw4.e1.J(this, false, string, "", getString(R.string.f46478x1), getString(R.string.f46319sg), new i(this, rVar), new j(this));
        } else if ("key_single_open".equals(preference.f186190q)) {
            int i16 = this.f168818q;
            if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "on click open fingerprint", null);
                if (this.f168823v.r9()) {
                    S6(1);
                } else {
                    R6(1);
                }
            } else if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "on click open faceid", null);
                if (this.f168823v.l0()) {
                    S6(2);
                } else {
                    R6(2);
                }
            }
        } else if ("key_fingerprint_open".equals(preference.f186190q)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "on click open fingerprint", null);
            if (this.f168823v.r9()) {
                S6(1);
            } else {
                R6(1);
            }
        } else if ("key_faceid_open".equals(preference.f186190q)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "on click open faceid", null);
            if (this.f168823v.l0()) {
                S6(2);
            } else {
                R6(2);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "update pref check state: %s, %s", Boolean.valueOf(((cq2.a) this.f168823v).a()), Boolean.valueOf(((cq2.a) this.f168823v).b()));
        if (this.f168818q == 1) {
            if (((cq2.a) this.f168823v).a()) {
                if (this.f168818q == 1) {
                    Q6(this.f168814m, true);
                    Q6(this.f168815n, false);
                    Q6(this.f168812h, false);
                }
            } else if (!((cq2.a) this.f168823v).b()) {
                O6();
            } else if (this.f168818q == 1) {
                Q6(this.f168814m, false);
                Q6(this.f168815n, true);
                Q6(this.f168812h, false);
            }
        } else if (((cq2.a) this.f168823v).a() || ((cq2.a) this.f168823v).b()) {
            int i16 = this.f168818q;
            if (i16 == 2 || i16 == 3) {
                Q6(this.f168813i, true);
                Q6(this.f168812h, false);
            }
        } else {
            O6();
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }
}

package com.tencent.mm.plugin.walletlock.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.plugin.walletlock.model.l;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.g0;
import rg0.j1;
import sg4.i;
import tg4.k;
import tw4.e1;

/* loaded from: classes10.dex */
public class WalletLockSettingUI extends MMPreference {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f171347u = 0;

    /* renamed from: e, reason: collision with root package name */
    public r f171348e;

    /* renamed from: f, reason: collision with root package name */
    public IconPreference f171349f;

    /* renamed from: g, reason: collision with root package name */
    public IconPreference f171350g;

    /* renamed from: h, reason: collision with root package name */
    public IconPreference f171351h;

    /* renamed from: i, reason: collision with root package name */
    public IconPreference f171352i;

    /* renamed from: m, reason: collision with root package name */
    public g0 f171353m;

    /* renamed from: n, reason: collision with root package name */
    public int f171354n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f171355o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f171356p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f171357q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f171358r = true;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f171359s = true;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f171360t = new IListener<WalletLockProtectEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.walletlock.ui.WalletLockSettingUI.1
        {
            this.__eventId = 1842411039;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((WalletLockProtectEvent) iEvent).f52301g.f213567a != 6) {
                return false;
            }
            WalletLockSettingUI.this.finish();
            return false;
        }
    };

    public final void M6(int i16, int i17, String str) {
        Intent intent = new Intent();
        intent.putExtra("key_err_code", i17);
        intent.putExtra("key_err_msg", str);
        setResult(i16, intent);
        finish();
    }

    public final void N6() {
        boolean z16;
        boolean z17;
        IconPreference iconPreference = this.f171349f;
        if (iconPreference != null && (z17 = this.f171358r)) {
            O6(iconPreference, false, z17);
        }
        IconPreference iconPreference2 = this.f171352i;
        if (iconPreference2 != null && (z16 = this.f171359s)) {
            O6(iconPreference2, false, z16);
        }
        IconPreference iconPreference3 = this.f171350g;
        if (iconPreference3 != null) {
            O6(iconPreference3, false, true);
        }
        IconPreference iconPreference4 = this.f171351h;
        if (iconPreference4 != null) {
            O6(iconPreference4, false, true);
        }
    }

    public final void O6(Preference preference, boolean z16, boolean z17) {
        if (preference instanceof IconPreference) {
            IconPreference iconPreference = (IconPreference) preference;
            iconPreference.f0(is4.a.b(this, 20), is4.a.b(this, 20));
            if (!z16) {
                iconPreference.Z(R.raw.radio_off);
                iconPreference.a0(0);
            } else {
                if (z17) {
                    iconPreference.Z(R.raw.radio_on);
                } else {
                    iconPreference.Z(R.raw.radio_default_on);
                }
                iconPreference.a0(0);
            }
        }
    }

    public final void P6(String str) {
        g0 g0VarF = e1.F(this, str, "", true, new g(this));
        this.f171353m = g0VarF;
        g0VarF.setCanceledOnTouchOutside(false);
        this.f171353m.show();
    }

    public final void Q6() {
        N6();
        l lVar = l.instance;
        m2.j("MicroMsg.WalletLockSettingUI", "current wallet lock type: %d", Integer.valueOf(lVar.h()));
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("TouchLockFunction", 0) != 1) {
            boolean z16 = i14.g0.c() && dd5.a.n(getContext());
            if (lVar.i()) {
                if (!z16) {
                    ((h0) this.f171348e).m("wallet_lock_fingerprint", false);
                    this.f171349f.W(getString(R.string.kno));
                    this.f171349f.X(0);
                    O6(this.f171349f, true, false);
                    this.f171349f.H(false);
                    this.f171349f.M1 = true;
                    this.f171358r = false;
                } else if (this.f171357q) {
                    ((h0) this.f171348e).m("wallet_lock_fingerprint", false);
                    O6(this.f171349f, true, true);
                    IconPreference iconPreference = this.f171349f;
                    String str = getString(R.string.koe) + getString(R.string.knv);
                    View view = iconPreference.O1;
                    if (view != null) {
                        view.setContentDescription(str);
                    }
                    iconPreference.F1 = str;
                }
            } else if (z16) {
                ((h0) this.f171348e).m("wallet_lock_fingerprint", false);
                O6(this.f171349f, false, true);
                IconPreference iconPreference2 = this.f171349f;
                String str2 = getString(R.string.kof) + getString(R.string.knv);
                View view2 = iconPreference2.O1;
                if (view2 != null) {
                    view2.setContentDescription(str2);
                }
                iconPreference2.F1 = str2;
            } else {
                ((h0) this.f171348e).m("wallet_lock_fingerprint", true);
            }
        } else {
            m2.s("MicroMsg.WalletLockSettingUI", "FingerprintLock entry is not opened and don't show FingerprintLock entry", null);
            ((h0) this.f171348e).m("wallet_lock_fingerprint", true);
        }
        m2.j("MicroMsg.WalletLockSettingUI", "isUserSetGesturePwd: %b", Boolean.valueOf(yg4.f.a()));
        if (lVar.h() == 2 || lVar.h() == 3) {
            O6(this.f171350g, false, true);
            ((h0) this.f171348e).m("wallet_lock_modify_gesture", true);
            IconPreference iconPreference3 = this.f171350g;
            String str3 = getString(R.string.kof) + getString(R.string.f49294ko2);
            View view3 = iconPreference3.O1;
            if (view3 != null) {
                view3.setContentDescription(str3);
            }
            iconPreference3.F1 = str3;
        } else if (lVar.h() != 1) {
            O6(this.f171350g, false, true);
            ((h0) this.f171348e).m("wallet_lock_modify_gesture", true);
            IconPreference iconPreference4 = this.f171350g;
            String str4 = getString(R.string.kof) + getString(R.string.f49294ko2);
            View view4 = iconPreference4.O1;
            if (view4 != null) {
                view4.setContentDescription(str4);
            }
            iconPreference4.F1 = str4;
        } else if (this.f171357q) {
            O6(this.f171350g, true, true);
            ((h0) this.f171348e).m("wallet_lock_modify_gesture", false);
            IconPreference iconPreference5 = this.f171350g;
            String str5 = getString(R.string.koe) + getString(R.string.f49294ko2);
            View view5 = iconPreference5.O1;
            if (view5 != null) {
                view5.setContentDescription(str5);
            }
            iconPreference5.F1 = str5;
        }
        if (lVar.h() != 0) {
            O6(this.f171351h, false, true);
        } else if (this.f171357q) {
            O6(this.f171351h, true, true);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50491d1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.WalletLockSettingUI", "onActivityResult requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (intent == null) {
            m2.e("MicroMsg.WalletLockSettingUI", "data is null", null);
            return;
        }
        int intExtra = intent.getIntExtra("key_err_code", -1);
        m2.j("MicroMsg.WalletLockSettingUI", "wallet lock setting onActivityResult errCode: %d", Integer.valueOf(intExtra));
        if (i16 == 1) {
            m2.j("MicroMsg.WalletLockSettingUI", "request open fingerprint lock onActivityResult", null);
            if (intExtra == 0) {
                if (this.f171356p) {
                    setResult(i17, intent);
                    finish();
                    return;
                }
                return;
            }
            if (intExtra == 4) {
                return;
            }
            m2.j("MicroMsg.WalletLockSettingUI", "open fingerprint lock failed", null);
            P6(getString(R.string.knr));
            return;
        }
        if (i16 == 2) {
            m2.j("MicroMsg.WalletLockSettingUI", "request open gesture onActivityResult", null);
            if (intExtra == 0) {
                if (this.f171356p) {
                    setResult(i17, intent);
                    finish();
                }
                ot4.d.b(new f(this), "WalletLockRemoveAuthKey");
                return;
            }
            if (intExtra == 4) {
                return;
            }
            m2.j("MicroMsg.WalletLockSettingUI", "open gesture lock failed", null);
            P6(getString(R.string.f49293ko1));
            return;
        }
        if (i16 == 3) {
            if (intExtra != 0) {
                if (intExtra == 4) {
                    return;
                }
                P6(getString(R.string.knm));
                return;
            }
            ((i) ((k) n0.c(k.class))).aa().k(0);
            yg4.i.f436637a = -1L;
            wg4.a.f391910a = -1L;
            Q6();
            co.a.makeText(this, getString(R.string.knl), 0).show();
            m2.j("MicroMsg.WalletLockReportManager", "idkey report close wallet lock success", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(713L, 3L, 1L, false);
            if (this.f171356p) {
                M6(-1, 0, "close wallet lock ok");
            }
            ot4.d.b(new h(this), "WalletLockRemoveAuthKey");
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct.f59182d = 14L;
            wCPaySaftyClickReportStruct.f59183e = 2L;
            wCPaySaftyClickReportStruct.k();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.WalletLockSettingUI", "onBackPressed", null);
        if (this.f171356p) {
            M6(0, 4, "user cancel setting wallet lock");
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new b(this));
        setMMTitle(R.string.koa);
        this.f171348e = getPreferenceScreen();
        r preferenceScreen = getPreferenceScreen();
        this.f171348e = preferenceScreen;
        this.f171349f = (IconPreference) ((h0) preferenceScreen).h("wallet_lock_fingerprint");
        this.f171350g = (IconPreference) ((h0) this.f171348e).h("wallet_lock_gesture");
        this.f171351h = (IconPreference) ((h0) this.f171348e).h("wallet_lock_close");
        this.f171352i = (IconPreference) ((h0) this.f171348e).h("wallet_lock_faceid");
        this.f171349f.d0(0);
        this.f171350g.d0(0);
        this.f171351h.d0(0);
        this.f171352i.d0(0);
        this.f171349f.M(8);
        this.f171350g.M(8);
        this.f171351h.M(8);
        this.f171352i.M(8);
        ((h0) this.f171348e).m("wallet_lock_faceid", true);
        PreferenceTitleCategory preferenceTitleCategory = (PreferenceTitleCategory) ((h0) this.f171348e).h("wallet_lock_title");
        m2.j("MicroMsg.WalletLockSettingUI", " cn wallet open new name \uff1a%s", Boolean.TRUE);
        preferenceTitleCategory.S(getString(R.string.ko_));
        this.f171355o = getIntent().getIntExtra("wallet_lock_jsapi_scene", 0);
        int intExtra = getIntent().getIntExtra("key_wallet_lock_setting_scene", -1);
        this.f171354n = intExtra;
        if (intExtra == 1) {
            this.f171356p = true;
            this.f171357q = false;
        } else if (intExtra == 2) {
            this.f171360t.alive();
        }
        WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
        wCPaySaftyClickReportStruct.f59182d = 13L;
        wCPaySaftyClickReportStruct.f59183e = 1L;
        wCPaySaftyClickReportStruct.f59184f = this.f171355o;
        wCPaySaftyClickReportStruct.k();
        m2.j("MicroMsg.WalletLockSettingUI", "isNeedFinish: %b, isNeedShowOpenIcon: %b", Boolean.valueOf(this.f171356p), Boolean.valueOf(this.f171357q));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f171354n == 2) {
            this.f171360t.dead();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        g0 g0Var = this.f171353m;
        if (g0Var == null || !g0Var.isShowing()) {
            return;
        }
        this.f171353m.dismiss();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        boolean zEquals = "wallet_lock_fingerprint".equals(preference.f186190q);
        l lVar = l.instance;
        if (zEquals) {
            N6();
            O6(preference, true, true);
            if (this.f171358r && (!this.f171357q || lVar.h() != 2)) {
                if (!dd5.a.p(this)) {
                    g0 g0VarF = e1.F(this, getString(R.string.f49296ko4), "", true, new c(this));
                    this.f171353m = g0VarF;
                    g0VarF.setCanceledOnTouchOutside(false);
                } else if (!this.f171357q || lVar.h() != 2) {
                    m2.j("MicroMsg.WalletLockSettingUI", "request open fingerprint lock", null);
                    ((i) ((k) n0.c(k.class))).aa().e(this, 2, 1);
                }
            }
            return true;
        }
        if ("wallet_lock_faceid".equals(preference.f186190q)) {
            N6();
            O6(preference, true, true);
            if (this.f171359s && (!this.f171357q || lVar.h() != 3)) {
                if (!dd5.a.o(this, 2)) {
                    g0 g0VarF2 = e1.F(this, getString(R.string.f49296ko4), "", true, new c(this));
                    this.f171353m = g0VarF2;
                    g0VarF2.setCanceledOnTouchOutside(false);
                } else if (!this.f171357q || lVar.h() == 3) {
                    m2.j("MicroMsg.WalletLockSettingUI", "request open faceid lock", null);
                    ((i) ((k) n0.c(k.class))).aa().e(this, 3, 4);
                }
            }
            return true;
        }
        if ("wallet_lock_gesture".equals(preference.f186190q)) {
            N6();
            O6(preference, true, true);
            if (lVar.h() != 1) {
                m2.j("MicroMsg.WalletLockSettingUI", "request open gesture lock", null);
                ((i) ((k) n0.c(k.class))).aa().e(this, 1, 2);
            }
            return true;
        }
        if ("wallet_lock_close".equals(preference.f186190q)) {
            e1.B(getContext(), getString(R.string.knk), "", getString(R.string.f46329sq), getString(R.string.f46319sg), false, new d(this, preference), new e(this));
            return true;
        }
        if (!"wallet_lock_modify_gesture".equals(preference.f186190q)) {
            return false;
        }
        ((i) ((k) n0.c(k.class))).aa().g(this);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Q6();
    }
}

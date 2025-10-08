package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import tw4.u7;
import wq4.nq5;
import wq4.oq5;

/* loaded from: classes10.dex */
public class WalletBalancePrivacyUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f168808e;

    /* renamed from: f, reason: collision with root package name */
    public Dialog f168809f;

    /* renamed from: g, reason: collision with root package name */
    public WalletBalancePrivacyCheckBoxPreference f168810g;

    /* renamed from: h, reason: collision with root package name */
    public WalletBalancePrivacyMMHeaderPreference f168811h;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50487cx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(new d(this));
        if (getListView() != null) {
            getListView().setBackgroundColor(getResources().getColor(R.color.aaw));
        }
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f168808e = preferenceScreen;
        if (preferenceScreen != null) {
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        }
        this.f168810g = (WalletBalancePrivacyCheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168808e).h("wallet_banlance_privacy_cb");
        this.f168809f = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new xe4.l());
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideActionbarLine();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WalletBalancePrivacyMMHeaderPreference walletBalancePrivacyMMHeaderPreference = this.f168811h;
        if (walletBalancePrivacyMMHeaderPreference != null) {
            HashMap map = (HashMap) walletBalancePrivacyMMHeaderPreference.L;
            for (Map.Entry entry : map.entrySet()) {
                ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).aa((String) entry.getKey(), (d30.l0) entry.getValue());
            }
            map.clear();
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2635, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2554, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (!x8.D0(preference.f186190q, "wallet_banlance_privacy_cb")) {
            return false;
        }
        WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference = (WalletBalancePrivacyCheckBoxPreference) preference;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "set balance privacy: %s", Boolean.valueOf(walletBalancePrivacyCheckBoxPreference.V()));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new xe4.n(walletBalancePrivacyCheckBoxPreference.V()));
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2635, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2554, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (n1Var instanceof xe4.l) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "success get balance privacy detail", null);
                xe4.l lVar = (xe4.l) n1Var;
                if (this.f168808e == null || lVar.K() == null || lVar.K().f410514g == null) {
                    z16 = false;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "refresh() title_icon:%s,title:%s,switch_title:%s,switch_desc:%s,switch_state:%s", lVar.K().f410514g.f402688e, lVar.K().f410514g.f402687d, lVar.K().f410514g.f402689f, lVar.K().f410514g.f402690g, Integer.valueOf(lVar.K().f410513f));
                    ((com.tencent.mm.ui.base.preference.h0) this.f168808e).g(R.xml.f50487cx);
                    WalletBalancePrivacyMMHeaderPreference walletBalancePrivacyMMHeaderPreference = (WalletBalancePrivacyMMHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168808e).h("wallet_balance_privacy_header");
                    this.f168811h = walletBalancePrivacyMMHeaderPreference;
                    String str2 = lVar.K().f410514g.f402688e;
                    walletBalancePrivacyMMHeaderPreference.getClass();
                    this.f168811h.K = lVar.K().f410514g.f402687d;
                    WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference = (WalletBalancePrivacyCheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168808e).h("wallet_banlance_privacy_cb");
                    this.f168810g = walletBalancePrivacyCheckBoxPreference;
                    walletBalancePrivacyCheckBoxPreference.f186195v = false;
                    walletBalancePrivacyCheckBoxPreference.S(lVar.K().f410514g.f402689f);
                    this.f168810g.P(lVar.K().f410514g.f402690g);
                    WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference2 = this.f168810g;
                    int i18 = lVar.K().f410513f;
                    boolean z17 = x8.f182599a;
                    walletBalancePrivacyCheckBoxPreference2.W = i18 == 1;
                    ((com.tencent.mm.ui.base.preference.h0) this.f168808e).notifyDataSetChanged();
                    z16 = true;
                }
                Dialog dialog = this.f168809f;
                if (dialog != null && dialog.isShowing()) {
                    this.f168809f.dismiss();
                }
                if (!z16) {
                    tw4.e1.F(this, getString(R.string.kyr), "", false, new e(this));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "fail get balance privacy detail", null);
                Dialog dialog2 = this.f168809f;
                if (dialog2 != null && dialog2.isShowing()) {
                    this.f168809f.dismiss();
                }
                tw4.e1.F(this, getString(R.string.kyr), "", false, new f(this));
            }
        }
        if (n1Var instanceof xe4.n) {
            if (i16 != 0 || i17 != 0) {
                u7.makeText(this, getString(R.string.kyn), 1).show();
                WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference3 = this.f168810g;
                if (walletBalancePrivacyCheckBoxPreference3 == null) {
                    walletBalancePrivacyCheckBoxPreference3.Z(!walletBalancePrivacyCheckBoxPreference3.V());
                }
                Object[] objArr = new Object[1];
                nq5 nq5Var = ((xe4.n) n1Var).f422918d;
                if (nq5Var == null) {
                    nq5Var = new nq5();
                }
                objArr[0] = Integer.valueOf(nq5Var.f405928d);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "fail set balance privacy %s", objArr);
                return;
            }
            xe4.n nVar = (xe4.n) n1Var;
            oq5 oq5Var = nVar.f422919e;
            if (oq5Var == null) {
                oq5Var = new oq5();
            }
            int i19 = oq5Var.f406744f;
            if (this.f168810g == null) {
                this.f168810g = (WalletBalancePrivacyCheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168808e).h("wallet_banlance_privacy_cb");
            }
            Object[] objArr2 = new Object[2];
            WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference4 = this.f168810g;
            objArr2[0] = walletBalancePrivacyCheckBoxPreference4 != null ? Boolean.valueOf(walletBalancePrivacyCheckBoxPreference4.V()) : "null";
            objArr2[1] = Integer.valueOf(i19);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBalancePrivacyUI", "success set balance privacy detail:%s switchState:%s", objArr2);
            rf4.v1 v1VarX0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0();
            oq5 oq5Var2 = nVar.f422919e;
            if (oq5Var2 == null) {
                oq5Var2 = new oq5();
            }
            v1VarX0.field_wallet_entrance_balance_switch_state = oq5Var2.f406744f;
            ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().insert(v1VarX0);
            rf4.x1 x1VarMa = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma();
            x1VarMa.getClass();
            x1VarMa.f345171i = new rf4.u1(v1VarX0.field_switchConfig, v1VarX0.field_wallet_entrance_balance_switch_state);
            WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference5 = this.f168810g;
            if (walletBalancePrivacyCheckBoxPreference5 != null) {
                walletBalancePrivacyCheckBoxPreference5.Z(i19 == 1);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.l.class);
    }
}

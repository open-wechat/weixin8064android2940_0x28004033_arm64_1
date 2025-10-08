package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OnSoterInitializedEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.events.WalletEntryChangeAccountEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayHongBaoRefundClickReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCPayResetPwdClickReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceFooterCategory;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.base.preference.RightBelowPreference;
import dl.jx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;
import wq4.ac6;
import wq4.g86;
import wq4.qb6;
import wq4.y30;

/* loaded from: classes10.dex */
public class WalletPasswordSettingUI extends MMPreference implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int H = 0;
    public int A;
    public final List B;
    public boolean C;
    public boolean D;
    public final IListener E;
    public final IListener F;
    public final com.tencent.mm.wallet_core.g G;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f168903e;

    /* renamed from: f */
    public CheckBoxPreference f168904f;

    /* renamed from: g */
    public RightBelowPreference f168905g;

    /* renamed from: h */
    public CheckBoxPreference f168906h;

    /* renamed from: m */
    public IconPreference f168908m;

    /* renamed from: n */
    public Preference f168909n;

    /* renamed from: o */
    public String f168910o;

    /* renamed from: p */
    public String f168911p;

    /* renamed from: q */
    public rf4.m1 f168912q;

    /* renamed from: r */
    public rf4.m1 f168913r;

    /* renamed from: s */
    public rf4.m1 f168914s;

    /* renamed from: t */
    public xe4.f f168915t;

    /* renamed from: u */
    public xe4.j f168916u;

    /* renamed from: v */
    public int f168917v;

    /* renamed from: w */
    public boolean f168918w;

    /* renamed from: z */
    public Dialog f168921z;

    /* renamed from: i */
    public Dialog f168907i = null;

    /* renamed from: x */
    public boolean f168919x = false;

    /* renamed from: y */
    public int f168920y = 0;

    /* renamed from: com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI$2 */
    public class AnonymousClass2 extends IListener<WalletEntryChangeAccountEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 92672998;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = WalletPasswordSettingUI.H;
            WalletPasswordSettingUI walletPasswordSettingUI = WalletPasswordSettingUI.this;
            walletPasswordSettingUI.P6(true);
            walletPasswordSettingUI.Z6();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI$3 */
    public class AnonymousClass3 extends IListener<OnSoterInitializedEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1482822212;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            x3.i(new z1(this), 500L);
            return false;
        }
    }

    public WalletPasswordSettingUI() {
        new q3(new u1(this));
        this.A = 2;
        this.B = new ArrayList();
        this.C = false;
        this.D = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.E = new IListener<WalletEntryChangeAccountEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 92672998;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = WalletPasswordSettingUI.H;
                WalletPasswordSettingUI walletPasswordSettingUI = WalletPasswordSettingUI.this;
                walletPasswordSettingUI.P6(true);
                walletPasswordSettingUI.Z6();
                return false;
            }
        };
        this.F = new AnonymousClass3(b0Var2);
        this.G = new c2(this);
    }

    public static void M6(WalletPasswordSettingUI walletPasswordSettingUI, int i16) {
        walletPasswordSettingUI.getClass();
        fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
        if (i16 == 0) {
            cq2.a aVar2 = (cq2.a) aVar;
            if (walletPasswordSettingUI.f168904f.V() != aVar2.a()) {
                walletPasswordSettingUI.T6(aVar2.a());
                return;
            }
            return;
        }
        if (i16 == 1) {
            cq2.a aVar3 = (cq2.a) aVar;
            if (walletPasswordSettingUI.f168904f.V() != aVar3.b()) {
                walletPasswordSettingUI.T6(aVar3.b());
            }
        }
    }

    public final void N6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "clickMobileRemitSwitch", null);
        xe4.i iVar = new xe4.i(i16, this.A);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(iVar);
        Dialog dialog = this.f168907i;
        if (dialog == null) {
            this.f168907i = tw4.e1.N(this, null, 0, R.style.i6, getString(R.string.ggc), true, false, new w1(this));
        } else {
            dialog.show();
        }
    }

    public void O6() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_paymanager", true);
        bundle.putInt("key_forgot_scene", 2);
        com.tencent.mm.wallet_core.b.a().getClass();
        ((mq4.p) bv4.n0.c(mq4.p.class)).startResetPwdUseCase(this, bundle);
    }

    public final void P6(boolean z16) {
        xe4.p pVar = new xe4.p();
        rg0.j1.i();
        rg0.j1.n().f345592b.g(pVar);
        this.f168919x = true;
        if (z16) {
            this.f168921z = com.tencent.mm.wallet_core.ui.b2.h(this, false, new o1(this));
        }
    }

    public void Q6() {
        ((mq4.p) bv4.n0.c(mq4.p.class)).startModifyPwdUseCase(this, new Bundle());
    }

    public int R6() {
        return R.xml.d3;
    }

    public final void S6(rf4.m1 m1Var) {
        int i16 = m1Var.field_jump_type;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump type h5, url: %s", m1Var.field_pref_url);
            if (x8.K0(m1Var.field_pref_url)) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.a0(this, m1Var.field_pref_url, false);
            return;
        }
        if (i16 == 2) {
            if (x8.K0(m1Var.field_tinyapp_username)) {
                return;
            }
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str = m1Var.field_tinyapp_username;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            String str2 = m1Var.field_tinyapp_path;
            if (str2 == null) {
                str2 = "";
            }
            jxVar.f213337b = str2;
            jxVar.f213339d = 1066;
            jxVar.f213338c = 0;
            startAppBrandUIFromOuterEvent.e();
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump type payment management", null);
            oq4.l.h(this, "wallet", ".pwd.ui.WalletPasswordSettingUI");
            return;
        }
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump type payment security", null);
            Intent intent = new Intent();
            intent.putExtra("wallet_lock_jsapi_scene", 1);
            if (com.tencent.mm.wallet_core.b.a().e()) {
                ((mq4.p) bv4.n0.c(mq4.p.class)).startPaySecurityUseCase(1, null);
            } else {
                oq4.l.j(this, "wallet", ".pwd.ui.WalletSecuritySettingUI", intent, null);
            }
            new WCPaySaftyClickReportStruct();
            return;
        }
        if (i16 == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump type wallet switch", null);
            oq4.l.m(this, "wallet_core", ".ui.WalletSwitchWalletCurrencyUI", 65281);
        } else {
            if (i16 != 8) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump type honey pay", null);
            if (!dy2.h.g()) {
                oq4.l.h(this, "honey_pay", ".ui.HoneyPayMainUI");
            } else {
                ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("HoneyPayPayerUseCase", ITransmitKvData.create(), new e2(this));
            }
        }
    }

    public final void T6(boolean z16) {
        getDefaultSharedPreferences().edit().putBoolean("wallet_fingerprint_switch", z16).commit();
        this.f168904f.W(z16);
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
    }

    public final void U6(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "summaryWording is null", null);
            return;
        }
        if (!str.contains("wc_custom_link")) {
            this.f168906h.P(str);
            return;
        }
        SpannableString spannableStringHb = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).hb(this, str, 10, false, 1, null);
        CheckBoxPreference checkBoxPreference = this.f168906h;
        checkBoxPreference.B = true;
        checkBoxPreference.P(spannableStringHb);
    }

    public final void V6(String str, String str2, String str3) {
        this.f168908m.S(str);
        if (!x8.K0(str2) || !x8.K0(str3)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_open_auto_pay", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_open_auto_pay", true);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPasswordSettingUI", "deduct_url is null or tinyappPath is null", null);
        }
    }

    public final void W6() {
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y() || ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().x()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_biometric_pay", true);
            return;
        }
        fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
        if (ze4.a.c() && ze4.a.b()) {
            this.f168905g.R(R.string.kuc);
            this.f168905g.O(R.string.kub);
            cq2.a aVar2 = (cq2.a) aVar;
            if (aVar2.b()) {
                this.f168905g.L = getString(R.string.kgv);
            } else if (aVar2.a()) {
                this.f168905g.L = getString(R.string.kgw);
            } else {
                this.f168905g.L = getString(R.string.jo0);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_biometric_pay", false);
            return;
        }
        if (ze4.a.c()) {
            this.f168905g.R(R.string.kua);
            this.f168905g.O(R.string.ku_);
            if (((cq2.a) aVar).a()) {
                this.f168905g.L = getString(R.string.jnq);
            } else {
                this.f168905g.L = getString(R.string.jo0);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_biometric_pay", false);
            return;
        }
        if (!ze4.a.b()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_biometric_pay", true);
            return;
        }
        this.f168905g.R(R.string.ku9);
        this.f168905g.O(R.string.ku8);
        if (((cq2.a) aVar).b()) {
            this.f168905g.L = getString(R.string.jnq);
        } else {
            this.f168905g.L = getString(R.string.jo0);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_biometric_pay", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X6(boolean r11) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pwd.ui.WalletPasswordSettingUI.X6(boolean):void");
    }

    public final void Y6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateMobileRemitSwitchPref() fromCgi:%s", Boolean.valueOf(z16));
        xe4.j jVar = this.f168916u;
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateMobileRemitSwitchPref() mMobileRemitSwitchConfig == null", null);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("mobile_remit_switch", true);
        } else {
            if (jVar.f422901a != 0 || !jVar.f422903c) {
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("mobile_remit_switch", true);
                return;
            }
            if (x8.K0(jVar.f422905e)) {
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("mobile_remit_switch", false);
                return;
            }
            this.f168906h.S(this.f168916u.f422905e);
            U6(this.f168916u.f422906f);
            if (z16) {
                this.f168906h.W(this.f168916u.f422904d);
            } else {
                rg0.j1.i();
                int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_BIND_MOBILE_TRANSFER_INT_SYNC, 0)).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateMobileRemitSwitchPref() mobileRemitSw:%s", Integer.valueOf(iIntValue));
                this.f168906h.W(iIntValue == 1);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("mobile_remit_switch", false);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
    }

    public void Z6() {
        boolean z16;
        boolean z17;
        int i16;
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y() || ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().x()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_modify_password", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_forget_password", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_realname_verify", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_realname_verify").O(R.string.kuj);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_universal_pay_order", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_switch_currency", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_switch_category", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_biometric_pay", true);
        } else if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_modify_password", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_forget_password", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_realname_verify", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_realname_verify").O(R.string.kup);
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_universal_pay_order", true);
            W6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPasswordSettingUI", "unknow reg state", null);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_universal_pay_order", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_digitalcert", true);
        rf4.m1 m1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ca().G0("wallet_switch_currency");
        this.f168913r = m1VarG0;
        if (m1VarG0 == null || m1VarG0.field_is_show != 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_switch_currency", true);
            z16 = true;
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_switch_currency", false);
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_switch_currency");
            preferenceH.S(this.f168913r.field_pref_title);
            preferenceH.P(this.f168913r.field_pref_desc);
            z16 = false;
        }
        rf4.m1 m1VarG02 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ca().G0("wallet_im_mch");
        this.f168914s = m1VarG02;
        if (m1VarG02 == null || m1VarG02.field_is_show != 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_im_mch", true);
            z17 = true;
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_im_mch", false);
            Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_im_mch");
            preferenceH2.S(this.f168914s.field_pref_title);
            preferenceH2.P(this.f168914s.field_pref_desc);
            z17 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "hideSwitch: %s, hideImMch: %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z16 && z17) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_switch_category", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_switch_category", false);
        }
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().l(147457, 0L)).longValue();
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_delay_transfer_date").O((16 & jLongValue) != 0 ? R.string.kkv : (jLongValue & 32) != 0 ? R.string.kkt : R.string.kl0);
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_function_settings", false);
        X6(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateExtraSectionData()", null);
        List list = this.B;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f168903e).v((Preference) it.next());
                }
                arrayList.clear();
            }
        }
        int iN = ((com.tencent.mm.ui.base.preference.h0) this.f168903e).n("wallet_lucky_money_refund_way");
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAY_MANAGE_EXTRA_SECTION_DATA_STRING_SYNC, "");
        if (!x8.K0(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    xe4.o oVarA = xe4.o.a(jSONArray.getJSONObject(i17));
                    if (oVarA.f422923b != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", " Parse header ", null);
                        g86 g86Var = oVarA.f422923b;
                        PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(getContext(), null);
                        preferenceTitleCategory.C = true;
                        preferenceTitleCategory.S(com.tencent.mm.plugin.wallet_core.utils.y1.e(getContext(), g86Var, null));
                        i16 = iN + 1;
                        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).d(preferenceTitleCategory, i16);
                        ((ArrayList) list).add(preferenceTitleCategory);
                    } else {
                        PreferenceSmallCategory preferenceSmallCategory = new PreferenceSmallCategory(getContext(), null);
                        i16 = iN + 1;
                        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).d(preferenceSmallCategory, i16);
                        ((ArrayList) list).add(preferenceSmallCategory);
                    }
                    Iterator it5 = oVarA.f422922a.iterator();
                    while (it5.hasNext()) {
                        rf4.m1 m1Var = (rf4.m1) it5.next();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", " mWalletPrefInfo.field_pref_key :%s ", m1Var.field_pref_key);
                        t1 t1Var = new t1(this, getContext());
                        t1Var.G = R.layout.byv;
                        t1Var.S(m1Var.field_pref_title);
                        t1Var.P(m1Var.field_pref_desc);
                        t1Var.f186182f = new v1(this, m1Var);
                        i16++;
                        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).d(t1Var, i16);
                        ((ArrayList) list).add(t1Var);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", " add mWalletPrefInfo.field_pref_key :%s ", m1Var.field_pref_key);
                    }
                    if (oVarA.f422924c != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", " Parse footer ", null);
                        g86 g86Var2 = oVarA.f422924c;
                        PreferenceFooterCategory preferenceFooterCategory = new PreferenceFooterCategory(getContext());
                        preferenceFooterCategory.C = true;
                        preferenceFooterCategory.S(com.tencent.mm.plugin.wallet_core.utils.y1.e(getContext(), g86Var2, null));
                        iN = i16 + 1;
                        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).d(preferenceFooterCategory, iN);
                        ((ArrayList) list).add(preferenceFooterCategory);
                    } else {
                        iN = i16 + 1;
                        PreferenceSmallCategory preferenceSmallCategory2 = new PreferenceSmallCategory(getContext(), null);
                        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).d(preferenceSmallCategory2, iN);
                        ((ArrayList) list).add(preferenceSmallCategory2);
                    }
                }
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPasswordSettingUI", " parse EXTRA_Data failed :%s", e16.getMessage());
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
    }

    public final void a7() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_USERINFO_UNREGTITLE_TYPE_STRING_SYNC, "");
        rg0.j1.i();
        String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_USERINFO_UNREGURL_TYPE_STRING_SYNC, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateUnRegPref unreg_title %s unreg_url %s", str, str2);
        if (x8.K0(str) || x8.K0(str2) || !((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_password_setting_un_reg", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_password_setting_un_reg", false);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(nt0.w1.J() ? getString(R.string.kuv) : getString(R.string.kuu));
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f168903e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).g(R6());
        this.f168908m = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_open_auto_pay");
        this.f168909n = ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_delay_transfer_date");
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_PAY_DEDUCT_IS_NEW_BOOLEAN_SYNC;
        Boolean bool = Boolean.TRUE;
        if (!((Boolean) r2VarD.m(y2Var, bool)).booleanValue()) {
            IconPreference iconPreference = this.f168908m;
            iconPreference.j0(getString(R.string.wv), R.drawable.asx, iconPreference.f186156p1);
            this.f168908m.h0(0);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var, bool);
        }
        this.f168904f = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_fingerprint_switch");
        this.f168905g = (RightBelowPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("wallet_biometric_pay");
        this.f168906h = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168903e).h("mobile_remit_switch");
        Z6();
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("nfc_idpay", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_open_auto_pay", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_universal_pay_order", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_lucky_money_refund_way", true);
        a7();
        setBackBtn(new a2(this));
        if (ze4.a.b()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15817, 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 65281 && i17 == -1) {
            if (nt0.w1.A()) {
                finish();
            } else {
                setResult(-1, intent);
                finish();
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        fixStatusbar(true);
        super.onCreate(bundle);
        setActionbarColor(getActionbarColor());
        rg0.j1.i();
        rg0.j1.n().f345592b.a(385, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1477, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1813, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1724, this);
        this.E.alive();
        this.F.alive();
        this.f168918w = getIntent().getBooleanExtra("key_is_from_system", false);
        this.f168917v = getIntent().getIntExtra("key_enter_scene", 0);
        getIntent().getBooleanExtra("key_default_show_currency", false);
        if (this.f168918w) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "hy: enter password setting from system setting", null);
            ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().c(this, null);
        }
        initView();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HB_REFUND_CONFIG_REFACTOR_STRING_SYNC, "");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateHbRefundConfig() jsonString == null", null);
        } else {
            this.f168915t = xe4.f.a(str);
        }
        X6(false);
        xe4.h hVar = new xe4.h();
        rg0.j1.i();
        rg0.j1.n().f345592b.g(hVar);
        boolean zSa = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Sa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "mobileRemitSwitch:%s", Boolean.valueOf(zSa));
        if (zSa) {
            String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_SWITCH_CONFIG_STRING_SYNC, "");
            if (x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateMobileRemitConfig() jsonString == null", null);
            } else {
                xe4.j jVar = new xe4.j();
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    jVar.f422901a = jSONObject.optInt("ret_code");
                    jVar.f422902b = jSONObject.optString("ret_msg");
                    jVar.f422903c = jSONObject.optBoolean("is_show");
                    jVar.f422904d = jSONObject.optBoolean("is_open");
                    jVar.f422905e = jSONObject.optString("entrance_name");
                    jVar.f422906f = jSONObject.optString("wording");
                    jVar.f422907g = jSONObject.optBoolean("is_new_user");
                    jVar.f422908h = jSONObject.optString("compliance_item_wording");
                    jVar.f422909i = jSONObject.optString("compliance_item_title");
                    jVar.f422910j = jSONObject.optString("compliance_item_link");
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.mobileRemit.NetSceneMobileRemitGetSwitch", "createFromJSONObject() Exception:%s", e16.getMessage());
                }
                this.f168916u = jVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "updateMobileRemitConfig() mMobileRemitSwitchConfig:%s", this.f168915t);
            }
            Y6(false);
            rg0.j1.i();
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_SWITCH_GRANT_FLAG_INT_SYNC, 2)).intValue();
            this.A = iIntValue;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "get mobileRemitGrantFlag: %s", Integer.valueOf(iIntValue));
            if (this.A == 0) {
                this.A = 2;
            }
            xe4.k kVar = new xe4.k(this.A);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(kVar);
        } else {
            Y6(false);
        }
        int i16 = xe4.p.f422925m;
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_PREF_INFO_CACHE_TIME_LONG_SYNC, 0L)).longValue();
        rg0.j1.i();
        int iIntValue2 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_PREF_INFO_EXPIRES_INT_SYNC, 0)).intValue();
        long j16 = iIntValue2 + jLongValue;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTenpayPayManager", "check isExpire %s %s %s", Long.valueOf(jLongValue), Integer.valueOf(iIntValue2), Long.valueOf(j16));
        if (jLongValue <= 0 || Long.valueOf(new Date().getTime() / 1000).longValue() > j16) {
            P6(false);
        } else {
            rg0.j1.i();
            this.f168910o = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REALNAME_URL_STRING_SYNC, "");
            rf4.m1 m1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ca().G0("wallet_open_auto_pay");
            this.f168912q = m1VarG0;
            if (m1VarG0 != null && m1VarG0.field_is_show == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "deduct info from cache is not null", null);
                rf4.m1 m1Var = this.f168912q;
                V6(m1Var.field_pref_title, m1Var.field_pref_url, m1Var.field_tinyapp_path);
            } else if (m1VarG0 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "deduct info from cache is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "mOpenAutoPayPrefInfo.field_is_show = " + this.f168912q.field_is_show + " and mOpenAutoPayPrefInfo.field_pref_url is null?" + x8.K0(this.f168912q.field_pref_url), null);
            }
        }
        rg0.j1.i();
        this.f168920y = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_SHOW_SWITCH_FLAG_INT, 0)).intValue();
        rg0.j1.i();
        String str3 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_DELAY_TRANSFER_SWITCH_WORDING_STRING, "");
        this.f168911p = str3;
        if (x8.K0(str3)) {
            z16 = true;
            jf4.k0.K(true, null, null);
        } else {
            z16 = true;
            this.f168909n.S(this.f168911p);
            jf4.k0.K(true, null, null);
        }
        if (this.f168920y == 0) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_delay_transfer_date", z16);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.E.dead();
        this.F.dead();
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1477, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1813, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1724, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if ("wallet_modify_password".equals(preference.f186190q)) {
            Q6();
            com.tencent.mm.wallet_core.ui.r1.s0(24, 1);
            return true;
        }
        if ("wallet_forget_password".equals(preference.f186190q)) {
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_DEDUCT_FORGET_URL_STRING, "");
            if (!x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump to forget_url %s", str);
                com.tencent.mm.wallet_core.ui.r1.a0(getContext(), str, false);
                WCPayResetPwdClickReportStruct wCPayResetPwdClickReportStruct = new WCPayResetPwdClickReportStruct();
                wCPayResetPwdClickReportStruct.f59180d = 2L;
                wCPayResetPwdClickReportStruct.f59181e = 2L;
                wCPayResetPwdClickReportStruct.k();
                return true;
            }
            rf4.v1 v1Var = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345168f;
            String str2 = v1Var != null ? v1Var.field_forget_passwd_url : "";
            if (!x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump to forget url: %s", str2);
                com.tencent.mm.wallet_core.ui.r1.a0(this, str2, false);
                return true;
            }
            O6();
            WCPayResetPwdClickReportStruct wCPayResetPwdClickReportStruct2 = new WCPayResetPwdClickReportStruct();
            wCPayResetPwdClickReportStruct2.f59180d = 2L;
            wCPayResetPwdClickReportStruct2.f59181e = 1L;
            wCPayResetPwdClickReportStruct2.k();
            com.tencent.mm.wallet_core.ui.r1.s0(25, 1);
            return true;
        }
        if ("wallet_realname_verify".equals(preference.f186190q)) {
            if (!((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "go to RealNameVerifyProcess", null);
                Bundle bundle = new Bundle();
                bundle.putInt("real_name_verify_mode", 0);
                bundle.putString("realname_verify_process_jump_plugin", "wallet");
                bundle.putString("realname_verify_process_jump_activity", ".pwd.ui.WalletPasswordSettingUI");
                bundle.putInt("realname_verify_process_from_scene", 34);
                com.tencent.mm.wallet_core.a.j(this, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle, this.G);
            } else if (x8.K0(this.f168910o)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPasswordSettingUI", "mRealnameUrl is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "jump to mRealnameUrl", null);
                Intent intent = new Intent();
                intent.putExtra("rawUrl", this.f168910o);
                intent.putExtra("showShare", false);
                intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
                com.tencent.mm.wallet_core.ui.r1.W(getContext(), intent);
            }
            return true;
        }
        if ("wallet_lucky_money_refund_way".equals(preference.f186190q)) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putInt("refund_open_from", 1);
            iTransmitKvDataCreate.putString("refund_json", this.f168915t.b());
            iTransmitKvDataCreate.putString("refund_lingqian_title", this.f168915t.f422882d);
            iTransmitKvDataCreate.putString("refund_lingqian_desc", this.f168915t.f422883e);
            iTransmitKvDataCreate.putString("refund_origin_title", this.f168915t.f422884f);
            iTransmitKvDataCreate.putString("refund_origin_desc", this.f168915t.f422885g);
            iTransmitKvDataCreate.putString("top_tip", this.f168915t.f422886h);
            iTransmitKvDataCreate.putString("refund_time_title", this.f168915t.f422887i);
            WCPayHongBaoRefundClickReportStruct wCPayHongBaoRefundClickReportStruct = new WCPayHongBaoRefundClickReportStruct();
            rg0.j1.i();
            i = x8.B0(((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC, 0L)).longValue() & 3, 2L) ? 2 : 1;
            iTransmitKvDataCreate.putBool("is_return_to_lq", i == 1);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("hongbaoRefundWay", iTransmitKvDataCreate, new d2(this, rVar));
            wCPayHongBaoRefundClickReportStruct.f59169f = 1L;
            wCPayHongBaoRefundClickReportStruct.f59167d = i;
            wCPayHongBaoRefundClickReportStruct.k();
            return true;
        }
        if ("wallet_biometric_pay".equals(preference.f186190q)) {
            Intent intent2 = new Intent(this, (Class<?>) WalletBiometricPaySettingsUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pwd/ui/WalletPasswordSettingUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/wallet/pwd/ui/WalletPasswordSettingUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if ("wallet_open_auto_pay".equals(preference.f186190q)) {
            S6(this.f168912q);
            this.f168908m.h0(8);
            return true;
        }
        if ("wallet_digitalcert".equals(preference.f186190q)) {
            if (!this.f168919x) {
                xe4.p pVar = new xe4.p();
                rg0.j1.i();
                rg0.j1.n().f345592b.g(pVar);
            }
            oq4.l.j(this, "wallet", ".pwd.ui.WalletDigitalCertUI", new Intent(), null);
            return true;
        }
        if ("wallet_delay_transfer_date".equals(preference.f186190q)) {
            Intent intent3 = new Intent(this, (Class<?>) WalletDelayTransferSettingUI.class);
            intent3.putExtra("key_scene", 2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/pwd/ui/WalletPasswordSettingUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/wallet/pwd/ui/WalletPasswordSettingUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if ("wallet_password_setting_un_reg".equals(preference.f186190q)) {
            rg0.j1.i();
            String str3 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_USERINFO_UNREGURL_TYPE_STRING_SYNC, "");
            Intent intent4 = new Intent();
            intent4.putExtra("rawUrl", str3);
            intent4.putExtra("showShare", false);
            intent4.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(getContext(), intent4);
        }
        if ("wallet_switch_currency".equals(preference.f186190q)) {
            S6(this.f168913r);
            return true;
        }
        if ("wallet_im_mch".equals(preference.f186190q)) {
            S6(this.f168914s);
            return true;
        }
        if ("wallet_universal_pay_order".equals(preference.f186190q)) {
            Intent intent5 = new Intent(getContext(), (Class<?>) WalletUniversalPayOrderUI.class);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent5);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/pwd/ui/WalletPasswordSettingUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/wallet/pwd/ui/WalletPasswordSettingUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if ("wallet_function_settings".equals(preference.f186190q)) {
            oq4.l.h(getContext(), "mall", ".ui.MallFunctionSettingsUI");
            return true;
        }
        if (!"mobile_remit_switch".equals(preference.f186190q)) {
            return false;
        }
        if (((CheckBoxPreference) preference).V()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "mMobileRemitSwitchConfig.is_new_user \uff1a%s", Boolean.valueOf(this.f168916u.f422907g));
            xe4.j jVar = this.f168916u;
            if (jVar.f422907g) {
                this.D = false;
                if (x8.K0(jVar.f422909i) || x8.K0(this.f168916u.f422908h)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "showProtocalBottomDialog do not have wording", null);
                    this.f168906h.W(!r0.V());
                    ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24835, 2, 1);
                    AppCompatActivity context = getContext();
                    xe4.j jVar2 = this.f168916u;
                    com.tencent.mm.wallet_core.ui.r1.B0(context, jVar2.f422909i, jVar2.f422908h, jVar2.f422910j, new x1(this, 1)).l(new y1(this));
                }
            } else {
                N6(1);
            }
            i = 1;
        } else {
            N6(2);
        }
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = i;
        int i16 = this.f168917v;
        if (i16 == 0) {
            wCPayTransferToPhoneActionReportStruct.f59189f = 2L;
        } else if (i16 == 1) {
            wCPayTransferToPhoneActionReportStruct.f59189f = 1L;
        }
        wCPayTransferToPhoneActionReportStruct.k();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().b()) {
            finish();
        } else {
            Z6();
            if (this.C) {
                this.C = false;
                P6(false);
            }
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new jf4.e0(null, 1));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof jf4.k0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "net error, use hardcode wording", null);
                return;
            }
            boolean z16 = n1Var instanceof xe4.h;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "wallet_lucky_money_refund_way use cache", null);
                return;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "mobile_remit_switch use cache", null);
                return;
            }
            if (n1Var instanceof xe4.i) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "NetSceneMobileRemitChangeSwitch no success", null);
                Dialog dialog = this.f168907i;
                if (dialog != null && dialog.isShowing()) {
                    this.f168907i.dismiss();
                }
                u7.makeText(getContext(), x8.K0(str) ? getString(R.string.gwx) : str, 0).show();
                this.f168906h.W(!r0.V());
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
                return;
            }
            return;
        }
        if (n1Var instanceof jf4.e0) {
            Z6();
            a7();
            return;
        }
        if (n1Var instanceof xe4.p) {
            Z6();
            xe4.p pVar = (xe4.p) n1Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "isShowDeduct=" + pVar.f422926d, null);
            this.f168910o = pVar.f422930h;
            rf4.m1 m1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ca().G0("wallet_open_auto_pay");
            this.f168912q = m1VarG0;
            if (m1VarG0 == null || m1VarG0.field_is_show != 1) {
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_open_auto_pay", true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "deduct info from cgi is not null", null);
                rf4.m1 m1Var = this.f168912q;
                V6(m1Var.field_pref_title, m1Var.field_pref_url, m1Var.field_tinyapp_path);
            }
            a7();
            Dialog dialog2 = this.f168921z;
            if (dialog2 != null) {
                dialog2.dismiss();
                return;
            }
            return;
        }
        if (n1Var instanceof jf4.k0) {
            jf4.k0 k0Var = (jf4.k0) n1Var;
            String str2 = k0Var.f279704e;
            this.f168911p = str2;
            int i18 = k0Var.f279710n;
            this.f168920y = i18;
            if (i18 == 0) {
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_delay_transfer_date", true);
                return;
            }
            if (x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "use hardcode wording", null);
            } else {
                this.f168909n.S(this.f168911p);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).m("wallet_delay_transfer_date", false);
            return;
        }
        if (n1Var instanceof xe4.h) {
            this.f168915t = ((xe4.h) n1Var).K();
            X6(true);
            this.f168915t.b();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HB_REFUND_CONFIG_REFACTOR_STRING_SYNC, this.f168915t.b());
            return;
        }
        if (n1Var instanceof xe4.k) {
            xe4.k kVar = (xe4.k) n1Var;
            if (kVar.f422914g == null) {
                xe4.j jVar = new xe4.j();
                kVar.f422914g = jVar;
                ac6 ac6Var = kVar.f422913f;
                jVar.f422901a = ac6Var.f394643d;
                jVar.f422902b = ac6Var.f394644e;
                jVar.f422903c = ac6Var.f394645f;
                jVar.f422904d = ac6Var.f394646g;
                jVar.f422905e = ac6Var.f394647h;
                jVar.f422906f = ac6Var.f394648i;
                jVar.f422907g = ac6Var.f394649m;
                y30 y30Var = ac6Var.f394650n;
                if (y30Var != null) {
                    jVar.f422908h = y30Var.f414866d;
                    jVar.f422909i = y30Var.f414867e;
                    jVar.f422910j = y30Var.f414868f;
                }
            }
            this.f168916u = kVar.f422914g;
            Y6(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "mMobileRemitSwitchConfig.getJSONObjectString().toString() :%s", this.f168916u.a());
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_SWITCH_CONFIG_STRING_SYNC, this.f168916u.a());
            return;
        }
        if (n1Var instanceof xe4.i) {
            Dialog dialog3 = this.f168907i;
            if (dialog3 != null && dialog3.isShowing()) {
                this.f168907i.dismiss();
            }
            qb6 qb6Var = ((xe4.i) n1Var).f422900f;
            if (qb6Var == null) {
                qb6Var = new qb6();
            }
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(qb6Var.f408174d);
            objArr[1] = qb6Var.f408175e;
            objArr[2] = Boolean.valueOf(qb6Var.f408176f == null);
            objArr[3] = Integer.valueOf(qb6Var.f408178h);
            objArr[4] = qb6Var.f408179i;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "NetSceneMobileRemitChangeSwitch ret_code:%s ret_msg:%s real_name_info:%s resp.grant_flag\uff1a%s resp.wording:%s", objArr);
            int i19 = qb6Var.f408178h;
            String str3 = qb6Var.f408179i;
            if (x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "summaryWording is null", null);
            } else {
                this.A = i19;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_SWITCH_GRANT_FLAG_INT_SYNC, Integer.valueOf(i19));
                this.f168916u.f422906f = str3;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_SWITCH_CONFIG_STRING_SYNC, this.f168916u.a());
                U6(str3);
                ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
            }
            int i26 = qb6Var.f408174d;
            if (i26 == 0) {
                if (qb6Var.f408177g != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "NetSceneMobileRemitChangeSwitch show jump_win", null);
                    com.tencent.mm.wallet_core.model.f0.d(getContext(), qb6Var.f408177g, null, new p1(this));
                    this.f168906h.W(!r0.V());
                    ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
                    return;
                }
                if (this.f168906h.V()) {
                    rg0.j1.i();
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_BIND_MOBILE_TRANSFER_INT_SYNC, 1);
                    return;
                } else {
                    rg0.j1.i();
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MOBILE_REMITTANCE_BIND_MOBILE_TRANSFER_INT_SYNC, 0);
                    return;
                }
            }
            if (i26 == 416) {
                if (qb6Var.f408176f != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("realname_verify_process_jump_activity", ".pwd.ui.WalletPasswordSettingUI");
                    bundle.putString("realname_verify_process_jump_plugin", "wallet");
                    qf4.q.d(this, qb6Var.f408174d, qb6Var.f408176f, bundle, true, new q1(this), null, 1012, 2);
                } else {
                    tw4.e1.D(this, x8.K0(qb6Var.f408175e) ? getString(R.string.kkk) : qb6Var.f408175e, "", getResources().getString(R.string.gww), false, null).show();
                }
            } else if (qb6Var.f408177g != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "NetSceneMobileRemitChangeSwitch show jump_win", null);
                com.tencent.mm.wallet_core.model.f0.d(getContext(), qb6Var.f408177g, null, new r1(this));
            } else if (i26 != 0) {
                tw4.e1.D(this, x8.K0(qb6Var.f408175e) ? getString(R.string.kkk) : qb6Var.f408175e, "", getResources().getString(R.string.gww), false, null).show();
            }
            this.f168906h.W(!r0.V());
            ((com.tencent.mm.ui.base.preference.h0) this.f168903e).notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.i.class);
    }
}

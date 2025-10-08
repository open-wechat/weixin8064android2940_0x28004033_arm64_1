package com.tencent.mm.plugin.remittance.mobile.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.io.IOException;
import pb0.a3;
import wq4.cc6;
import wq4.y30;

/* loaded from: classes10.dex */
public class BankMobileRemittanceChooseUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f147248m = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f147249e;

    /* renamed from: f, reason: collision with root package name */
    public NormalIconNewTipPreference f147250f;

    /* renamed from: g, reason: collision with root package name */
    public NormalIconNewTipPreference f147251g;

    /* renamed from: h, reason: collision with root package name */
    public Dialog f147252h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f147253i;

    public final void M6() {
        tw4.e1.x(getContext(), getContext().getString(R.string.l0g), "", getContext().getString(R.string.ke6), new h(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        LinearLayout linearLayout = (LinearLayout) ad.b(getContext()).inflate(R.layout.f44278jm, (ViewGroup) null);
        TextView textView = (TextView) linearLayout.findViewById(R.id.ada);
        String string = getString(R.string.adi);
        com.tencent.mm.wallet_core.ui.r1.y0(textView, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new c(this), true), getContext());
        return linearLayout;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50358i;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackGroundColorResource(R.color.aaw);
        if (getListView() != null) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz);
            getListView().setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            getListView().setBackgroundColor(getResources().getColor(R.color.aaw));
        }
        setBackBtn(new b(this));
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f147249e = preferenceScreen;
        this.f147250f = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("bank_mobile_remit_choose_bank");
        this.f147251g = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f147249e).h("bank_mobile_remit_choose_mobile");
        NormalIconNewTipPreference normalIconNewTipPreference = this.f147250f;
        normalIconNewTipPreference.E1 = true;
        normalIconNewTipPreference.W(getString(R.string.adk));
        this.f147250f.X(0);
        this.f147250f.d0(8);
        this.f147250f.r0(this.f147249e);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.f147250f);
        NormalIconNewTipPreference normalIconNewTipPreference2 = this.f147251g;
        normalIconNewTipPreference2.E1 = true;
        normalIconNewTipPreference2.W(getString(R.string.adm));
        this.f147251g.X(0);
        this.f147251g.d0(8);
        this.f147251g.r0(this.f147249e);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.f147251g);
        ((com.tencent.mm.ui.base.preference.h0) this.f147249e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f147252h = null;
        rg0.j1.d().s(2952, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "onPreferenceTreeClick() key:%s", preference.f186190q);
        if (!x8.D0("bank_mobile_remit_choose_bank", preference.f186190q)) {
            if (!x8.D0("bank_mobile_remit_choose_mobile", preference.f186190q)) {
                return false;
            }
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().a(22);
            m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "doNetSceneMobileRemitGetHomePage() ", null);
            if (this.f147252h == null) {
                this.f147252h = tw4.e1.N(getContext(), null, 3, R.style.f49779i6, getContext().getString(R.string.ggc), true, true, new g(this));
            }
            rg0.j1.d().a(2952, this);
            rg0.j1.d().g(new zk3.d(false));
            WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
            wCPayTransferToPhoneActionReportStruct.f59187d = 4;
            wCPayTransferToPhoneActionReportStruct.k();
            return true;
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(21);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_trans_to_bank_card_unrealname_intercept, false)) {
            m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "clicfg_android_trans_to_bank_card_unrealname_intercept is open", null);
            if (!((a3) bv4.n0.c(a3.class)).Ma().w()) {
                m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "trans to bank card, intercept, jump to real name page", null);
                MMActivity mMActivity = (MMActivity) getContext();
                mMActivity.getIntent().putExtra("process_id", com.tencent.mm.plugin.wallet_core.id_verify.a.class.hashCode());
                Bundle bundle = new Bundle();
                bundle.putInt("real_name_verify_mode", 0);
                bundle.putInt("entry_scene", 49);
                bundle.putInt("realname_verify_process_from_scene", 7);
                com.tencent.mm.wallet_core.a.j(mMActivity, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle, null);
                return true;
            }
        } else {
            m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "clicfg_android_trans_to_bank_card_unrealname_intercept is closed", null);
        }
        com.tencent.mm.wallet_core.b.a().getClass();
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_transfer_to_bank_mini_app_switch_android, false)) {
            if (!((mq4.p) bv4.n0.c(mq4.p.class)).tryStartTransferToBankUseCase(null, new f(this))) {
                oq4.l.h(getContext(), "remittance", ".bankcard.ui.BankRemitBankcardInputUI");
            }
            return true;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = "wx0d0c604dfc7193ec";
        w0Var.f275960f = "pages/index/index.html?from=native";
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.c0.CTRL_INDEX;
        w0Var.f275971o = new d(this);
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(getContext(), w0Var);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setBackGroundColorResource(R.color.aaw);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        y30 y30Var;
        m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        Dialog dialog = this.f147252h;
        if (dialog != null && dialog.isShowing()) {
            this.f147252h.dismiss();
            this.f147252h = null;
        }
        if (n1Var instanceof zk3.d) {
            rg0.j1.d().s(2952, this);
            if (i16 != 0 && i17 != 0) {
                M6();
                return;
            }
            cc6 cc6Var = ((zk3.d) n1Var).f445910t;
            if (cc6Var == null) {
                cc6Var = null;
            }
            Intent intent = new Intent();
            if (!x8.K0(this.f147253i)) {
                intent.putExtra("key_content", this.f147253i);
                this.f147253i = "";
            }
            m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "mResponse.is_new_user: %s", Boolean.valueOf(cc6Var.f396324p));
            if (!cc6Var.f396324p || (y30Var = cc6Var.f396325q) == null) {
                oq4.l.j(getContext(), "remittance", ".mobile.ui.MobileRemitNumberInputUI", intent, null);
                return;
            }
            try {
                intent.putExtra("key_compliance_item ", y30Var.toByteArray());
                oq4.l.j(getContext(), "remittance", ".mobile.ui.MobileRemitWelcomeUI", intent, null);
            } catch (IOException e16) {
                m2.e("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", " mResponse printStackTrace: %s", e16.toString());
                M6();
            }
        }
    }
}

package com.tencent.mm.plugin.wallet.pwd.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPayHongBaoRefundClickReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.pd4;

/* loaded from: classes10.dex */
public class WalletLuckyMoneyRefundWayUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f168897e;

    /* renamed from: f, reason: collision with root package name */
    public long f168898f;

    /* renamed from: g, reason: collision with root package name */
    public Preference f168899g;

    /* renamed from: h, reason: collision with root package name */
    public RadioBelowSummarytAndIconPreference f168900h;

    /* renamed from: i, reason: collision with root package name */
    public RadioBelowSummarytAndIconPreference f168901i;

    /* renamed from: m, reason: collision with root package name */
    public xe4.f f168902m;

    public final void M6(int i16) {
        WCPayHongBaoRefundClickReportStruct wCPayHongBaoRefundClickReportStruct = new WCPayHongBaoRefundClickReportStruct();
        wCPayHongBaoRefundClickReportStruct.f59167d = x8.B0(this.f168898f & 3, 2L) ? 2 : 1;
        wCPayHongBaoRefundClickReportStruct.f59168e = i16;
        wCPayHongBaoRefundClickReportStruct.k();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168899g = ((com.tencent.mm.ui.base.preference.h0) this.f168897e).h("refund_way_detail");
        this.f168900h = (RadioBelowSummarytAndIconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168897e).h("refund_way_detail_lq");
        this.f168901i = (RadioBelowSummarytAndIconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f168897e).h("refund_way_detail_origin");
        Preference preference = this.f168899g;
        if (preference != null) {
            preference.S(this.f168902m.f422886h);
        }
        RadioBelowSummarytAndIconPreference radioBelowSummarytAndIconPreference = this.f168900h;
        if (radioBelowSummarytAndIconPreference != null) {
            radioBelowSummarytAndIconPreference.S(this.f168902m.f422882d);
            this.f168900h.P(this.f168902m.f422883e);
        }
        RadioBelowSummarytAndIconPreference radioBelowSummarytAndIconPreference2 = this.f168901i;
        if (radioBelowSummarytAndIconPreference2 != null) {
            radioBelowSummarytAndIconPreference2.S(this.f168902m.f422884f);
            this.f168901i.P(this.f168902m.f422885g);
            RadioBelowSummarytAndIconPreference radioBelowSummarytAndIconPreference3 = this.f168901i;
            g1 g1Var = new g1(this);
            radioBelowSummarytAndIconPreference3.P = R.drawable.cdu;
            radioBelowSummarytAndIconPreference3.Q = g1Var;
        }
        if (x8.B0(this.f168898f & 3, 2L)) {
            this.f168900h.H = R.layout.c0t;
            this.f168901i.H = R.layout.c0s;
        } else {
            this.f168900h.H = R.layout.c0s;
            this.f168901i.H = R.layout.c0t;
        }
        setBackBtn(new h1(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setActionbarColor(getActionbarColor());
        String stringExtra = getIntent().getStringExtra("key_hb_refund_config");
        if (x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLuckyMoneyRefundWayUI", "mHbRefundConfig == null", null);
            finish();
        } else {
            this.f168902m = xe4.f.a(stringExtra);
        }
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f168897e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).g(R.xml.f50492d2);
        setMMTitle(this.f168902m.f422880b);
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC, 0L)).longValue();
        this.f168898f = jLongValue;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLuckyMoneyRefundWayUI", "origin extStatus: %s", Long.toBinaryString(jLongValue));
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pd4 pd4Var = new pd4();
        long j16 = this.f168898f;
        if ((((long) 1) & j16) != 0) {
            pd4Var.f407295d = 1L;
            pd4Var.f407296e = 2L;
        } else {
            if ((((long) 2) & j16) != 0) {
                pd4Var.f407295d = 2L;
                pd4Var.f407296e = 1L;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLuckyMoneyRefundWayUI", "doSettingsOplog() extStatus: %s, set_bitmask: %s, clear_bitmask:%s", Long.toBinaryString(j16), Long.toBinaryString(pd4Var.f407295d), Long.toBinaryString(pd4Var.f407296e));
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(218, pd4Var));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLuckyMoneyRefundWayUI", "onPreferenceTreeClick() key:%s", str);
        if ("refund_way_detail_lq".equals(str)) {
            this.f168900h.H = R.layout.c0s;
            this.f168901i.H = R.layout.c0t;
            M6(1);
            this.f168898f = (this.f168898f | 1) & (-3);
        } else if ("refund_way_detail_origin".equals(str)) {
            this.f168900h.H = R.layout.c0t;
            this.f168901i.H = R.layout.c0s;
            M6(2);
            this.f168898f = (this.f168898f & (-2)) | 2;
        }
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC, Long.valueOf(this.f168898f));
        ((com.tencent.mm.ui.base.preference.h0) this.f168897e).notifyDataSetChanged();
        finish();
        return true;
    }
}

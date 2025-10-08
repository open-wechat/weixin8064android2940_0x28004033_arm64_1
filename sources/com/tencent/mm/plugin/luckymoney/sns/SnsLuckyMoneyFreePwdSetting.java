package com.tencent.mm.plugin.luckymoney.sns;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import b23.b;
import b23.c;
import c23.a;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsLuckyMoneyIDKeyReportEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.wallet_core.ui.WalletPreferenceUI;
import dl.ew;

/* loaded from: classes10.dex */
public class SnsLuckyMoneyFreePwdSetting extends WalletPreferenceUI {

    /* renamed from: h, reason: collision with root package name */
    public r f137064h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBoxPreference f137065i;

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    public boolean N6(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof a) {
            m2.j(MMPreference.TAG, "free pwd setting onWalletSceneEnd, errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
            if (i16 != 0 || i17 != 0) {
                O6(119);
                m2.j(MMPreference.TAG, "onWalletSceneEnd() NetSceneSnsPayManage is failed, do nothing", null);
                Q6();
            } else if (((a) n1Var).f19100d == 1) {
                m2.j(MMPreference.TAG, "onWalletSceneEnd() NetSceneSnsPayManage is success, setIsOpenSnsPay with 1", null);
                O6(119);
                P6(true);
            } else {
                P6(false);
                O6(118);
                m2.j(MMPreference.TAG, "onWalletSceneEnd() NetSceneSnsPayManage is success, setIsOpenSnsPay with 0", null);
            }
        }
        return false;
    }

    public final void O6(int i16) {
        SnsLuckyMoneyIDKeyReportEvent snsLuckyMoneyIDKeyReportEvent = new SnsLuckyMoneyIDKeyReportEvent();
        ew ewVar = snsLuckyMoneyIDKeyReportEvent.f52164g;
        ewVar.f212752a = i16;
        ewVar.getClass();
        ewVar.getClass();
        snsLuckyMoneyIDKeyReportEvent.e();
    }

    public final void P6(boolean z16) {
        getDefaultSharedPreferences().edit().putBoolean("open_sns_pay_pref", z16).commit();
        this.f137065i.W(z16);
        ((h0) this.f137064h).notifyDataSetChanged();
    }

    public final void Q6() {
        boolean z16 = d23.a.a() == 1;
        this.f137065i.W(z16);
        getDefaultSharedPreferences().edit().putBoolean("open_sns_pay_pref", z16).commit();
        if (TextUtils.isEmpty(d23.a.b())) {
            m2.j(MMPreference.TAG, "SetSnsPayTitle is empty", null);
            this.f137065i.R(R.string.gl7);
        } else {
            m2.j(MMPreference.TAG, "SetSnsPayTitle:" + d23.a.b(), null);
            this.f137065i.S(d23.a.b());
        }
        if (TextUtils.isEmpty(d23.a.c())) {
            m2.j(MMPreference.TAG, "getSetSnsPayWording is empty", null);
            this.f137065i.O(R.string.gl6);
        } else {
            m2.j(MMPreference.TAG, "SetSnsPayWording:" + d23.a.c(), null);
            this.f137065i.P(d23.a.c());
        }
        ((h0) this.f137064h).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50478cp;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f137064h = getPreferenceScreen();
        setBackBtn(new c(this));
        setMMTitle(R.string.gl8);
        this.f137065i = (CheckBoxPreference) ((h0) this.f137064h).h("open_sns_pay_pref");
        Q6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        O6(116);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if ("open_sns_pay_pref".equals(preference.f186190q)) {
            if (this.f137065i.V() || d23.a.a() != 1) {
                O6(120);
                com.tencent.mm.wallet_core.a.j(this, b.class, null, null);
            } else {
                M6().d(new a(0, "", ""), true);
                O6(117);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        Q6();
        super.onResume();
    }
}

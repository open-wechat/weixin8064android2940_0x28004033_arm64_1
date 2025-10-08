package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import wq4.pw2;

/* loaded from: classes4.dex */
public class SnsMsgInteractionMgr extends MMPreference {

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f157489e;

    /* renamed from: f */
    public long f157490f;

    /* renamed from: g */
    public boolean f157491g = false;

    public static Boolean N6() {
        SnsMethodCalculate.markStartTimeMs("isEnableSnsMsgUIWithRelevance", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_msg_ui_with_relevance, false));
        SnsMethodCalculate.markEndTimeMs("isEnableSnsMsgUIWithRelevance", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        return boolValueOf;
    }

    public static Boolean O6() {
        SnsMethodCalculate.markStartTimeMs("isOnlyReminderMyInteraction", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        if (N6().booleanValue()) {
            Boolean boolValueOf = Boolean.valueOf((nt0.w1.j() & 274877906944L) != 0);
            SnsMethodCalculate.markEndTimeMs("isOnlyReminderMyInteraction", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
            return boolValueOf;
        }
        Boolean bool = Boolean.FALSE;
        SnsMethodCalculate.markEndTimeMs("isOnlyReminderMyInteraction", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        return bool;
    }

    public final void M6(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("finishWithResult", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        Intent intent = new Intent();
        intent.putExtra("is_clear_all_msg", z16);
        SnsMethodCalculate.markStartTimeMs("finishWithResult", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        setResult(i16, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("finishWithResult", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        SnsMethodCalculate.markEndTimeMs("finishWithResult", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        SnsMethodCalculate.markStartTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        SnsMethodCalculate.markEndTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        return R.xml.di;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        setMMTitle(getString(R.string.o9j));
        this.f157489e = getPreferenceScreen();
        setBackBtn(new gj(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgInteractionMgr", "onBackPressed", null);
        M6(-1, this.f157491g);
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        super.onCreate(bundle);
        this.f157490f = nt0.w1.j();
        initView();
        SnsMethodCalculate.markStartTimeMs("initMsgManagementPageReport", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SNSMessageManagementPage);
        aVar.Rd(this, "SNSMessageManagementPage");
        aVar.ae(this, 12, 33050);
        SnsMethodCalculate.markEndTimeMs("initMsgManagementPageReport", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        SnsMethodCalculate.markStartTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgInteractionMgr", "onPreferenceTreeClick key:%s", str);
        str.getClass();
        if (!str.equals("settings_mutual_interaction_switch")) {
            if (!str.equals("settings_clear_all_msg")) {
                SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
                return false;
            }
            SnsMethodCalculate.markStartTimeMs("clearAllMessage", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
            this.f157491g = true;
            com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
            r1VarQb.getClass();
            SnsMethodCalculate.markStartTimeMs("delAll", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            r1VarQb.f156381d.i("SnsComment", "delete from SnsComment");
            SnsMethodCalculate.markEndTimeMs("delAll", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgInteractionMgr", "clear all msg", null);
            SnsMethodCalculate.markEndTimeMs("clearAllMessage", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("goToSwitchMsgInteraction", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f157489e).h("settings_mutual_interaction_switch");
        if (checkBoxPreference != null) {
            boolean zV = checkBoxPreference.V();
            SnsMethodCalculate.markStartTimeMs("updateMutualInteractionStatus", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgInteractionMgr", "updateMutualInteractionStatus, lastExtStatus2:" + this.f157490f + " onlyReminderMyInteraction:" + zV, null);
            if (zV) {
                this.f157490f |= 274877906944L;
            } else {
                this.f157490f &= -274877906945L;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(this.f157490f));
            mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", this.f157490f);
            int i16 = zV ? 1 : 2;
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 98;
            pw2Var.f407715e = i16;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgInteractionMgr", "switch ext change : onlyReminderMyInteraction = " + zV + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d, null);
            SnsMethodCalculate.markEndTimeMs("updateMutualInteractionStatus", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
            HashMap map = new HashMap();
            map.put("mutual_interact_switch_type", Integer.valueOf(checkBoxPreference.V() ? 1 : 0));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("sns_mutual_interact_switch", "view_clk", map, 33050);
        }
        SnsMethodCalculate.markEndTimeMs("goToSwitchMsgInteraction", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
        super.onResume();
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f157489e).h("settings_mutual_interaction_switch");
        if (checkBoxPreference != null) {
            boolean z16 = (this.f157490f & 274877906944L) != 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgInteractionMgr", "onResume only reminder my interaction:%s", Boolean.valueOf(z16));
            checkBoxPreference.W(z16);
            checkBoxPreference.f186195v = false;
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsMsgInteractionMgr");
    }
}

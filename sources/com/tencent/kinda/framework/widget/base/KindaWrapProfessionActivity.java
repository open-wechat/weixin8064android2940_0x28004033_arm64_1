package com.tencent.kinda.framework.widget.base;

import com.tencent.mm.autogen.events.ProfessionSelectedEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.plugin.wallet_core.ui.WalletSelectProfessionUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r;
import dl.xo;

/* loaded from: classes10.dex */
public class KindaWrapProfessionActivity extends WalletSelectProfessionUI {
    public static final String ACTIVITY_CLOSE_FLAG = "flag_activity_close_WalletSelectProfessionUI";

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            ProfessionSelectedEvent professionSelectedEvent = new ProfessionSelectedEvent();
            professionSelectedEvent.f51976g.f214591a = ACTIVITY_CLOSE_FLAG;
            professionSelectedEvent.e();
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletSelectProfessionUI, com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (preference.f186190q.startsWith("index_")) {
            String[] strArrSplit = preference.f186190q.split("_");
            if (strArrSplit.length == 2) {
                Profession profession = this.mProfessions[x8.O(strArrSplit[1], 0)];
                ProfessionSelectedEvent professionSelectedEvent = new ProfessionSelectedEvent();
                String str = profession.f169402d;
                xo xoVar = professionSelectedEvent.f51976g;
                xoVar.f214591a = str;
                xoVar.f214592b = profession.f169403e;
                professionSelectedEvent.e();
                m2.j("", "KindaWrapProfessionActivity.onPreferenceTreeClick\uff0c\u53d1\u9001\u4e8b\u4ef6\uff0c\u5f53\u524d\u7ebf\u7a0b\uff1a" + Thread.currentThread().getId(), null);
            } else {
                m2.s("", "KindaWrapProfessionActivity error key: %s, %s", preference.f186190q, preference.z());
            }
            finish();
        }
        return true;
    }
}

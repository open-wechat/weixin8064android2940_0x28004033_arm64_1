package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionSettingUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveMentionSettingUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f103590e = 0;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50396dg;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.nks);
        setBackBtn(new oa(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference != null ? preference.f186190q : null;
        boolean z16 = 0;
        z16 = 0;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveMentionSettingUI", "Preference is null, ignoring click", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMentionSettingUI", "click ".concat(str), null);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h(str);
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        if (checkBoxPreference != null && checkBoxPreference.V()) {
            z16 = 1;
        }
        if (kotlin.jvm.internal.o.b(str, "checkbox_live_mention_msg_notify")) {
            md2.k4 k4Var = md2.k4.f304092a;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "saveLiveMentionDisableRedDotMessage " + z16, null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            pp2.g8.b(b32.r.f11603a, z16, 5, null, 4, null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_MENTION_REDDOT_BOOLEAN_SYNC, Boolean.valueOf(z16));
        }
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        int i16 = !z16;
        lf0.g gVar = new lf0.g();
        gVar.o("switch_state", i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        z3Var.b("360", strC, "person_page_message_page_switch", string);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_MENTION_REDDOT_BOOLEAN_SYNC, true);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "getLiveMentionRedDotMessage " + zO, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMentionSettingUI", "[updatePreference] isEnable=" + zO, null);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("checkbox_live_mention_msg_notify");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.CheckBoxPreference");
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preferenceH;
        checkBoxPreference.W(zO);
        checkBoxPreference.f186195v = false;
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        lf0.g gVar = new lf0.g();
        gVar.o("switch_state", zO ? 1 : 0);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        z3Var.a("360", "", strC, "person_page_message_page_switch", string);
    }
}

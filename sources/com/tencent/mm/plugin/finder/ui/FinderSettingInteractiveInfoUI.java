package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderFavFeedUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLikeFeedGridUI;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.nd2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderSettingInteractiveInfoUI extends MMPreference {
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.an;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.d12);
        setBackBtn(new wf(this));
        int dimension = (int) getResources().getDimension(R.dimen.cz);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_liked");
        String string = getContext().getString(R.string.eqs);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        preferenceH.S(j42.q0.i(string, context, '#', R.raw.icons_filled_channels_like_thick, R.color.a0c, dimension, dimension));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws JSONException {
        String str = preference != null ? preference.f186190q : null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingInteractiveInfoUI", "click " + str, null);
        if (str == null) {
            return true;
        }
        int iHashCode = str.hashCode();
        fz fzVar = jz.f126821y1;
        switch (iHashCode) {
            case -1556120431:
                if (str.equals("settings_liked")) {
                    fz.e(fzVar, this, getIntent(), 0L, null, 0, 0, false, 0, 252, null);
                    getIntent().setClass(this, FinderLikeFeedGridUI.class);
                    Intent intent = getIntent();
                    AppCompatActivity context = getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    intent.putExtra("finder_username", np2.c.e(context));
                    Intent intent2 = getIntent();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI", "handleLikedClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI", "handleLikedClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    break;
                }
                break;
            case -1161289907:
                if (str.equals("settings_follow")) {
                    Intent intent3 = new Intent();
                    fz.e(fzVar, this, intent3, 0L, null, 0, 0, false, 0, 252, null);
                    intent3.setClass(this, FinderFollowListUI.class);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent3);
                    Collections.reverse(arrayList2);
                    ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI", "handleFollowClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI", "handleFollowClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    break;
                }
                break;
            case -6902322:
                if (str.equals("settings_mention")) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Te(this, null);
                    break;
                }
                break;
            case 734000174:
                if (str.equals("settings_privacy_msg")) {
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Re(this, null);
                    break;
                }
                break;
            case 1091629613:
                if (str.equals("settings_collected")) {
                    Intent intent4 = new Intent();
                    fz.e(fzVar, this, intent4, 0L, null, 0, 0, false, 0, 252, null);
                    intent4.setClass(this, FinderFavFeedUI.class);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent4);
                    Collections.reverse(arrayList3);
                    ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI", "handleCollectedClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/finder/ui/FinderSettingInteractiveInfoUI", "handleCollectedClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    break;
                }
                break;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        String string;
        super.onResume();
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_privacy_msg", true);
        }
        nd2 nd2VarA = dl2.c0.f214813a.a("FinderObjectDynamicImageKey_FinderFavOffIcon");
        if (nd2VarA == null || (string = nd2VarA.getString(1)) == null) {
            string = "";
        }
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_collected");
        IconPreference iconPreference = preferenceH instanceof IconPreference ? (IconPreference) preferenceH : null;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new oe2.z3(string, f40.f119621e), p1Var.h(oe2.o1.B));
            yf yfVar = new yf(this, iconPreference);
            cVarB.getClass();
            cVarB.f247285d = yfVar;
            cVarB.a();
            return;
        }
        int dimension = (int) getContext().getResources().getDimension(R.dimen.cz);
        if (iconPreference == null) {
            return;
        }
        String string2 = getContext().getString(R.string.cuo);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        iconPreference.S(j42.q0.i(string2, context, '#', R.raw.icons_outlined_star_new, R.color.a0c, dimension, dimension));
    }
}

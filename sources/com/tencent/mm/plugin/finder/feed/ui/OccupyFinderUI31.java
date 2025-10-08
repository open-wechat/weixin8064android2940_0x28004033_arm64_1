package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.Metadata;
import wq4.k92;
import wq4.wd4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI31;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OccupyFinderUI31 extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public CheckBoxPreference f103873e;

    /* renamed from: f, reason: collision with root package name */
    public CheckBoxPreference f103874f;

    /* renamed from: g, reason: collision with root package name */
    public String f103875g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f103876h = "";

    /* renamed from: i, reason: collision with root package name */
    public boolean f103877i;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.d_;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.m1i);
        setBackBtn(new rm(this));
        this.f103873e = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("checkbox_preference_notrec");
        this.f103874f = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("checkbox_preference_blacklist");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        CheckBoxPreference checkBoxPreference;
        String str;
        String str2 = preference != null ? preference.f186190q : null;
        com.tencent.mm.sdk.platformtools.m2.j("OccupyFinderUI31", "click " + str2, null);
        if (kotlin.jvm.internal.o.b(str2, "checkbox_preference_notrec")) {
            CheckBoxPreference checkBoxPreference2 = this.f103873e;
            Boolean boolValueOf = checkBoxPreference2 != null ? Boolean.valueOf(checkBoxPreference2.V()) : null;
            String str3 = this.f103875g;
            if (str3 != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                tm tmVar = new tm(boolValueOf, this);
                k32.j0 j0Var = k32.j0.f286020e;
                j0Var.getClass();
                wd4 wd4Var = new wd4();
                wd4Var.set(0, Integer.valueOf(kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) ? 2 : 1));
                wd4Var.set(1, str3);
                com.tencent.mm.sdk.platformtools.m2.j(k32.j0.f286021f, "ModifySingleUserNotRec display_optype:" + wd4Var.getInteger(0), null);
                k32.u0.r(j0Var, wd4Var, tmVar, false, false, null, null, 60, null);
            }
        } else if (kotlin.jvm.internal.o.b(str2, "checkbox_preference_blacklist") && (checkBoxPreference = this.f103874f) != null) {
            qm qmVar = new qm(this, checkBoxPreference);
            if (!this.f103877i) {
                String str4 = this.f103875g;
                if (str4 != null) {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    k32.w wVar = k32.w.f286066e;
                    boolean zV = checkBoxPreference.V();
                    wVar.getClass();
                    k92 k92Var = new k92();
                    k92Var.set(3, str4);
                    if (zV) {
                        k92Var.set(0, 1);
                    } else {
                        k92Var.set(0, 2);
                    }
                    k32.u0.r(wVar, k92Var, qmVar, false, false, null, null, 60, null);
                }
            } else if (this.f103875g != null && (str = this.f103876h) != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                k32.w wVar2 = k32.w.f286066e;
                boolean zV2 = checkBoxPreference.V();
                wVar2.getClass();
                k92 k92Var2 = new k92();
                k92Var2.set(8, str);
                if (zV2) {
                    k92Var2.set(0, 1);
                } else {
                    k92Var2.set(0, 2);
                }
                k32.u0.r(wVar2, k92Var2, qmVar, false, false, null, null, 60, null);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Bundle extras = getIntent().getExtras();
        this.f103875g = extras != null ? extras.getString("Username", "") : null;
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("FromScene_WXPROFILE", 0)) : null;
        this.f103877i = numValueOf != null && numValueOf.intValue() == 2;
        Bundle extras3 = getIntent().getExtras();
        this.f103876h = extras3 != null ? extras3.getString("SessionId", "") : null;
        Bundle extras4 = getIntent().getExtras();
        Integer numValueOf2 = extras4 != null ? Integer.valueOf(extras4.getInt("isNotRec", 0)) : null;
        Bundle extras5 = getIntent().getExtras();
        Integer numValueOf3 = extras5 != null ? Integer.valueOf(extras5.getInt("isBlackList", 0)) : null;
        if (numValueOf2 != null && numValueOf2.intValue() == 0) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_notrec", true);
        } else {
            CheckBoxPreference checkBoxPreference = this.f103873e;
            if (checkBoxPreference != null) {
                checkBoxPreference.W(numValueOf2 != null && numValueOf2.intValue() == 1);
                checkBoxPreference.f186195v = false;
            }
        }
        if (numValueOf3 != null && numValueOf3.intValue() == 0) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("checkbox_preference_blacklist", true);
        } else {
            CheckBoxPreference checkBoxPreference2 = this.f103874f;
            if (checkBoxPreference2 != null) {
                checkBoxPreference2.W(numValueOf3 != null && numValueOf3.intValue() == 1);
                checkBoxPreference2.f186195v = false;
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }
}

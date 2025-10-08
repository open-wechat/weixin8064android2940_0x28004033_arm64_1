package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.widget.pref.FinderLocationPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import kotlin.Metadata;
import wq4.z43;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSelectDistrictUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderSelectDistrictUI extends MMPreference {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f121047n = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f121048e = "Finder.FinderSelectDistrictUI";

    /* renamed from: f, reason: collision with root package name */
    public String f121049f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f121050g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f121051h = "";

    /* renamed from: i, reason: collision with root package name */
    public FinderLocationPreference f121052i;

    /* renamed from: m, reason: collision with root package name */
    public FinderLocationPreference f121053m;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50397ai;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f3b);
        String stringExtra = getIntent().getStringExtra("SelectedCountryCode");
        kotlin.jvm.internal.o.d(stringExtra);
        this.f121049f = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("SelectedProvinceCode");
        kotlin.jvm.internal.o.d(stringExtra2);
        this.f121050g = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("SelectedCityCode");
        kotlin.jvm.internal.o.d(stringExtra3);
        this.f121051h = stringExtra3;
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("select_current_district");
        kotlin.jvm.internal.o.e(preferenceH, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.widget.pref.FinderLocationPreference");
        FinderLocationPreference finderLocationPreference = (FinderLocationPreference) preferenceH;
        this.f121052i = finderLocationPreference;
        finderLocationPreference.M = false;
        finderLocationPreference.L = true;
        String str = this.f121049f;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        finderLocationPreference.N = str;
        FinderLocationPreference finderLocationPreference2 = this.f121052i;
        if (finderLocationPreference2 == null) {
            kotlin.jvm.internal.o.o("currentDistrictPref");
            throw null;
        }
        String str2 = this.f121050g;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        finderLocationPreference2.P = str2;
        FinderLocationPreference finderLocationPreference3 = this.f121052i;
        if (finderLocationPreference3 == null) {
            kotlin.jvm.internal.o.o("currentDistrictPref");
            throw null;
        }
        String str3 = this.f121051h;
        kotlin.jvm.internal.o.g(str3, "<set-?>");
        finderLocationPreference3.Q = str3;
        FinderLocationPreference finderLocationPreference4 = this.f121052i;
        if (finderLocationPreference4 == null) {
            kotlin.jvm.internal.o.o("currentDistrictPref");
            throw null;
        }
        finderLocationPreference4.T();
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("select_current_location");
        kotlin.jvm.internal.o.e(preferenceH2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.widget.pref.FinderLocationPreference");
        this.f121053m = (FinderLocationPreference) preferenceH2;
        z43 z43Var = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).f366176e;
        if (z43Var != null) {
            FinderLocationPreference finderLocationPreference5 = this.f121053m;
            if (finderLocationPreference5 == null) {
                kotlin.jvm.internal.o.o("currentLocationPref");
                throw null;
            }
            finderLocationPreference5.M = true;
            String Country = z43Var.f415729d;
            kotlin.jvm.internal.o.f(Country, "Country");
            finderLocationPreference5.N = Country;
            FinderLocationPreference finderLocationPreference6 = this.f121053m;
            if (finderLocationPreference6 == null) {
                kotlin.jvm.internal.o.o("currentLocationPref");
                throw null;
            }
            String Province = z43Var.f415730e;
            kotlin.jvm.internal.o.f(Province, "Province");
            finderLocationPreference6.P = Province;
            FinderLocationPreference finderLocationPreference7 = this.f121053m;
            if (finderLocationPreference7 == null) {
                kotlin.jvm.internal.o.o("currentLocationPref");
                throw null;
            }
            String City = z43Var.f415731f;
            kotlin.jvm.internal.o.f(City, "City");
            finderLocationPreference7.Q = City;
            FinderLocationPreference finderLocationPreference8 = this.f121053m;
            if (finderLocationPreference8 == null) {
                kotlin.jvm.internal.o.o("currentLocationPref");
                throw null;
            }
            finderLocationPreference8.T();
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("select_current_location_title", true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("select_current_location", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
        addTextOptionMenu(0, getString(R.string.f46412v5), new qe(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new re(this));
        com.tencent.mm.sdk.platformtools.m2.j(this.f121048e, "init location " + this.f121049f + ' ' + this.f121050g + ' ' + this.f121051h, null);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (preference != null) {
            String str = preference.f186190q;
            if (kotlin.jvm.internal.o.b(str, "select_current_district")) {
                FinderLocationPreference finderLocationPreference = this.f121052i;
                if (finderLocationPreference == null) {
                    kotlin.jvm.internal.o.o("currentDistrictPref");
                    throw null;
                }
                finderLocationPreference.L = true;
                FinderLocationPreference finderLocationPreference2 = this.f121053m;
                if (finderLocationPreference2 == null) {
                    kotlin.jvm.internal.o.o("currentLocationPref");
                    throw null;
                }
                finderLocationPreference2.L = false;
                if (finderLocationPreference == null) {
                    kotlin.jvm.internal.o.o("currentDistrictPref");
                    throw null;
                }
                this.f121049f = finderLocationPreference.N;
                if (finderLocationPreference == null) {
                    kotlin.jvm.internal.o.o("currentDistrictPref");
                    throw null;
                }
                this.f121050g = finderLocationPreference.P;
                if (finderLocationPreference == null) {
                    kotlin.jvm.internal.o.o("currentDistrictPref");
                    throw null;
                }
                this.f121051h = finderLocationPreference.Q;
            } else if (kotlin.jvm.internal.o.b(str, "select_current_location")) {
                FinderLocationPreference finderLocationPreference3 = this.f121052i;
                if (finderLocationPreference3 == null) {
                    kotlin.jvm.internal.o.o("currentDistrictPref");
                    throw null;
                }
                finderLocationPreference3.L = false;
                FinderLocationPreference finderLocationPreference4 = this.f121053m;
                if (finderLocationPreference4 == null) {
                    kotlin.jvm.internal.o.o("currentLocationPref");
                    throw null;
                }
                finderLocationPreference4.L = true;
                if (finderLocationPreference4 == null) {
                    kotlin.jvm.internal.o.o("currentLocationPref");
                    throw null;
                }
                this.f121049f = finderLocationPreference4.N;
                if (finderLocationPreference4 == null) {
                    kotlin.jvm.internal.o.o("currentLocationPref");
                    throw null;
                }
                this.f121050g = finderLocationPreference4.P;
                if (finderLocationPreference4 == null) {
                    kotlin.jvm.internal.o.o("currentLocationPref");
                    throw null;
                }
                this.f121051h = finderLocationPreference4.Q;
            }
            if (rVar != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
            }
        }
        return true;
    }
}

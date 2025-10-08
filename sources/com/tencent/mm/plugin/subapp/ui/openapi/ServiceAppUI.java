package com.tencent.mm.plugin.subapp.ui.openapi;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.util.ArrayList;
import java.util.List;
import nt0.b2;
import w24.m;
import w24.n;
import w24.o;

/* loaded from: classes7.dex */
public class ServiceAppUI extends MMPreference implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public r f162506e;

    /* renamed from: f, reason: collision with root package name */
    public ServicePreference f162507f;

    /* renamed from: g, reason: collision with root package name */
    public ServicePreference f162508g;

    /* renamed from: h, reason: collision with root package name */
    public PreferenceTitleCategory f162509h;

    /* renamed from: i, reason: collision with root package name */
    public PreferenceTitleCategory f162510i;

    /* renamed from: m, reason: collision with root package name */
    public final List f162511m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final List f162512n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public AdapterView.OnItemClickListener f162513o;

    /* renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f162514p;

    /* renamed from: q, reason: collision with root package name */
    public String f162515q;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M6(com.tencent.mm.plugin.subapp.ui.openapi.ServiceAppUI r9, com.tencent.mm.pluginsdk.model.app.m r10) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.subapp.ui.openapi.ServiceAppUI.M6(com.tencent.mm.plugin.subapp.ui.openapi.ServiceAppUI, com.tencent.mm.pluginsdk.model.app.m):void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50443bq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iir);
        this.f162515q = getIntent().getStringExtra("service_app_talker_user");
        setBackBtn(new m(this));
        List list = this.f162511m;
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        List list2 = this.f162512n;
        ArrayList arrayList2 = (ArrayList) list2;
        arrayList2.clear();
        Cursor cursorS0 = d3.E4(this.f162515q) ? l5.ga().S0(0, 2) : b2.E(this.f162515q) ? l5.ga().S0(0, 4) : l5.ga().S0(0, 1);
        if (cursorS0 != null) {
            if (cursorS0.moveToFirst()) {
                do {
                    com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
                    mVar.convertFrom(cursorS0);
                    int i16 = mVar.field_serviceAppType;
                    if (i16 == 1) {
                        arrayList.add(mVar);
                    } else if (i16 == 2) {
                        arrayList2.add(mVar);
                    }
                } while (cursorS0.moveToNext());
            }
            cursorS0.close();
        }
        m2.j("MicroMsg.ServiceAppUI", "initAppList: wxServiceList size %s, bizServiceList size %s", Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()));
        if (this.f162513o == null) {
            this.f162513o = new n(this);
        }
        if (this.f162514p == null) {
            this.f162514p = new o(this);
        }
        r preferenceScreen = getPreferenceScreen();
        this.f162506e = preferenceScreen;
        ((h0) preferenceScreen).t();
        if (((ArrayList) list).size() > 0) {
            ServicePreference servicePreference = new ServicePreference(this, null);
            this.f162507f = servicePreference;
            servicePreference.M = list;
            AdapterView.OnItemClickListener onItemClickListener = this.f162513o;
            if (onItemClickListener != null) {
                servicePreference.N = onItemClickListener;
            }
            if (this.f162509h == null) {
                PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(this, null);
                this.f162509h = preferenceTitleCategory;
                preferenceTitleCategory.R(R.string.lbg);
            }
            ((h0) this.f162506e).d(this.f162509h, -1);
            ((h0) this.f162506e).d(this.f162507f, -1);
        }
        if (((ArrayList) list2).size() > 0) {
            ServicePreference servicePreference2 = new ServicePreference(this, null);
            this.f162508g = servicePreference2;
            servicePreference2.M = list2;
            AdapterView.OnItemClickListener onItemClickListener2 = this.f162514p;
            if (onItemClickListener2 != null) {
                servicePreference2.N = onItemClickListener2;
            }
            if (this.f162510i == null) {
                PreferenceTitleCategory preferenceTitleCategory2 = new PreferenceTitleCategory(this, null);
                this.f162510i = preferenceTitleCategory2;
                preferenceTitleCategory2.R(R.string.ak9);
            }
            ((h0) this.f162506e).d(this.f162510i, -1);
            ((h0) this.f162506e).d(this.f162508g, -1);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ServicePreference servicePreference = this.f162507f;
        if (servicePreference != null && servicePreference.L != null) {
            l5.ga().remove(servicePreference.L);
        }
        ServicePreference servicePreference2 = this.f162508g;
        if (servicePreference2 == null || servicePreference2.L == null) {
            return;
        }
        l5.ga().remove(servicePreference2.L);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
        ServicePreference servicePreference = this.f162507f;
        if (servicePreference != null && servicePreference.L != null) {
            l5.ga().add(servicePreference.L);
        }
        ServicePreference servicePreference2 = this.f162508g;
        if (servicePreference2 == null || servicePreference2.L == null) {
            return;
        }
        l5.ga().add(servicePreference2.L);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return;
        }
        m2.e("MicroMsg.ServiceAppUI", "onSceneEnd, errType = " + i16 + ", errCode = " + i17, null);
    }
}

package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SelectPreference;

/* loaded from: classes9.dex */
public class SelectSexUI extends MMPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f150798i = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150799e;

    /* renamed from: f, reason: collision with root package name */
    public SelectPreference f150800f;

    /* renamed from: g, reason: collision with root package name */
    public SelectPreference f150801g;

    /* renamed from: h, reason: collision with root package name */
    public int f150802h = -1;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50442bp;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f150799e = preferenceScreen;
        this.f150800f = (SelectPreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("select_male");
        this.f150801g = (SelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150799e).h("select_female");
        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12290, null), 0);
        if (iJ1 == 1) {
            this.f150800f.N = true;
        } else if (iJ1 == 2) {
            this.f150801g.N = true;
        }
        setMMTitle(R.string.igv);
        setBackBtn(new k3(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new l3(this), null, com.tencent.mm.ui.xa.GREEN);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("select_male")) {
            this.f150802h = 1;
            this.f150800f.N = true;
            this.f150801g.N = false;
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        } else if (str.equals("select_female")) {
            this.f150802h = 2;
            this.f150800f.N = false;
            this.f150801g.N = true;
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
        return false;
    }
}

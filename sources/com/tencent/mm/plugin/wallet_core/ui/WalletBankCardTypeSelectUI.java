package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SelectPreference;
import com.tencent.mm.ui.xa;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class WalletBankCardTypeSelectUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f169823e;

    /* renamed from: f, reason: collision with root package name */
    public String f169824f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f169825g;

    /* renamed from: h, reason: collision with root package name */
    public SelectPreference f169826h;

    /* renamed from: i, reason: collision with root package name */
    public SelectPreference f169827i;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50488cy;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f169825g = getPreferenceScreen();
        for (int i16 = 0; i16 < this.f169823e.size(); i16++) {
            SelectPreference selectPreference = new SelectPreference(getContext());
            selectPreference.J((String) this.f169823e.get(i16));
            selectPreference.S((CharSequence) this.f169823e.get(i16));
            ((com.tencent.mm.ui.base.preference.h0) this.f169825g).d(selectPreference, -1);
        }
        if (this.f169823e.get(0) != null) {
            SelectPreference selectPreference2 = (SelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f169825g).h((String) this.f169823e.get(0));
            this.f169827i = selectPreference2;
            selectPreference2.N = true;
            this.f169824f = (String) this.f169823e.get(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f169825g).notifyDataSetChanged();
        }
        setBackBtn(new w0(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new x0(this), null, xa.GREEN);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.kld);
        this.f169823e = getIntent().getStringArrayListExtra("bank_type_show_list");
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        for (int i16 = 0; i16 < this.f169823e.size(); i16++) {
            if (str.equals(this.f169823e.get(i16))) {
                com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
                SelectPreference selectPreference = (SelectPreference) h0Var.h((String) this.f169823e.get(i16));
                this.f169826h = selectPreference;
                selectPreference.N = true;
                this.f169824f = (String) this.f169823e.get(i16);
                if (!this.f169827i.f186190q.equals(this.f169826h.f186190q)) {
                    this.f169827i.N = false;
                    this.f169827i = this.f169826h;
                }
                h0Var.notifyDataSetChanged();
            }
        }
        return false;
    }
}

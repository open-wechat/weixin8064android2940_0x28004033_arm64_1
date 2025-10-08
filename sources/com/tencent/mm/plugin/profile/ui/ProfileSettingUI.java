package com.tencent.mm.plugin.profile.ui;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import ht4.x0;
import ht4.y0;
import nt0.n8;
import op4.g;
import rg0.j1;
import tf3.a0;
import ti1.n;
import yf3.oa;

/* loaded from: classes7.dex */
public class ProfileSettingUI extends MMPreference implements x0 {

    /* renamed from: e, reason: collision with root package name */
    public d3 f145020e;

    /* renamed from: f, reason: collision with root package name */
    public a0 f145021f;

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (this.f145020e.h1().equals(str)) {
                d3 d3VarN = ((o3) n8.b().r()).n(str, true);
                this.f145020e = d3VarN;
                if (d3VarN != null) {
                    this.f145021f.f364244e = d3VarN;
                    initView();
                    ((h0) getPreferenceScreen()).notifyDataSetChanged();
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50431bf;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.ProfileSettingUI.initView():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("Contact_User");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.ProfileSettingUI", "username is null %s", stringExtra);
            finish();
            return;
        }
        d3 d3VarN = ((o3) n8.b().r()).n(stringExtra, true);
        this.f145020e = d3VarN;
        this.f145021f = new a0(this, d3VarN);
        setMMTitle(R.string.hni);
        setBackBtn(new oa(this));
        initView();
        ((y0) n8.b().r()).a(this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        a0 a0Var = this.f145021f;
        a0Var.getClass();
        ((n) ((g) j1.s(g.class))).c(a0Var);
        ((y0) n8.b().r()).e(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) throws Resources.NotFoundException {
        String str = preference.f186190q;
        m2.j("MicroMsg.ProfileSettingUI", str + " item has been clicked!", null);
        if (str.equals("setting_remark")) {
            this.f145021f.j(1);
            return true;
        }
        if (str.equals("setting_permission")) {
            this.f145021f.j(3);
            return true;
        }
        if (str.equals("setting_send_card")) {
            this.f145021f.j(4);
            return true;
        }
        if (str.equals("setting_send_card_by_card")) {
            this.f145021f.j(13);
            return true;
        }
        if (str.equals("setting_shortcut")) {
            this.f145021f.j(7);
            return true;
        }
        if (str.equals("setting_star")) {
            this.f145021f.j(2);
            return true;
        }
        if (str.equals("setting_blacklist")) {
            this.f145021f.j(5);
            return true;
        }
        if (str.equals("setting_report")) {
            this.f145021f.j(9);
            return true;
        }
        if (!str.equals("setting_delete")) {
            return false;
        }
        this.f145021f.j(6);
        return true;
    }
}

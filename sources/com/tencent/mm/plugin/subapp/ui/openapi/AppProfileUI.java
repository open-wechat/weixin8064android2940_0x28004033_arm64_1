package com.tencent.mm.plugin.subapp.ui.openapi;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import cs.c;
import ds.i0;
import ht4.o0;
import ht4.u0;
import java.util.LinkedList;
import lv0.b0;
import lv0.p;
import lv0.q;
import nh5.a;
import nt0.n8;
import w24.f;
import w24.i;
import w24.j;
import w24.k;

/* loaded from: classes9.dex */
public class AppProfileUI extends MMPreference implements o0 {

    /* renamed from: e, reason: collision with root package name */
    public m f162502e;

    /* renamed from: f, reason: collision with root package name */
    public r f162503f;

    /* renamed from: g, reason: collision with root package name */
    public f f162504g;

    /* renamed from: h, reason: collision with root package name */
    public q3 f162505h = null;

    public final void M6(m mVar, boolean z16) {
        LinkedList linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(mVar.field_appId);
        sb6.append(",");
        sb6.append(z16 ? "1" : "2");
        linkedList.add(new p(10165, sb6.toString()));
        ((b0) n8.b().x()).f(new q(linkedList));
    }

    public final void N6() {
        ((h0) this.f162503f).t();
        ((h0) this.f162503f).g(R.xml.f50357g);
        if (this.f162502e.field_status == 1) {
            ((h0) this.f162503f).w("app_profile_add");
        } else {
            ((h0) this.f162503f).w("app_profile_remove");
        }
        AppHeaderPreference appHeaderPreference = (AppHeaderPreference) ((h0) this.f162503f).h("app_profile_header");
        f fVar = this.f162504g;
        boolean z16 = this.f162502e.field_status == 1;
        appHeaderPreference.getClass();
        a.g(null, fVar != null);
        appHeaderPreference.P = fVar;
        appHeaderPreference.Q = z16;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50357g;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f162504g = new i(this);
        String stringExtra = getIntent().getStringExtra("AppProfileUI_AppId");
        ((c) ((i0) n0.c(i0.class))).getClass();
        m mVarG = w.g(stringExtra);
        this.f162502e = mVarG;
        a.g("initView : appInfo does not exist", mVarG != null);
        setMMTitle(R.string.f46501xp);
        this.f162503f = getPreferenceScreen();
        setBackBtn(new j(this));
        N6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (str.equals(this.f162502e.field_appId)) {
            initView();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        l5.ga().remove(this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        String str = preference.f186190q;
        m2.j("MicroMsg.AppProfileUI", str + " item has been clicked!", null);
        if (str.equals("app_profile_add")) {
            m mVar = this.f162502e;
            mVar.field_status = 1;
            mVar.field_modifyTime = System.currentTimeMillis();
            l5.ga().update(this.f162502e, new String[0]);
            N6();
            M6(this.f162502e, true);
            k kVar = new k(this);
            this.f162505h = kVar;
            kVar.sendEmptyMessageDelayed(0, 30L);
            return true;
        }
        if (!str.equals("app_profile_remove")) {
            return false;
        }
        m mVar2 = this.f162502e;
        mVar2.field_status = 0;
        mVar2.field_modifyTime = System.currentTimeMillis();
        l5.ga().update(this.f162502e, new String[0]);
        N6();
        M6(this.f162502e, false);
        k kVar2 = new k(this);
        this.f162505h = kVar2;
        kVar2.sendEmptyMessageDelayed(0, 30L);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        l5.ga().add(this);
    }
}

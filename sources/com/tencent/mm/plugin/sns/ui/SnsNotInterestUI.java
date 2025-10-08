package com.tencent.mm.plugin.sns.ui;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinishSendNotInterestSnsEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class SnsNotInterestUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: w, reason: collision with root package name */
    public static final String[] f157515w = {"sns_expose_reason_not_fav", "sns_expose_reason_too_freq", "sns_expose_reason_too_many_same_content", "sns_expose_reason_marketing", "sns_expose_reason_content_sexy", "sns_expose_reason_rumour", "sns_expose_reason_other"};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f157516x = {1, 2, 4, 8, 16, 32, 64};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f157517y = {R.string.j_p, R.string.j_u, R.string.j_v, R.string.j_o, R.string.j_n, R.string.j_s, R.string.j_q};

    /* renamed from: h, reason: collision with root package name */
    public TextView f157521h;

    /* renamed from: i, reason: collision with root package name */
    public EditText f157522i;

    /* renamed from: m, reason: collision with root package name */
    public ListView f157523m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f157524n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f157525o;

    /* renamed from: p, reason: collision with root package name */
    public int f157526p;

    /* renamed from: q, reason: collision with root package name */
    public int f157527q;

    /* renamed from: r, reason: collision with root package name */
    public long f157528r;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f157518e = new HashMap(7);

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f157519f = new HashMap(7);

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f157520g = new HashMap(7);

    /* renamed from: s, reason: collision with root package name */
    public boolean f157529s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f157530t = false;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f157531u = null;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.model.q2 f157532v = null;

    public final void M6() {
        SnsMethodCalculate.markStartTimeMs("resetOptionMaps", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        String[] strArr = f157515w;
        for (int i16 = 0; i16 < 7; i16++) {
            this.f157518e.put(strArr[i16], Boolean.FALSE);
        }
        int[] iArr = f157516x;
        for (int i17 = 0; i17 < 7; i17++) {
            this.f157519f.put(Integer.valueOf(iArr[i17]), Boolean.FALSE);
        }
        for (int i18 = 0; i18 < 7; i18++) {
            this.f157520g.put(strArr[i18], Integer.valueOf(iArr[i18]));
        }
        SnsMethodCalculate.markEndTimeMs("resetOptionMaps", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        return R.layout.crh;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        SnsMethodCalculate.markStartTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        SnsMethodCalculate.markEndTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        super.initView();
        setMMTitle(R.string.j_y);
        setBackBtn(new zk(this));
        this.f157521h = (TextView) findViewById(R.id.n89);
        this.f157522i = (EditText) findViewById(R.id.n8_);
        this.f157523m = (ListView) findViewById(android.R.id.list);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.dkm);
        this.f157524n = linearLayout;
        linearLayout.setOnClickListener(new al(this));
        this.f157522i.setVisibility(8);
        this.f157521h.setVisibility(8);
        this.f157525o = getPreferenceScreen();
        SnsMethodCalculate.markStartTimeMs("initPref", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        com.tencent.mm.ui.base.preference.r rVar = this.f157525o;
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsNotInterestUI", "initPref error, PreferenceScreen is null!", null);
            SnsMethodCalculate.markEndTimeMs("initPref", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        } else {
            if (((com.tencent.mm.ui.base.preference.h0) rVar).h("sns_expose_desc") == null) {
                PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(this, null);
                preferenceTitleCategory.R(R.string.j_l);
                preferenceTitleCategory.J("sns_expose_desc");
                ((com.tencent.mm.ui.base.preference.h0) this.f157525o).d(preferenceTitleCategory, -1);
            }
            for (int i16 = 0; i16 < 7; i16++) {
                String str = f157515w[i16];
                int i17 = f157517y[i16];
                if (((com.tencent.mm.ui.base.preference.h0) this.f157525o).h(str) == null) {
                    Preference preference = new Preference(this);
                    preference.R(i17);
                    preference.J(str);
                    preference.G = R.layout.byv;
                    preference.H = R.layout.f45308bz4;
                    ((com.tencent.mm.ui.base.preference.h0) this.f157525o).d(preference, -1);
                }
            }
            SnsMethodCalculate.markEndTimeMs("initPref", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        }
        addTextOptionMenu(0, getString(R.string.f46732ak5), new bl(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(0, false);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String userName;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        super.onCreate(bundle);
        this.f157526p = getIntent().getIntExtra("sns_info_not_interest_scene", 0);
        long longExtra = getIntent().getLongExtra("sns_info_svr_id", 0L);
        this.f157528r = longExtra;
        if (longExtra != 0 && (userName = com.tencent.mm.plugin.sns.model.l4.ic().e1(this.f157528r).getUserName()) != null) {
            rg0.j1.i();
            int i16 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(userName).I;
            int[] iArr = f157517y;
            if (i16 == 2) {
                iArr[1] = R.string.j_t;
            } else if (i16 == 1) {
                iArr[1] = R.string.j_u;
            }
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.a(218, this);
        M6();
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        super.onDestroy();
        M6();
        rg0.j1.i();
        rg0.j1.n().f345592b.s(218, this);
        FinishSendNotInterestSnsEvent finishSendNotInterestSnsEvent = new FinishSendNotInterestSnsEvent();
        boolean z16 = this.f157529s;
        dl.td tdVar = finishSendNotInterestSnsEvent.f51686g;
        tdVar.f214154a = z16;
        tdVar.f214155b = this.f157528r;
        finishSendNotInterestSnsEvent.e();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        if (preference == null) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
            return false;
        }
        String str = preference.f186190q;
        HashMap map = this.f157518e;
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
            return false;
        }
        boolean zBooleanValue = ((Boolean) map.get(str)).booleanValue();
        if (zBooleanValue) {
            preference.H = R.layout.f45308bz4;
        } else {
            preference.H = R.layout.f45307bz3;
        }
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        boolean z17 = !zBooleanValue;
        map.put(str, Boolean.valueOf(z17));
        this.f157519f.put(Integer.valueOf(((Integer) this.f157520g.get(str)).intValue()), Boolean.valueOf(z17));
        SnsMethodCalculate.markStartTimeMs("isSomethingCheck", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                SnsMethodCalculate.markEndTimeMs("isSomethingCheck", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
                z16 = false;
                break;
            }
            if (((Boolean) it.next()).booleanValue()) {
                SnsMethodCalculate.markEndTimeMs("isSomethingCheck", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
                z16 = true;
                break;
            }
        }
        if (z16) {
            enableOptionMenu(0, true);
        } else {
            enableOptionMenu(0, false);
        }
        if (z17 && str.equals("sns_expose_reason_other")) {
            this.f157522i.setVisibility(0);
            this.f157521h.setVisibility(0);
            this.f157522i.requestFocus();
            this.f157530t = true;
            showVKB();
        } else if (((Boolean) map.get("sns_expose_reason_other")).booleanValue()) {
            this.f157523m.requestFocus();
            hideVKB();
        } else {
            this.f157522i.setVisibility(8);
            this.f157521h.setVisibility(8);
            this.f157523m.requestFocus();
            this.f157530t = false;
            hideVKB();
        }
        SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
        if (n1Var.getType() == 218) {
            this.f157531u.dismiss();
            this.f157531u = null;
            if (((com.tencent.mm.plugin.sns.model.q2) n1Var).O() == 9) {
                if (i16 == 0 && i17 == 0) {
                    this.f157529s = true;
                    Toast.makeText(this, R.string.j_x, 1).show();
                    finish();
                } else {
                    this.f157529s = false;
                    Toast.makeText(this, R.string.j_m, 1).show();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsNotInterestUI");
    }
}

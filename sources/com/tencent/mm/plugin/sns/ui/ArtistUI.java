package com.tencent.mm.plugin.sns.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class ArtistUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: s */
    public static final /* synthetic */ int f156474s = 0;

    /* renamed from: e */
    public y f156475e;

    /* renamed from: f */
    public ListView f156476f;

    /* renamed from: g */
    public ArtistHeader f156477g;

    /* renamed from: m */
    public SharedPreferences f156480m;

    /* renamed from: h */
    public String f156478h = "";

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.r3 f156479i = null;

    /* renamed from: n */
    public final com.tencent.mm.sdk.platformtools.q3 f156481n = com.tencent.mm.plugin.sns.model.l4.sd();

    /* renamed from: o */
    public final com.tencent.mm.plugin.sns.model.i1 f156482o = com.tencent.mm.plugin.sns.model.l4.Na();

    /* renamed from: p */
    public final com.tencent.mm.plugin.sns.model.m0 f156483p = com.tencent.mm.plugin.sns.model.l4.Zb();

    /* renamed from: q */
    public final Runnable f156484q = new l0(this);

    /* renamed from: r */
    public final Runnable f156485r = new m0(this);

    public static /* synthetic */ y K6(ArtistUI artistUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        y yVar = artistUI.f156475e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        return yVar;
    }

    public static /* synthetic */ ArtistHeader L6(ArtistUI artistUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        ArtistHeader artistHeader = artistUI.f156477g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        return artistHeader;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        return R.layout.cqs;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        setMMTitle(R.string.iyk);
        setActionbarColor(getResources().getColor(R.color.a5o));
        setNavigationbarColor(getResources().getColor(R.color.a5o));
        this.f156476f = (ListView) findViewById(R.id.n6m);
        this.f156479i = tw4.e1.P(this, getString(R.string.yv), getString(R.string.vy), true, true, new n0(this));
        this.f156475e = new y(this, this.f156478h, new o0(this), new p0(this));
        this.f156476f.setOnScrollListener(new q0(this));
        ArtistHeader artistHeader = new ArtistHeader(this);
        this.f156477g = artistHeader;
        this.f156476f.addHeaderView(artistHeader);
        this.f156476f.setAdapter((ListAdapter) this.f156475e);
        this.f156475e.notifyDataSetChanged();
        this.f156477g.setVisibility(8);
        setBackBtn(new r0(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.ArtistUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        String strN = com.tencent.mm.sdk.platformtools.k2.n(getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), this);
        if (strN.equals("zh_CN") || strN.equals("en") || strN.equals("zh_TW")) {
            SnsMethodCalculate.markEndTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        } else {
            strN = strN.equals("zh_HK") ? "zh_TW" : "en";
            SnsMethodCalculate.markEndTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        }
        this.f156478h = strN;
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        this.f156480m = getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        initView();
        ArtistHeader artistHeader = this.f156477g;
        artistHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        com.tencent.mm.plugin.sns.model.l4.Zb().c(artistHeader);
        SnsMethodCalculate.markEndTimeMs("onAttach", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.ArtistUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        super.onDestroy();
        if (this.f156479i != null) {
            this.f156479i = null;
        }
        ArtistHeader artistHeader = this.f156477g;
        if (artistHeader != null) {
            artistHeader.getClass();
            SnsMethodCalculate.markStartTimeMs("onDetch", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            com.tencent.mm.plugin.sns.model.l4.Zb().w(artistHeader);
            SnsMethodCalculate.markEndTimeMs("onDetch", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        }
        com.tencent.mm.plugin.sns.model.l4.Na().O(this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.ArtistUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        super.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.ArtistUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        super.onResume();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.ArtistUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        y yVar;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        if (!(n1Var instanceof com.tencent.mm.modelbase.r1) || ((com.tencent.mm.modelbase.r1) n1Var).w() != 4) {
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.ArtistUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ArtistUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType() + " @" + hashCode(), null);
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() == 159 && (yVar = this.f156475e) != null) {
                yVar.a();
            }
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.ArtistUI");
            return;
        }
        if (n1Var.getType() == 159 && (r3Var = this.f156479i) != null) {
            r3Var.dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.ArtistUI");
    }
}

package com.tencent.mm.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.CustomViewPager;
import java.util.HashMap;

@rg0.a2
/* loaded from: classes9.dex */
public class AlbumUI extends MMSecDataActivity {

    /* renamed from: i */
    public static final /* synthetic */ int f184961i = 0;

    /* renamed from: e */
    public DoubleTabView f184962e = null;
    private CustomViewPager mViewPager = null;

    /* renamed from: f */
    public final HashMap f184963f = new HashMap();

    /* renamed from: g */
    public boolean f184964g = false;

    /* renamed from: h */
    public boolean f184965h = false;

    @Override // com.tencent.mm.ui.MMActivity
    public void dealContentView(View view) throws Resources.NotFoundException {
        Resources resources;
        int i16;
        super.dealContentView(view);
        this.f184964g = getIntent().getBooleanExtra("story_only", false);
        this.f184965h = getIntent().getBooleanExtra("story_dot", false);
        if (com.tencent.mm.sdk.platformtools.x8.O(qy1.d.g().j("clicfg_sns_reset_userpage_md5", "1", false, true), 1) > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumUI", "AlbumUI resetMd5", null);
            com.tencent.mm.plugin.sns.storage.z1 z1VarHc = com.tencent.mm.plugin.sns.model.l4.hc();
            z1VarHc.getClass();
            SnsMethodCalculate.markStartTimeMs("resetAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = z1VarHc.R0(nt0.w1.s());
            y1VarR0.field_albumMd5 = "";
            z1VarHc.c2(y1VarR0);
            SnsMethodCalculate.markEndTimeMs("resetAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        }
        DoubleTabView doubleTabView = (DoubleTabView) findViewById(R.id.rp);
        this.f184962e = doubleTabView;
        if (this.f184964g) {
            doubleTabView.setVisibility(8);
        } else {
            doubleTabView.setFirstTabString(getResources().getString(R.string.hd));
            boolean zF = s44.r1.f();
            if (zF) {
                resources = getResources();
                i16 = R.string.he;
            } else {
                resources = getResources();
                i16 = R.string.hf;
            }
            this.f184962e.setSecondTabString(resources.getString(i16));
            if (zF) {
                q qVar = new q(this.f184962e, "textstate_history");
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().k(qVar);
            }
            if (zF) {
                addIconOptionMenu(0, R.raw.icons_outlined_more, new m(this));
                showOptionMenu(false);
            }
            this.f184962e.setOnTabClickListener(new n(this));
        }
        CustomViewPager customViewPager = (CustomViewPager) findViewById(R.id.rz);
        this.mViewPager = customViewPager;
        customViewPager.setOnPageChangeListener(new o(this));
        this.mViewPager.setAdapter(new p(this, getSupportFragmentManager()));
        if (!this.f184964g && getIntent().getBooleanExtra("status_default", false)) {
            this.f184962e.setTo(1);
            this.mViewPager.setCurrentItem(1);
        }
        d24.d dVar = d24.d.f207627a;
        d24.d.f207628b.f57995d = 3L;
        dVar.b();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bxr;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        oj.r0(this);
        fixStatusbar(true);
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").C("SnsMMKVSnsUI", true);
        setRequestedOrientation(1);
        SnsMethodCalculate.markStartTimeMs("updateNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
        qy3.a.f340925a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_group_dynamic_label_enable, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLabelRangeConfig", "updateNewLabelRangeControl enableNewGroupUI:" + qy3.a.f340925a, null);
        SnsMethodCalculate.markEndTimeMs("updateNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.SnsUserUI)).sd(this, qq1.a.Album);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").C("SnsMMKVSnsUI", false);
        super.onDestroy();
    }
}

package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavDetailScrollView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMLoadScrollView;

/* loaded from: classes13.dex */
public abstract class BaseFavDetailReportUI extends BaseFavSearchReportUI {

    /* renamed from: i, reason: collision with root package name */
    public boolean f95017i;

    /* renamed from: h, reason: collision with root package name */
    public final vz1.e2 f95016h = new vz1.e2();

    /* renamed from: m, reason: collision with root package name */
    public String f95018m = null;

    public MMLoadScrollView M6() {
        return null;
    }

    public void N6(vz1.d2 d2Var) {
        if (d2Var != null) {
            vz1.e2 e2Var = this.f95016h;
            if (e2Var.f387307a > 0) {
                e2Var.f387309c = d2Var.field_id;
                e2Var.f387310d = d2Var.field_type;
                e2Var.f387312f = d2Var.field_sourceType;
                long j16 = d2Var.field_sourceCreateTime / 1000;
                e2Var.f387313g = j16;
                if (j16 == 0) {
                    e2Var.f387313g = d2Var.field_updateTime / 1000;
                }
                if (e2Var.f387313g == 0) {
                    e2Var.f387313g = d2Var.field_edittime;
                }
                e2Var.f387311e = vz1.o1.J(d2Var);
                this.f95017i = true;
            }
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && intent != null) {
            this.f95016h.f387315i += intent.getLongExtra("key_activity_browse_time", 0L);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("key_detail_fav_scene", 0);
        vz1.e2 e2Var = this.f95016h;
        e2Var.f387307a = intExtra;
        e2Var.f387324r = getIntent().getIntExtra("key_detail_fav_sub_scene", 0);
        e2Var.f387308b = getIntent().getIntExtra("key_detail_fav_index", 0);
        e2Var.f387327u = getIntent().getStringExtra("key_detail_fav_query");
        e2Var.f387325s = getIntent().getStringExtra("key_detail_fav_sessionid");
        e2Var.f387328v = getIntent().getStringExtra("key_detail_fav_tags");
        String str = e2Var.f387327u;
        if (str == null) {
            str = "";
        }
        e2Var.f387327u = str;
        String str2 = e2Var.f387325s;
        if (str2 == null) {
            str2 = "";
        }
        e2Var.f387325s = str2;
        String str3 = e2Var.f387328v;
        e2Var.f387328v = str3 != null ? str3 : "";
        MMLoadScrollView mMLoadScrollViewM6 = M6();
        if (mMLoadScrollViewM6 != null) {
            mMLoadScrollViewM6.setOnTopOrBottomListerner(new a(this));
            if (mMLoadScrollViewM6 instanceof FavDetailScrollView) {
                ((FavDetailScrollView) mMLoadScrollViewM6).setOnScrollChangeListener(new b(this));
            }
        }
        if (e2Var.f387307a == 0) {
            m2.j("MicroMsg.Fav.BaseFavDetailReportUI", "report object scene is 0", null);
        }
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f95017i) {
            ot4.d.b(new c(this), "BaseFavReport");
        }
        setResult(-1, getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs()));
        rj.j jVar = com.tencent.mm.plugin.fav.ui.o1.f95621a;
        com.tencent.mm.plugin.fav.ui.o1.f95621a = new mn0.h(20, com.tencent.mm.plugin.fav.ui.o1.class);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        long activityBrowseTimeMs = getActivityBrowseTimeMs();
        vz1.e2 e2Var = this.f95016h;
        e2Var.f387314h = activityBrowseTimeMs;
        String str = com.tencent.mm.modelstat.q.a().f67414b;
        if (!x8.D0(getClass().getName(), str) && !x8.D0(str, this.f95018m)) {
            long j16 = e2Var.f387315i;
            com.tencent.mm.modelstat.q qVarA = com.tencent.mm.modelstat.q.a();
            String str2 = com.tencent.mm.modelstat.q.a().f67414b;
            rj.j jVar = qVarA.f67413a;
            e2Var.f387315i = j16 + (jVar != null ? ((Long) ((on0.f) jVar).get(str2)).longValue() : 0L);
        }
        long j17 = e2Var.f387314h;
        long j18 = e2Var.f387315i;
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (x8.K0(this.f95018m)) {
            this.f95018m = com.tencent.mm.modelstat.q.a().f67414b;
        }
    }
}

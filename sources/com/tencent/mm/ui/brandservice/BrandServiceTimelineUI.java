package com.tencent.mm.ui.brandservice;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import cv.n2;
import gu.g2;
import gu.r0;
import iw1.c0;
import iw1.e0;
import kotlin.Metadata;
import lq1.v;
import ph5.c1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/brandservice/BrandServiceTimelineUI;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class BrandServiceTimelineUI extends MMFlutterViewActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.l_);
        super.onCreate(bundle);
        ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).fa(hj1.b.f262071z);
        ((g2) ((iu.j) n0.c(iu.j.class))).getClass();
        n2 n2Var = n2.f206282a;
        com.tencent.wechat.aff.brand_service.a aVarD = n2Var.d();
        if (aVarD != null) {
            aVarD.a();
        }
        ((g2) ((iu.j) n0.c(iu.j.class))).getClass();
        r0 r0Var = r0.f256019a;
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_brand_service_box_report_cgi_android, false)) {
            ((kq1.a) ((v) n0.c(v.class))).gc("tl_main_session_holder", "view_clk", c1.l(r0Var.c(), r0.f256025g), 12, false);
        } else {
            ((kq1.a) ((v) n0.c(v.class))).yc("tl_main_session_holder", "view_clk", c1.l(r0Var.c(), r0.f256025g), 32424);
        }
        kq1.a aVar = (kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.BrandServiceTimelineUI);
        aVar.sd(this, qq1.a.BizTimeline);
        ((g2) ((iu.j) n0.c(iu.j.class))).getClass();
        com.tencent.wechat.aff.brand_service.a aVarD2 = n2Var.d();
        String strB = aVarD2 != null ? aVarD2.b() : null;
        if (strB == null) {
            strB = "";
        }
        oh5.l lVar = new oh5.l("custom_session_id", strB);
        ((g2) ((iu.j) n0.c(iu.j.class))).getClass();
        aVar.je(this, c1.j(lVar, new oh5.l("expose_id", String.valueOf(r0.f256020b)), new oh5.l("ui_version", 1)));
        aVar.de(this, 32, 0, 32424, false, false);
        getWindow().getDecorView().setBackgroundColor(0);
    }
}

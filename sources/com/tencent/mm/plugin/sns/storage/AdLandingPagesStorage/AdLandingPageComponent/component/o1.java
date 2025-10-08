package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o1 extends z2 {
    public final nx3.a0 B;
    public final nx3.n0 C;
    public final hw3.f D;

    public o1(Context context, nx3.a0 a0Var, ViewGroup viewGroup) {
        super(context, a0Var, viewGroup);
        this.B = a0Var;
        this.C = s();
        this.D = new hw3.f();
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void E(nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        super.E(this.B);
        SnsMethodCalculate.markEndTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.o2
    public void N() {
        SnsMethodCalculate.markStartTimeMs("clickReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        this.f155650t.e("13387");
        SnsMethodCalculate.markEndTimeMs("clickReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        boolean zE0 = e0();
        long jN = 0;
        Context context = this.f155306d;
        nx3.a0 a0Var = this.B;
        if (!zE0) {
            if (AdLandingPagesProxy.getInstance().isBrandAdded(a0Var.f315101s1)) {
                hw3.f.f(context, a0Var.f315101s1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, x61.r0.CTRL_INDEX);
                hw3.f fVar = this.D;
                fVar.getClass();
                SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                fVar.f265465c = context;
                fVar.f265470h = false;
                nx3.n0 n0Var = this.C;
                fVar.f265473k = n0Var.k();
                fVar.f265471i = n0Var.o();
                fVar.f265472j = n0Var.a();
                pw3.j jVar = new pw3.j();
                SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.data.AddBrandUIData");
                String str = a0Var.f315101s1;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str == null) {
                    str = "";
                }
                jVar.f331498a = str;
                String str2 = a0Var.f315102t1;
                if (str2 == null) {
                    str2 = "";
                }
                jVar.f331499b = str2;
                String str3 = a0Var.f315103u1;
                if (str3 == null) {
                    str3 = "";
                }
                jVar.f331500c = str3;
                String str4 = a0Var.f315104v1;
                if (str4 == null) {
                    str4 = "";
                }
                jVar.f331501d = str4;
                jVar.f331502e = a0Var.f315106x1;
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.data.AddBrandUIData");
                fVar.f265469g = jVar;
                fVar.f265474l = n0Var.l();
                SnsMethodCalculate.markStartTimeMs("getCanvasDynamicInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                String str5 = n0Var.f315197z;
                if (str5 == null) {
                    str5 = "";
                }
                SnsMethodCalculate.markEndTimeMs("getCanvasDynamicInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                fVar.f265475m = str5;
                SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                SnsMethodCalculate.markStartTimeMs("sendAddBrandFromNativeUI", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                if (fVar.f265470h) {
                    com.tencent.mm.sdk.platformtools.m2.j("HalfScreenAddBrandController", "sendAddBrandFromNativeUI isAddContact is true", null);
                    fVar.e(true, fVar.f265469g.f331498a);
                    SnsMethodCalculate.markEndTimeMs("sendAddBrandFromNativeUI", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                } else {
                    Context context2 = fVar.f265465c;
                    fVar.f265468f = tw4.e1.P(context2, context2.getString(R.string.f46545yv), fVar.f265465c.getString(R.string.j7k), true, true, null);
                    AdLandingPagesProxy.getInstance().doAddBrandScene(fVar.f265469g.f331498a, 182, new hw3.e(fVar, 182, null));
                    SnsMethodCalculate.markEndTimeMs("sendAddBrandFromNativeUI", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                }
            }
            this.f155650t.a("addBrandBtnJumpType", 0L);
            N();
        } else if (TextUtils.isEmpty(a0Var.f315105w1)) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageAddBrandComp", "canNotJumpAddBrand and jumpUrl is empty", null);
        } else {
            String str6 = a0Var.f315105w1;
            SnsMethodCalculate.markStartTimeMs("jumpH5", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
            try {
                int iL = s().l();
                if (context instanceof SnsAdNativeLandingPagesUI) {
                    jN = com.tencent.mm.plugin.sns.storage.r2.n(((Activity) context).getIntent().getStringExtra("sns_landing_pages_share_sns_id"));
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageAddBrandComp", "jumpH5, snsId=" + jN + ", snsIdStr=" + pw3.x0.t0(jN) + ", source=" + iL, null);
                }
                bv3.a0.b(this.f155306d, str6, s(), iL, jN, V().f315124d, false);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageAddBrandComp", "jumpH5 exp=" + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("jumpH5", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
            this.f155650t.a("addBrandBtnJumpType", 1L);
            N();
        }
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
    }

    public final boolean e0() {
        SnsMethodCalculate.markStartTimeMs("canNotJumpAddBrand", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        nx3.n0 n0Var = this.C;
        int iL = n0Var.l();
        int iG = n0Var.g();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageAddBrandComp", "canNotJumpAddBrand, source=" + iL + ", originSource=" + iG, null);
        boolean z16 = SnsAdNativeLandingPagesUI.I7(iL) || SnsAdNativeLandingPagesUI.I7(iG) || iL == 27 || iG == 27 || iL == 7 || iG == 7;
        SnsMethodCalculate.markEndTimeMs("canNotJumpAddBrand", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        super.g();
        SnsMethodCalculate.markStartTimeMs("setBtnView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        nx3.a0 a0Var = this.B;
        if (a0Var == null) {
            SnsMethodCalculate.markEndTimeMs("setBtnView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        } else {
            try {
                boolean zE0 = e0();
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageAddBrandComp", "setBtnView, canNotAddBrand=" + zE0 + ", compatibleJumpUrl=" + a0Var.f315105w1, null);
                if (zE0 && TextUtils.isEmpty(a0Var.f315105w1)) {
                    int iA1 = (int) (com.tencent.mm.sdk.platformtools.x8.A1("0.6") * 255.0d);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(a0Var.M)) {
                        V().M = String.format("#%02x%s", Integer.valueOf(iA1), a0Var.M.substring(1));
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(a0Var.I)) {
                        V().I = String.format("#%02x%s", Integer.valueOf(iA1), a0Var.I.substring(1));
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(a0Var.N)) {
                        V().N = String.format("#%02x%s", Integer.valueOf(iA1), a0Var.N.substring(1));
                    }
                    Button button = this.f156137v;
                    if (button != null) {
                        button.setEnabled(false);
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageAddBrandComp", th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("setBtnView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
        }
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAddBrandComp");
    }
}

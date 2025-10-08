package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class o2 extends a2 {

    /* renamed from: s */
    public int f155649s;

    /* renamed from: t */
    public vx3.h f155650t;

    public o2(Context context, nx3.d0 d0Var, ViewGroup viewGroup) {
        super(context, d0Var, viewGroup);
        this.f155649s = 0;
        SnsMethodCalculate.markStartTimeMs("initClickReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        this.f155650t = new vx3.h();
        Q(d0Var, s());
        SnsMethodCalculate.markEndTimeMs("initClickReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        int i16;
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
            return false;
        }
        try {
            jSONObject.put("clickCount", O());
            SnsMethodCalculate.markStartTimeMs("getSubType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
            nx3.d0 d0Var = this.f155307e;
            if (d0Var != null) {
                i16 = d0Var.f315133p;
                SnsMethodCalculate.markEndTimeMs("getSubType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
            } else {
                SnsMethodCalculate.markEndTimeMs("getSubType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
                i16 = 0;
            }
            jSONObject.putOpt("subType", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Sns.AdLandingPageBtnBaseComp", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            nx3.d0 d0Var = this.f155307e;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, (int) d0Var.f315126f, (int) d0Var.f315129i, (int) d0Var.f315127g);
        }
        this.f155313n.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
    }

    public void L() {
        SnsMethodCalculate.markStartTimeMs("addClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        this.f155649s++;
        SnsMethodCalculate.markEndTimeMs("addClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
    }

    public void N() {
        SnsMethodCalculate.markStartTimeMs("clickReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        this.f155650t.e("13387");
        SnsMethodCalculate.markEndTimeMs("clickReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
    }

    public int O() {
        SnsMethodCalculate.markStartTimeMs("getClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        int i16 = this.f155649s;
        SnsMethodCalculate.markEndTimeMs("getClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        return i16;
    }

    public void P(int i16) {
        SnsMethodCalculate.markStartTimeMs("setClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        this.f155649s = i16;
        SnsMethodCalculate.markEndTimeMs("setClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
    }

    public void Q(nx3.d0 d0Var, nx3.n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("setClickReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
        if (d0Var != null && n0Var != null) {
            try {
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnBaseComp", "setClickReportInfo exp=" + th6.toString(), null);
            }
            if (this.f155650t != null) {
                String strO = n0Var.o();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                String str = "";
                String str2 = strO == null ? "" : strO;
                int iG = n0Var.g();
                int iL = n0Var.l();
                long jE1 = com.tencent.mm.sdk.platformtools.x8.E1(n0Var.e());
                int i16 = d0Var.f315133p;
                String strP = n0Var.p();
                String str3 = strP == null ? "" : strP;
                String strF = n0Var.f();
                String str4 = strF == null ? "" : strF;
                String str5 = d0Var.f315124d;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = d0Var.C;
                if (str6 != null) {
                    str = str6;
                }
                this.f155650t.d(str2, iL, iG, jE1, 21, i16, 1, str3, str4);
                vx3.h hVar = this.f155650t;
                long j16 = n0Var.s() ? 1 : 0;
                lf0.g gVar = hVar.f387128a;
                SnsMethodCalculate.markStartTimeMs("appendContentInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
                try {
                    gVar.p("halfScreenMode", j16);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("NetSceneAdLadingPageClick", "appendExtInfo exp=" + e16.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("appendContentInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
                this.f155650t.b("cid", str5);
                this.f155650t.b("jumpExtInfo", str);
                SnsMethodCalculate.markEndTimeMs("setClickReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnBaseComp", "setClickReportInfo null", null);
        SnsMethodCalculate.markEndTimeMs("setClickReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnBaseComp");
    }
}

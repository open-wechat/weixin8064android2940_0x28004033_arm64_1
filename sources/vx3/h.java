package vx3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes4.dex */
public class h {

    /* renamed from: a */
    public final lf0.g f387128a = new lf0.g();

    /* renamed from: b */
    public final lf0.g f387129b = new lf0.g();

    public lf0.g a(String str, long j16) {
        lf0.g gVar = this.f387129b;
        SnsMethodCalculate.markStartTimeMs("appendExtInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        try {
            gVar.p(str, j16);
        } catch (Exception e16) {
            m2.e("NetSceneAdLadingPageClick", "appendExtInfo exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("appendExtInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        return gVar;
    }

    public lf0.g b(String str, String str2) {
        lf0.g gVar = this.f387129b;
        SnsMethodCalculate.markStartTimeMs("appendExtInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        try {
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            gVar.h(str, str2);
        } catch (Exception e16) {
            m2.e("NetSceneAdLadingPageClick", "appendExtInfo exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("appendExtInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        return gVar;
    }

    public final String c() {
        lf0.g gVar = this.f387128a;
        SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        try {
            gVar.h("extInfo", this.f387129b);
        } catch (Exception e16) {
            m2.e("NetSceneAdLadingPageClick", "build exp=" + e16.toString(), null);
        }
        String string = gVar.toString();
        SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        return string;
    }

    public void d(String str, int i16, int i17, long j16, int i18, int i19, int i26, String str2, String str3) {
        lf0.g gVar = this.f387128a;
        SnsMethodCalculate.markStartTimeMs("initContentInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        try {
            gVar.h("uxinfo", str);
            gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            gVar.o("originScene", i17);
            gVar.p("canvasId", j16);
            gVar.o("type", i18);
            gVar.o("subType", i19);
            gVar.o("action", i26);
            if (!x8.N0(str2, str3)) {
                gVar.h("viewid", str2);
                gVar.h("commInfo", str3);
            }
        } catch (Exception e16) {
            m2.e("NetSceneAdLadingPageClick", "initContentInfo exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initContentInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
    }

    public void e(String str) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
        try {
            String strC = c();
            AdLandingPagesProxy.getInstance().onAdLandingPageClick(str, strC);
            m2.j("NetSceneAdLadingPageClick", "report, channel=" + str + ", content=" + strC, null);
        } catch (Exception e16) {
            m2.e("NetSceneAdLadingPageClick", "report exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdLadingPageClick$ContentBuilder");
    }
}

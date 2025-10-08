package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes3.dex */
public class wb implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f160905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f160906b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160907c;

    public wb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, long j16, di5.l lVar) {
        this.f160907c = snsAdNativeLandingPagesUI;
        this.f160905a = j16;
        this.f160906b = lVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160907c;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$27");
        try {
            List list = SnsAdNativeLandingPagesUI.f156951k3;
            SnsMethodCalculate.markStartTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            fs3.e eVar = snsAdNativeLandingPagesUI.f157015x2;
            SnsMethodCalculate.markEndTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("isShowLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
            View view = eVar.f233169b;
            boolean z16 = view != null && view.getVisibility() == 0;
            SnsMethodCalculate.markEndTimeMs("isShowLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                fs3.e eVar2 = snsAdNativeLandingPagesUI.f157015x2;
                eVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                ((rd5.t0) rd5.t0.f344539d).B(new fs3.d(eVar2));
                SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
                SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            }
            if (obj instanceof String) {
                String str = (String) obj;
                String str2 = snsAdNativeLandingPagesUI.f156961e;
                StringBuilder sb6 = new StringBuilder("doRequestDynamicCanvasXml callback, pageId is ");
                SnsMethodCalculate.markStartTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                String str3 = snsAdNativeLandingPagesUI.f157011w2;
                SnsMethodCalculate.markEndTimeMs("access$6500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                sb6.append(str3);
                sb6.append(", pageIdParam is ");
                sb6.append(this.f160905a);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                di5.l lVar = this.f160906b;
                if (lVar != null) {
                    lVar.invoke(str);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(snsAdNativeLandingPagesUI.f156961e, "doRequestDynamicCanvasXml callback, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$27");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$27");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$27");
    }
}

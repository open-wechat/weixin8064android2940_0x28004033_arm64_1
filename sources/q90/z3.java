package q90;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

@cv4.b
/* loaded from: classes4.dex */
public final class z3 extends bv4.w implements r90.a4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:364:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x06c3  */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View aa(android.content.Context r36, r90.a r37, int r38, java.util.Map r39, r90.e4 r40) {
        /*
            Method dump skipped, instructions count: 1774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q90.z3.aa(android.content.Context, r90.a, int, java.util.Map, r90.e4):android.view.View");
    }

    public void da(View view, r90.a aVar, String str, Map map, r90.t3 t3Var) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("processFrontEvent", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewService");
        if (view == null || aVar == null || str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.GeneralViewService", "the view or view type is null!!", null);
            SnsMethodCalculate.markEndTimeMs("processFrontEvent", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewService");
            return;
        }
        if (aVar == r90.a.f343445d) {
            SnsMethodCalculate.markStartTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewFactory");
            Object tag = view.getTag(R.id.kov);
            if (tag instanceof ns3.f) {
                ns3.f fVar = (ns3.f) tag;
                fVar.getClass();
                SnsMethodCalculate.markStartTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
                if (kotlin.jvm.internal.o.b("startMonitoring", str)) {
                    SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
                    PanoramaContainerView panoramaContainerView = fVar.f314055c;
                    if (panoramaContainerView == null) {
                        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
                    } else {
                        SnsMethodCalculate.markStartTimeMs("registerSensor", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
                        SensorManager sensorManager = panoramaContainerView.f153315i;
                        if (sensorManager != null && !panoramaContainerView.f153316m) {
                            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.PanoramaView", "it is going to register sensor", null);
                            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                            Sensor defaultSensor2 = sensorManager.getDefaultSensor(2);
                            if (defaultSensor != null) {
                                sensorManager.registerListener(panoramaContainerView, defaultSensor, 1);
                            }
                            if (defaultSensor2 != null) {
                                sensorManager.registerListener(panoramaContainerView, defaultSensor2, 1);
                            }
                            panoramaContainerView.f153316m = true;
                        }
                        SnsMethodCalculate.markEndTimeMs("registerSensor", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView");
                        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
                    }
                } else if (kotlin.jvm.internal.o.b("stopMonitoring", str)) {
                    fVar.b();
                }
                SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            }
            SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewFactory");
        } else if (aVar == r90.a.f343446e) {
            SnsMethodCalculate.markStartTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewFactory");
            if (str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.FormView", "the view or method is null!!", null);
                SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewFactory");
            } else {
                Object tag2 = view.getTag(R.id.r8r);
                if (tag2 instanceof ls3.f) {
                    ls3.f fVar2 = (ls3.f) tag2;
                    fVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
                    Map mapA = ls3.i.f300281a.a(map);
                    if (kotlin.jvm.internal.o.b("performActionResult", str)) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) mapA;
                        Object obj = linkedHashMap.get("callbackId");
                        String str3 = "";
                        if (obj != null) {
                            str2 = obj instanceof String ? (String) obj : "";
                        } else {
                            str2 = "";
                        }
                        Object obj2 = linkedHashMap.get("resultData");
                        if (obj2 != null && (obj2 instanceof String)) {
                            str3 = (String) obj2;
                        }
                        yb0.r2 r2Var = fVar2.f300279d;
                        if (r2Var == null) {
                            SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
                        } else {
                            if (str2.length() > 0) {
                                qs3.l lVar = new qs3.l();
                                ls3.a aVar2 = ls3.b.f300264a;
                                SnsMethodCalculate.markStartTimeMs("getEMPTY_FORM_DATA", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormDataConvertor");
                                SnsMethodCalculate.markEndTimeMs("getEMPTY_FORM_DATA", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormDataConvertor");
                                new ls3.d(r2Var, str2, lVar, "", null, ls3.b.f300264a).a("ok", ph5.c1.k(new oh5.l("ret", 0), new oh5.l("err_msg", "ok"), new oh5.l("result_data", str3)));
                            }
                            SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("invokeMethod", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewFactory");
            }
        }
        SnsMethodCalculate.markEndTimeMs("processFrontEvent", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewService");
    }

    public void fa(View view, r90.a aVar) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("releaseView", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewService");
        if (view == null || aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.GeneralViewService", "the view or view type is null!!", null);
            SnsMethodCalculate.markEndTimeMs("releaseView", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewService");
            return;
        }
        if (aVar == r90.a.f343445d) {
            SnsMethodCalculate.markStartTimeMs("releasePanoramaView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewFactory");
            Object tag = view.getTag(R.id.kov);
            if (tag instanceof ns3.f) {
                ns3.f fVar = (ns3.f) tag;
                fVar.getClass();
                SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
                fVar.b();
                SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            }
            SnsMethodCalculate.markEndTimeMs("releasePanoramaView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewFactory");
        } else if (aVar == r90.a.f343446e) {
            SnsMethodCalculate.markStartTimeMs("releaseFormView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewFactory");
            if ((view instanceof MMWebView) && !((MMWebView) view).f197979x) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("SnsAd.FormView", "it is going to release form view", null);
                    ((MMWebView) view).P0();
                    ((MMWebView) view).destroy();
                } catch (Throwable th6) {
                    pw3.p.c("releaseFormView", th6);
                }
            }
            SnsMethodCalculate.markEndTimeMs("releaseFormView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewFactory");
        } else if (aVar == r90.a.f343447f) {
            SnsMethodCalculate.markStartTimeMs("releaseWebView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            try {
                Result.Companion companion = Result.INSTANCE;
            } catch (Throwable th7) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th7));
            }
            if (!(view instanceof MMWebView) || ((MMWebView) view).f197979x) {
                s65.a1.f(new os3.q(view));
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
                if (Result.m317isFailureimpl(objM311constructorimpl)) {
                    pw3.p.c("SnsAd.WebView", Result.m314exceptionOrNullimpl(objM311constructorimpl));
                }
                Result.m317isFailureimpl(objM311constructorimpl);
                SnsMethodCalculate.markEndTimeMs("releaseWebView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            } else {
                Object webViewClient = ((MMWebView) view).getWebViewClient();
                if (webViewClient instanceof yb0.m2) {
                    com.tencent.mm.sdk.platformtools.m2.j("SnsAd.WebView", "controller destroy", null);
                    ((com.tencent.mm.plugin.webview.core.c3) ((yb0.m2) webViewClient)).D0();
                }
                com.tencent.mm.sdk.platformtools.m2.j("SnsAd.WebView", "common web view destroy", null);
                ((MMWebView) view).destroy();
                SnsMethodCalculate.markEndTimeMs("releaseWebView", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewFactory");
            }
        }
        SnsMethodCalculate.markEndTimeMs("releaseView", "com.tencent.mm.feature.sns.LiteAppAdGeneralViewService");
    }
}

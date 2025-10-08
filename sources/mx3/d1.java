package mx3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ADInfo f307522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307523e;

    public d1(ADInfo aDInfo, String str) {
        this.f307522d = aDInfo;
        this.f307523e = str;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0051 -> B:26:0x0067). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public void run() {
        String gestureCanvasInfo = this.f307523e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$4");
        ADInfo aDInfo = this.f307522d;
        sq3.b adPreloadConfig = aDInfo != null ? aDInfo.getAdPreloadConfig() : null;
        StringBuilder sb6 = new StringBuilder("preDownloadAdLandingPagesForAtMsg, preloadConfig=");
        sb6.append(adPreloadConfig == null ? "" : adPreloadConfig.toString());
        m2.j("AdLandingPagesPreDownloadResHelper", sb6.toString(), null);
        try {
            if (z0.u(gestureCanvasInfo)) {
                m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForAtMsg", null);
                o0.g().o(gestureCanvasInfo, gl.m.COL_ADXML, adPreloadConfig, 2);
            } else {
                m2.s("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForAtMsg, inValidCanvas", null);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForAtMsg, exp=" + th6.toString(), null);
        }
        try {
            gestureCanvasInfo = ADXml.getGestureCanvasInfo(gestureCanvasInfo);
            if (z0.u(gestureCanvasInfo)) {
                m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForAtMsg for gestureAdXml", null);
                o0.g().o(gestureCanvasInfo, gl.m.COL_ADXML, adPreloadConfig, 3);
            }
        } catch (Throwable th7) {
            m2.e("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForAtMsg for gestureAdXml, exp=" + th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$4");
    }
}

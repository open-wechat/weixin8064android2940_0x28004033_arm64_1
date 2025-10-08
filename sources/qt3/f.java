package qt3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import ph5.d0;
import ph5.z;
import pw3.p;
import qu3.j0;
import qu3.u0;
import qu3.v0;
import rd5.t0;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f340132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f340133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f340134f;

    public f(Context context, SnsInfo snsInfo, int i16) {
        this.f340132d = context;
        this.f340133e = snsInfo;
        this.f340134f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        boolean zA;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$doClickInfoPreload$1");
        Context context = this.f340132d;
        SnsInfo snsInfo = this.f340133e;
        int i16 = this.f340134f;
        try {
            Result.Companion companion = Result.INSTANCE;
            h hVar = h.f340136a;
            SnsMethodCalculate.markStartTimeMs("access$isContextDestroyed", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
            zA = hVar.a(context);
            SnsMethodCalculate.markEndTimeMs("access$isContextDestroyed", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (zA) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$doClickInfoPreload$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$getMDetector$p", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        SnsMethodCalculate.markEndTimeMs("access$getMDetector$p", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        rt3.a aVar = h.f340137b;
        SnsMethodCalculate.markStartTimeMs("access$getMDetector$p", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        SnsMethodCalculate.markEndTimeMs("access$getMDetector$p", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader");
        List listR = d0.r(z.G(new List[]{aVar.b(snsInfo.getAdXml()), aVar.b(snsInfo.getAdInfo())}));
        v0 v0Var = v0.f340388a;
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        if (context != null && i16 == 0) {
            ((t0) t0.f344539d).g(new u0(snsInfo, listR, 1045));
        }
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMiniShopPreloadHelper");
        ((t0) t0.f344539d).g(new j0(snsInfo, listR));
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMiniShopPreloadHelper");
        objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            p.c("TimelineAdExposurePreloader", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdExposurePreloader$doClickInfoPreload$1");
    }
}

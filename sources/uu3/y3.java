package uu3;

import android.util.Log;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y3 extends th5.a implements kotlinx.coroutines.q0 {
    public y3(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$special$$inlined$CoroutineExceptionHandler$1");
        com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Preloader", "error in preloadDynamicView: " + Log.getStackTraceString(th6), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2008, 4);
        pw3.d0.b("error_in_dynamic_view_preload", "0", 0, 0, wk5.p0.y0(wk5.i0.r(oh5.a.b(th6), ",", ";", false), 1000));
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$special$$inlined$CoroutineExceptionHandler$1");
    }
}

package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizPerformanceReportEvent;

/* loaded from: classes12.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f330884e;

    public h1(FlutterBizPlugin flutterBizPlugin, long j16) {
        this.f330883d = flutterBizPlugin;
        this.f330884e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizPerformanceReportEvent bizPerformanceReportEvent = this.f330883d.f62148h;
        if (bizPerformanceReportEvent != null) {
            bizPerformanceReportEvent.onCgiGetFinderLiveInfoStart(this.f330884e, g1.f330876d);
        }
    }
}

package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizPerformanceReportEvent;

/* loaded from: classes12.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f330915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f330916f;

    public l1(FlutterBizPlugin flutterBizPlugin, long j16, int i16) {
        this.f330914d = flutterBizPlugin;
        this.f330915e = j16;
        this.f330916f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizPerformanceReportEvent bizPerformanceReportEvent = this.f330914d.f62148h;
        if (bizPerformanceReportEvent != null) {
            long j16 = this.f330915e;
            int i16 = this.f330916f;
            bizPerformanceReportEvent.onCgiGetFinderLiveInfoEnd(j16, i16 == 0, i16, k1.f330907d);
        }
    }
}

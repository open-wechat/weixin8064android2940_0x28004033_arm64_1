package r82;

import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;

/* loaded from: classes3.dex */
public final class k2 extends TRTCCloudListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f343243a;

    public k2(o2 o2Var) {
        this.f343243a = o2Var;
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onSpeedTestResult(TRTCCloudDef.TRTCSpeedTestResult tRTCSpeedTestResult) {
        super.onSpeedTestResult(tRTCSpeedTestResult);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onSpeedTestResult result: " + tRTCSpeedTestResult, null);
        this.f343243a.Q = tRTCSpeedTestResult != null ? tRTCSpeedTestResult.quality : 6;
    }
}

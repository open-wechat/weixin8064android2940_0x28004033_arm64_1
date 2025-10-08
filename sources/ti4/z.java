package ti4;

import com.tencent.mm.autogen.mmdata.rpt.WowCompliancePopupWindowReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f364847d;

    /* renamed from: e */
    public final /* synthetic */ long f364848e;

    /* renamed from: f */
    public final /* synthetic */ long f364849f;

    public z(long j16, long j17, long j18) {
        this.f364847d = j16;
        this.f364848e = j17;
        this.f364849f = j18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WowCompliancePopupWindowReportStruct wowCompliancePopupWindowReportStruct = new WowCompliancePopupWindowReportStruct();
        wowCompliancePopupWindowReportStruct.f60084d = this.f364847d;
        wowCompliancePopupWindowReportStruct.f60085e = this.f364848e;
        wowCompliancePopupWindowReportStruct.f60086f = this.f364849f;
        wowCompliancePopupWindowReportStruct.k();
        m2.j("MicroMsg.WebSearch.WebSearchUtils", "25208 ,action = " + wowCompliancePopupWindowReportStruct.f60084d + ",actionInfo = " + wowCompliancePopupWindowReportStruct.f60085e + ",actionInfo = " + wowCompliancePopupWindowReportStruct.f60086f, null);
    }
}

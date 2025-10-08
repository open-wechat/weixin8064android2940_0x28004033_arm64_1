package vx1;

import com.tencent.mm.autogen.mmdata.rpt.WaterFallFlowRptStruct;
import com.tencent.mm.sdk.platformtools.m2;
import wx1.m;

/* loaded from: classes14.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WaterFallFlowRptStruct f387073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f387074e;

    public c(WaterFallFlowRptStruct waterFallFlowRptStruct, m mVar) {
        this.f387073d = waterFallFlowRptStruct;
        this.f387074e = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WaterFallFlowRptStruct waterFallFlowRptStruct = this.f387073d;
        waterFallFlowRptStruct.l();
        m2.j("HABBYGE-MALI.HellFinderReport", "report[19944]:\nsessionId=" + waterFallFlowRptStruct.f59297d + "\nfeedId=" + waterFallFlowRptStruct.f59298e + "\nname=" + this.f387074e.f417928v + "\nstartExposureMs=" + waterFallFlowRptStruct.f59299f + "\nendExposureMs=" + waterFallFlowRptStruct.f59300g + "\nitemExposureTimeMs=" + waterFallFlowRptStruct.f59307n + "\nscreenExposureAreaWeigth=" + waterFallFlowRptStruct.f59303j + "\ndisAppearType=" + waterFallFlowRptStruct.f59301h + "\ncontextId=" + waterFallFlowRptStruct.f59304k + "\nscene=" + waterFallFlowRptStruct.f59305l + "\nupdataTimeMs=" + waterFallFlowRptStruct.f59306m + "\nitemPos=" + waterFallFlowRptStruct.f59308o + "\nitemArrayIndex=" + waterFallFlowRptStruct.f59310q + "\nitemBufffer=" + waterFallFlowRptStruct.f59309p + "\nitemExposureAreaWeigth=" + waterFallFlowRptStruct.f59302i, null);
    }
}

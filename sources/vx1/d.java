package vx1;

import com.tencent.mm.autogen.mmdata.rpt.WaterFallFlowClickRptStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WaterFallFlowClickRptStruct f387075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wx1.a f387076e;

    public d(WaterFallFlowClickRptStruct waterFallFlowClickRptStruct, wx1.a aVar) {
        this.f387075d = waterFallFlowClickRptStruct;
        this.f387076e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WaterFallFlowClickRptStruct waterFallFlowClickRptStruct = this.f387075d;
        waterFallFlowClickRptStruct.l();
        StringBuilder sb6 = new StringBuilder("report[19945]:\nsessionId=");
        sb6.append(waterFallFlowClickRptStruct.f59284d);
        sb6.append("\nclickFeedId=");
        sb6.append(waterFallFlowClickRptStruct.f59285e);
        sb6.append("\nposition=");
        wx1.a aVar = this.f387076e;
        sb6.append(aVar.f417855q);
        sb6.append("\nnickName=");
        sb6.append(aVar.f417843e);
        sb6.append("\nscene=");
        sb6.append(waterFallFlowClickRptStruct.f59286f);
        sb6.append("\nupdateTimeMs=");
        sb6.append(waterFallFlowClickRptStruct.f59287g);
        sb6.append("\nclickTimeMs=");
        sb6.append(waterFallFlowClickRptStruct.f59288h);
        sb6.append("\nitemExposureAreaWeigth=");
        sb6.append(waterFallFlowClickRptStruct.f59289i);
        sb6.append("\nscreenExposureAreaWeigth=");
        sb6.append(waterFallFlowClickRptStruct.f59290j);
        sb6.append("\nitemDirection=");
        sb6.append(waterFallFlowClickRptStruct.f59291k);
        sb6.append("\nitemIndex=");
        sb6.append(waterFallFlowClickRptStruct.f59292l);
        sb6.append("\nshotScreenJson=");
        sb6.append(waterFallFlowClickRptStruct.f59293m);
        sb6.append("\ncontextId=");
        sb6.append(waterFallFlowClickRptStruct.f59294n);
        sb6.append("\nitemBufffer=");
        sb6.append(waterFallFlowClickRptStruct.f59295o);
        sb6.append("\nitemArrayIndex=");
        sb6.append(waterFallFlowClickRptStruct.f59296p);
        m2.j("HABBYGE-MALI.HellFinderReport", sb6.toString(), null);
    }
}

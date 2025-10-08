package k21;

import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingUpdateRecordIPCData;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class l implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        CustomLoadingUpdateRecordIPCData customLoadingUpdateRecordIPCData = (CustomLoadingUpdateRecordIPCData) obj;
        com.tencent.luggage.sdk.processes.s[] sVarArrJ = s0.B().j(customLoadingUpdateRecordIPCData.f73131e, customLoadingUpdateRecordIPCData.f73132f);
        if (sVarArrJ.length == 0) {
            m2.e("MicroMsg.AppBrand.CustomLoadingManager", "invoke: updateMainProcessRecordTask records is null", null);
            return;
        }
        if (sVarArrJ.length > 1) {
            m2.e("MicroMsg.AppBrand.CustomLoadingManager", "invoke: updateMainProcessRecordTask records length > 1", null);
            return;
        }
        ((com.tencent.mm.plugin.appbrand.task.n) sVarArrJ[0]).f83890j = customLoadingUpdateRecordIPCData.f73130d;
        m2.j("MicroMsg.AppBrand.CustomLoadingManager", "update status success. isInFullscreen=" + customLoadingUpdateRecordIPCData.f73130d, null);
    }
}

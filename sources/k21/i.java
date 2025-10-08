package k21;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.f3;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingAddHistoryRecordIPCData;
import h21.q3;
import rd5.t0;

/* loaded from: classes8.dex */
public class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        final CustomLoadingAddHistoryRecordIPCData customLoadingAddHistoryRecordIPCData = (CustomLoadingAddHistoryRecordIPCData) obj;
        ((t0) t0.f344539d).p(new Runnable() { // from class: k21.i$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f285779d.getClass();
                f3 f3VarNa = h9.Na();
                CustomLoadingAddHistoryRecordIPCData customLoadingAddHistoryRecordIPCData2 = customLoadingAddHistoryRecordIPCData;
                f3VarNa.e0(q3.e(customLoadingAddHistoryRecordIPCData2.f73124d), customLoadingAddHistoryRecordIPCData2.f73125e, false, customLoadingAddHistoryRecordIPCData2.f73126f, 1, customLoadingAddHistoryRecordIPCData2.f73127g, false);
            }
        });
        rVar.a(IPCVoid.f64407d);
    }
}

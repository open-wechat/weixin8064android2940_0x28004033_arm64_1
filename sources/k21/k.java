package k21;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingEnterFullscreenIPCData;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.task.y0;
import com.tencent.mm.sdk.platformtools.a3;

@ve0.a
/* loaded from: classes8.dex */
public class k implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        CustomLoadingEnterFullscreenIPCData customLoadingEnterFullscreenIPCData = (CustomLoadingEnterFullscreenIPCData) obj;
        t.a(customLoadingEnterFullscreenIPCData.f73128d);
        y0 y0Var = new y0(customLoadingEnterFullscreenIPCData.f73128d, customLoadingEnterFullscreenIPCData.f73129e, null);
        s0 s0VarB = s0.B();
        AppBrandInitConfigWC appBrandInitConfigWC = customLoadingEnterFullscreenIPCData.f73128d;
        com.tencent.mm.plugin.appbrand.task.n nVar = (com.tencent.mm.plugin.appbrand.task.n) s0VarB.c(appBrandInitConfigWC.f72848d, appBrandInitConfigWC.f72851g);
        if (nVar != null) {
            nVar.f83890j = true;
            nVar.f29204e = false;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        s0 s0VarB2 = s0.B();
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.luggage.sdk.processes.r.y(s0VarB2, context, y0Var, null, null, 12, null);
        rVar.a(IPCVoid.f64407d);
    }
}

package hc1;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandProcessSuicideNotifyTask$Args;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import ph5.n0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lhc1/o;", "Lcom/tencent/mm/ipcinvoker/g;", "Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandProcessSuicideNotifyTask$Args;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class o extends com.tencent.mm.ipcinvoker.g<AppBrandProcessSuicideNotifyTask$Args, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandProcessSuicideNotifyTask$Args data = (AppBrandProcessSuicideNotifyTask$Args) obj;
        kotlin.jvm.internal.o.g(data, "data");
        String str = data.f83848d;
        int i16 = data.f83850f;
        try {
            List listH = s0.f83978h.a().h(new n(str));
            ArrayList arrayList = (ArrayList) listH;
            Iterator it = arrayList.iterator();
            long jMax = 0;
            while (it.hasNext()) {
                jMax = Math.max(jMax, ((com.tencent.mm.plugin.appbrand.task.j) it.next()).v());
            }
            long j16 = data.f83849e;
            boolean z16 = false;
            if (jMax <= j16) {
                ((com.tencent.mm.plugin.appbrand.task.j) n0.V(listH)).m();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) it5.next();
                    jVar.getClass();
                    jVar.f29158c = LuggageServiceType.f29144g;
                    jVar.a();
                    jVar.j();
                    jVar.f83869n = false;
                }
                g0.INSTANCE.y(365, i16);
                z16 = true;
            }
            m2.j("MicroMsg.AppBrandProcessSuicideNotifyTask", "executeAsync in main process, processName:" + str + ", killed:" + z16 + ", timestamp:(" + jMax + " , " + j16 + ')', null);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandProcessSuicideNotifyTask", "executeAsync in main process, processName:" + str + ", get exception:" + e16, null);
        }
    }
}

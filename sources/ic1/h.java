package ic1;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsIPCData;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lic1/h;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/tipsmsg/TipsIPCData;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class h implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        TipsIPCData tipsIPCData = (TipsIPCData) obj;
        if (tipsIPCData == null) {
            return;
        }
        boolean z16 = tipsIPCData.f84019e;
        TipsMsgInfo tipsMsgInfo = tipsIPCData.f84018d;
        if (z16) {
            n nVar = (n) h9.Ma(n.class);
            if (nVar != null) {
                nVar.x0(tipsMsgInfo);
                return;
            }
            return;
        }
        n nVar2 = (n) h9.Ma(n.class);
        if (nVar2 != null) {
            nVar2.G0(tipsMsgInfo);
        }
    }
}

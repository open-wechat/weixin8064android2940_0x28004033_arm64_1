package wk4;

import com.tencent.mm.modelbase.n1;
import com.tencent.pigeon.ext_device.ExtDeviceManageFlutterAPI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class f implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ g f393181d;

    public f(g gVar) {
        this.f393181d = gVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ArrayList arrayListN = q53.i.N();
        kotlin.jvm.internal.o.f(arrayListN, "getOnlineInfoList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListN, 10));
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            arrayList.add(((q53.k) it.next()).F);
        }
        ExtDeviceManageFlutterAPI extDeviceManageFlutterAPI = this.f393181d.f393185e;
        if (extDeviceManageFlutterAPI != null) {
            extDeviceManageFlutterAPI.updateDeviceInfos(arrayList, e.f393180d);
        }
    }
}

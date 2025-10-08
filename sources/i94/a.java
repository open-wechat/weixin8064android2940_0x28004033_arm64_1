package i94;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.ic;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class a {
    public static void a(boolean z16) {
        try {
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(ic.CTRL_INDEX);
            iDKey.SetValue(1L);
            iDKey.SetKey(0);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(ic.CTRL_INDEX);
            iDKey2.SetValue(1L);
            if (z16) {
                iDKey2.SetKey(1);
            } else {
                iDKey2.SetKey(1);
            }
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            g0.INSTANCE.j(arrayList, false, false);
        } catch (Throwable unused) {
        }
    }
}

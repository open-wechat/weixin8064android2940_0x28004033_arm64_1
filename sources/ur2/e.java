package ur2;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import oh5.n;
import wk5.i0;
import xr2.k0;
import xr2.l0;
import yr2.j;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        ((q3) ((n) ((l0) n0.c(l0.class)).f427257g).getValue()).post(k0.f427251d);
        zr2.a aVar = zr2.a.f447209d;
        aVar.getClass();
        m2.j("MicroMsg.ForceNotifyStorage", "deleteGameLife()", null);
        if (zr2.a.f447210e.delete("ForceNotifyData", "UserName like ? ", new String[]{"%@gamelifesess"}) > 0) {
            ConcurrentHashMap concurrentHashMap = zr2.a.f447211f;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String field_UserName = ((j) entry.getValue()).field_UserName;
                o.f(field_UserName, "field_UserName");
                if (i0.l(field_UserName, "@gamelifesess", false)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                concurrentHashMap.remove(((j) ((Map.Entry) it.next()).getValue()).field_ForcePushId);
            }
            aVar.doNotify();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        ((l0) n0.c(l0.class)).getClass();
    }
}

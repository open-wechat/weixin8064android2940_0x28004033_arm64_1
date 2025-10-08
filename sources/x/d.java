package x;

import android.content.Context;
import android.telephony.TelephonyManager;
import hb5.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        HashMap map;
        Iterator it;
        Map map2 = c.f418618a;
        synchronized (map2) {
            HashMap map3 = (HashMap) map2;
            if (map3.isEmpty()) {
                map = new HashMap();
            } else {
                HashMap map4 = new HashMap(map2);
                map3.clear();
                map = map4;
            }
        }
        if (e.f418619a.f260476j && !map.isEmpty()) {
            Iterator it5 = map.entrySet().iterator();
            while (it5.hasNext()) {
                Map.Entry entry = (Map.Entry) it5.next();
                Object[] objArr = (Object[]) entry.getValue();
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                int iIntValue3 = ((Integer) objArr[0]).intValue() / (iIntValue + iIntValue2);
                Context context = j.f260489a;
                String str = b.f418615a;
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                String simOperator = (telephonyManager == null || 5 != telephonyManager.getSimState()) ? "-1" : telephonyManager.getSimOperator();
                String strB = b.b.c().b();
                if (iIntValue > 0) {
                    d.b bVar = ib5.d.f269222b;
                    hb5.b bVar2 = e.f418619a;
                    it = it5;
                    ((ib5.b) bVar).execute(new a(simOperator, "", bVar2.f260469c.f351256b, bVar2.f260468b, bVar2.f260475i, "HDNSLookupCached", System.currentTimeMillis(), strB, iIntValue3, 0L, (String) entry.getKey(), "", e.f418619a.f260470d, 3L, 0, true, iIntValue, null, null));
                } else {
                    it = it5;
                }
                if (iIntValue2 > 0) {
                    d.b bVar3 = ib5.d.f269222b;
                    hb5.b bVar4 = e.f418619a;
                    ((ib5.b) bVar3).execute(new a(simOperator, "", bVar4.f260469c.f351256b, bVar4.f260468b, bVar4.f260475i, "HDNSLookupCached", System.currentTimeMillis(), strB, iIntValue3, 0L, (String) entry.getKey(), "", e.f418619a.f260470d, 0L, 0, true, iIntValue2, null, null));
                }
                it5 = it;
            }
        }
        d.b bVar5 = ib5.d.f269222b;
        Runnable runnable = e.f418620b;
        ib5.b bVar6 = (ib5.b) bVar5;
        bVar6.a(runnable);
        bVar6.b(runnable, 300000L);
    }
}

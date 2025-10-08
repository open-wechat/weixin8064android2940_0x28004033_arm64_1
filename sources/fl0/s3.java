package fl0;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class s3 implements ab0.s {
    @Override // ab0.s
    public void a(int i16, Map traffic, long j16) {
        kotlin.jvm.internal.o.g(traffic, "traffic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetworkTracker", "onCollectTraffic: type=" + i16 + ", size=" + traffic.size() + ", millis=" + j16, null);
        for (Map.Entry entry : traffic.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            int I = wk5.n0.I(str, "-", 0, false, 6, null);
            if (I > 0) {
                String strSubstring = str.substring(0, I);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                String strSubstring2 = str.substring(I + 1);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                w3.f231231a.a().lock(new r3(i16, strSubstring2, strSubstring, str2));
            }
        }
        if (!traffic.isEmpty()) {
            StringBuilder sb6 = new StringBuilder("updateTraffic: totalRx=");
            Iterator<T> it = w3.f231231a.a().getAccRxStats().values().iterator();
            long jH0 = 0;
            long jH02 = 0;
            while (it.hasNext()) {
                jH02 += ph5.n0.H0(((Map) it.next()).values());
            }
            long j17 = 1024;
            sb6.append(jH02 / j17);
            sb6.append("KB, totalTx=");
            Iterator<T> it5 = w3.f231231a.a().getAccTxStats().values().iterator();
            while (it5.hasNext()) {
                jH0 += ph5.n0.H0(((Map) it5.next()).values());
            }
            sb6.append(jH0 / j17);
            sb6.append("KB");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetworkTracker", sb6.toString(), null);
        }
    }
}

package fd3;

import android.os.SystemClock;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import java.util.HashMap;
import java.util.Map;
import nl.w;
import nt0.e2;
import rg0.j1;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f227935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f227936e;

    public g(h hVar, String str) {
        this.f227936e = hVar;
        this.f227935d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Pair pair;
        Map map;
        int iIntValue;
        int i16;
        Map map2;
        Map map3;
        if (!j1.b().m()) {
            m2.s("MicroMsg.NotificationObserver", "account not init.", null);
            return;
        }
        w.e("badge");
        String str = this.f227935d;
        boolean zH = e2.h(str);
        int iD = -1;
        h hVar = this.f227936e;
        if (!zH || (map3 = hVar.f227937a.f227939e) == null || map3.containsKey(str)) {
            if (j1.a()) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HashMap mapF = e2.f(1);
                HashMap map4 = new HashMap();
                int iG1 = 0;
                for (p3 p3Var : mapF.values()) {
                    iG1 += p3Var.g1();
                    map4.put(p3Var.l1(), Integer.valueOf(p3Var.g1()));
                }
                m2.j("MicroMsg.ConversationLogic", "get total unread %d and details with black list use %d ms", Integer.valueOf(iG1), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                pair = new Pair(Integer.valueOf(iG1), map4);
            } else {
                m2.s("MicroMsg.ConversationLogic", "get total unread and details with black list, but has not set uin", null);
                pair = null;
            }
            if (pair != null) {
                iIntValue = ((Integer) pair.first).intValue();
                map = (Map) pair.second;
                hVar.f227937a.f227939e = map;
                if (map.containsKey(str)) {
                    iD = ((Integer) hVar.f227937a.f227939e.get(str)).intValue();
                }
            } else {
                map = null;
                iIntValue = -1;
            }
            if (!zH && iD < 0) {
                iD = e2.d(str, null);
                m2.j("MicroMsg.NotificationObserver", "Update talker %s, %s", str, Integer.valueOf(iD));
            }
            i16 = iIntValue;
            map2 = map;
        } else {
            map2 = null;
            i16 = -1;
        }
        x3.h(new f(this, i16, zH, zH ? 0 : iD, map2));
    }
}

package nb5;

import android.util.ArrayMap;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gl.d4;
import kb5.f;
import l.o;
import x.e;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f309756d;

    public b(c cVar, f fVar) {
        this.f309756d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f309756d;
        if (fVar == null) {
            throw new IllegalArgumentException("lookupResult".concat(" can not be null"));
        }
        o oVar = fVar.f288287e;
        if (!(oVar instanceof c)) {
            g.b.e("lookupResult.stat is not instanceof StatisticsMerge", new Object[0]);
            return;
        }
        c cVar = (c) oVar;
        mb5.a aVar = cVar.f309763m;
        if (aVar.f303805r) {
            x.c.a(fVar);
        } else if (e.f418619a.f260481o) {
            e.c("HDNSLookupExpiredAsync", fVar);
        } else if (aVar.f309754f <= 0 || cVar.f309762i.f309754f <= 0) {
            return;
        } else {
            e.c("HDNSGetHostByName", fVar);
        }
        ArrayMap arrayMap = new ArrayMap(20);
        arrayMap.put("channel", cVar.f309760g);
        arrayMap.put(DownloadInfo.NETTYPE, cVar.f309757d);
        arrayMap.put("domain", cVar.f309758e);
        if (!cVar.f309759f.equals(cVar.f309758e)) {
            arrayMap.put("request_domain", cVar.f309759f);
        }
        arrayMap.put("net_stack", String.valueOf(cVar.f309761h));
        arrayMap.put("ldns_ip", c.a.e(cVar.f309762i.f309752d, ","));
        arrayMap.put("ldns_time", String.valueOf(cVar.f309762i.f309754f));
        arrayMap.put("isCache", String.valueOf(cVar.f309763m.f303805r));
        arrayMap.put("hdns_err_code", String.valueOf(cVar.f309763m.f303799i));
        arrayMap.put("hdns_err_msg", cVar.f309763m.f303800m);
        arrayMap.put("hdns_ip", c.a.e(cVar.f309763m.f309752d, ","));
        arrayMap.put("ttl", String.valueOf(cVar.f309763m.f303802o));
        arrayMap.put("clientIP", cVar.f309763m.f303801n);
        arrayMap.put("hdns_time", String.valueOf(cVar.f309763m.f309754f));
        arrayMap.put("hdns_retry", String.valueOf(cVar.f309763m.f303804q));
        arrayMap.put("status_code", String.valueOf(cVar.f309763m.f303808u));
        arrayMap.put("sdk_Version", "4.9.0a");
        arrayMap.put("appID", e.f418619a.f260468b);
        arrayMap.put(d4.COL_ID, e.f418619a.f260469c.f351256b);
        e.b("HDNSGetHostByName", arrayMap);
    }
}

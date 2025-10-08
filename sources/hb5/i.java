package hb5;

import android.util.ArrayMap;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gl.d4;
import java.io.IOException;
import l.v;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f260488d;

    public i(String str) {
        this.f260488d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        String strB = b.b.c().b();
        v vVar = new v();
        vVar.b(j.f260489a);
        vVar.g(this.f260488d);
        vVar.a(j.f260490b.f260470d);
        vVar.f(strB);
        vVar.d(j.f260490b.f260469c);
        vVar.c(j.f260490b.f260475i);
        vVar.f294812g = false;
        vVar.f294813h = j.f260490b.f260477k;
        vVar.f294815j = true;
        vVar.f294817l = true;
        kb5.f fVarI = l.j.i(vVar.e());
        x.e.c("HDNSPreLookup", fVarI);
        ArrayMap arrayMap = new ArrayMap(16);
        nb5.c cVar = (nb5.c) fVarI.f288287e;
        arrayMap.put("channel", x.e.f418619a.f260475i);
        arrayMap.put(DownloadInfo.NETTYPE, cVar.f309757d);
        arrayMap.put("domain", cVar.f309758e);
        arrayMap.put("net_stack", String.valueOf(cVar.f309761h));
        arrayMap.put("hdns_err_code", String.valueOf(cVar.f309763m.f303799i));
        arrayMap.put("hdns_err_msg", cVar.f309763m.f303800m);
        arrayMap.put("hdns_ip", c.a.e(cVar.f309763m.f309752d, ","));
        arrayMap.put("ttl", String.valueOf(cVar.f309763m.f303802o));
        arrayMap.put("clientIP", cVar.f309763m.f303801n);
        arrayMap.put("hdns_time", String.valueOf(cVar.f309763m.f309754f));
        arrayMap.put("hdns_retry", String.valueOf(cVar.f309763m.f303804q));
        arrayMap.put("status_code", String.valueOf(cVar.f309763m.f303808u));
        arrayMap.put("sdk_Version", "4.9.0a");
        arrayMap.put("appID", x.e.f418619a.f260468b);
        arrayMap.put(d4.COL_ID, x.e.f418619a.f260469c.f351256b);
        x.e.b("HDNSPreLookup", arrayMap);
    }
}

package mr1;

import android.os.Message;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import h65.f;
import h65.j;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jr1.b;
import nt0.t9;
import sq1.c;
import vr1.d;
import ym5.l;
import zr1.g;
import zr1.i;

/* loaded from: classes14.dex */
public class a implements b, t9 {

    /* renamed from: d, reason: collision with root package name */
    public sr1.a f306317d;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f306318e = i.e(new n3() { // from class: mr1.a$$a
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) throws Exception {
            a aVar = this.f306319d;
            aVar.getClass();
            switch (message.what) {
                case 1010:
                    try {
                        h65.b bVar = (h65.b) message.obj;
                        long jLongValue = ((Long) bVar.a(0)).longValue();
                        if (aVar.f306317d != null) {
                            kq1.a aVarYa = kq1.a.ya();
                            sq1.b bVarA = c.a();
                            bVarA.f357928a = jLongValue;
                            bVarA.f357930c = "video_play";
                            aVarYa.Mc(bVarA.a());
                            d.a().f(jLongValue, "video_play", null, null);
                        }
                    } catch (Exception e16) {
                        if (zr1.a.j()) {
                            throw e16;
                        }
                        m2.e("Amoeba.MultiEventMonitor", "[handleMessage] MSG_VIDEO_PLAY throw Exception : " + e16.getMessage() + ", stackTrace : " + zr1.a.f(e16.getStackTrace()), null);
                        wr1.a.b(e16.getMessage() + ":" + zr1.a.f(e16.getStackTrace()));
                    }
                    return false;
                case 1011:
                    try {
                        h65.b bVar2 = (h65.b) message.obj;
                        long jLongValue2 = ((Long) bVar2.a(0)).longValue();
                        if (aVar.f306317d != null) {
                            kq1.a aVarYa2 = kq1.a.ya();
                            sq1.b bVarA2 = c.a();
                            bVarA2.f357928a = jLongValue2;
                            bVarA2.f357930c = "video_pause";
                            aVarYa2.Mc(bVarA2.a());
                            d.a().f(jLongValue2, "video_pause", null, null);
                        }
                    } catch (Exception e17) {
                        if (zr1.a.j()) {
                            throw e17;
                        }
                        m2.e("Amoeba.MultiEventMonitor", "[handleMessage] MSG_VIDEO_PAUSE throw Exception : " + e17.getMessage() + ", stackTrace : " + zr1.a.f(e17.getStackTrace()), null);
                        wr1.a.b(e17.getMessage() + ":" + zr1.a.f(e17.getStackTrace()));
                    }
                    return false;
                case 1012:
                    try {
                        h65.b bVar3 = (h65.b) message.obj;
                        long jLongValue3 = ((Long) bVar3.a(0)).longValue();
                        if (aVar.f306317d != null) {
                            kq1.a aVarYa3 = kq1.a.ya();
                            sq1.b bVarA3 = c.a();
                            bVarA3.f357928a = jLongValue3;
                            bVarA3.f357930c = "video_stop";
                            aVarYa3.Mc(bVarA3.a());
                            d.a().f(jLongValue3, "video_stop", null, null);
                        }
                    } catch (Exception e18) {
                        if (zr1.a.j()) {
                            throw e18;
                        }
                        m2.e("Amoeba.MultiEventMonitor", "[handleMessage] MSG_VIDEO_STOP throw Exception : " + e18.getMessage() + ", stackTrace : " + zr1.a.f(e18.getStackTrace()), null);
                        wr1.a.b(e18.getMessage() + ":" + zr1.a.f(e18.getStackTrace()));
                    }
                    return false;
                case 1013:
                    try {
                        h65.d dVar = (h65.d) message.obj;
                        aVar.a((String) dVar.a(0), (Map) dVar.a(1), (List) dVar.a(2), ((Long) dVar.a(3)).longValue());
                    } catch (Exception e19) {
                        if (zr1.a.j()) {
                            throw e19;
                        }
                        m2.e("Amoeba.MultiEventMonitor", "[handleMessage] MSG_CGI_REQ throw Exception : " + e19.getMessage() + ", stackTrace : " + zr1.a.f(e19.getStackTrace()), null);
                        wr1.a.b(e19.getMessage() + ":" + zr1.a.f(e19.getStackTrace()));
                    }
                    return false;
                case 1014:
                    try {
                        f fVar = (f) message.obj;
                        aVar.b((String) fVar.a(0), ((Integer) fVar.a(1)).intValue(), (String) fVar.a(2), (Map) fVar.a(3), (List) fVar.a(4), ((Long) fVar.a(5)).longValue());
                    } catch (Exception e26) {
                        if (zr1.a.j()) {
                            throw e26;
                        }
                        m2.e("Amoeba.MultiEventMonitor", "[handleMessage] MSG_CGI_RESP throw Exception : " + e26.getMessage() + ", stackTrace : " + zr1.a.f(e26.getStackTrace()), null);
                        wr1.a.b(e26.getMessage() + ":" + zr1.a.f(e26.getStackTrace()));
                    }
                    return false;
                default:
                    return false;
            }
        }
    });

    public final void a(String str, Map map, List list, long j16) {
        sr1.a aVar = this.f306317d;
        if (aVar == null) {
            return;
        }
        sr1.c cVar = (sr1.c) aVar;
        cVar.getClass();
        HashMap map2 = new HashMap();
        map2.put("cgi_name", str);
        map2.put("app_in_time", Long.valueOf(cVar.a()));
        map2.putAll(map);
        kq1.a aVarYa = kq1.a.ya();
        sq1.b bVarA = c.a();
        bVarA.f357928a = j16;
        bVarA.f357930c = "cgi_req";
        bVarA.b(map2);
        bVarA.c(list);
        aVarYa.Mc(bVarA.a());
        d.a().f(j16, "cgi_req", null, map2);
    }

    public final void b(String str, int i16, String str2, Map map, List list, long j16) {
        sr1.a aVar = this.f306317d;
        if (aVar == null) {
            return;
        }
        sr1.c cVar = (sr1.c) aVar;
        cVar.getClass();
        HashMap map2 = new HashMap();
        map2.put("cgi_err_code", Integer.valueOf(i16));
        map2.put("cgi_err_msg", str2);
        map2.put("cgi_name", str);
        map2.put("app_in_time", Long.valueOf(cVar.a()));
        map2.putAll(map);
        kq1.a aVarYa = kq1.a.ya();
        sq1.b bVarA = c.a();
        bVarA.f357928a = j16;
        bVarA.f357930c = "cgi_resp";
        bVarA.b(map2);
        bVarA.c(list);
        aVarYa.Mc(bVarA.a());
        d.a().f(j16, "cgi_resp", null, map2);
    }

    public int c(n1 n1Var) {
        v0 reqResp;
        Map map;
        if (n1Var != null && (reqResp = n1Var.getReqResp()) != null && kq1.a.ya().Ta() && !g.i("cgi_req", kq1.a.ya().Na(reqResp))) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - kq1.a.ya().Ba(reqResp, "cgi_req") >= kq1.a.ya().Ma(reqResp, "cgi_req")) {
                kq1.a.ya().Jd(reqResp, "cgi_req", jCurrentTimeMillis);
                cr1.a aVarH = br1.a.h(reqResp, false);
                if (aVarH != null) {
                    String[] strArrSplit = reqResp.getUri().split("/");
                    String str = (strArrSplit == null || strArrSplit.length <= 0) ? null : strArrSplit[strArrSplit.length - 1];
                    if (!l.e(str)) {
                        HashMap map2 = new HashMap();
                        Map map3 = aVarH.f205498a;
                        if (map3 != null) {
                            map2.putAll(map3);
                        }
                        Map map4 = aVarH.f205499b;
                        if (map4 != null && (map = (Map) ((ConcurrentHashMap) map4).get("cgi_req")) != null && map.size() > 0) {
                            map2.putAll(map);
                        }
                        Map mapI = br1.a.i(reqResp, "cgi_req");
                        if (mapI != null && ((HashMap) mapI).size() > 0) {
                            map2.putAll(mapI);
                        }
                        q3 q3Var = this.f306318e;
                        Message messageObtainMessage = q3Var.obtainMessage(1013);
                        messageObtainMessage.obj = j.e(str, map2, kq1.a.ya().Pa(reqResp, "cgi_req"), Long.valueOf(jCurrentTimeMillis));
                        q3Var.sendMessage(messageObtainMessage);
                    }
                }
            }
        }
        return 0;
    }
}

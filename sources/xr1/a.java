package xr1;

import android.os.Message;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.plugin.datareport.cgi.e;
import com.tencent.mm.plugin.datareport.cgi.g;
import com.tencent.mm.plugin.datareport.cgi.q;
import com.tencent.mm.plugin.datareport.cgi.r;
import com.tencent.mm.plugin.datareport.cgi.r$$a;
import com.tencent.mm.plugin.datareport.cgi.r$$c;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import iw1.c0;
import iw1.e0;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;
import rd5.t0;
import sq1.d;
import vj.m8;
import vq1.i;
import wq4.he5;
import x84.f;
import ym5.l;

/* loaded from: classes12.dex */
public class a implements oq1.a {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f427218a = null;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f427219b = null;

    @Override // oq1.a
    public int a() {
        return 1;
    }

    @Override // oq1.a
    public boolean b(long j16, String str, Map map, d dVar) {
        Object obj;
        q qVar;
        q qVar2;
        vq1.b bVarC;
        if (l.e(str) || dVar == null) {
            return false;
        }
        int i16 = dVar.f357941b;
        if (i16 == 5 || i16 == 9 || i16 == 999) {
            try {
                Map mapGa = ((f) ((m8) n0.c(m8.class))).ga(dVar.f357941b);
                if (mapGa != null) {
                    HashMap map2 = (HashMap) mapGa;
                    if (map2.size() > 0 && map != null && (obj = map.get("udf_kv")) != null && (obj instanceof Map)) {
                        for (String str2 : map2.keySet()) {
                            if (!((Map) obj).containsKey(str2)) {
                                ((Map) obj).put(str2, map2.get(str2));
                            }
                        }
                    }
                }
                kq1.a.ya().ld(j16, str, map, 29375, false);
            } catch (Exception unused) {
            }
        }
        if ("LiteAppCustomReportCgiEvent".equals(str)) {
            if (map == null) {
                return false;
            }
            try {
                LinkedList linkedList = new LinkedList();
                Object obj2 = map.get("udf_kv");
                HashMap map3 = new HashMap();
                if (obj2 instanceof Map) {
                    Map map4 = (Map) obj2;
                    Object objRemove = map4.remove("LiteAppCustomReportCgiEvent");
                    for (Map.Entry entry : map4.entrySet()) {
                        map3.put((String) entry.getKey(), entry.getValue());
                    }
                    if (objRemove instanceof List) {
                        for (Object obj3 : (List) objRemove) {
                            if (obj3 instanceof Map) {
                                HashMap map5 = new HashMap();
                                HashMap map6 = new HashMap(map3);
                                String str3 = "";
                                for (Map.Entry entry2 : ((Map) obj3).entrySet()) {
                                    String str4 = (String) entry2.getKey();
                                    Object value = entry2.getValue();
                                    map6.put(str4, value);
                                    if (str4.equals("eventId")) {
                                        str3 = (String) value;
                                    }
                                }
                                for (Map.Entry entry3 : map.entrySet()) {
                                    String str5 = (String) entry3.getKey();
                                    if (Objects.equals(str5, "udf_kv")) {
                                        map5.put(str5, map6);
                                    } else {
                                        map5.put(str5, entry3.getValue());
                                    }
                                }
                                if (!map5.isEmpty() && (bVarC = c(dVar, j16, str3, map5)) != null) {
                                    linkedList.add(bVarC);
                                }
                            }
                        }
                    }
                }
                if (linkedList.isEmpty()) {
                    return false;
                }
                i.f385456d.d(dVar.f357941b, linkedList, true);
                return false;
            } catch (Exception e16) {
                m2.j("MicroMsg.CGIReportRouter", "get params err %s", e16.toString());
                return false;
            }
        }
        m2.j("Amoeba.Test.CGI", "[route] eventId : " + str + ", routeRule : " + dVar.f357941b + ", params : " + zr1.a.a(map, 0), null);
        if (dVar.f357941b == 999) {
            dVar.f357941b = 5;
        }
        if (map == null) {
            return false;
        }
        vq1.b bVarC2 = c(dVar, j16, str, map);
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(bVarC2);
        if (bVarC2 == null) {
            return false;
        }
        if (e()) {
            i.f385456d.d(dVar.f357941b, linkedList2, false);
            return false;
        }
        if (!dVar.f357943d) {
            if (r.f91310h == null) {
                r.f91310h = new r();
            }
            r rVar = r.f91310h;
            int i17 = dVar.f357941b;
            int i18 = bVarC2.f385442b;
            String str6 = bVarC2.f385443c;
            String str7 = bVarC2.f385444d;
            String str8 = bVarC2.f385445e;
            String str9 = bVarC2.f385446f;
            String str10 = bVarC2.f385447g;
            String str11 = bVarC2.f385450j;
            g gVar = rVar.f91311a;
            gVar.getClass();
            if (str.indexOf("session_out") >= 0 || str.indexOf("page_out") >= 0) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HashSet hashSet = new HashSet();
                synchronized (gVar.f91279b) {
                    for (Iterator it = gVar.f91278a.keySet().iterator(); it.hasNext(); it = it) {
                        hashSet.add((String) it.next());
                    }
                }
                Iterator it5 = hashSet.iterator();
                int i19 = 0;
                while (it5.hasNext()) {
                    Iterator it6 = it5;
                    if (gVar.c((String) it5.next(), "Clean_out")) {
                        i19++;
                    }
                    it5 = it6;
                }
                synchronized (gVar.f91279b) {
                    gVar.f91278a.clear();
                }
                m2.j("MicroMsg.SDKCGIReport.CollectLogic", "checkToReportAllCollectMap eventId[%s] count[%d] cost[%d]", str, Integer.valueOf(i19), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
            ((t0) t0.f344539d).h(new r$$c(rVar, new q(i17, i18, str6, str7, str8, str9, str10, str, j16, str11)), "Report_Data_Thread_Put");
            ((t0) t0.f344539d).h(new r$$a(rVar), "Report_Data_Thread_Send");
            return false;
        }
        if (r.f91310h == null) {
            r.f91310h = new r();
        }
        r rVar2 = r.f91310h;
        int i26 = dVar.f357941b;
        int i27 = bVarC2.f385442b;
        String str12 = bVarC2.f385443c;
        String str13 = bVarC2.f385444d;
        String str14 = bVarC2.f385445e;
        String str15 = bVarC2.f385446f;
        String str16 = bVarC2.f385447g;
        String str17 = bVarC2.f385450j;
        g gVar2 = rVar2.f91311a;
        gVar2.getClass();
        String str18 = i26 + "_" + str12 + "_" + str;
        synchronized (gVar2.f91279b) {
            qVar = (q) gVar2.f91278a.get(str18);
        }
        if (qVar != null) {
            qVar2 = qVar;
            he5 he5VarB = qVar.b(i27, str12, str13, str14, str15, str16, str, j16, str17);
            ConcurrentLinkedQueue concurrentLinkedQueue = qVar2.f91302d;
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.add(he5VarB);
            }
            if (qVar2.f91302d.size() >= 10) {
                gVar2.c(str18, "Size_out");
                ql3.f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 4);
            }
        } else {
            qVar2 = qVar;
            q qVar3 = new q(i26, i27, str12, str13, str14, str15, str16, str, j16, str17);
            qVar2.f91300b = str18;
            qVar2.f91301c = System.currentTimeMillis();
            synchronized (gVar2.f91278a) {
                gVar2.f91278a.put(str18, qVar2);
            }
            Message message = new Message();
            message.what = str18.hashCode();
            message.obj = str18;
            q3 q3Var = gVar2.f91282e;
            q3Var.removeMessages(str18.hashCode());
            q3Var.sendMessageDelayed(message, 60000L);
            m2.j("MicroMsg.SDKCGIReport.CollectLogic", "collect first report data key[%s], currPageJson[%s]", str18, str13);
        }
        q qVar4 = qVar2;
        if (x8.K0(qVar4.f91300b)) {
            return false;
        }
        ((t0) t0.f344539d).h(new e(gVar2, qVar4), "WAIT_TO_REQ_Thread");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final vq1.b c(sq1.d r27, long r28, java.lang.String r30, java.util.Map r31) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xr1.a.c(sq1.d, long, java.lang.String, java.util.Map):vq1.b");
    }

    public final int d(Map map) {
        if (map == null) {
            return 0;
        }
        JSONObject jSONObject = (JSONObject) zr1.f.c(map);
        return (jSONObject != null ? jSONObject.toString() : "").getBytes(StandardCharsets.UTF_8).length;
    }

    public final boolean e() {
        if (this.f427218a == null) {
            this.f427218a = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_data_report_sdk_cgi_open_config, true));
            m2.j("MicroMsg.CGIReportRouter", "isOpenNewCgiMonitor = " + this.f427218a, null);
        }
        return this.f427218a.booleanValue();
    }

    public final void f(Map map) {
        if (this.f427219b == null) {
            this.f427219b = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_data_report_sdk_cgi_remove_page_info, true));
            m2.j("MicroMsg.CGIReportRouter", "isRemovePageInfo = " + this.f427219b, null);
        }
        if (this.f427219b.booleanValue()) {
            HashSet hashSet = new HashSet();
            hashSet.add("page_id");
            hashSet.add("page_name");
            map.keySet().retainAll(hashSet);
        }
    }

    public final String g(Map map) {
        JSONObject jSONObject;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (map == null) {
            return "";
        }
        if (d(map) <= 2048 && (jSONObject = (JSONObject) zr1.f.c(map)) != null) {
            m2.j("MicroMsg.CGIReportRouter", "not removePageLargeParams cost time [%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            return jSONObject.toString();
        }
        zr1.f.a(map);
        int iD = d(map);
        int i16 = 0;
        while (iD > 2048 && i16 < 20) {
            i16++;
            zr1.f.a(map);
            iD = d(map);
        }
        if (iD > 2048) {
            m2.e("MicroMsg.CGIReportRouter", " [%d] params  remove,   cost time [%d]", Integer.valueOf(i16 + 1), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            return "";
        }
        JSONObject jSONObject2 = (JSONObject) zr1.f.c(map);
        m2.j("MicroMsg.CGIReportRouter", " [%d] params  remove,   cost time [%d]", Integer.valueOf(i16 + 1), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return jSONObject2.toString();
    }
}

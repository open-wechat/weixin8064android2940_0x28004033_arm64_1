package vq1;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import wk5.n0;
import wq4.at;
import wq4.fe5;
import wq4.ge5;
import wq4.he5;
import wq4.wq3;
import wq4.y14;
import xq1.a0;
import xq1.b0;

/* loaded from: classes12.dex */
public final class s implements xq1.n {

    /* renamed from: a */
    public final int f385474a;

    /* renamed from: b */
    public final String f385475b;

    /* renamed from: c */
    public long f385476c;

    /* renamed from: d */
    public int f385477d;

    /* renamed from: e */
    public final Map f385478e = new LinkedHashMap();

    /* renamed from: f */
    public final Set f385479f = new LinkedHashSet();

    /* renamed from: g */
    public List f385480g;

    /* renamed from: h */
    public final wq1.b f385481h;

    /* renamed from: i */
    public final b0 f385482i;

    /* renamed from: j */
    public final oh5.g f385483j;

    /* renamed from: k */
    public boolean f385484k;

    /* renamed from: l */
    public String f385485l;

    /* renamed from: m */
    public final Map f385486m;

    /* renamed from: n */
    public final Map f385487n;

    /* renamed from: o */
    public final Map f385488o;

    /* renamed from: p */
    public final Map f385489p;

    /* renamed from: q */
    public long f385490q;

    /* renamed from: r */
    public final oh5.g f385491r;

    /* renamed from: s */
    public final u0 f385492s;

    public s(int i16) {
        at atVarE;
        long jO;
        int iM;
        r4 r4VarG;
        r4 r4VarG2;
        this.f385474a = i16;
        String str = "MicroMsg.DataReportLogic_" + i16;
        this.f385475b = str;
        wq1.b bVar = new wq1.b(i16);
        this.f385481h = bVar;
        this.f385482i = new b0(i16, this, bVar);
        this.f385483j = oh5.h.a(n.f385466d);
        this.f385486m = new LinkedHashMap();
        this.f385487n = new LinkedHashMap();
        this.f385488o = new LinkedHashMap();
        this.f385489p = new LinkedHashMap();
        this.f385491r = oh5.h.a(new p(this));
        if (i16 == 16 && (atVarE = xq1.g.f426907a.e(i16)) != null) {
            this.f385490q = atVarE.f395097d;
            m2.j(str, "initItemEventConfig config version = " + this.f385490q, null);
            LinkedList<wq3> item_confs = atVarE.f395099f;
            kotlin.jvm.internal.o.f(item_confs, "item_confs");
            for (wq3 wq3Var : item_confs) {
                Map map = this.f385487n;
                String itemKey = wq3Var.f413631d;
                kotlin.jvm.internal.o.f(itemKey, "itemKey");
                m mVar = new m();
                mVar.f385463a = wq3Var.f413632e;
                mVar.f385464b = wq3Var.f413634g;
                mVar.f385465c = wq3Var.f413633f;
                map.put(itemKey, mVar);
                xq1.g gVar = xq1.g.f426907a;
                int i17 = this.f385474a;
                String itemKey2 = wq3Var.f413631d;
                kotlin.jvm.internal.o.f(itemKey2, "itemKey");
                try {
                    r4VarG2 = gVar.g("SDKCgiReportUtilsMap", Integer.valueOf(i17));
                } catch (Exception unused) {
                }
                if (r4VarG2 != null) {
                    synchronized (xq1.g.f426909c) {
                        jO = r4VarG2.o(itemKey2.concat("_delayTime"));
                    }
                } else {
                    jO = 0;
                }
                Map map2 = this.f385489p;
                String itemKey3 = wq3Var.f413631d;
                kotlin.jvm.internal.o.f(itemKey3, "itemKey");
                map2.put(itemKey3, Long.valueOf(jO));
                xq1.g gVar2 = xq1.g.f426907a;
                int i18 = this.f385474a;
                String itemKey4 = wq3Var.f413631d;
                kotlin.jvm.internal.o.f(itemKey4, "itemKey");
                try {
                    r4VarG = gVar2.g("SDKCgiReportUtilsMap", Integer.valueOf(i18));
                } catch (Exception unused2) {
                }
                if (r4VarG != null) {
                    synchronized (xq1.g.f426909c) {
                        iM = r4VarG.m(itemKey4);
                    }
                } else {
                    iM = 0;
                }
                Map map3 = this.f385488o;
                String itemKey5 = wq3Var.f413631d;
                kotlin.jvm.internal.o.f(itemKey5, "itemKey");
                map3.put(itemKey5, Integer.valueOf(iM));
                m2.j(this.f385475b, wq3Var.f413631d + ' ' + wq3Var.f413632e + ' ' + wq3Var.f413634g + ' ' + wq3Var.f413633f + ' ' + jO + ' ' + iM, null);
            }
        }
        q3 q3VarI = i();
        Message messageObtainMessage = i().obtainMessage();
        messageObtainMessage.what = 1003;
        q3VarI.sendMessage(messageObtainMessage);
        long jH = xq1.g.f426907a.h("SDKCgiReportHistoryMap", this.f385474a);
        if (jH >= 0) {
            this.f385482i.f426887d.set((int) jH);
        }
        this.f385492s = new r(this);
    }

    public static final void b(s sVar, String str, y14 y14Var) throws Throwable {
        boolean z16;
        Map map;
        List list;
        List list2;
        fe5 fe5Var;
        m mVar;
        fe5 fe5Var2;
        fe5 fe5Var3;
        sVar.getClass();
        if (kotlin.jvm.internal.o.b("cgi_report_fake_session_out", y14Var.f414829e.f400751e)) {
            sVar.k("cgi_report_fake_session_out");
            return;
        }
        xq1.g gVar = xq1.g.f426907a;
        int i16 = sVar.f385474a;
        he5 he5Var = y14Var.f414829e;
        String strB = gVar.b(i16, (he5Var == null || (fe5Var3 = he5Var.f400750d) == null) ? null : fe5Var3.f399009e, he5Var != null ? he5Var.f400751e : null, String.valueOf((he5Var == null || (fe5Var2 = he5Var.f400750d) == null) ? null : Integer.valueOf(fe5Var2.f399008d)));
        boolean z17 = true;
        if (strB == null || (mVar = (m) ((LinkedHashMap) sVar.f385487n).get(strB)) == null) {
            z16 = false;
        } else {
            if (mVar.f385463a) {
                Long l16 = (Long) ((LinkedHashMap) sVar.f385489p).get(strB);
                long jLongValue = l16 != null ? l16.longValue() : 0L;
                if (jLongValue == 0 || y14Var.f414831g - jLongValue > mVar.f385465c) {
                    int i17 = sVar.f385474a;
                    long j16 = y14Var.f414831g;
                    try {
                        r4 r4VarG = gVar.g("SDKCgiReportUtilsMap", Integer.valueOf(i17));
                        if (r4VarG != null) {
                            synchronized (xq1.g.f426909c) {
                                String strConcat = strB.concat("_delayTime");
                                if (j16 == 0) {
                                    r4VarG.remove(strConcat);
                                } else {
                                    r4VarG.y(strConcat, j16);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    sVar.f385489p.put(strB, Long.valueOf(y14Var.f414831g));
                    he5 itemData = y14Var.f414829e;
                    kotlin.jvm.internal.o.f(itemData, "itemData");
                    Integer num = (Integer) ((LinkedHashMap) sVar.f385488o).get(strB);
                    int iIntValue = num != null ? num.intValue() : 0;
                    m2.j(sVar.f385475b, "timeOut need report " + strB + " batchCnt = " + iIntValue, null);
                    if (iIntValue > 0) {
                        JSONObject jSONObject = new JSONObject(itemData.f400753g);
                        jSONObject.put("collect_batch_report_aggregate", iIntValue);
                        itemData.f400753g = jSONObject.toString();
                        sVar.f385488o.remove(strB);
                        try {
                            r4 r4VarG2 = xq1.g.f426907a.g("SDKCgiReportUtilsMap", Integer.valueOf(sVar.f385474a));
                            if (r4VarG2 != null) {
                                synchronized (xq1.g.f426909c) {
                                    r4VarG2.remove(strB);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    m2.j(sVar.f385475b, "cur [" + strB + "] delay end report", null);
                    z16 = false;
                } else {
                    m2.j(sVar.f385475b, "cur [" + strB + "] need delay not report ", null);
                    if (mVar.f385464b == 2) {
                        Integer num2 = (Integer) ((LinkedHashMap) sVar.f385488o).get(strB);
                        int iIntValue2 = (num2 != null ? num2.intValue() : 0) + 1;
                        try {
                            r4 r4VarG3 = gVar.g("SDKCgiReportUtilsMap", Integer.valueOf(sVar.f385474a));
                            if (r4VarG3 != null) {
                                synchronized (xq1.g.f426909c) {
                                    r4VarG3.x(strB, r4VarG3.m(strB) + 1);
                                }
                            }
                        } catch (Exception unused3) {
                        }
                        sVar.f385488o.put(strB, Integer.valueOf(iIntValue2));
                        m2.j(sVar.f385475b, "cur [" + strB + "] delay cur cnt " + iIntValue2, null);
                    } else {
                        m2.j(sVar.f385475b, "cur [" + strB + "] not report type =  " + mVar.f385464b, null);
                    }
                }
            } else {
                m2.j(sVar.f385475b, "cur [" + strB + "] not report!", null);
            }
            z16 = true;
        }
        if (z16) {
            sVar.h();
            return;
        }
        if (y14Var.f414829e.f400755i > a.f385429a.a(sVar.f385474a)) {
            m2.e(sVar.f385475b, "cur  curReportKey = " + str + ", cur dataSource = " + y14Var.f414830f + " retry " + y14Var.f414829e.f400755i + " send reaches limit ", null);
            xq1.g gVar2 = xq1.g.f426907a;
            ((t0) t0.f344539d).h(new xq1.f(sVar.f385474a, y14Var), "MicroMsg.MMKvUtils");
            sVar.h();
            return;
        }
        String str2 = "SDKCgiWaitReportMap";
        if (kotlin.jvm.internal.o.b(y14Var.f414830f, "abnormal")) {
            if (sVar.f385480g == null) {
                ArrayList arrayList = new ArrayList();
                String strFa = oy1.e.Hb().Fa(c0.clicfg_data_report_sdk_cgi_abnormal_config, "", true);
                if (!ym5.l.e(strFa)) {
                    kotlin.jvm.internal.o.d(strFa);
                    arrayList.addAll(n0.b0(strFa, new String[]{"|"}, false, 0, 6, null));
                }
                sVar.f385480g = arrayList;
            }
            List list3 = sVar.f385480g;
            if (list3 != null ? ((ArrayList) list3).contains(str) : false) {
                m2.j(sVar.f385475b, "cur [" + str + "] from AbnormalQueue , now delete!", null);
                return;
            }
            m2.j(sVar.f385475b, "cur [" + str + "] from AbnormalQueue , now consume!", null);
        } else {
            if (kotlin.jvm.internal.o.b(y14Var.f414830f, "default")) {
                xq1.g gVar3 = xq1.g.f426907a;
                long j17 = gVar3.j();
                y14Var.f414832h = j17;
                he5 he5Var2 = y14Var.f414829e;
                if (he5Var2 != null) {
                    he5Var2.f400754h = gVar3.f(str, j17);
                }
                String str3 = sVar.f385475b;
                StringBuilder sb6 = new StringBuilder("checkMsgAndSave ");
                sb6.append(str);
                sb6.append(' ');
                he5 he5Var3 = y14Var.f414829e;
                sb6.append(he5Var3 != null ? he5Var3.f400754h : null);
                sb6.append(" add!");
                m2.j(str3, sb6.toString(), null);
            }
            if (!sVar.f385478e.containsKey(str)) {
                sVar.f385478e.put(str, 0);
                q3 q3VarI = sVar.i();
                Message messageObtainMessage = sVar.i().obtainMessage();
                messageObtainMessage.what = 1001;
                messageObtainMessage.obj = str;
                q3VarI.sendMessageDelayed(messageObtainMessage, 100L);
            }
            Integer num3 = (Integer) ((LinkedHashMap) sVar.f385478e).get(str);
            if (num3 != null) {
                sVar.f385478e.put(str, Integer.valueOf(num3.intValue() + 1));
            }
            if (sVar.f385479f.contains(str)) {
                m2.j(sVar.f385475b, "cur [" + str + "] in BlackList", null);
                str2 = "SDKCgiAbnormalReportMap";
                y14Var.f414830f = "abnormal";
            }
        }
        xq1.g gVar4 = xq1.g.f426907a;
        boolean z18 = xq1.g.f426908b.get();
        long j18 = y14Var.f414836o;
        b0 b0Var = sVar.f385482i;
        if (j18 == 0) {
            long j19 = sVar.f385476c;
            if (j19 > 600000) {
                y14Var.f414836o = j19;
                b0Var.g(y14Var);
                m2.j(sVar.f385475b, "cur [" + str + "] need collect report  delayTime " + sVar.f385476c, null);
                sVar.h();
                return;
            }
        }
        if (!sVar.l(str2, str, y14Var)) {
            if (z18) {
                sVar.h();
                return;
            }
            return;
        }
        if (y14Var.f414836o > 0) {
            sVar.f(str, y14Var);
            sVar.h();
            return;
        }
        if (sVar.f385477d > 0 || sVar.f385476c > 0) {
            if (b0Var.e().isEmpty()) {
                sVar.p(1004, null, sVar.f385476c);
            }
            if (b0Var.f426889f >= 100) {
                b0Var.f426886c.b(null, wq1.c.f394288t, null);
            }
            b0Var.e().add(b0Var.f426889f % 100, y14Var);
            b0Var.f426889f++;
            int size = b0Var.e().size();
            int i18 = sVar.f385477d;
            wq1.b bVar = sVar.f385481h;
            if (size >= i18) {
                sVar.i().removeMessages(1004);
                sVar.o("Size_out");
                bVar.b(null, wq1.c.f394284p, null);
            }
            bVar.b(null, wq1.c.f394287s, null);
            return;
        }
        if (!y14Var.f414828d) {
            he5 he5Var4 = y14Var.f414829e;
            String str4 = (he5Var4 == null || (fe5Var = he5Var4.f400750d) == null) ? null : fe5Var.f399009e;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = he5Var4 != null ? he5Var4.f400751e : null;
            String str6 = str5 != null ? str5 : "";
            Map map2 = a.f385432d;
            int i19 = sVar.f385474a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
            Map map3 = (Map) linkedHashMap.get(Integer.valueOf(i19));
            if (!(map3 != null && map3.containsKey("*"))) {
                Map map4 = (Map) linkedHashMap.get(Integer.valueOf(i19));
                if (!((map4 == null || (list2 = (List) map4.get(str4)) == null || !list2.contains("*")) ? false : true) && ((map = (Map) linkedHashMap.get(Integer.valueOf(i19))) == null || (list = (List) map.get(str4)) == null || !list.contains(str6))) {
                    z17 = false;
                }
            }
            if (!z17) {
                String str7 = y14Var.f414829e.f400751e;
                if (str7 != null && (n0.I(str7, "session_out", 0, false, 6, null) >= 0 || n0.I(str7, "page_out", 0, false, 6, null) >= 0)) {
                    sVar.k(str7);
                }
                com.tencent.mm.plugin.datareport.cgi.q qVar = new com.tencent.mm.plugin.datareport.cgi.q(sVar.f385474a, str, y14Var, false, Long.valueOf(sVar.f385490q));
                String event_id = y14Var.f414829e.f400751e;
                kotlin.jvm.internal.o.f(event_id, "event_id");
                sVar.m(qVar, event_id);
                return;
            }
        }
        sVar.f(str, y14Var);
        sVar.h();
    }

    public static final void c(s sVar, List list) {
        sVar.getClass();
        Long lValueOf = Long.valueOf(sVar.f385490q);
        int i16 = sVar.f385474a;
        com.tencent.mm.plugin.datareport.cgi.q qVar = new com.tencent.mm.plugin.datareport.cgi.q(i16, lValueOf);
        qVar.f91300b = "LiteAppCustomReportCgiEvent";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y14 y14Var = (y14) it.next();
            if (kotlin.jvm.internal.o.b(y14Var.f414830f, "default")) {
                xq1.g gVar = xq1.g.f426907a;
                String strD = gVar.d(i16, y14Var);
                long j16 = gVar.j();
                y14Var.f414832h = j16;
                he5 he5Var = y14Var.f414829e;
                if (he5Var != null) {
                    he5Var.f400754h = gVar.f(strD == null ? "" : strD, j16);
                }
                StringBuilder sb6 = new StringBuilder("checkMsgAndSave ");
                sb6.append(strD);
                sb6.append(' ');
                he5 he5Var2 = y14Var.f414829e;
                sb6.append(he5Var2 != null ? he5Var2.f400754h : null);
                sb6.append(" add!");
                m2.j(sVar.f385475b, sb6.toString(), null);
                if (strD == null) {
                    strD = "";
                }
                sVar.l("SDKCgiWaitReportMap", strD, y14Var);
                qVar.a(y14Var);
            }
        }
        sVar.m(qVar, "custom collect event");
    }

    public static final void d(s sVar, com.tencent.mm.plugin.datareport.cgi.q qVar, boolean z16, boolean z17, boolean z18) throws Throwable {
        f0 f0Var;
        sVar.getClass();
        String str = qVar.f91300b;
        int i16 = sVar.f385474a;
        String str2 = sVar.f385475b;
        if (z17) {
            long j16 = qVar.f91305g;
            int i17 = qVar.f91306h;
            if (j16 != sVar.f385476c || i17 != sVar.f385477d) {
                m2.j(str2, "UpdateBatchInfo oldBatchAggregateMs = " + sVar.f385476c + "oldBatchAggregateCount = " + sVar.f385477d + "newBatchAggregateMs = " + j16 + " newBatchAggregateCount = " + i17, null);
                sVar.f385476c = j16;
                sVar.f385477d = i17;
            }
            if (qVar.f91309k != sVar.f385490q) {
                m2.j(str2, "UpdateBatchInfo configVersion : " + sVar.f385490q + " --> " + qVar.f91309k, null);
                sVar.f385490q = qVar.f91309k;
                xq1.g gVar = xq1.g.f426907a;
                at atVar = new at();
                atVar.f395097d = qVar.f91309k;
                atVar.f395098e = System.currentTimeMillis();
                Map map = sVar.f385487n;
                ((LinkedHashMap) map).clear();
                LinkedList<ge5> itemConfs = qVar.f91308j;
                kotlin.jvm.internal.o.f(itemConfs, "itemConfs");
                if (!itemConfs.isEmpty()) {
                    for (ge5 ge5Var : itemConfs) {
                        String strB = xq1.g.f426907a.b(i16, ge5Var.f399845e, ge5Var.f399846f, String.valueOf(ge5Var.f399844d));
                        if (strB != null) {
                            m mVar = new m();
                            mVar.f385463a = ge5Var.f399847g;
                            mVar.f385465c = ge5Var.f399848h;
                            mVar.f385464b = ge5Var.f399849i;
                            map.put(strB, mVar);
                            LinkedList linkedList = atVar.f395099f;
                            wq3 wq3Var = new wq3();
                            wq3Var.f413632e = ge5Var.f399847g;
                            wq3Var.f413633f = ge5Var.f399848h;
                            wq3Var.f413634g = ge5Var.f399849i;
                            wq3Var.f413631d = strB;
                            linkedList.add(wq3Var);
                            m2.j(str2, "add config = " + ge5Var.f399845e + ' ' + ge5Var.f399846f + ' ' + ge5Var.f399844d + ' ' + ge5Var.f399847g + ' ' + ge5Var.f399848h + ' ' + ge5Var.f399849i, null);
                        }
                    }
                }
                gVar.n(i16, atVar);
            }
        }
        if (kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        ConcurrentLinkedQueue itemDataList = qVar.f91302d;
        kotlin.jvm.internal.o.f(itemDataList, "itemDataList");
        Iterator it = itemDataList.iterator();
        Integer numValueOf = it.hasNext() ? Integer.valueOf(((he5) it.next()).f400755i) : null;
        if (numValueOf == null) {
            throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
        }
        int iIntValue = numValueOf.intValue();
        ConcurrentLinkedQueue concurrentLinkedQueue = qVar.f91303e;
        if (concurrentLinkedQueue != null) {
            Iterator it5 = concurrentLinkedQueue.iterator();
            while (it5.hasNext()) {
                Long l16 = (Long) it5.next();
                kotlin.jvm.internal.o.d(l16);
                String strS = fx1.b.s(l16.longValue());
                b0 b0Var = sVar.f385482i;
                y14 y14VarB = b0Var.b("SDKCgiWaitReportMap", strS);
                if (y14VarB != null) {
                    if (!z16) {
                        y14VarB.f414830f = "send_err";
                        y14VarB.f414829e.f400755i = iIntValue;
                        y14VarB.f414834m = iIntValue == 0 ? 0L : System.currentTimeMillis();
                        y14VarB.f414833i = xq1.g.f426907a.k(iIntValue);
                        y14VarB.f414835n = qVar.f91307i;
                        b0Var.f("SDKCgiAbnormalReportMap", y14VarB);
                        m2.e(str2, "send err retry cnt = " + iIntValue, null);
                    }
                    if (z18) {
                        m2.j(str2, qVar.f91300b + ' ' + y14VarB.f414829e.f400754h + " remove end!", null);
                        if (kotlin.jvm.internal.o.b(y14VarB.f414829e.f400754h, sVar.f385485l)) {
                            m2.j(str2, "tryHeartbeat end", null);
                            i iVar = i.f385456d;
                            ((t0) t0.f344539d).k(f.f385453d, 1000L, "MicroMsg.CgiReportService");
                            sVar.f385485l = null;
                        }
                    }
                    if (z16 && !z18) {
                        y14VarB.f414830f = "send_err";
                        y14VarB.f414835n = qVar.f91307i;
                        xq1.g gVar2 = xq1.g.f426907a;
                        ((t0) t0.f344539d).h(new xq1.f(i16, y14VarB), "MicroMsg.MMKvUtils");
                    }
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e(str2, "get And remove for kWaitingQueueMMkvMapId err cur business id = " + i16, null);
                }
            }
        }
        sVar.h();
    }

    public final void e(y14 y14Var) {
        if (y14Var == null) {
            return;
        }
        xq1.g gVar = xq1.g.f426907a;
        int i16 = this.f385474a;
        String strD = gVar.d(i16, y14Var);
        if (strD == null) {
            m2.e(this.f385475b, "cur businessId is " + i16 + ", curReportKey err!", null);
            return;
        }
        q3 q3VarI = i();
        Message messageObtainMessage = i().obtainMessage();
        messageObtainMessage.what = 1000;
        messageObtainMessage.obj = h65.j.c(strD, y14Var);
        q3VarI.sendMessage(messageObtainMessage);
    }

    public final void f(String str, y14 localItemData) {
        if (kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        b0 b0Var = this.f385482i;
        com.tencent.mm.plugin.datareport.cgi.q qVarC = b0Var.c(str);
        int i16 = this.f385474a;
        if (qVarC == null) {
            long jLongValue = localItemData.f414836o;
            if (jLongValue == 0) {
                oh5.l lVar = (oh5.l) a.f385438j.get(Integer.valueOf(i16));
                jLongValue = lVar != null ? ((Number) lVar.f319908e).longValue() : 60000L;
            }
            p(str.hashCode(), str, jLongValue);
        }
        long j16 = this.f385490q;
        kotlin.jvm.internal.o.g(localItemData, "localItemData");
        com.tencent.mm.plugin.datareport.cgi.q qVarC2 = b0Var.c(str);
        if (qVarC2 == null) {
            qVarC2 = new com.tencent.mm.plugin.datareport.cgi.q(b0Var.f426884a, str, localItemData, false, Long.valueOf(j16));
            b0Var.d().put(str, qVarC2);
        } else {
            qVarC2.a(localItemData);
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = qVarC2.f91302d;
        int size = concurrentLinkedQueue != null ? concurrentLinkedQueue.size() : 0;
        m2.j(this.f385475b, "cur [" + str + "], itemDataList size = " + size, null);
        a aVar = a.f385429a;
        oh5.l lVar2 = (oh5.l) a.f385438j.get(Integer.valueOf(i16));
        if (size >= (lVar2 != null ? ((Number) lVar2.f319907d).intValue() : 10)) {
            i().removeMessages(str.hashCode());
            com.tencent.mm.plugin.datareport.cgi.q qVarC3 = b0Var.c(str);
            if (qVarC3 != null) {
                m(qVarC3, "Size_out");
                this.f385481h.b(null, wq1.c.f394282n, null);
                b0Var.d().remove(str);
            }
        }
    }

    public final void g(String str, boolean z16) {
        String[] strArrB;
        int i16 = this.f385474a;
        if (kotlin.jvm.internal.o.b(str, "SDKCgiReportHistoryMap")) {
            return;
        }
        try {
            r4 r4VarG = xq1.g.f426907a.g(str, Integer.valueOf(i16));
            if (r4VarG == null || (strArrB = r4VarG.b()) == null) {
                return;
            }
            for (String str2 : strArrB) {
                byte[] bArrJ = r4VarG.j(str2);
                if (bArrJ != null) {
                    y14 y14Var = new y14();
                    y14Var.parseFrom(bArrJ);
                    y14Var.f414830f = "history";
                    if (y14Var.f414832h <= 0) {
                        y14Var.f414832h = xq1.g.f426907a.j();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - y14Var.f414831g;
                    boolean z17 = true;
                    if (1 <= jCurrentTimeMillis && jCurrentTimeMillis < 259200000) {
                        String str3 = y14Var.f414829e.f400754h;
                        if (str3 != null && str3.length() != 0) {
                            z17 = false;
                        }
                        if (z17) {
                            he5 he5Var = y14Var.f414829e;
                            xq1.g gVar = xq1.g.f426907a;
                            String strD = gVar.d(i16, y14Var);
                            if (strD == null) {
                                strD = "";
                            }
                            he5Var.f400754h = gVar.f(strD, y14Var.f414832h);
                            m2.j(this.f385475b, "dispatchHistoryMMkv " + y14Var.f414829e.f400750d.f399009e + ' ' + y14Var.f414829e.f400751e + ' ' + y14Var.f414829e.f400754h + " add!", null);
                        }
                        if (z16) {
                            e(y14Var);
                            this.f385481h.b(null, wq1.c.f394291w, null);
                        } else {
                            this.f385482i.f("SDKCgiReportHistoryMap", y14Var);
                        }
                    }
                }
                r4VarG.remove(str2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01b5 A[PHI: r5 r8
  0x01b5: PHI (r5v9 android.database.Cursor) = (r5v8 android.database.Cursor), (r5v10 android.database.Cursor) binds: [B:160:0x01b3, B:151:0x018d] A[DONT_GENERATE, DONT_INLINE]
  0x01b5: PHI (r8v4 java.util.ArrayList) = (r8v3 java.util.ArrayList), (r8v9 java.util.ArrayList) binds: [B:160:0x01b3, B:151:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vq1.s.h():void");
    }

    public final q3 i() {
        return (q3) this.f385491r.getValue();
    }

    public final void j(boolean z16) {
        i().removeMessages(1005);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.f385475b;
        if (z16) {
            q3 q3VarI = i();
            Message messageObtainMessage = i().obtainMessage();
            messageObtainMessage.what = 1006;
            q3VarI.sendMessage(messageObtainMessage);
            m2.j(str, "[onAppIn]", null);
            return;
        }
        m2.j(str, "[onAppOut]", null);
        q3 q3VarI2 = i();
        Message messageObtainMessage2 = i().obtainMessage();
        messageObtainMessage2.what = 1005;
        messageObtainMessage2.obj = Long.valueOf(jCurrentTimeMillis);
        q3VarI2.sendMessageDelayed(messageObtainMessage2, 10000L);
    }

    public final void k(String str) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b0 b0Var = this.f385482i;
        b0Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(b0Var.d());
        int i16 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            m((com.tencent.mm.plugin.datareport.cgi.q) entry.getValue(), "Clean_out");
            this.f385481h.b(null, wq1.c.f394281m, null);
            i().removeMessages(str2.hashCode());
            i16++;
        }
        b0Var.d().clear();
        m2.j(this.f385475b, "checkToReportAllCollectMap  eventId = " + str + ", count = " + i16 + ", cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    public final boolean l(String str, String str2, y14 y14Var) {
        xq1.g gVar = xq1.g.f426907a;
        boolean z16 = xq1.g.f426908b.get();
        if (z16) {
            this.f385485l = null;
        } else if (this.f385485l == null) {
            this.f385485l = y14Var.f414829e.f400754h;
        } else {
            y14Var.f414830f = "send_err";
            str = "SDKCgiAbnormalReportMap";
        }
        boolean zF = this.f385482i.f(str, y14Var);
        m2.j(this.f385475b, "checkAndSend mmkv = " + str + " reportKey = " + str2 + ", isBatch = " + y14Var.f414828d + ", writeFlag = " + zF + " network " + z16, null);
        return zF && kotlin.jvm.internal.o.b("SDKCgiWaitReportMap", str);
    }

    public final void m(com.tencent.mm.plugin.datareport.cgi.q qVar, String logTrace) {
        com.tencent.mm.plugin.datareport.cgi.a aVar;
        ConcurrentLinkedQueue itemDataList = qVar.f91302d;
        kotlin.jvm.internal.o.f(itemDataList, "itemDataList");
        he5 he5Var = (he5) ph5.n0.W(itemDataList);
        int i16 = he5Var != null ? he5Var.f400755i : 0;
        ConcurrentHashMap concurrentHashMap = a.f385437i;
        int i17 = this.f385474a;
        if (concurrentHashMap.containsKey(Integer.valueOf(i17))) {
            aVar = (com.tencent.mm.plugin.datareport.cgi.a) concurrentHashMap.get(Integer.valueOf(i17));
        } else {
            com.tencent.mm.plugin.datareport.cgi.a aVar2 = new com.tencent.mm.plugin.datareport.cgi.a(i17, 10072, "/cgi-bin/micromsg-bin/findersdkreport", 0);
            concurrentHashMap.put(Integer.valueOf(i17), aVar2);
            aVar = aVar2;
        }
        String str = this.f385475b;
        if (aVar != null) {
            com.tencent.mm.plugin.datareport.cgi.p pVar = new com.tencent.mm.plugin.datareport.cgi.p(aVar, qVar);
            int i18 = pVar.f91293e.f91268b;
            oh5.g gVar = this.f385483j;
            if (!((Set) ((oh5.n) gVar).getValue()).contains(Integer.valueOf(i18))) {
                m2.j(str, "add scene end = " + i18 + ",  already = " + ((Set) ((oh5.n) gVar).getValue()) + ' ', null);
                j1.d().a(i18, this.f385492s);
                ((Set) ((oh5.n) gVar).getValue()).add(Integer.valueOf(i18));
            }
            long jK = xq1.g.f426907a.k(i16);
            b0 b0Var = this.f385482i;
            b0Var.getClass();
            kotlin.jvm.internal.o.g(logTrace, "logTrace");
            if (a.f385440l == null) {
                a.f385440l = Boolean.valueOf(((oy1.e) ((e0) bv4.n0.c(e0.class))).Na(c0.clicfg_data_report_sdk_cgi_send_pending_collect, false));
            }
            Boolean bool = a.f385440l;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            x0 x0Var = b0Var.f426897n;
            if (zBooleanValue) {
                kotlinx.coroutines.l.d(x0Var, null, null, new a0(jK, b0Var, pVar, logTrace, null), 3, null);
            } else {
                kotlinx.coroutines.l.d(x0Var, null, null, new xq1.w(jK, b0Var, pVar, logTrace, null), 3, null);
            }
        }
        m2.j(str, "businessId = " + i17 + ", reportKey = " + qVar.f91300b + " logTrace = " + logTrace, null);
    }

    public final void n(n1 n1Var, boolean z16, int i16) {
        com.tencent.mm.plugin.datareport.cgi.p pVar = n1Var instanceof com.tencent.mm.plugin.datareport.cgi.p ? (com.tencent.mm.plugin.datareport.cgi.p) n1Var : null;
        if (pVar != null) {
            pVar.f91294f.f91307i = i16;
            q3 q3VarI = i();
            Message messageObtainMessage = i().obtainMessage();
            messageObtainMessage.what = 1002;
            com.tencent.mm.plugin.datareport.cgi.q qVar = ((com.tencent.mm.plugin.datareport.cgi.p) n1Var).f91294f;
            Boolean boolValueOf = Boolean.valueOf(z16);
            Boolean bool = Boolean.FALSE;
            messageObtainMessage.obj = h65.j.e(qVar, boolValueOf, bool, bool);
            q3VarI.sendMessage(messageObtainMessage);
            m2.s(this.f385475b, "sendFail and retry end! isCgiEnd = " + z16, null);
        }
    }

    public final void o(String str) {
        com.tencent.mm.plugin.datareport.cgi.q qVar = new com.tencent.mm.plugin.datareport.cgi.q(this.f385474a, Long.valueOf(this.f385490q));
        qVar.f91300b = "all_force_collect";
        b0 b0Var = this.f385482i;
        b0Var.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b0Var.e());
        b0Var.e().clear();
        b0Var.f426889f = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            qVar.a((y14) it.next());
        }
        m(qVar, str);
        m2.j(this.f385475b, "sendForceCollectList logTrace = " + str + ", itemSize = " + qVar.f91302d.size(), null);
    }

    public final void p(int i16, String str, long j16) {
        m2.j(this.f385475b, "startTimerToDelayReport key = " + i16 + " key hashCode = " + Integer.hashCode(i16), null);
        i().removeMessages(i16);
        q3 q3VarI = i();
        Message messageObtainMessage = i().obtainMessage();
        messageObtainMessage.what = i16;
        if (str != null) {
            messageObtainMessage.obj = str;
        }
        q3VarI.sendMessageDelayed(messageObtainMessage, j16);
    }
}

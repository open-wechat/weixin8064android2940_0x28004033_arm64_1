package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.autogen.mmdata.rpt.SDKClientReportDataStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fe5;
import wq4.he5;
import wq4.me5;
import wq4.w14;
import wq4.y14;

/* loaded from: classes12.dex */
public class q {

    /* renamed from: l, reason: collision with root package name */
    public static final HashMap f91298l;

    /* renamed from: a, reason: collision with root package name */
    public final int f91299a;

    /* renamed from: b, reason: collision with root package name */
    public String f91300b;

    /* renamed from: c, reason: collision with root package name */
    public long f91301c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f91302d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f91303e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f91304f;

    /* renamed from: g, reason: collision with root package name */
    public long f91305g;

    /* renamed from: h, reason: collision with root package name */
    public int f91306h;

    /* renamed from: i, reason: collision with root package name */
    public int f91307i;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedList f91308j;

    /* renamed from: k, reason: collision with root package name */
    public long f91309k;

    static {
        HashMap map = new HashMap();
        f91298l = map;
        map.put(1, 29309);
        map.put(2, 29309);
        map.put(3, 29205);
        map.put(4, 29572);
        map.put(5, 29771);
        map.put(9, 29771);
        map.put(6, 30149);
        map.put(7, 30481);
        map.put(8, 30482);
        map.put(10, 31502);
    }

    public q(int i16, Long l16) {
        this.f91299a = 0;
        this.f91300b = "";
        this.f91301c = 0L;
        this.f91304f = false;
        this.f91305g = -1L;
        this.f91306h = -1;
        this.f91307i = 0;
        this.f91308j = new LinkedList();
        this.f91309k = 0L;
        this.f91299a = i16;
        this.f91309k = l16.longValue();
        this.f91302d = new ConcurrentLinkedQueue();
        this.f91303e = new ConcurrentLinkedQueue();
    }

    public static String c(he5 he5Var) {
        try {
            String strOptString = new JSONObject(he5Var.f400753g).optString("feedid", "null");
            fe5 fe5Var = he5Var.f400750d;
            return String.format("%s_[%s]_[%s]_[%s]_[%s]", fe5Var.f399009e, he5Var.f400751e, strOptString, fe5Var.f399013i, he5Var.f400754h);
        } catch (NullPointerException | JSONException | Exception unused) {
            return "";
        }
    }

    public boolean a(y14 y14Var) {
        he5 he5Var;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        ConcurrentLinkedQueue concurrentLinkedQueue2 = this.f91303e;
        if (concurrentLinkedQueue2 != null) {
            concurrentLinkedQueue2.add(Long.valueOf(y14Var.f414832h));
        }
        if (y14Var == null || (he5Var = y14Var.f414829e) == null || (concurrentLinkedQueue = this.f91302d) == null) {
            return false;
        }
        concurrentLinkedQueue.add(he5Var);
        return true;
    }

    public final he5 b(int i16, String str, String str2, String str3, String str4, String str5, String str6, long j16, String str7) {
        he5 he5Var = new he5();
        fe5 fe5Var = new fe5();
        he5Var.f400750d = fe5Var;
        fe5Var.f399008d = i16;
        fe5Var.f399009e = str;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        fe5Var.f399010f = str2;
        if (str3 == null) {
            str3 = "";
        }
        fe5Var.f399011g = str3;
        if (str4 == null) {
            str4 = "";
        }
        fe5Var.f399012h = str4;
        if (str5 == null) {
            str5 = "";
        }
        fe5Var.f399013i = str5;
        me5 me5Var = new me5();
        he5Var.f400752f = me5Var;
        me5Var.f404871d = j16;
        me5Var.f404872e = kc.c();
        he5Var.f400751e = str6;
        if (str7 == null) {
            str7 = "";
        }
        he5Var.f400753g = str7;
        if (x8.K0(he5Var.f400750d.f399011g)) {
            fe5 fe5Var2 = he5Var.f400750d;
            fe5Var2.f399011g = fe5Var2.f399012h;
        }
        HashMap map = f91298l;
        int i17 = this.f91299a;
        if (map.containsKey(Integer.valueOf(i17))) {
            int iIntValue = ((Integer) map.get(Integer.valueOf(i17))).intValue();
            SDKClientReportDataStruct sDKClientReportDataStruct = new SDKClientReportDataStruct();
            sDKClientReportDataStruct.f57196d = i17;
            sDKClientReportDataStruct.f57197e = sDKClientReportDataStruct.b("Version", "3.1.1", true);
            sDKClientReportDataStruct.f57199g = zr1.a.d();
            fe5 fe5Var3 = he5Var.f400750d;
            sDKClientReportDataStruct.f57200h = fe5Var3.f399008d;
            sDKClientReportDataStruct.f57201i = sDKClientReportDataStruct.b("ReportSDKItemID", fe5Var3.f399009e, true);
            sDKClientReportDataStruct.f57202j = sDKClientReportDataStruct.b("SDKSessionID", he5Var.f400750d.f399013i, true);
            sDKClientReportDataStruct.f57203k = sDKClientReportDataStruct.b("CurPageJson", he5Var.f400750d.f399010f.replace(',', ';'), true);
            sDKClientReportDataStruct.f57204l = sDKClientReportDataStruct.b("RefPageJson", he5Var.f400750d.f399012h.replace(',', ';'), true);
            sDKClientReportDataStruct.f57205m = sDKClientReportDataStruct.b("SourcePageJson", he5Var.f400750d.f399011g.replace(',', ';'), true);
            sDKClientReportDataStruct.f57206n = sDKClientReportDataStruct.b("EventID", he5Var.f400751e, true);
            me5 me5Var2 = he5Var.f400752f;
            sDKClientReportDataStruct.f57208p = me5Var2.f404871d;
            sDKClientReportDataStruct.f57207o = me5Var2.f404872e;
            sDKClientReportDataStruct.f57209q = sDKClientReportDataStruct.b("EventDataJson", he5Var.f400753g.replace(',', ';'), true);
            sDKClientReportDataStruct.n();
            ql3.f.INSTANCE.p(iIntValue, sDKClientReportDataStruct.m(), false, false, true);
        }
        m2.j("MicroMsg.SDKCGIReport.ReportDataJavaBean", "createItemData [%s]", c(he5Var));
        return he5Var;
    }

    public q(w14 w14Var) {
        this.f91299a = 0;
        this.f91300b = "";
        this.f91301c = 0L;
        this.f91304f = false;
        this.f91305g = -1L;
        this.f91306h = -1;
        this.f91307i = 0;
        this.f91308j = new LinkedList();
        this.f91309k = 0L;
        this.f91299a = w14Var.f413068d;
        this.f91300b = w14Var.f413069e;
        this.f91301c = w14Var.f413071g;
        this.f91302d = new ConcurrentLinkedQueue();
        this.f91303e = new ConcurrentLinkedQueue();
        LinkedList linkedList = w14Var.f413070f;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                this.f91302d.add((he5) it.next());
            }
        }
    }

    public q(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, long j16, String str7) {
        this.f91299a = 0;
        this.f91300b = "";
        this.f91301c = 0L;
        this.f91304f = false;
        this.f91305g = -1L;
        this.f91306h = -1;
        this.f91307i = 0;
        this.f91308j = new LinkedList();
        this.f91309k = 0L;
        this.f91299a = i16;
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f91302d = concurrentLinkedQueue;
        concurrentLinkedQueue.add(b(i17, str, str2, str3, str4, str5, str6, j16, str7));
    }

    public q(int i16, String str, y14 y14Var, boolean z16, Long l16) {
        this.f91299a = 0;
        this.f91300b = "";
        this.f91301c = 0L;
        this.f91304f = false;
        this.f91305g = -1L;
        this.f91306h = -1;
        this.f91307i = 0;
        this.f91308j = new LinkedList();
        this.f91309k = 0L;
        if (str == null || str.equals("")) {
            return;
        }
        this.f91299a = i16;
        this.f91300b = str;
        this.f91304f = z16;
        this.f91309k = l16.longValue();
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f91302d = concurrentLinkedQueue;
        ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
        this.f91303e = concurrentLinkedQueue2;
        concurrentLinkedQueue2.add(Long.valueOf(y14Var.f414832h));
        boolean z17 = x8.f182599a;
        this.f91301c = System.currentTimeMillis();
        concurrentLinkedQueue.add(y14Var.f414829e);
    }
}

package com.tencent.mm.modelstat;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import rg0.j1;
import tq4.lf;
import vn.p1;
import wq4.t75;
import wq4.u75;

/* loaded from: classes8.dex */
public abstract class l0 {

    /* renamed from: c */
    public static long f67392c;

    /* renamed from: a */
    public static HashMap f67390a = new HashMap();

    /* renamed from: b */
    public static String f67391b = null;

    /* renamed from: d */
    public static final byte[] f67393d = new byte[0];

    /* renamed from: e */
    public static long f67394e = Database.DictDefaultMatchValue;

    /* renamed from: f */
    public static int f67395f = 0;

    /* renamed from: g */
    public static final e4 f67396g = new e4(j1.e().a(), (d4) new i0(), false);

    /* renamed from: h */
    public static long f67397h = 0;

    /* renamed from: i */
    public static long f67398i = 0;

    /* renamed from: j */
    public static float f67399j = 0.0f;

    /* renamed from: k */
    public static float f67400k = 0.0f;

    /* renamed from: l */
    public static int f67401l = 0;

    /* renamed from: m */
    public static int f67402m = 0;

    /* renamed from: n */
    public static long f67403n = 0;

    public static void a(int i16, float f16, float f17, int i17, long j16) {
        String str;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = f67397h;
        long j18 = 0;
        if (j17 > 0 && jCurrentTimeMillis - j17 > 5000) {
            m2.e("MicroMsg.NetTypeReporter", "never  report (reportKV) at  background :%d diff:%d", Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis - f67397h));
            return;
        }
        String[] strArrE = e(i16);
        if (strArrE == null || strArrE.length != 4 || x8.K0(strArrE[0])) {
            m2.e("MicroMsg.NetTypeReporter", "report get failed val", null);
            return;
        }
        System.currentTimeMillis();
        String str2 = strArrE[0];
        long jCurrentTimeMillis2 = System.currentTimeMillis() - f67397h;
        if (jCurrentTimeMillis2 <= 600000 && jCurrentTimeMillis2 >= 0) {
            j18 = jCurrentTimeMillis2;
        }
        ql3.f fVar = ql3.f.INSTANCE;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strArrE[0]);
        sb6.append("1,");
        sb6.append(f16);
        sb6.append(",");
        sb6.append(f17);
        sb6.append(",");
        sb6.append(i17);
        sb6.append(",");
        sb6.append(j16);
        sb6.append(",");
        if (vs4.c.f385905a) {
            str = "1";
        } else {
            str = "" + j18;
        }
        sb6.append(str);
        sb6.append(",");
        sb6.append(strArrE[1]);
        sb6.append(",");
        sb6.append(strArrE[2]);
        sb6.append(",");
        sb6.append(strArrE[3]);
        fVar.kvStat(11747, sb6.toString());
        j1.u().d().x(y2.USERINFO_REPORTNETTYPE_LASTREPORT_LONG, Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x011a A[Catch: Exception -> 0x0116, TRY_LEAVE, TryCatch #5 {Exception -> 0x0116, blocks: (B:202:0x0112, B:206:0x011a), top: B:266:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x016d A[EDGE_INSN: B:290:0x016d->B:218:0x016d BREAK  A[LOOP:0: B:211:0x0136->B:293:0x0136], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v24, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r15v27, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r15v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35, types: [java.io.ObjectOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.util.ArrayList r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelstat.l0.b(java.util.ArrayList):boolean");
    }

    public static void c(int i16, float f16, float f17, int i17, long j16) {
        try {
            long j17 = f67394e;
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.NetTypeReporter", "checkTimeReport scene:%d diff:%d  time:%d", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - j17), Long.valueOf(f67394e));
            if (i16 <= 2000 && System.currentTimeMillis() - f67394e <= 300000) {
                if (f67394e == Database.DictDefaultMatchValue) {
                    f67394e = System.currentTimeMillis() + 60000;
                }
                f67395f = i16;
                f67396g.c(60000L, 60000L);
                return;
            }
            m2.j("MicroMsg.NetTypeReporter", "force Run, scene:%d diff:%d time:%d ", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - f67394e), Long.valueOf(f67394e));
            f67395f = i16;
            f67394e = Database.DictDefaultMatchValue;
            f(i16, f16, f17, i17, j16);
        } catch (Throwable th6) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.NetTypeReporter", "checkTimeReport error: %s", c4.c(th6));
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (char c16 : str.toCharArray()) {
            if ((c16 < 'a' || c16 > 'z') && ((c16 < 'A' || c16 > 'Z') && !((c16 >= '0' && c16 <= '9') || c16 == '|' || c16 == '-' || c16 == ' ' || c16 == ':'))) {
                return "";
            }
        }
        return str;
    }

    public static String[] e(int i16) {
        int iA;
        long jK1;
        LinkedList linkedList;
        StringBuffer stringBuffer;
        StringBuffer stringBuffer2;
        StringBuffer stringBuffer3;
        ArrayList arrayList;
        Integer numValueOf = Integer.valueOf(i16);
        Boolean boolValueOf = Boolean.valueOf(vs4.c.f385905a);
        Long lValueOf = Long.valueOf(f67397h);
        long j16 = f67397h;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.NetTypeReporter", "dkNetTypeRead scene:%d fg:%b time:%d diff:%d", numValueOf, boolValueOf, lValueOf, Long.valueOf(System.currentTimeMillis() - j16));
        if (i16 <= 0) {
            m2.e("MicroMsg.NetTypeReporter", "ERROR PARAM: scene:%d", Integer.valueOf(i16));
            return null;
        }
        Context context = a3.f181960a;
        if (context == null) {
            m2.e("MicroMsg.NetTypeReporter", "ERROR Context is null scene:%d", Integer.valueOf(i16));
            return null;
        }
        m2.j("MicroMsg.NetTypeReporter", "read scene:%d foreground:%b", Integer.valueOf(i16), Boolean.valueOf(vs4.c.f385905a));
        try {
            iA = p1.a();
        } catch (Exception e16) {
            m2.e("MicroMsg.NetTypeReporter", "getNetType : %s", c4.c(e16));
            iA = 0;
        }
        m2.j("MicroMsg.NetTypeReporter", "get netType :%d", Integer.valueOf(iA));
        String string = "";
        String string2 = "";
        String str = "";
        try {
            stringBuffer = new StringBuffer();
            stringBuffer2 = new StringBuffer();
            stringBuffer3 = new StringBuffer();
            arrayList = new ArrayList();
            com.tencent.mm.sdk.platformtools.i0 i0Var = com.tencent.mm.sdk.platformtools.v0.f182545a;
            stringBuffer.append(i0Var.e(false));
            stringBuffer2.append(i0Var.d(false));
            arrayList.add(i0Var.d(false));
            if (System.currentTimeMillis() - f67392c > 600000) {
                f67392c = System.currentTimeMillis();
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.NetTypeReporter", "getWifiInfo : %s", c4.c(e17));
        }
        if (i16 < 2000 && !b(arrayList)) {
            m2.s("MicroMsg.NetTypeReporter", "checkBssid: find all report already  , give up. scene:%d ", Integer.valueOf(i16));
            return null;
        }
        string = stringBuffer.toString();
        string2 = stringBuffer2.toString();
        str = "0" + stringBuffer3.toString();
        String networkOperatorName = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                networkOperatorName = telephonyManager.getNetworkOperatorName();
            }
        } catch (Exception e18) {
            m2.e("MicroMsg.NetTypeReporter", "getNetType : %s", c4.c(e18));
        }
        m2.j("MicroMsg.NetTypeReporter", "get ispName: %s", networkOperatorName);
        try {
            synchronized (w4.class) {
                m2.e("MicroMsg.NetStatusUtil", "getCellInfoList() here will always return empty list, and mostly you should not read cell info list any more", null);
                linkedList = new LinkedList();
            }
        } catch (Exception e19) {
            m2.e("MicroMsg.NetTypeReporter", "getNetType : %s", c4.c(e19));
        }
        if (linkedList.size() > 0) {
            s.e.a(linkedList.get(0));
            throw null;
        }
        synchronized (f67393d) {
            try {
                try {
                    r2 r2VarD = j1.u().d();
                    y2 y2Var = y2.USERINFO_REPORTNETTYPE_SEQ_LONG;
                    jK1 = x8.k1((Long) r2VarD.m(y2Var, null), 1L);
                    j1.u().d().x(y2Var, Long.valueOf(jK1 + 1));
                    j1.u().d().i(true);
                    m2.j("MicroMsg.NetTypeReporter", "incSeq after write  old:%d new:%d", Long.valueOf(jK1), Long.valueOf(x8.k1((Long) j1.u().d().m(y2Var, null), 1L)));
                } catch (Exception e26) {
                    boolean z17 = x8.f182599a;
                    m2.e("MicroMsg.NetTypeReporter", "incSeq :%s", c4.c(e26));
                    jK1 = -1;
                }
            } finally {
            }
        }
        if (jK1 < 0) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(jK1);
        sb6.append(",");
        sb6.append(x8.i1() + "," + i16 + "," + iA + "," + string.replace(",", " ") + "," + d(string2.replace(",", " ")) + "," + networkOperatorName.replace(",", " ") + "," + d("".replace(",", " ")) + "," + d("".replace(",", " ")) + "," + d("".replace(",", " ")) + ",");
        return new String[]{sb6.toString(), d(str), d(""), d("")};
    }

    public static void f(int i16, float f16, float f17, int i17, long j16) {
        String str;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = f67397h;
        long j18 = 0;
        if (j17 > 0 && jCurrentTimeMillis - j17 > 5000) {
            m2.e("MicroMsg.NetTypeReporter", "never  report  at  background :%d diff:%d", Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis - f67397h));
            return;
        }
        String[] strArrE = e(i16);
        if (strArrE == null || strArrE.length != 4 || x8.K0(strArrE[0])) {
            m2.e("MicroMsg.NetTypeReporter", "report get failed val", null);
            return;
        }
        System.currentTimeMillis();
        String str2 = strArrE[0];
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t75();
        lVar.f66575b = new u75();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rtkvreport";
        lVar.f66577d = 716;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        t75 t75Var = (t75) oVarA.f66620a.f66594a;
        t75Var.f410539d = lf.f366622c;
        t75Var.f410540e = lf.f366621b;
        t75Var.f410541f = lf.f366624e;
        t75Var.f410542g = vn.q.f384897f;
        t75Var.f410543h = k2.d();
        t75Var.f410544i = 11747;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - f67397h;
        if (jCurrentTimeMillis2 <= 600000 && jCurrentTimeMillis2 >= 0) {
            j18 = jCurrentTimeMillis2;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strArrE[0]);
        sb6.append("0,");
        sb6.append(f16);
        sb6.append(",");
        sb6.append(f17);
        sb6.append(",");
        sb6.append(i17);
        sb6.append(",");
        sb6.append(j16);
        sb6.append(",");
        if (vs4.c.f385905a) {
            str = "1";
        } else {
            str = "" + j18;
        }
        sb6.append(str);
        sb6.append(",");
        sb6.append(strArrE[1]);
        sb6.append(",");
        sb6.append(strArrE[2]);
        sb6.append(",");
        sb6.append(strArrE[3]);
        t75Var.f410545m = sb6.toString();
        c3.d(oVarA, new g0(System.currentTimeMillis(), t75Var, strArrE, f16, f17, i17, j16), true);
    }

    public static void g(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t75();
        lVar.f66575b = new u75();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rtkvreport";
        lVar.f66577d = 716;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        t75 t75Var = (t75) oVarA.f66620a.f66594a;
        t75Var.f410539d = lf.f366622c;
        t75Var.f410540e = lf.f366621b;
        t75Var.f410541f = lf.f366624e;
        t75Var.f410542g = vn.q.f384897f;
        t75Var.f410543h = k2.d();
        t75Var.f410544i = i16;
        t75Var.f410545m = str;
        m2.j("MicroMsg.NetTypeReporter", "reportCgi logId:%d, value:%s", Integer.valueOf(i16), str);
        c3.d(oVarA, new h0(System.currentTimeMillis(), t75Var), false);
    }

    public static void h(boolean z16) {
        if (z16) {
            f67397h = 0L;
            return;
        }
        e4 e4Var = f67396g;
        if (e4Var.e()) {
            return;
        }
        m2.j("MicroMsg.NetTypeReporter", "setToForeground user turn to background run report now", null);
        boolean z17 = x8.f182599a;
        f67397h = System.currentTimeMillis();
        e4Var.c(0L, 0L);
    }
}

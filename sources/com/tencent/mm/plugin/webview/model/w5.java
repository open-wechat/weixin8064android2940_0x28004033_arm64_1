package com.tencent.mm.plugin.webview.model;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class w5 {

    /* renamed from: p, reason: collision with root package name */
    public static int f173104p;

    /* renamed from: q, reason: collision with root package name */
    public static int f173105q;

    /* renamed from: a, reason: collision with root package name */
    public v5 f173106a;

    /* renamed from: b, reason: collision with root package name */
    public t5 f173107b;

    /* renamed from: c, reason: collision with root package name */
    public u5 f173108c;

    /* renamed from: d, reason: collision with root package name */
    public h5 f173109d;

    /* renamed from: e, reason: collision with root package name */
    public m3 f173110e;

    /* renamed from: f, reason: collision with root package name */
    public r5 f173111f;

    /* renamed from: g, reason: collision with root package name */
    public l5 f173112g;

    /* renamed from: h, reason: collision with root package name */
    public q5 f173113h;

    /* renamed from: i, reason: collision with root package name */
    public m5 f173114i;

    /* renamed from: j, reason: collision with root package name */
    public k5 f173115j;

    /* renamed from: k, reason: collision with root package name */
    public x4 f173116k;

    /* renamed from: l, reason: collision with root package name */
    public p4 f173117l;

    /* renamed from: m, reason: collision with root package name */
    public e5 f173118m;

    /* renamed from: n, reason: collision with root package name */
    public c4 f173119n;

    /* renamed from: o, reason: collision with root package name */
    public final int f173120o = (int) (System.currentTimeMillis() / 1000);

    public static void a(String str, Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(String.valueOf(obj));
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.l(11215, arrayList);
        if (str == null || !str.startsWith("official_mall")) {
            return;
        }
        g0Var.l(14919, arrayList);
    }

    public static String c() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "no";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "WIFI";
        }
        activeNetworkInfo.getExtraInfo();
        activeNetworkInfo.getType();
        activeNetworkInfo.getExtraInfo();
        return activeNetworkInfo.getExtraInfo() != null ? activeNetworkInfo.getExtraInfo().toLowerCase() : "no";
    }

    public static int e() {
        if (com.tencent.mm.sdk.platformtools.w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return 5;
        }
        if (com.tencent.mm.sdk.platformtools.w4.r(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return 7;
        }
        switch (com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            case -1:
                return 255;
            case 0:
                return 1;
            case 1:
            case 6:
            case 8:
                return 3;
            case 2:
            case 5:
            case 7:
                return 2;
            case 3:
            case 4:
                return 4;
            default:
                return 6;
        }
    }

    public static void k(long j16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1653L, j16, 1L, false);
    }

    public l5 b() {
        if (this.f173112g == null) {
            this.f173112g = new l5();
        }
        return this.f173112g;
    }

    public q5 d() {
        if (this.f173113h == null) {
            this.f173113h = new q5(this);
        }
        return this.f173113h;
    }

    public x4 f() {
        if (this.f173116k == null) {
            this.f173116k = new x4();
        }
        return this.f173116k;
    }

    public m3 g() {
        if (this.f173110e == null) {
            this.f173110e = new m3();
        }
        return this.f173110e;
    }

    public h5 h() {
        if (this.f173109d == null) {
            this.f173109d = new h5();
        }
        return this.f173109d;
    }

    public void i(String str) {
        k5 k5Var = this.f173115j;
        if (k5Var != null) {
            try {
                if (k5Var.f172934a.containsKey(str)) {
                    k5Var.a(str, Integer.valueOf(k5Var.f172934a.getInt(str) + 1));
                } else {
                    k5Var.a(str, 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void j() {
        if (this.f173108c == null) {
            this.f173108c = new u5(this);
        }
        u5 u5Var = this.f173108c;
        u5Var.getClass();
        int iE = e();
        for (Map.Entry entry : u5Var.f173077a.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Long) entry.getValue()).longValue();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(32L, 0L, 1L, true);
            if (jLongValue >= 0 && jLongValue <= 180000) {
                String str2 = u5Var.f173079c;
                Object[] objArr = new Object[11];
                objArr[0] = 3;
                objArr[1] = Long.valueOf(jLongValue);
                objArr[2] = Integer.valueOf(iE);
                objArr[3] = str == null ? str : str.replace(",", "!");
                objArr[4] = 0;
                objArr[5] = 0;
                objArr[6] = 0;
                objArr[7] = Integer.valueOf(f173104p);
                objArr[8] = Integer.valueOf(f173105q);
                objArr[9] = Integer.valueOf(u5Var.f173078b);
                objArr[10] = u5Var.f173079c;
                a(str2, objArr);
                g0Var.idkeyStat(160L, 0L, 1L, false);
                if (-1 != vj4.a.b(jLongValue)) {
                    g0Var.idkeyStat(160L, vj4.a.b(jLongValue), 1L, false);
                }
                g0Var.idkeyStat(32L, 3L, 1L, true);
                g0Var.idkeyStat(32L, 7L, jLongValue, true);
                if (f173105q == 1) {
                    g0Var.idkeyStat(32L, 16L, 1L, true);
                    g0Var.idkeyStat(32L, 17L, jLongValue, true);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebviewOpenUrlReporter.report url : %s, cost time : %d, netType : %d, %d, %d, getA8KeyScene:%d, prePublishid:%s", str, Long.valueOf(jLongValue), Integer.valueOf(iE), Integer.valueOf(f173104p), Integer.valueOf(f173105q), Integer.valueOf(u5Var.f173078b), u5Var.f173079c);
            }
        }
        h5 h5VarH = h();
        String str3 = h5VarH.f172883d;
        boolean z16 = x8.f182599a;
        try {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, IPCVoid.f64407d, f5.f172845d.getClass(), new g5(h5VarH));
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebviewReporter", "invokeAsResult error, %s", e16);
        }
        m3 m3VarG = g();
        if (!x8.K0(m3VarG.f172949a)) {
            String str4 = m3VarG.f172949a;
            kotlin.jvm.internal.o.d(str4);
            if (wk5.i0.w(str4, "wrd", false)) {
                StringBuffer stringBuffer = new StringBuffer("iswebviewreadtime=1&publishid=");
                stringBuffer.append(m3VarG.f172949a);
                stringBuffer.append("&staytime=");
                stringBuffer.append(m3VarG.f172951c);
                stringBuffer.append("&allstaytime=");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = m3VarG.f172950b;
                stringBuffer.append(jCurrentTimeMillis - j16);
                stringBuffer.append("&maxscrolly=");
                stringBuffer.append(m3VarG.f172952d);
                stringBuffer.append("&totalscrolly=");
                stringBuffer.append(m3VarG.f172953e);
                stringBuffer.append("&scene=");
                stringBuffer.append(m3VarG.f172954f);
                stringBuffer.append("&entertime=");
                stringBuffer.append(j16);
                stringBuffer.append("&screenheight=");
                stringBuffer.append(is4.a.k(com.tencent.mm.sdk.platformtools.a3.f181960a));
                Bundle bundle = new Bundle();
                bundle.putString("reportString", stringBuffer.toString());
                try {
                    com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, l3.f172941d.getClass(), null);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewReporter", e17, "TopStory report", new Object[0]);
                }
            }
        }
        if (this.f173107b == null) {
            this.f173107b = new t5(this);
        }
        t5 t5Var = this.f173107b;
        t5Var.getClass();
        int iE2 = e();
        for (Map.Entry entry2 : t5Var.f173058a.entrySet()) {
            String str5 = (String) entry2.getKey();
            long jLongValue2 = ((Long) entry2.getValue()).longValue();
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(32L, 2L, 1L, true);
            if (jLongValue2 == -1) {
                g0Var2.idkeyStat(32L, 13L, 1L, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebviewGetA8keyReporter.report fail url : %s, netType : %d", str5, Integer.valueOf(iE2));
            }
            if (jLongValue2 >= 0 && jLongValue2 <= 60000) {
                Object[] objArr2 = new Object[11];
                objArr2[0] = 2;
                objArr2[1] = Long.valueOf(jLongValue2);
                objArr2[2] = Integer.valueOf(iE2);
                objArr2[3] = str5 == null ? str5 : str5.replace(",", "!");
                objArr2[4] = 0;
                objArr2[5] = 0;
                objArr2[6] = 0;
                objArr2[7] = Integer.valueOf(f173104p);
                objArr2[8] = Integer.valueOf(f173105q);
                objArr2[9] = 0;
                objArr2[10] = null;
                a(null, objArr2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebviewGetA8keyReporter.report url : %s, cost time : %d, netType : %d, getA8KeyScene:%d, prePublishid:%s", str5, Long.valueOf(jLongValue2), Integer.valueOf(iE2), 0, null);
                g0Var2.idkeyStat(32L, 6L, jLongValue2, true);
            }
        }
        q5 q5VarD = d();
        q5VarD.getClass();
        int iE3 = e();
        Iterator it = q5VarD.f173002a.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it.next();
                String strReplace = (String) entry3.getKey();
                long jLongValue3 = ((Long) entry3.getValue()).longValue();
                if (jLongValue3 < 0 || jLongValue3 > 180000) {
                    break;
                }
                String str6 = q5VarD.f173007f;
                Object[] objArr3 = new Object[11];
                objArr3[0] = 5;
                objArr3[1] = Long.valueOf(jLongValue3);
                objArr3[2] = Integer.valueOf(iE3);
                if (strReplace != null) {
                    strReplace = strReplace.replace(",", "!");
                }
                objArr3[3] = strReplace;
                objArr3[4] = 0;
                objArr3[5] = 0;
                objArr3[6] = 0;
                objArr3[7] = Integer.valueOf(f173104p);
                objArr3[8] = Integer.valueOf(f173105q);
                objArr3[9] = Integer.valueOf(q5VarD.f173006e);
                objArr3[10] = q5VarD.f173007f;
                a(str6, objArr3);
                if (f173104p == 1) {
                    com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var3.idkeyStat(32L, 18L, 1L, true);
                    g0Var3.idkeyStat(32L, 19L, jLongValue3, true);
                }
                com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var4.idkeyStat(32L, 8L, 1L, true);
                g0Var4.idkeyStat(32L, 9L, jLongValue3, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebViewRenderReporter.report DomReady cost time : %d, netType : %d, coreType %d, httpType %d, getA8KeyScene:%d, prePublishid:%s", Long.valueOf(jLongValue3), Integer.valueOf(iE3), Integer.valueOf(f173104p), Integer.valueOf(f173105q), Integer.valueOf(q5VarD.f173006e), q5VarD.f173007f);
            } else {
                for (Map.Entry entry4 : q5VarD.f173003b.entrySet()) {
                    String strReplace2 = (String) entry4.getKey();
                    long jLongValue4 = ((Long) entry4.getValue()).longValue();
                    if (jLongValue4 < 0 || jLongValue4 > 180000) {
                        break;
                    }
                    String str7 = q5VarD.f173007f;
                    Object[] objArr4 = new Object[11];
                    objArr4[0] = 6;
                    objArr4[1] = Long.valueOf(jLongValue4);
                    objArr4[2] = Integer.valueOf(iE3);
                    if (strReplace2 != null) {
                        strReplace2 = strReplace2.replace(",", "!");
                    }
                    objArr4[3] = strReplace2;
                    objArr4[4] = 0;
                    objArr4[5] = 0;
                    objArr4[6] = 0;
                    objArr4[7] = Integer.valueOf(f173104p);
                    objArr4[8] = Integer.valueOf(f173105q);
                    objArr4[9] = Integer.valueOf(q5VarD.f173006e);
                    objArr4[10] = q5VarD.f173007f;
                    a(str7, objArr4);
                    if (f173104p == 1) {
                        com.tencent.mm.plugin.report.service.g0 g0Var5 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var5.idkeyStat(32L, 20L, 1L, true);
                        g0Var5.idkeyStat(32L, 21L, jLongValue4, true);
                    }
                    com.tencent.mm.plugin.report.service.g0 g0Var6 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var6.idkeyStat(32L, 10L, 1L, true);
                    g0Var6.idkeyStat(32L, 11L, jLongValue4, true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebViewRenderReporter.report Render cost time : %d, netType : %d, coreType %d, httpType %d, getA8KeyScene:%d, prePublishid:%s", Long.valueOf(jLongValue4), Integer.valueOf(iE3), Integer.valueOf(f173104p), Integer.valueOf(f173105q), Integer.valueOf(q5VarD.f173006e), q5VarD.f173007f);
                }
            }
        }
        l5 l5VarB = b();
        l5VarB.getClass();
        int iE4 = e();
        if (!l5VarB.f172943b) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11575, l5VarB.f172944c, 3, 1, Integer.valueOf(iE4));
        } else if (l5VarB.f172942a) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11575, l5VarB.f172944c, 1, 1, Integer.valueOf(iE4));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11575, l5VarB.f172944c, 2, 1, Integer.valueOf(iE4));
        }
    }
}

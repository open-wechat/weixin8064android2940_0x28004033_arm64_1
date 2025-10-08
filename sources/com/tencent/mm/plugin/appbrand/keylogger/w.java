package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.plugin.appbrand.keylogger.base.IKeyStepAnalyser$StepLogInfo;
import com.tencent.mm.plugin.appbrand.report.quality.s1;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public abstract class w {

    /* renamed from: a */
    public static final z f79333a = new z();

    /* renamed from: b */
    public static boolean f79334b = false;

    public static void a(Class cls, String str, String str2) {
        String strB;
        if (f79334b && (strB = b0.b(cls)) != null) {
            f79333a.b(strB, "%d|%s|%s|%d|%s|%s", Long.valueOf(System.currentTimeMillis()), str, "CollectKeyInfo", 0, "", str2);
        }
    }

    public static void b(String str, y81.a aVar) {
        c(str, aVar, "");
    }

    public static void c(String str, y81.a aVar, String str2) {
        if (f79334b) {
            y81.h hVar = (y81.h) aVar;
            f79333a.b(hVar.f432835a, "%d|%s|%s|%d|%s|%s", Long.valueOf(System.currentTimeMillis()), str, hVar.f432836b, Integer.valueOf(hVar.f432837c ? 1 : 0), String.format("fail:%s", str2), "");
        }
        y.a(str, aVar, str2, "");
    }

    public static void d(String str, y81.a aVar, String str2, String str3, long j16, long j17) {
        if (f79334b) {
            String str4 = ((y81.h) aVar).f432835a;
            Long lValueOf = Long.valueOf(j16);
            y81.h hVar = (y81.h) aVar;
            Object[] objArr = {lValueOf, str, hVar.f432836b, 0, "stepStart", str3};
            z zVar = f79333a;
            zVar.b(str4, "%d|%s|%s|%d|%s|%s", objArr);
            zVar.b(hVar.f432835a, "%d|%s|%s|%d|%s|%s", Long.valueOf(j17), str, hVar.f432836b, Integer.valueOf(hVar.f432837c ? 1 : 0), String.format("fail:%s", str2), str3);
        }
        y.a(str, aVar, str2, str3);
    }

    public static void e(String str, y81.a aVar) {
        if (f79334b) {
            y81.h hVar = (y81.h) aVar;
            f79333a.b(hVar.f432835a, "%d|%s|%s|%d|%s|%s", Long.valueOf(System.currentTimeMillis()), str, hVar.f432836b, Integer.valueOf(hVar.f432837c ? 1 : 0), "ok", "");
        }
        x xVar = y.f79336a;
        v vVar = t.f79331a;
        String str2 = ((y81.h) aVar).f432835a;
        vVar.a(str2, str, aVar, y.f79336a.a(str2, str, aVar));
    }

    public static void f(String str, y81.a aVar, String str2, long j16, long j17) {
        if (f79334b) {
            String str3 = ((y81.h) aVar).f432835a;
            y81.h hVar = (y81.h) aVar;
            Object[] objArr = {Long.valueOf(j16), str, hVar.f432836b, 0, "stepStart", str2};
            z zVar = f79333a;
            zVar.b(str3, "%d|%s|%s|%d|%s|%s", objArr);
            zVar.b(hVar.f432835a, "%d|%s|%s|%d|%s|%s", Long.valueOf(j17), str, hVar.f432836b, Integer.valueOf(hVar.f432837c ? 1 : 0), "ok", str2);
        }
        x xVar = y.f79336a;
        t.f79331a.a(((y81.h) aVar).f432835a, str, aVar, j17 - j16);
    }

    public static void g(String str, y81.a aVar) {
        if (f79334b) {
            y81.h hVar = (y81.h) aVar;
            f79333a.b(hVar.f432835a, "%d|%s|%s|%d|%s|%s", Long.valueOf(System.currentTimeMillis()), str, hVar.f432836b, 0, "stepStart", "");
        }
        x xVar = y.f79336a;
        y81.h hVar2 = (y81.h) aVar;
        String str2 = hVar2.f432835a;
        x xVar2 = y.f79336a;
        xVar2.getClass();
        String str3 = String.format("%s#%s#%s", str2, str, hVar2.f432836b);
        ((ConcurrentHashMap) xVar2.f79335a).put(str3, Long.valueOf(System.currentTimeMillis()));
        List list = (List) ((HashMap) t.f79331a.f79332a).get(hVar2.f432835a);
        if (list == null) {
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            u1 u1Var = (u1) ((y81.e) list.get(i16));
            u1Var.getClass();
            u1Var.e(str, aVar, 0L, s1.f83262d);
        }
    }

    public static IKeyStepAnalyser$StepLogInfo h(String str) {
        Pattern pattern = z.f79337b;
        boolean z16 = true;
        if (!x8.K0(str)) {
            Matcher matcher = z.f79337b.matcher(str);
            str = matcher.find() ? matcher.group(1) : null;
        }
        if (x8.K0(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\|", -1);
        if (strArrSplit == null) {
            m2.s("WeAppKeyLogger", "parse items null", null);
            return null;
        }
        if (strArrSplit.length != 6) {
            m2.s("WeAppKeyLogger", "parse items length illegal:%d", Integer.valueOf(strArrSplit.length));
            return null;
        }
        try {
            IKeyStepAnalyser$StepLogInfo iKeyStepAnalyser$StepLogInfo = new IKeyStepAnalyser$StepLogInfo();
            iKeyStepAnalyser$StepLogInfo.f79263d = x8.U(strArrSplit[0], 0L);
            iKeyStepAnalyser$StepLogInfo.f79264e = strArrSplit[1];
            iKeyStepAnalyser$StepLogInfo.f79265f = strArrSplit[2];
            if (x8.O(strArrSplit[3], 1) != 1) {
                z16 = false;
            }
            iKeyStepAnalyser$StepLogInfo.f79266g = z16;
            iKeyStepAnalyser$StepLogInfo.f79267h = strArrSplit[4];
            iKeyStepAnalyser$StepLogInfo.f79268i = strArrSplit[5];
            return iKeyStepAnalyser$StepLogInfo;
        } catch (Exception e16) {
            m2.j("WeAppKeyLogger", "parse e:%s", e16);
            return null;
        }
    }

    public static void i(Class cls, String str) {
        List listA = b0.a(cls, null);
        if (listA == null) {
            return;
        }
        e(str, ((y81.o) listA.get(listA.size() - 1)).f432851a);
        String str2 = ((y81.h) ((y81.o) listA.get(0)).f432851a).f432835a;
        v vVar = t.f79331a;
        vVar.getClass();
        vVar.b(str2, new s(vVar, str));
    }

    public static void j(Class cls, String str) {
        List listA = b0.a(cls, null);
        if (listA == null) {
            return;
        }
        e(str, ((y81.o) listA.get(0)).f432851a);
        String str2 = ((y81.h) ((y81.o) listA.get(0)).f432851a).f432835a;
        v vVar = t.f79331a;
        vVar.getClass();
        vVar.b(str2, new r(vVar, str));
    }
}

package com.tencent.mm.sandbox.monitor;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.app.h4;
import com.tencent.mm.app.m0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import eo.g0;
import gu4.h0;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import rj.y;

/* loaded from: classes11.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public static j f181810a;

    /* renamed from: b, reason: collision with root package name */
    public static final q3 f181811b = new q3();

    /* renamed from: c, reason: collision with root package name */
    public static final Runnable f181812c = new i();

    /* renamed from: d, reason: collision with root package name */
    public static boolean f181813d = false;

    public k(int i16) {
        if (i16 == 1) {
            h4.a(19);
        }
        if (i16 == 2) {
            h4.a(20);
        }
    }

    public static void c(Context context, boolean z16) {
        if (a3.f181967h) {
            m2.s("MicroMsg.ExceptionMonitor", "manProc standby, skip pulling", null);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) CrashUploadAlarmReceiver.class);
        intent.putExtra("use_bugreporter", z16);
        h0.b("MicroMsg.ExceptionMonitor", intent);
        if (qj.b.b(context, 108, intent, g0.a(536870912), true) == null) {
            boolean z17 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() + 1800000;
            qj.b.d(context, 108, 0, jCurrentTimeMillis, intent, 0, true);
            m2.j("MicroMsg.ExceptionMonitor", "dkcrash startAlarmMgr %d", Long.valueOf(jCurrentTimeMillis));
        }
    }

    public void a(Intent intent) throws Throwable {
        String str;
        String stringExtra;
        int iC;
        JSONObject jSONObjectOptJSONObject;
        m2.j("MicroMsg.ExceptionMonitor", "handleCommand()", null);
        h4.a(23);
        if (intent == null) {
            return;
        }
        q3 q3Var = f181811b;
        Runnable runnable = f181812c;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 300000L);
        f181813d = true;
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.ExceptionMonitor", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.ExceptionMonitor", "handleCommand", null);
        intent.getAction();
        try {
            String stringExtra2 = intent.getStringExtra("tag");
            String str2 = stringExtra2 == null ? "exception" : stringExtra2;
            h4.a(24);
            String stringExtra3 = intent.getStringExtra("exceptionProcess");
            if (x8.D0(stringExtra3, "mm")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1185L, 11L, 1L, true);
            } else if (x8.D0(stringExtra3, FlattProperty.PROC_PUSH)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1185L, 12L, 1L, true);
            } else if (x8.D0(stringExtra3, "other")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1185L, 13L, 1L, true);
            }
            int intExtra = intent.getIntExtra("exceptionPid", 0);
            intent.getLongExtra("exceptionTime", SystemClock.elapsedRealtime());
            String stringExtra4 = intent.getStringExtra("exceptionMsg");
            String stringExtra5 = intent.getStringExtra("userName");
            String stringExtra6 = intent.getStringExtra("exceptionPreventPath");
            boolean booleanExtra = intent.getBooleanExtra("exceptionWriteSdcard", true);
            boolean booleanExtra2 = intent.getBooleanExtra("use_bugreporter", false);
            m2.j("MicroMsg.ExceptionMonitor", "processName:%s crashPreventPath:%s", stringExtra3, stringExtra6);
            if (x8.K0(stringExtra4)) {
                return;
            }
            if (str2.equals("exception")) {
                stringExtra = intent.getStringExtra("fulldump_path");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str3 = new String(Base64.decode(stringExtra4, 2));
                if (stringExtra == null || !stringExtra.endsWith(".fulldmp")) {
                    m2.j("MicroMsg.ExceptionMonitor", "fulldmp is null", null);
                    if (booleanExtra2) {
                        try {
                            JSONObject jSONObject = new JSONObject(str3);
                            if (jSONObject.has(AppMeasurement.CRASH_ORIGIN) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(AppMeasurement.CRASH_ORIGIN)) != null && jSONObjectOptJSONObject.has("patchid")) {
                                String strOptString = jSONObjectOptJSONObject.optString("patchid", "");
                                if (!strOptString.isEmpty() && !strOptString.equals(MMCrashReportContents.f50588b)) {
                                    m0.c(strOptString);
                                }
                            }
                        } catch (Exception unused) {
                            m2.j("MicroMsg.ExceptionMonitor", "tryDealJavaCrashHashNew failed", null);
                        }
                        stringExtra4 = Base64.encodeToString(y.a(str3.getBytes()), 2);
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (stringExtra4.contains("#[jni_crash]")) {
                            m2.j("MicroMsg.ExceptionMonitor", "tryDealCrashHash jni crash", null);
                        } else {
                            String str4 = new String(Base64.decode(stringExtra4, 2));
                            int iIndexOf = str4.indexOf("#crashContent=");
                            String strA = iIndexOf > 0 ? m0.a(str4.substring(iIndexOf + 14)) : "";
                            if (!strA.isEmpty()) {
                                String strEncodeToString = Base64.encodeToString(str4.replaceAll(MMCrashReportContents.f50588b, strA).getBytes(), 2);
                                m0.c(strA);
                                stringExtra4 = strEncodeToString;
                            }
                            m2.j("MicroMsg.ExceptionMonitor", "tryDealCrashHash cost: %s ms hash:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), strA);
                        }
                    }
                } else {
                    m2.j("MicroMsg.ExceptionMonitor", "append fulldmp %s", stringExtra);
                    if (booleanExtra2) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str3);
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            po.i.c(jSONObject2, stringExtra);
                            jSONObject2.putOpt("parseFullDump", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
                            stringExtra4 = Base64.encodeToString(y.a(jSONObject2.toString().getBytes()), 2);
                        } catch (Exception e17) {
                            stringExtra4 = Base64.encodeToString(y.a(str3.getBytes()), 2);
                            m2.n("MicroMsg.ExceptionMonitor", e17, "parseFullDumpToJSON failed", new Object[0]);
                        }
                    }
                }
                m2.j("MicroMsg.ExceptionMonitor", "appendFullDumpForJniCrash cost:%d useBugReporter:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Boolean.valueOf(booleanExtra2));
                str = stringExtra4;
            } else {
                str = stringExtra4;
                stringExtra = null;
            }
            m2.j("MicroMsg.ExceptionMonitor", "noteReportedPid: " + intExtra + ", tag=" + str2, null);
            nl.g0.e(str2, intExtra);
            h4.a(25);
            if (!booleanExtra2) {
                if (f.d(stringExtra5, str2, new ErrLog$Error(stringExtra5, str2, x8.i1(), str, booleanExtra), stringExtra6, stringExtra, false) == 0) {
                    c(a3.f181960a, false);
                    return;
                }
                return;
            }
            ErrLog$Error errLog$Error = new ErrLog$Error(stringExtra5, str2, x8.i1(), "json_" + str, booleanExtra);
            String str5 = m.f181820a;
            if (x8.K0(errLog$Error.toString())) {
                iC = -1;
            } else {
                String str6 = m.f181820a;
                File file = new File(str6);
                if (!file.exists()) {
                    file.mkdir();
                }
                String str7 = str6 + stringExtra5 + "." + str2 + "." + System.currentTimeMillis() + ".crashlog";
                m2.j("MicroMsg.MMBugReporter", "crash:[%s] len:[%d]", str7, Integer.valueOf(errLog$Error.toString().length()));
                if (errLog$Error.f181796i) {
                    File file2 = new File(vj0.b.a());
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file3 : fileArrListFiles) {
                            long jLastModified = file3.lastModified();
                            boolean z16 = x8.f182599a;
                            if (System.currentTimeMillis() - jLastModified > 604800000) {
                                m2.j("MicroMsg.MMBugReporter", "dealWithSdcardCrash del old file: %s", file3.getPath());
                                file3.delete();
                            }
                        }
                    }
                    String str8 = vj0.b.a() + "crash_" + new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date()) + ".txt";
                    m2.j("MicroMsg.MMBugReporter", "dealWithSdcardCrash %s", str8);
                    m.b(str8, errLog$Error);
                }
                m.b(str7, errLog$Error);
                if (!x8.K0(stringExtra6)) {
                    o.b(stringExtra6);
                    m2.j("MicroMsg.MMBugReporter", "delete prevent " + stringExtra6, null);
                }
                if (stringExtra != null && stringExtra.endsWith(".fulldmp")) {
                    o.b(stringExtra);
                    o.b(stringExtra.replace(".fulldmp", ".dmp"));
                    m2.j("MicroMsg.MMBugReporter", "delete jniFullDump ".concat(stringExtra), null);
                }
                iC = m.c(stringExtra5, str2, str7);
            }
            if (iC == 0) {
                c(a3.f181960a, true);
            }
        } catch (Exception e18) {
            m2.n("MicroMsg.ExceptionMonitor", e18, "", new Object[0]);
        }
    }

    public void b(j jVar) {
        f181810a = jVar;
        ps4.d.a(hashCode(), this);
        q3 q3Var = f181811b;
        Runnable runnable = f181812c;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 300000L);
        f181813d = true;
        m2.j("MicroMsg.ExceptionMonitor", "onCreate", null);
    }
}

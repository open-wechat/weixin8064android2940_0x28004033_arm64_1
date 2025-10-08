package com.tencent.mm.app;

import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mars.xlog.Xlog;
import com.tencent.matrix.resource.MemoryUtil;
import com.tencent.mm.plugin.sandbox.SubCoreSandBox;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.support.feature_service.ServiceDefException;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import nt0.l8;
import tq4.lf;

/* loaded from: classes11.dex */
public final class q3 implements vs4.d {

    /* renamed from: a */
    public static final q3[] f51120a = {null};

    /* renamed from: b */
    public static volatile long f51121b = 3700000;

    /* renamed from: c */
    public static final ri.x f51122c = new v3();

    public static void c(final String str) {
        try {
            x3.a(new p3$$a(new Runnable() { // from class: com.tencent.mm.app.q3$$w
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "saveAnrHistory", null);
                        File file = new File(new File(new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir(), MMBugReportContents.f50574c), "history"), z.f51272c);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        x8.Y1(new File(file, System.currentTimeMillis() + ""), str2.getBytes(StandardCharsets.UTF_8));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "saveAnrHistory, done", null);
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "saveAnrLocal failed, msg = " + th6.getMessage(), null);
                    }
                }
            }));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "saveAnrLocal failed, msg = " + th6.getMessage(), null);
        }
    }

    public static void d() {
        try {
            x3.a(new p3$$a(new q3$$l()));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "deleteAnrHistory failed, msg = " + th6.getMessage(), null);
        }
    }

    public static c70.s3 e(boolean z16) {
        c70.s3 s3VarH = null;
        if (z16) {
            return null;
        }
        try {
            s3VarH = com.tencent.mm.plugin.performance.watchdogs.b0.A.h(true, 4);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th6, "Fail to dump memory info.", new Object[0]);
        }
        if (s3VarH != null) {
            if (f51121b == 3700000) {
                try {
                    f51121b = pg.a.d(iw1.d0.clicfg_high_vmsize_threshold, 3700000L);
                } catch (Throwable unused) {
                    f51121b = 3700000L;
                }
            }
            MMCrashReportContents.f50593d0.e(Integer.valueOf(((long) s3VarH.f19884e) < f51121b ? 0 : 1));
            MMCrashReportContents.f50595e0.e(String.valueOf(s3VarH));
            d4 d4Var = MMCrashReportContents.f50607k0;
            StringBuilder sb6 = new StringBuilder("\n");
            StringBuilder sb7 = new StringBuilder();
            ArrayList arrayList = (ArrayList) s3VarH.D;
            if (!arrayList.isEmpty()) {
                sb7.append("| Top 20 mapped memory region sizes:\n");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = TextUtils.isEmpty((CharSequence) entry.getKey()) ? "!no-name!" : "'" + ((String) entry.getKey()) + "'";
                    sb7.append("|   name: ");
                    sb7.append(str);
                    sb7.append(", size: ");
                    sb7.append(entry.getValue());
                    sb7.append(" bytes\n");
                }
            }
            sb6.append(sb7.toString());
            d4Var.e(sb6.toString());
            c3 c3Var = MMBugReportContents.f50581j.f50664v;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Pair("VmSize", Integer.valueOf(s3VarH.f19884e)));
            arrayList2.add(new Pair("TotalMem", Long.valueOf(s3VarH.f19903x.totalMem)));
            arrayList2.add(new Pair("AvailMem", Long.valueOf(s3VarH.f19903x.availMem)));
            arrayList2.add(new Pair("Pss", Integer.valueOf(s3VarH.A * 1024)));
            arrayList2.add(new Pair("oom_adj", Integer.valueOf(s3VarH.f19879J)));
            arrayList2.add(new Pair("oom_score_adj", Integer.valueOf(s3VarH.K)));
            arrayList2.add(new Pair("System", "LowMemory = " + s3VarH.f19903x.lowMemory + ", Threshold = " + ((s3VarH.f19903x.threshold / 1024) / 1024) + "MB"));
            arrayList2.add(new Pair("Dalvik", "MemClass = " + s3VarH.f19898s + "MB, MemLargeClass = " + s3VarH.f19899t + "MB, UsedMemory = " + ((s3VarH.f19895p / 1024) / 1024) + "MB, RecycledMemory = " + ((s3VarH.f19896q / 1024) / 1024) + "MB, MaxMemory = " + ((s3VarH.f19897r / 1024) / 1024) + "MB"));
            StringBuilder sb8 = new StringBuilder("HeapSize = ");
            sb8.append((s3VarH.f19892m / 1024) / 1024);
            sb8.append("MB, AllocatedSize = ");
            sb8.append((s3VarH.f19893n / 1024) / 1024);
            sb8.append("MB, RecycledSize = ");
            sb8.append((s3VarH.f19894o / 1024) / 1024);
            sb8.append("MB");
            arrayList2.add(new Pair("Native", sb8.toString()));
            arrayList2.add(new Pair("Stats", s3VarH.f19882c));
            arrayList2.add(new Pair("AMSStats", s3VarH.f19883d));
            arrayList2.add(new Pair("FgService", Arrays.toString(((ArrayList) s3VarH.f19889j).toArray())));
            if (s3VarH.C != null) {
                ArrayList arrayList3 = new ArrayList();
                for (c70.s3 s3Var : s3VarH.C) {
                    arrayList3.add(String.format("%s(%s), Pss = %sMB", s3Var.f19881b, Integer.valueOf(s3Var.f19880a), Integer.valueOf(s3Var.f19904y / 1024)));
                }
                int i16 = s3VarH.B;
                if (i16 != 0) {
                    arrayList3.add(String.format("IsolatedXWeb(?), Pss = %sMB", Integer.valueOf(i16 / 1024)));
                }
                arrayList2.add(new Pair("Processes", arrayList3));
            }
            arrayList2.add(new Pair("TPCount", Integer.valueOf(s3VarH.L)));
            arrayList2.add(new Pair("FlutterEngineCount", Integer.valueOf(s3VarH.M)));
            if (s3VarH.M > 0) {
                arrayList2.add(new Pair("FlutterBiz", s3VarH.N.toString()));
            }
            arrayList2.add(new Pair("LiteAppEngineCount", Integer.valueOf(s3VarH.M)));
            if (s3VarH.O > 0) {
                arrayList2.add(new Pair(WxaLiteAppInfo.KEY_LITE_APP_ID, s3VarH.P.toString()));
            }
            arrayList2.add(new Pair("Cost", s3VarH.f19900u + "ms"));
            c3Var.e(arrayList2);
        }
        return s3VarH;
    }

    public static String f() {
        String str = (String) MMBugReportContents.f50582k.f50787p.c(false);
        return str != null ? str.replace(',', ';') : "";
    }

    public static void g() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "handleExitInfo not in main thread, return", null);
            return;
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 30) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "unsupported system version %s, return", Integer.valueOf(i16));
            return;
        }
        x3.f51253a.schedule(new p3$$a(new t3()), 2000L, TimeUnit.MILLISECONDS);
    }

    public static void h(boolean z16) {
        if (z16) {
            x3.a(new p3$$a(new q3$$h0()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c3 A[Catch: all -> 0x0187, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0187, blocks: (B:114:0x00ac, B:122:0x00c3, B:128:0x00d6, B:130:0x00eb, B:132:0x00f1, B:134:0x00f7, B:135:0x00fb, B:137:0x0105, B:139:0x0116, B:140:0x0128, B:142:0x013b, B:143:0x0143, B:145:0x015b, B:147:0x0168, B:146:0x0163, B:148:0x017a), top: B:166:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00eb A[Catch: all -> 0x0187, TryCatch #3 {all -> 0x0187, blocks: (B:114:0x00ac, B:122:0x00c3, B:128:0x00d6, B:130:0x00eb, B:132:0x00f1, B:134:0x00f7, B:135:0x00fb, B:137:0x0105, B:139:0x0116, B:140:0x0128, B:142:0x013b, B:143:0x0143, B:145:0x015b, B:147:0x0168, B:146:0x0163, B:148:0x017a), top: B:166:0x00ac }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(java.lang.String r17, int r18, boolean r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.q3.i(java.lang.String, int, boolean, boolean, boolean):void");
    }

    public static void j(String str, Throwable th6, boolean z16) {
        String string;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "crash happened from java, msg content size: %s", Integer.valueOf(str.length()));
            if (z16 || !((th6 instanceof ServiceDefException) || (th6.getCause() instanceof ServiceDefException))) {
                string = str;
            } else {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th6.printStackTrace(printWriter);
                printWriter.close();
                string = stringWriter.toString();
            }
            c70.s3 s3VarE = e(z16);
            if (o3.f50979d) {
                MMBugReportContents.f50576e.e(MMBugReportContents.f50572a);
                MMBugReportContents.f50577f.e(Boolean.valueOf(z16));
                f3 f3Var = MMBugReportContents.f50583l;
                f3Var.f50744q.e(string);
                f3Var.f50741n.e(m0.a(string));
                if (!z16) {
                    h3 h3Var = MMBugReportContents.f50584m;
                    h3Var.f50833k.e(Xlog.getRecentLogs());
                    c3 c3Var = h3Var.f50834l;
                    la5.b bVar = la5.b.f297050c;
                    ((la5.a) bVar.f297052b).run();
                    c3Var.e((String[]) ((ArrayList) bVar.f297051a).toArray(new String[0]));
                }
                i(MMBugReportContents.a(true, z16), 0, false, true, true);
            } else {
                i(MMCrashReportContents.b("", string, true, false), 0, false, true, false);
                if (!z16) {
                    la5.b.f297050c.a();
                }
            }
            h(!z16);
            if (z16) {
                return;
            }
            try {
                if (th6 instanceof OutOfMemoryError) {
                    iw1.d0 d0Var = iw1.d0.clicfg_dump_hprof_when_oom_occurred;
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    if (pg.a.g(d0Var, lf.f366630k || vs4.c.a())) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "is OOM, dump hprof", null);
                        MemoryUtil.h(ei.k.f221376e.f("OOM", true).getAbsolutePath(), 60L);
                        if (s3VarE != null) {
                            yh.k0.f436737a.a(new yh.j0(201, null, 0, 0, s3VarE.f19895p - s3VarE.f19896q, 0L, 0L, 0, null, 0, null, 0, null, 0L, 0L, 0L, null, yh.l0.b(v4.f51223a.a(com.tencent.matrix.lifecycle.owners.f0.f34155x.f())), 0, 0, 0, 0, 0, 0L, null, null, null, 0, 0, null, null, 0, 0, -131090, 1, null));
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "hprof dumped when OOM", null);
                    }
                }
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th7, "proctection: OOM dump logic error", new Object[0]);
            }
        } catch (Throwable th8) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th8, "Failed reporting java crash.", new Object[0]);
            throw th8;
        }
    }

    public static void k(po.f fVar, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "crash happened from jni", null);
        int i16 = fVar.f329104a;
        String str = fVar.f329105b;
        try {
            e(z16);
            MMBugReportContents.f50575d = fVar.f329107d;
            if (o3.f50979d) {
                MMBugReportContents.f50576e.e(MMBugReportContents.f50573b);
                MMBugReportContents.f50577f.e(Boolean.valueOf(z16));
                f3 f3Var = MMBugReportContents.f50583l;
                f3Var.f50742o.e(Integer.valueOf(i16));
                f3Var.f50743p.e(str);
                if (!z16) {
                    h3 h3Var = MMBugReportContents.f50584m;
                    h3Var.f50833k.e(Xlog.getRecentLogs());
                    c3 c3Var = h3Var.f50834l;
                    la5.b bVar = la5.b.f297050c;
                    ((la5.a) bVar.f297052b).run();
                    c3Var.e((String[]) ((ArrayList) bVar.f297051a).toArray(new String[0]));
                }
                i(MMBugReportContents.a(true, z16), 0, true, !z16, true);
            } else {
                String str2 = str + fVar.f329106c;
                StringBuilder sb6 = new StringBuilder(1024);
                sb6.append("#[jni_crash]sig=");
                sb6.append(i16);
                sb6.append("\n#crash.previous=");
                sb6.append(z16);
                sb6.append("\n#crash.provider=NativeCrash\n");
                sb6.append(MMCrashReportContents.b("", str2, false, z16));
                i(sb6.toString(), 32768, true, !z16, false);
                if (!z16) {
                    try {
                        la5.b.f297050c.a();
                    } catch (Throwable unused) {
                    }
                }
            }
            h(!z16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th6, "Failed reporting native crash.", new Object[0]);
        }
    }

    @Override // vs4.d
    public void a(String str, String str2, boolean z16, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "crash happened from flutter", null);
        e(false);
        if (!o3.f50979d) {
            i(MMCrashReportContents.b(str, "Flutter\n\tErrorMsg=" + str3 + "\n" + str4 + "\nkillSelf" + z16, true, false), 0, false, true, false);
            return;
        }
        MMBugReportContents.f50576e.e("flutter_crash");
        f3 f3Var = MMBugReportContents.f50583l;
        f3Var.f50745r.e(str);
        f3Var.f50746s.e(str2);
        f3Var.f50747t.e(Boolean.valueOf(z16));
        f3Var.f50748u.e(str3);
        f3Var.f50749v.e(str4);
        i(MMBugReportContents.a(true, false), 0, false, true, true);
    }

    @Override // vs4.d
    public void b(String str, String str2) {
        if (bv4.n0.c(e73.f.class) != null) {
            Intent intent = new Intent();
            intent.setAction("custom_exception");
            l8 l8Var = l8.f314322c;
            String strA = l8Var.a("login_weixin_username", "");
            if (x8.K0(strA)) {
                strA = l8Var.a("login_user_name", "never_login_crash");
            }
            intent.putExtra("userName", strA);
            intent.putExtra("tag", str2);
            intent.putExtra("exceptionMsg", str);
            ((SubCoreSandBox) ((e73.f) bv4.n0.c(e73.f.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
        }
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.autogen.mmdata.rpt.WAQuotaControlReportStruct;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class h3 implements com.tencent.mm.plugin.appbrand.appstorage.w1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f76297a;

    /* renamed from: b, reason: collision with root package name */
    public final String f76298b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f76299c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f76300d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f76301e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f76302f;

    public h3(String appid) {
        kotlin.jvm.internal.o.g(appid, "appid");
        this.f76297a = appid;
        this.f76298b = "MicroMsg.WxaStorageSpaceStatisticsService[mountTest]";
        this.f76299c = new LinkedHashMap();
        this.f76300d = new LinkedHashMap();
        this.f76301e = new Object();
    }

    public final String a(String str) {
        Object next;
        Iterator it = ((LinkedHashMap) this.f76300d).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (wk5.i0.w(str, (String) next, false)) {
                break;
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = k(str2, str) ? str2 : "";
        if (this.f76302f) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f76298b, "[findMatchMonitorDir] dirPath:" + str3 + "  filePath:" + str + ' ', null);
        }
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long b(com.tencent.mm.vfs.r6 r11, com.tencent.mm.plugin.appbrand.appstorage.j1 r12) {
        /*
            r10 = this;
            if (r11 != 0) goto L5
            r11 = -1
            return r11
        L5:
            com.tencent.mm.vfs.r6[] r11 = r11.E()
            r0 = 0
            if (r11 != 0) goto Le
            return r0
        Le:
            int r2 = r11.length
            r3 = 0
            r5 = r0
            r4 = r3
        L12:
            if (r4 >= r2) goto L41
            r7 = r11[r4]
            boolean r8 = r7.x()
            if (r8 == 0) goto L39
            if (r12 == 0) goto L2f
            java.lang.String r8 = r7.o()
            java.lang.String r9 = "getAbsolutePath(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            boolean r8 = r12.accept(r8)
            if (r8 != 0) goto L2f
            r8 = 1
            goto L30
        L2f:
            r8 = r3
        L30:
            if (r8 != 0) goto L37
            long r7 = r7.z()
            goto L3d
        L37:
            r7 = r0
            goto L3d
        L39:
            long r7 = r10.b(r7, r12)
        L3d:
            long r5 = r5 + r7
            int r4 = r4 + 1
            goto L12
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.file.h3.b(com.tencent.mm.vfs.r6, com.tencent.mm.plugin.appbrand.appstorage.j1):long");
    }

    public long c(String dirPath, String filePath) {
        kotlin.jvm.internal.o.g(dirPath, "dirPath");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        synchronized (this.f76301e) {
            if (!k(dirPath, filePath)) {
                return -1L;
            }
            return e(dirPath, filePath);
        }
    }

    public final com.tencent.mm.plugin.appbrand.appstorage.j1 d(String str, String str2) {
        List<com.tencent.mm.plugin.appbrand.appstorage.j1> list = (List) ((LinkedHashMap) this.f76300d).get(str);
        if (list == null) {
            return null;
        }
        for (com.tencent.mm.plugin.appbrand.appstorage.j1 j1Var : list) {
            if (j1Var.accept(str2)) {
                return j1Var;
            }
        }
        return null;
    }

    public final long e(String str, String str2) {
        String strI = i(str, d(str, str2));
        Map map = this.f76299c;
        Long l16 = (Long) ((LinkedHashMap) map).get(strI);
        long jLongValue = l16 != null ? l16.longValue() : -1L;
        if (jLongValue != Long.MIN_VALUE) {
            return jLongValue;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = b(new r6(z7.a(str)), d(str, str2));
        map.put(strI, Long.valueOf(jB));
        com.tencent.mm.sdk.platformtools.m2.j(this.f76298b, "[getSpaceSize] invalid storage space, get size recursively.  size[" + jB + "]  cost[" + (System.currentTimeMillis() - jCurrentTimeMillis) + ']', null);
        return jB;
    }

    public void f(String dirPath, long j16, String op5) {
        kotlin.jvm.internal.o.g(dirPath, "dirPath");
        kotlin.jvm.internal.o.g(op5, "op");
        h(a(dirPath), dirPath, j16, op5);
    }

    public void g(String filePath, long j16, String op5) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(op5, "op");
        h(a(filePath), filePath, j16, op5);
    }

    public void h(String monitorDirPath, String filePath, long j16, String op5) {
        Object obj;
        kotlin.jvm.internal.o.g(monitorDirPath, "monitorDirPath");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(op5, "op");
        if (j16 == 0) {
            return;
        }
        System.currentTimeMillis();
        Object obj2 = this.f76301e;
        synchronized (obj2) {
            try {
                if (!(monitorDirPath.length() == 0) && k(monitorDirPath, filePath)) {
                    String strI = i(monitorDirPath, d(monitorDirPath, filePath));
                    long jE = e(monitorDirPath, filePath) + j16;
                    com.tencent.mm.plugin.appbrand.appstorage.j1 j1VarD = d(monitorDirPath, filePath);
                    String strI2 = i(monitorDirPath, j1VarD);
                    Map map = this.f76299c;
                    Long l16 = (Long) ((LinkedHashMap) map).get(strI2);
                    if (l16 == null || l16.longValue() != jE) {
                        map.put(strI2, Long.valueOf(jE));
                        if (j1VarD != null) {
                            g.f76284a.c(this.f76297a, j1VarD.key(), jE, false);
                        }
                    }
                    if (this.f76302f) {
                        long jB = b(new r6(z7.a(monitorDirPath)), d(monitorDirPath, filePath));
                        long jE2 = e(monitorDirPath, filePath);
                        if (jE2 == jB) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f76298b, "[handleFileChanged] \nkey:" + strI + " \nsizeDiff:" + j16 + "  newDirSize:" + jE2 + "  dirSizeByRecursively:" + jB + " checkOk:TRUE \ndirPath:" + monitorDirPath + "  \nfilePath:" + filePath + " \nop:" + op5, null);
                            obj = obj2;
                        } else {
                            String appId = this.f76297a;
                            kotlin.jvm.internal.o.g(appId, "appId");
                            WAQuotaControlReportStruct wAQuotaControlReportStruct = new WAQuotaControlReportStruct();
                            wAQuotaControlReportStruct.f59124d = wAQuotaControlReportStruct.b("appid", appId, true);
                            obj = obj2;
                            try {
                                wAQuotaControlReportStruct.f59125e = 0;
                                wAQuotaControlReportStruct.f59126f = jE2;
                                wAQuotaControlReportStruct.f59127g = jB;
                                wAQuotaControlReportStruct.f59128h = wAQuotaControlReportStruct.b(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, filePath, true);
                                wAQuotaControlReportStruct.f59129i = wAQuotaControlReportStruct.b("fileOp", op5, true);
                                wAQuotaControlReportStruct.f59130j = j16;
                                wAQuotaControlReportStruct.k();
                                com.tencent.mm.sdk.platformtools.m2.s(this.f76298b, "[handleFileChanged] \nkey:" + strI + " \nsizeDiff:" + j16 + "  newDirSize:" + jE2 + "  dirSizeByRecursively:" + jB + " checkOk:FALSE \ndirPath:" + monitorDirPath + "  \nfilePath:" + filePath + " \nop:" + op5, null);
                            } catch (Throwable th6) {
                                th = th6;
                                throw th;
                            }
                        }
                    } else {
                        obj = obj2;
                    }
                    System.currentTimeMillis();
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = obj2;
            }
        }
    }

    public final String i(String str, com.tencent.mm.plugin.appbrand.appstorage.j1 j1Var) {
        String str2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        if ((j1Var != null ? j1Var.key() : null) == null) {
            str2 = "";
        } else {
            str2 = "#" + j1Var.key();
        }
        sb6.append(str2);
        return sb6.toString();
    }

    public boolean j(String dirPath, com.tencent.mm.plugin.appbrand.appstorage.j1 filePattern, long j16) {
        kotlin.jvm.internal.o.g(dirPath, "dirPath");
        kotlin.jvm.internal.o.g(filePattern, "filePattern");
        synchronized (this.f76301e) {
            String strI = i(dirPath, filePattern);
            if (this.f76299c.containsKey(strI)) {
                return false;
            }
            this.f76299c.put(strI, Long.valueOf(j16));
            if (((List) ((LinkedHashMap) this.f76300d).get(dirPath)) == null) {
                this.f76300d.put(dirPath, new ArrayList());
            }
            List list = (List) ((LinkedHashMap) this.f76300d).get(dirPath);
            if (list != null) {
                list.add(filePattern);
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f76298b, "register id=" + strI + " currentSize=" + j16, null);
            return true;
        }
    }

    public final boolean k(String str, String str2) {
        Map map = this.f76300d;
        if (!map.containsKey(str)) {
            return false;
        }
        List list = (List) ((LinkedHashMap) map).get(str);
        if ((list != null ? list.size() : 0) == 0) {
            return true;
        }
        List list2 = (List) ((LinkedHashMap) map).get(str);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((com.tencent.mm.plugin.appbrand.appstorage.j1) it.next()).accept(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}

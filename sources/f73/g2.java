package f73;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Debug;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import com.tencent.mm.plugin.report.kvdata.SDStatusInfo;
import com.tencent.mm.plugin.report.kvdata.SubDirInfo;
import com.tencent.mm.plugin.report.kvdata.WeChatSDInfo;
import com.tencent.mm.plugin.report.kvdata.log_14375;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q7;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;

@cv4.b
/* loaded from: classes11.dex */
public class g2 extends bv4.w {
    public static final long C = System.currentTimeMillis();
    public static final /* synthetic */ int D = 0;

    /* renamed from: r */
    public BroadcastReceiver f226414r;

    /* renamed from: v */
    public de5.b f226418v;

    /* renamed from: w */
    public c1 f226419w;

    /* renamed from: d */
    public final long f226403d = 4096;

    /* renamed from: e */
    public final long f226404e = 30;

    /* renamed from: f */
    public final long f226405f = 1536;

    /* renamed from: g */
    public final long f226406g = 300000;

    /* renamed from: h */
    public final long f226407h = 1000;

    /* renamed from: i */
    public final long f226408i = 25000;

    /* renamed from: m */
    public final long f226409m = 200;

    /* renamed from: n */
    public final long f226410n = 256;

    /* renamed from: o */
    public final long f226411o = 1440;

    /* renamed from: p */
    public long f226412p = 1;

    /* renamed from: q */
    public final long f226413q = 1440;

    /* renamed from: s */
    public boolean f226415s = false;

    /* renamed from: t */
    public boolean f226416t = true;

    /* renamed from: u */
    public long f226417u = 0;

    /* renamed from: x */
    public long f226420x = 0;

    /* renamed from: y */
    public final de5.b f226421y = new v1(this);

    /* renamed from: z */
    public final de5.b f226422z = new w1(this);
    public final e4 A = new e4(rg0.j1.e().a(), (d4) new y1(this), true);
    public final e4 B = new e4(rg0.j1.e().a(), (d4) new a2(this), true);

    public static void aa(g2 g2Var, c1 c1Var) throws IllegalAccessException, IllegalArgumentException {
        long j16;
        int iRound;
        boolean z16;
        long j17;
        String str;
        String str2;
        String str3;
        int iRound2;
        long j18;
        long j19;
        long j26;
        long j27;
        long j28;
        log_14375 log_14375Var;
        Integer num;
        g2Var.getClass();
        log_14375 log_14375Var2 = new log_14375();
        Integer num2 = 2;
        log_14375Var2.type_ = 2;
        SDStatusInfo sDStatusInfo = new SDStatusInfo();
        log_14375Var2.sdStatusInfo_ = sDStatusInfo;
        e1 e1Var = new e1("total/temp/acc/");
        Iterator it = c1Var.f226373i.iterator();
        while (it.hasNext()) {
            e1 e1Var2 = (e1) it.next();
            e1Var.f226390b += e1Var2.f226390b;
            e1Var.f226391c += e1Var2.f226391c;
            e1Var.f226392d += e1Var2.f226392d;
            e1Var.f226393e += e1Var2.f226393e;
        }
        ArrayList arrayList = c1Var.f226373i;
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv doReportSDInfo total tempAccDirResult[%d][%s]", Integer.valueOf(arrayList.size()), e1Var);
        ArrayList arrayList2 = c1Var.f226372h;
        Collections.sort(arrayList2, new f2(g2Var));
        HashMap map = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            d1 d1Var = (d1) it5.next();
            if (d1Var == null) {
                log_14375Var = log_14375Var2;
                num = num2;
            } else {
                int i16 = d1Var.f226379b;
                if (i16 > 200) {
                    arrayList3.add(d1Var);
                } else {
                    d1 d1Var2 = (d1) map.get(Integer.valueOf(i16));
                    if (d1Var2 == null) {
                        map.put(Integer.valueOf(i16), d1Var);
                    } else {
                        log_14375Var = log_14375Var2;
                        num = num2;
                        d1Var2.f226382e += d1Var.f226382e;
                        StringBuffer stringBuffer = new StringBuffer(d1Var2.f226378a);
                        stringBuffer.append(", ");
                        stringBuffer.append(d1Var.f226378a);
                        d1Var2.f226378a = stringBuffer.toString();
                    }
                }
                log_14375Var = log_14375Var2;
                num = num2;
            }
            log_14375Var2 = log_14375Var;
            num2 = num;
        }
        log_14375 log_14375Var3 = log_14375Var2;
        Integer num3 = num2;
        for (d1 d1Var3 : map.values()) {
            if (d1Var3 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.g(13778, false, false, true, 6, Integer.valueOf(d1Var3.f226379b), Long.valueOf(d1Var3.f226382e), d1Var3.f226378a);
            }
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            d1 d1Var4 = (d1) it6.next();
            if (d1Var4 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.g(13778, false, false, true, 6, Integer.valueOf(d1Var4.f226379b), Long.valueOf(d1Var4.f226382e), d1Var4.f226378a);
            }
        }
        String str4 = c1Var.f226368d + ":" + c1Var.f226366b + ":" + c1Var.f226367c + ":" + c1Var.f226369e + ":" + arrayList2.size() + ":" + c1Var.f226370f + ":" + c1Var.f226371g + "|" + arrayList.size() + ":" + e1Var.f226392d + ":" + e1Var.f226390b + ":" + e1Var.f226391c + ":" + e1Var.f226393e;
        WeChatSDInfo weChatSDInfo = new WeChatSDInfo();
        sDStatusInfo.weChatSDInfo_ = weChatSDInfo;
        weChatSDInfo.totalSize_ = c1Var.f226368d;
        weChatSDInfo.fileCount_ = c1Var.f226367c;
        weChatSDInfo.fileLenInvalidCount_ = c1Var.f226369e;
        weChatSDInfo.subDirResultsSize_ = arrayList2.size();
        weChatSDInfo.totalTime_ = c1Var.f226370f;
        weChatSDInfo.depth_ = c1Var.f226371g;
        weChatSDInfo.tempAccTotalSize_ = e1Var.f226392d;
        weChatSDInfo.tempAccDirResultsSize_ = arrayList.size();
        weChatSDInfo.tempAccDirCount_ = e1Var.f226390b;
        weChatSDInfo.tempAccFileCount_ = e1Var.f226391c;
        weChatSDInfo.tempAccFileLenInvalidCount_ = e1Var.f226393e;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.g(13778, false, false, true, 6, 1000, Long.valueOf(weChatSDInfo.totalSize_));
        long j29 = (weChatSDInfo.totalSize_ / 1024) / 1024;
        if (j29 <= 512) {
            g0Var.idkeyStat(1035L, 1L, 1L, false);
        } else if (j29 <= 1024) {
            g0Var.idkeyStat(1035L, 2L, 1L, false);
        } else if (j29 <= 2048) {
            g0Var.idkeyStat(1035L, 3L, 1L, false);
        } else if (j29 <= 4096) {
            g0Var.idkeyStat(1035L, 4L, 1L, false);
        } else if (j29 <= 8192) {
            g0Var.idkeyStat(1035L, 5L, 1L, false);
        } else if (j29 <= 16384) {
            g0Var.idkeyStat(1035L, 6L, 1L, false);
        } else if (j29 <= 32768) {
            g0Var.idkeyStat(1035L, 7L, 1L, false);
        } else {
            g0Var.idkeyStat(1035L, 8L, 1L, false);
        }
        g0Var.idkeyStat(1035L, 100L, j29, false);
        LinkedList<SubDirInfo> linkedList = new LinkedList<>();
        weChatSDInfo.subDirList_ = linkedList;
        Iterator it7 = arrayList2.iterator();
        String str5 = str4;
        while (it7.hasNext()) {
            d1 d1Var5 = (d1) it7.next();
            str5 = str5 + "|" + d1Var5.f226379b + ":" + d1Var5.f226382e + ":" + d1Var5.f226380c + ":" + d1Var5.f226381d + ":" + d1Var5.f226383f;
            SubDirInfo subDirInfo = new SubDirInfo();
            linkedList.add(subDirInfo);
            int i17 = d1Var5.f226379b;
            subDirInfo.tag_ = i17;
            subDirInfo.totalSize_ = d1Var5.f226382e;
            subDirInfo.dirCount_ = d1Var5.f226380c;
            long j36 = d1Var5.f226381d;
            subDirInfo.fileCount_ = j36;
            LinkedList<SubDirInfo> linkedList2 = linkedList;
            Iterator it8 = it7;
            subDirInfo.fileLenInvalidCount = d1Var5.f226383f;
            if (i17 == 6 && j36 > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(857L, 16L, 1L);
            }
            linkedList = linkedList2;
            it7 = it8;
        }
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv doReportSDInfo wechatResult[%d][%s]", Integer.valueOf(str5.length()), str5);
        String path = eo.m.b().getPath();
        boolean zC = q7.c();
        String strA = q7.a(vj0.b.Z());
        StatFs statFs = new StatFs(path);
        long blockSize = statFs.getBlockSize();
        long blockCount = statFs.getBlockCount();
        long availableBlocks = statFs.getAvailableBlocks();
        long j37 = blockSize * blockCount;
        long j38 = blockSize * availableBlocks;
        if (blockCount > 0) {
            j16 = availableBlocks;
            iRound = Math.round((availableBlocks * 100.0f) / blockCount);
        } else {
            j16 = availableBlocks;
            iRound = -1;
        }
        int i18 = iRound;
        boolean zEquals = vj0.b.Z().equals(path);
        if (zEquals) {
            z16 = zEquals;
            j17 = blockSize;
            str = strA;
            str2 = str5;
            str3 = path;
            iRound2 = i18;
            j18 = blockCount;
            j19 = j38;
            j26 = j37;
            j27 = j16;
            j28 = j17;
        } else {
            z16 = zEquals;
            StatFs statFs2 = new StatFs(vj0.b.Z());
            j17 = blockSize;
            long blockSize2 = statFs2.getBlockSize();
            str = strA;
            long blockCount2 = statFs2.getBlockCount();
            str2 = str5;
            str3 = path;
            long availableBlocks2 = statFs2.getAvailableBlocks();
            long j39 = blockSize2 * blockCount2;
            long j46 = blockSize2 * availableBlocks2;
            if (blockCount2 > 0) {
                j28 = blockSize2;
                j27 = availableBlocks2;
                j26 = j39;
                iRound2 = Math.round((availableBlocks2 * 100.0f) / blockCount2);
            } else {
                j28 = blockSize2;
                j27 = availableBlocks2;
                j26 = j39;
                iRound2 = i18;
            }
            j19 = j38;
            j38 = j46;
            j18 = blockCount2;
        }
        int iRound3 = Math.round((c1Var.f226368d * 100.0f) / j26);
        long j47 = j26;
        r4.G().y("storage_heavy_user_wechat_total_size", c1Var.f226368d);
        sDStatusInfo.weChatPer_ = iRound3;
        long j48 = c1Var.f226368d;
        long j49 = 1024 * g2Var.f226403d * 1024;
        long j56 = j16;
        long j57 = j18;
        boolean z17 = z16;
        long j58 = j38;
        long j59 = j28;
        long j66 = j17;
        int i19 = iRound2;
        String str6 = str;
        g2Var.Ca(1, j48, j49);
        sDStatusInfo.sizeHeavy_ = c1Var.f226368d > j49 ? 1 : 0;
        long j67 = iRound3;
        g2Var.Ca(2, j67, g2Var.f226404e);
        sDStatusInfo.ratioHeavy_ = j67 > g2Var.f226404e ? 1 : 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(iRound3);
        sb6.append(";");
        sb6.append(z17 ? 1 : 0);
        sb6.append(";");
        sb6.append(zC ? 1 : 0);
        sb6.append(";");
        sb6.append(j59);
        sb6.append(":");
        sb6.append(j57);
        sb6.append(":");
        long j68 = j27;
        sb6.append(j68);
        sb6.append(":");
        sb6.append(j47);
        sb6.append(":");
        sb6.append(j58);
        sb6.append(":");
        sb6.append(i19);
        sb6.append("|");
        sb6.append(j66);
        sb6.append(":");
        sb6.append(blockCount);
        sb6.append(":");
        sb6.append(j56);
        sb6.append(":");
        sb6.append(j37);
        sb6.append(":");
        long j69 = j19;
        sb6.append(j69);
        sb6.append(":");
        sb6.append(i18);
        sb6.append(";");
        sb6.append(str3);
        sb6.append(";");
        sb6.append(vj0.b.Z());
        sb6.append(";");
        sb6.append(str6);
        String string = sb6.toString();
        sDStatusInfo.sBlockSize_ = j59;
        sDStatusInfo.sBlockCount_ = j57;
        sDStatusInfo.sAvailableBlockCount_ = j68;
        sDStatusInfo.sTotalSize_ = j47;
        sDStatusInfo.sAvailableSize_ = j58;
        sDStatusInfo.sAvailablePer_ = i19;
        sDStatusInfo.eBlockSize_ = j66;
        sDStatusInfo.eBlockCount_ = blockCount;
        sDStatusInfo.eAvailableBlockCount_ = j56;
        sDStatusInfo.eTotalSize_ = j37;
        sDStatusInfo.eAvailableSize_ = j69;
        sDStatusInfo.eAvailablePer_ = i18;
        String str7 = str3;
        sDStatusInfo.ePath_ = str7;
        sDStatusInfo.root_ = vj0.b.Z();
        sDStatusInfo.fSystem_ = str6;
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.g(13778, false, false, true, num3, 3, str7);
        g0Var2.g(13778, false, false, true, num3, 4, vj0.b.Z());
        g0Var2.g(13778, false, false, true, num3, 5, Integer.valueOf(z17 ? 1 : 0));
        g0Var2.g(13778, false, false, true, num3, 6, Integer.valueOf(zC ? 1 : 0));
        g0Var2.g(13778, false, false, true, num3, 7, str6);
        g0Var2.g(13778, false, false, true, num3, 8, Long.valueOf(sDStatusInfo.sTotalSize_));
        g0Var2.g(13778, false, false, true, num3, 9, Long.valueOf(sDStatusInfo.sAvailableSize_));
        g0Var2.g(13778, false, false, true, num3, 10, Integer.valueOf(sDStatusInfo.sAvailablePer_));
        g0Var2.g(13778, false, false, true, 6, 1001, Integer.valueOf(iRound3));
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv doReportSDInfo phoneResult[%d][%s]", Integer.valueOf(string.length()), string);
        String str8 = str2 + ";" + string;
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv doReportSDInfo totalResult[%d][%s]", Integer.valueOf(str8.length()), str8);
        g0Var2.idkeyStat(418L, 5L, 1L, true);
        g0Var2.g(13778, false, false, true, num3, 1, str8);
        g0Var2.H(14375, log_14375Var3, false, false);
    }

    public static long da(g2 g2Var) {
        g2Var.getClass();
        rg0.j1.i();
        if (!rg0.j1.u().l()) {
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportVersion getOldestXlogDay failed as sdcard not available", null);
            return 0L;
        }
        r6 r6Var = new r6(vj0.b.h0());
        if (!r6Var.m() || !r6Var.w()) {
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportVersion getOldestXlogDay failed as path not exist", null);
            return 0L;
        }
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE == null || r6VarArrE.length == 0) {
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportVersion getOldestXlogDay failed as no files", null);
            return 0L;
        }
        Arrays.sort(r6VarArrE, new r1(g2Var));
        long jU = 0;
        for (r6 r6Var2 : r6VarArrE) {
            String name = r6Var2.getName();
            if (!x8.K0(name) && name.endsWith(".xlog")) {
                jU = x8.U(name.substring(name.length() - 13, name.length() - 5), 0L);
                if (jU > 0) {
                    break;
                }
            }
        }
        return jU;
    }

    public static void fa(g2 g2Var) {
        g2Var.getClass();
        if (rg0.j1.a()) {
            rg0.j1.i();
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_INSTALL_LAST_REPORT_TIME_LONG;
            long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 259200000 || jLongValue > jCurrentTimeMillis) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
                ((rd5.t0) rd5.t0.f344539d).h(new q1(g2Var), "reportVersion");
            }
        }
    }

    public static void ga(g2 g2Var) {
        Debug.MemoryInfo memoryInfo;
        g2Var.getClass();
        if (rg0.j1.a()) {
            rg0.j1.i();
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_MM_LVFETIME_REPORT_PID_INT;
            int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
            y2 y2Var2 = y2.USERINFO_MM_LVFETIME_REPORT_LIFETIME_LONG;
            long jLongValue = ((Long) r2VarD.m(y2Var2, 0L)).longValue();
            y2 y2Var3 = y2.USERINFO_MM_LVFETIME_REPORT_MEMORY_PSS_INT;
            int iIntValue2 = ((Integer) r2VarD.m(y2Var3, 0)).intValue();
            int iMyPid = Process.myPid();
            Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getProcessMemoryInfo(new int[]{iMyPid});
            int totalPss = (processMemoryInfo == null || processMemoryInfo.length <= 0 || (memoryInfo = processMemoryInfo[0]) == null) ? -1 : memoryInfo.getTotalPss();
            long j16 = C;
            if (iIntValue == 0) {
                r2VarD.x(y2Var, Integer.valueOf(iMyPid));
                r2VarD.x(y2Var2, Long.valueOf(System.currentTimeMillis() - j16));
                r2VarD.x(y2Var3, Integer.valueOf(totalPss > 0 ? totalPss : 0));
            } else if (iIntValue != iMyPid) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.g(13778, false, false, true, 5, 1, Long.valueOf(jLongValue));
                g0Var.g(13778, false, false, true, 5, 2, Integer.valueOf(iIntValue2));
                r2VarD.x(y2Var, Integer.valueOf(iMyPid));
                long jCurrentTimeMillis = System.currentTimeMillis() - j16;
                int i16 = totalPss > 0 ? totalPss : 0;
                r2VarD.x(y2Var2, Long.valueOf(jCurrentTimeMillis));
                r2VarD.x(y2Var3, Integer.valueOf(i16));
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv reportLifeTime lifeTime[%d -> %d]ms,  pss[%d -> %d], pid[%d -> %d]", Long.valueOf(jLongValue), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(iIntValue2), Integer.valueOf(i16), Integer.valueOf(iIntValue), Integer.valueOf(iMyPid));
            } else {
                r2VarD.x(y2Var2, Long.valueOf(System.currentTimeMillis() - j16));
                if (totalPss > iIntValue2) {
                    r2VarD.x(y2Var3, Integer.valueOf(totalPss));
                }
            }
            r2VarD.i(true);
            g2Var.A.c(180000L, 180000L);
        }
    }

    public static void ma(g2 g2Var) {
        g2Var.getClass();
        if (rg0.j1.b().m()) {
            rg0.j1.i();
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_REPORT_ECDH_AUTH_TIME_LONG;
            long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 86400000 || jLongValue > jCurrentTimeMillis) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis));
                ((rd5.t0) rd5.t0.f344539d).h(new u1(g2Var), "reportECDHAuth");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:376:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x091d A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x093f A[Catch: all -> 0x1233, TRY_LEAVE, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0951 A[Catch: JSONException -> 0x09c1, all -> 0x1233, TRY_LEAVE, TryCatch #0 {JSONException -> 0x09c1, blocks: (B:391:0x0945, B:392:0x094b, B:394:0x0951), top: B:493:0x0945, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x09e4 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0a6c A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0ad5 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0b3e A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0ba7 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0c10 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0c79 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0ce2 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0d49 A[Catch: all -> 0x1233, TRY_LEAVE, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0d5b A[Catch: JSONException -> 0x0dcd, all -> 0x1233, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0dcd, blocks: (B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b), top: B:507:0x0d4f, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0df7 A[Catch: all -> 0x1233, TRY_LEAVE, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0e09 A[Catch: JSONException -> 0x0e7b, all -> 0x1233, TRY_LEAVE, TryCatch #6 {JSONException -> 0x0e7b, blocks: (B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09), top: B:505:0x0dfd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0ea7 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0f10 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0f79 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0fe2 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x104b A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x10f2  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x113b A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x116e A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x11a0 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x11d2 A[Catch: all -> 0x1233, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x1205 A[Catch: all -> 0x1233, TRY_LEAVE, TryCatch #1 {, blocks: (B:260:0x001d, B:262:0x003a, B:266:0x005b, B:270:0x0127, B:276:0x013e, B:282:0x0155, B:288:0x016c, B:294:0x0183, B:300:0x01a2, B:302:0x01af, B:308:0x0260, B:314:0x028a, B:319:0x02b5, B:325:0x02e1, B:330:0x02ee, B:335:0x02fb, B:340:0x033d, B:348:0x0393, B:350:0x03ac, B:366:0x05b9, B:378:0x066b, B:382:0x08db, B:384:0x091d, B:386:0x0921, B:387:0x092f, B:389:0x093f, B:391:0x0945, B:392:0x094b, B:394:0x0951, B:398:0x09c3, B:401:0x09e4, B:402:0x0a5f, B:404:0x0a6c, B:405:0x0ac5, B:407:0x0ad5, B:408:0x0b2e, B:410:0x0b3e, B:411:0x0b97, B:413:0x0ba7, B:414:0x0c00, B:416:0x0c10, B:417:0x0c69, B:419:0x0c79, B:420:0x0cd2, B:422:0x0ce2, B:423:0x0d3b, B:425:0x0d49, B:427:0x0d4f, B:428:0x0d55, B:430:0x0d5b, B:434:0x0dcf, B:435:0x0de9, B:437:0x0df7, B:439:0x0dfd, B:440:0x0e03, B:442:0x0e09, B:446:0x0e7d, B:447:0x0e97, B:449:0x0ea7, B:450:0x0f00, B:452:0x0f10, B:453:0x0f69, B:455:0x0f79, B:456:0x0fd2, B:458:0x0fe2, B:459:0x103b, B:461:0x104b, B:462:0x10a6, B:472:0x1102, B:474:0x113b, B:477:0x116e, B:480:0x11a0, B:483:0x11d2, B:486:0x1205, B:375:0x064b, B:365:0x059c), top: B:495:0x001d, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0631 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void Ba() {
        /*
            Method dump skipped, instructions count: 4663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f73.g2.Ba():void");
    }

    public final synchronized void Ca(int i16, long j16, long j17) {
        y2 y2Var;
        boolean z16 = j16 > j17;
        long j18 = z16 ? this.f226420x | i16 : this.f226420x & (~i16);
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv resetHeavyUser type[%d] value[%d] limit[%d] heavy[%b] mHeavyUser[%d] newHeavyUser[%d] tid[%s]", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(z16), Long.valueOf(this.f226420x), Long.valueOf(j18), Long.valueOf(Thread.currentThread().getId()));
        long j19 = this.f226420x;
        if (j18 != j19) {
            if (j19 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, 1L, 1L, true);
            }
            if (j18 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, 2L, 1L, true);
            }
        }
        if (i16 == 1) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_SD_FILE_SIZE_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 3L : 4L, 1L, true);
        } else if (i16 == 2) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_SD_FILE_RATIO_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 5L : 6L, 1L, true);
        } else if (i16 == 4) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_SIZE_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 7L : 8L, 1L, true);
        } else if (i16 == 8) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_MESSAGE_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 9L : 10L, 1L, true);
        } else if (i16 == 16) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_CONVERSATION_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 11L : 12L, 1L, true);
        } else if (i16 == 32) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_CONTACT_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 13L : 14L, 1L, true);
        } else if (i16 == 64) {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_DB_CHATROOM_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 15L : 16L, 1L, true);
        } else if (i16 != 128) {
            y2Var = null;
        } else {
            y2Var = y2.USERINFO_HEAVY_USER_REPORT_TYPE_FAV_DB_SIZE_LONG;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(509L, z16 ? 19L : 20L, 1L, true);
        }
        this.f226420x = j18;
        com.tencent.mm.plugin.report.service.x.l(j18 != 0);
        ((rd5.t0) rd5.t0.f344539d).g(new t1(this, j18, y2Var, j16));
    }

    public final c1 Fa(r6 r6Var, c1 c1Var, d1 d1Var, e1 e1Var, Map map, boolean z16, int i16) {
        d1 d1Var2 = d1Var;
        e1 e1Var2 = e1Var;
        if (c1Var.f226374j) {
            m2.j("MicroMsg.SubCoreBaseMonitor", "summclean scanFile been canceled fileResult[%s], subDirResult[%s]", c1Var, d1Var);
            return c1Var;
        }
        int i17 = c1Var.f226371g;
        if (i17 < i16) {
            c1Var.f226371g = i17 + 1;
        }
        if (r6Var.w()) {
            String strO = r6Var.o();
            if (d1Var2 == null) {
                if (map == null || map.size() <= 0 || map.get(strO) == null) {
                    if (vj0.b.D().equals(r6Var.q() + "/") && !ya(strO)) {
                        d1Var2 = Pattern.matches("[a-fA-F0-9]{32}temp[0-9]{13}", r6Var.getName()) ? new d1(strO, 202) : Pattern.matches("[a-fA-F0-9]{32}", r6Var.getName()) ? new d1(strO, 201) : new d1(strO, 203);
                    } else if (ya(r6Var.q())) {
                        d1Var2 = new d1(strO, 203);
                    }
                } else {
                    d1Var2 = new d1(strO, ((Integer) map.get(strO)).intValue());
                    map.remove(strO);
                }
                if (d1Var2 != null) {
                    c1Var.f226372h.add(d1Var2);
                }
            }
            d1 d1Var3 = d1Var2;
            c1Var.f226366b++;
            if (d1Var3 != null) {
                d1Var3.f226380c++;
            }
            if (e1Var2 != null) {
                e1Var2.f226390b++;
            }
            if (i16 > 15) {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv scanFile been stopped as depth[%d] over limit path[%s], fileResult[%s]", Integer.valueOf(i16), r6Var.o(), c1Var);
                return c1Var;
            }
            String[] strArrB = r6Var.B();
            if (strArrB == null) {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv scanFile dir is empty[%s] ret", r6Var.o());
                return c1Var;
            }
            if (z16) {
                int i18 = 0;
                for (int length = strArrB.length; i18 < length; length = length) {
                    String str = strArrB[i18];
                    if (!x8.K0(str) && Pattern.matches("[a-fA-F0-9]{32}temp[0-9]{13}", str)) {
                        e1 e1Var3 = new e1(r6Var.o() + "/" + str);
                        c1Var.f226373i.add(e1Var3);
                        e1Var2 = e1Var3;
                    }
                    Fa(new r6(r6Var.t() + "/" + str), c1Var, d1Var3, e1Var2, map, false, i16 + 1);
                    i18++;
                    strArrB = strArrB;
                }
            } else {
                for (String str2 : strArrB) {
                    Fa(new r6(r6Var.o() + "/" + str2), c1Var, d1Var3, e1Var, map, false, i16 + 1);
                }
            }
        } else {
            c1Var.f226367c++;
            if (d1Var2 != null) {
                d1Var2.f226381d++;
            }
            if (e1Var2 != null) {
                e1Var2.f226391c++;
            }
            if (!r6Var.m()) {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv scanFile file not exist[%s][%d] ret", r6Var.o(), Long.valueOf(c1Var.f226367c));
                return c1Var;
            }
            long jZ = r6Var.z();
            if (jZ <= 0 || jZ >= 2147483648L) {
                c1Var.f226369e++;
                if (d1Var2 != null) {
                    d1Var2.f226383f++;
                }
                if (e1Var2 != null) {
                    e1Var2.f226393e++;
                }
            } else {
                c1Var.f226368d += jZ;
                if (d1Var2 != null) {
                    d1Var2.f226382e += jZ;
                }
                if (e1Var2 != null) {
                    e1Var2.f226392d += jZ;
                }
            }
        }
        return c1Var;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        Long lValueOf = Long.valueOf(this.f226403d);
        Long lValueOf2 = Long.valueOf(this.f226404e);
        Long lValueOf3 = Long.valueOf(this.f226405f);
        Long lValueOf4 = Long.valueOf(this.f226410n);
        Long lValueOf5 = Long.valueOf(this.f226406g);
        Long lValueOf6 = Long.valueOf(this.f226407h);
        Long lValueOf7 = Long.valueOf(this.f226408i);
        Long lValueOf8 = Long.valueOf(this.f226409m);
        long j16 = this.f226411o;
        m2.j("MicroMsg.SubCoreBaseMonitor", "HeavyUserCfg sd[%d] sdr[%d] db[%d] fdbsize[%d] msg[%d] conv[%d] contact[%d] chatroom[%d] sditv[%d] sdwait[%d] dbitv[%d]", lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, lValueOf6, lValueOf7, lValueOf8, Long.valueOf(j16), Long.valueOf(this.f226412p), Long.valueOf(this.f226413q));
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().m(y2.USERINFO_HEAVY_USER_FLAG_LONG, 0L)).longValue();
        this.f226420x = jLongValue;
        vs4.c.f385910f = jLongValue;
        com.tencent.mm.plugin.report.service.x.l(jLongValue != 0);
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv onAccountPostReset heavyuser[%d]", Long.valueOf(this.f226420x));
        rg0.j1.i();
        this.f226417u = ((Long) rg0.j1.u().d().m(y2.USERINFO_WECHAT_FILE_SCAN_LAST_TIME_LONG, 0L)).longValue();
        Context context2 = a3.f181960a;
        Intent intentRegisterReceiver = context2.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.f226415s = intExtra == 2 || intExtra == 5;
        } else {
            this.f226415s = false;
        }
        this.f226416t = ((PowerManager) context2.getSystemService("power")).isScreenOn();
        this.f226414r = new d2(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        context2.registerReceiver(this.f226414r, intentFilter);
        Object[] objArr = new Object[6];
        objArr[0] = this.f226419w != null ? "enabled" : "disabled";
        objArr[1] = this.f226416t ? "" : " not";
        objArr[2] = this.f226415s ? "" : " not";
        objArr[3] = Long.valueOf(this.f226417u);
        objArr[4] = Long.valueOf(j16 * 60000);
        objArr[5] = Long.valueOf(this.f226412p * 60000);
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv registerReceiver auto scan %s. Device status:%s interactive,%s charging mLastAutoScanTime[%d], mAutoScanInterval[%d], mAutoScanWaitTime[%d].", objArr);
        this.A.d();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv onAccountRelease [%d]", Long.valueOf(C), Long.valueOf(System.currentTimeMillis()));
        BroadcastReceiver broadcastReceiver = this.f226414r;
        if (broadcastReceiver != null) {
            a3.f181960a.unregisterReceiver(broadcastReceiver);
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv unregisterReceiver mChargeAndInteractiveReceiver[%s]", this.f226414r);
            this.f226414r = null;
        }
        de5.b bVar = this.f226418v;
        if (bVar != null) {
            bVar.b();
            this.f226418v = null;
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv unregisterReceiver remove[%s]", this.f226419w);
        }
        c1 c1Var = this.f226419w;
        if (c1Var != null) {
            c1Var.f226374j = true;
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv unregisterReceiver canceled[%s]", c1Var);
            this.f226419w = null;
        }
    }

    public final boolean sa(HashMap map, Map map2, String str, int i16) {
        LinkedList linkedList = (LinkedList) map.get(str);
        if (linkedList == null) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            map2.put((String) it.next(), Integer.valueOf(i16));
        }
        return true;
    }

    public final boolean ya(String str) {
        rg0.j1.i();
        return rg0.j1.u().e().equals(str + "/");
    }
}

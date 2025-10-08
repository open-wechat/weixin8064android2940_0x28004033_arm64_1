package com.tencent.mm.vfs;

import android.os.Environment;
import android.os.StatFs;
import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class c1 implements v5 {

    /* renamed from: f, reason: collision with root package name */
    public static final int f199533f;

    /* renamed from: g, reason: collision with root package name */
    public static final Object f199534g;

    /* renamed from: h, reason: collision with root package name */
    public static Map f199535h;

    /* renamed from: i, reason: collision with root package name */
    public static Map f199536i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f199537j;

    /* renamed from: k, reason: collision with root package name */
    public static Set f199538k;

    /* renamed from: l, reason: collision with root package name */
    public static Set f199539l;

    /* renamed from: m, reason: collision with root package name */
    public static Set f199540m;

    /* renamed from: n, reason: collision with root package name */
    public static Set f199541n;

    /* renamed from: o, reason: collision with root package name */
    public static Set f199542o;

    /* renamed from: p, reason: collision with root package name */
    public static Set f199543p;

    /* renamed from: q, reason: collision with root package name */
    public static final Set f199544q;

    /* renamed from: r, reason: collision with root package name */
    public static final x2 f199545r;

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f199546s;

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f199547t;

    /* renamed from: a, reason: collision with root package name */
    public final String f199548a;

    /* renamed from: b, reason: collision with root package name */
    public final int f199549b;

    /* renamed from: c, reason: collision with root package name */
    public final int f199550c;

    /* renamed from: d, reason: collision with root package name */
    public final long f199551d;

    /* renamed from: e, reason: collision with root package name */
    public final long f199552e;

    static {
        long jNanoTime = System.nanoTime();
        Random random = new Random();
        random.setSeed(jNanoTime);
        f199533f = random.nextInt();
        f199534g = new Object();
        f199535h = new HashMap();
        f199537j = false;
        f199538k = new HashSet();
        f199539l = new HashSet();
        f199540m = new HashSet();
        f199541n = new HashSet();
        f199542o = new HashSet();
        f199543p = new HashSet();
        f199544q = new HashSet();
        f199545r = new t0();
        f199546s = Pattern.compile("[0-9a-f]{32}(?:temp[0-9]+)?");
        f199547t = new String[]{".auth_cache", "app_execdir", "app_font", "app_midaslib_0", "app_midaslib_1", "app_midasplugins", "app_qmsp", "app_sslcache", "app_tbs_common_share", "app_turingdfp", "app_turingfd", "app_turingsmi", "cert", "code_cache", "extqbar", "face_detect", "huaweiks", Mars.CerName_Ilink, "no_backup", "scan_goods", ShareConstants.PATCH_TEMP_DIRECTORY_NAME, "xweb_lock"};
    }

    public c1(String str, int i16, int i17, long j16, long j17) {
        this.f199548a = str;
        this.f199549b = i16;
        this.f199550c = i17;
        this.f199551d = j16;
        this.f199552e = j17;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x021d A[Catch: all -> 0x0416, TryCatch #3 {, blocks: (B:4:0x000d, B:5:0x0037, B:7:0x003d, B:9:0x00bf, B:17:0x00e6, B:24:0x00f4, B:26:0x0108, B:72:0x0219, B:74:0x021d, B:27:0x0118, B:29:0x0125, B:31:0x0133, B:33:0x0141, B:34:0x014a, B:36:0x0158, B:37:0x0161, B:39:0x016f, B:40:0x0178, B:42:0x0187, B:46:0x01a6, B:49:0x01bb, B:52:0x01cc, B:55:0x01d4, B:67:0x01ed, B:68:0x01f6, B:10:0x00c3, B:12:0x00ce, B:14:0x00d9, B:16:0x00e3, B:79:0x023f, B:80:0x0264, B:82:0x026a, B:84:0x027c, B:87:0x0286, B:90:0x0297), top: B:125:0x000d, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b() {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c1.b():void");
    }

    public static void c() {
        File file = new File(vj0.b.Y());
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.c(21388, "@TotalSpace-Data", 0, 0, file.getAbsolutePath(), Long.valueOf(file.getUsableSpace()), 0, 0, 0, Long.valueOf(file.getTotalSpace()), 0, 0, 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
        File file2 = new File(vj0.b.f0());
        fVar.c(21388, "@TotalSpace-SDCard", 0, 0, file2.getAbsolutePath(), Long.valueOf(file2.getUsableSpace()), 0, 0, 0, Long.valueOf(file2.getTotalSpace()), 0, 0, 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
    }

    public static void d() {
        long j16;
        boolean z16;
        Iterator it;
        boolean z17 = "1".equals(qy1.d.g().j("clicfg_diskspace_force_report", "0", true, true)) || j() || vs4.c.a();
        synchronized (f199534g) {
            Map map = f199535h;
            if (map == null) {
                return;
            }
            Iterator it5 = new HashMap(map).values().iterator();
            while (true) {
                j16 = 0;
                if (!it5.hasNext()) {
                    break;
                }
                a1 a1Var = (a1) it5.next();
                Iterator it6 = ((HashSet) f199544q).iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z16 = false;
                        break;
                    } else if (((b1) it6.next()).c(a1Var)) {
                        z16 = true;
                        break;
                    }
                }
                if (!z16) {
                    if (!z17 || a1Var.f199455e <= 0) {
                        it = it5;
                    } else {
                        it = it5;
                        ql3.f.INSTANCE.c(31184, a1Var.f199451a, Integer.valueOf(a1Var.f199452b), Integer.valueOf(a1Var.f199453c), a1Var.f199454d, Long.valueOf(a1Var.f199455e), Integer.valueOf(a1Var.f199456f), Integer.valueOf(a1Var.f199457g), Integer.valueOf(a1Var.f199458h), Long.valueOf(a1Var.f199459i), Long.valueOf(a1Var.f199460j), com.tencent.mm.sdk.platformtools.z.f182620e);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Daily KV > name: %s, type: %d, flags: %d, path: %s, totalSize: %d, fileCount: %d, dirCount: %d, maxDepth: %d, maxFileSize: %d, filesAge: %d", a1Var.f199451a, Integer.valueOf(a1Var.f199452b), Integer.valueOf(a1Var.f199453c), a1Var.f199454d, Long.valueOf(a1Var.f199455e), Integer.valueOf(a1Var.f199456f), Integer.valueOf(a1Var.f199457g), Integer.valueOf(a1Var.f199458h), Long.valueOf(a1Var.f199459i), Long.valueOf(a1Var.f199460j));
                    it5 = it;
                }
            }
            Iterator it7 = ((HashSet) f199544q).iterator();
            while (it7.hasNext()) {
                a1 a1VarB = ((b1) it7.next()).b();
                if (a1VarB != null) {
                    if (z17 && a1VarB.f199455e > j16) {
                        ql3.f.INSTANCE.c(31184, a1VarB.f199451a, Integer.valueOf(a1VarB.f199452b), Integer.valueOf(a1VarB.f199453c), a1VarB.f199454d, Long.valueOf(a1VarB.f199455e), Integer.valueOf(a1VarB.f199456f), Integer.valueOf(a1VarB.f199457g), Integer.valueOf(a1VarB.f199458h), Long.valueOf(a1VarB.f199459i), Long.valueOf(a1VarB.f199460j), com.tencent.mm.sdk.platformtools.z.f182620e);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "Daily KV > name: %s, type: %d, flags: %d, path: %s, totalSize: %d, fileCount: %d, dirCount: %d, maxDepth: %d, maxFileSize: %d, filesAge: %d", a1VarB.f199451a, Integer.valueOf(a1VarB.f199452b), Integer.valueOf(a1VarB.f199453c), a1VarB.f199454d, Long.valueOf(a1VarB.f199455e), Integer.valueOf(a1VarB.f199456f), Integer.valueOf(a1VarB.f199457g), Integer.valueOf(a1VarB.f199458h), Long.valueOf(a1VarB.f199459i), Long.valueOf(a1VarB.f199460j));
                }
                j16 = 0;
            }
        }
    }

    public static void e(t2 t2Var, String str, int i16, String[] strArr, Set set, boolean z16, boolean z17) {
        Map map;
        NativeFileSystem nativeFileSystem;
        Iterable<x1> list;
        String[] strArr2 = strArr;
        Map mapC = a3.f199467a.c();
        int length = strArr2.length;
        int i17 = 0;
        while (i17 < length) {
            String str2 = strArr2[i17];
            ArrayList arrayList = new ArrayList();
            try {
                nativeFileSystem = new NativeFileSystem(str2);
                list = nativeFileSystem.b(mapC).list("");
            } catch (Exception unused) {
            }
            if (list != null) {
                for (x1 x1Var : list) {
                    try {
                        boolean z18 = x1Var.f199922f;
                        String str3 = x1Var.f199918b;
                        if (z18) {
                            try {
                                if (!set.contains(str3)) {
                                    if (f199546s.matcher(str3).matches() == z16) {
                                        try {
                                            arrayList.add(str3);
                                        } catch (Exception unused2) {
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } catch (Exception unused3) {
                                map = mapC;
                                i17++;
                                strArr2 = strArr;
                                mapC = map;
                            }
                        }
                    } catch (Exception unused4) {
                    }
                }
                if (z17) {
                    arrayList.add("\u0000");
                }
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        String str4 = (String) it.next();
                        if (str4.indexOf(47) >= 0) {
                            arrayList2.add(str4);
                        }
                    }
                    StatisticsFileSystem statisticsFileSystem = new StatisticsFileSystem(nativeFileSystem, true, arrayList, arrayList2);
                    map = mapC;
                    try {
                        statisticsFileSystem.a(str + str2.replace('$', '#'), new c1(str2, i16, 0, 0L, 0L));
                        try {
                            t2Var.c(str + str2, statisticsFileSystem);
                        } catch (Exception unused5) {
                        }
                    } catch (Exception unused6) {
                    }
                    i17++;
                    strArr2 = strArr;
                    mapC = map;
                }
            }
            map = mapC;
            i17++;
            strArr2 = strArr;
            mapC = map;
        }
    }

    public static void f(int i16) {
        com.tencent.mm.storage.y2 y2Var;
        int i17;
        if (i16 == 1) {
            y2Var = com.tencent.mm.storage.y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_VOICE2_HIT_INT_SYNC;
            i17 = 0;
        } else if (i16 == 2) {
            y2Var = com.tencent.mm.storage.y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_VIDEO_HIT_INT_SYNC;
            i17 = 1;
        } else if (i16 == 3) {
            y2Var = com.tencent.mm.storage.y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_RECORD_HIT_INT_SYNC;
            i17 = 5;
        } else {
            if (i16 != 4) {
                return;
            }
            y2Var = com.tencent.mm.storage.y2.USERINFO_C2C_RESCUE_OTHER_ACCOUNT_ATTACHMENT_HIT_INT_SYNC;
            i17 = 6;
        }
        try {
            rg0.j1.u().d().x(y2Var, 1);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_C2C_OTHER_ACCOUNT_WRONG_MIGRANT_INT_SYNC, 1);
            ql3.f.INSTANCE.s(1912, i17);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("VFS.DiskFileStatistics", e16, "Cannot mark wrong migration", new Object[0]);
        }
    }

    public static void g(String str, a1 a1Var) {
        synchronized (f199534g) {
            Map map = f199536i;
            if (map == null) {
                map = f199535h;
            }
            map.put(str, a1Var);
        }
    }

    public static void h(String str, String str2, int i16) {
        boolean z16 = (i16 & 2048) != 0;
        boolean z17 = !z16 && (i16 & 4) == 0;
        boolean z18 = (i16 & 1) != 0;
        boolean z19 = (i16 & 2) != 0;
        synchronized (f199534g) {
            if (z18) {
                (z17 ? f199540m : f199539l).add(str2);
            }
            if (z19) {
                if (z17) {
                    f199541n.add(str2);
                    if (str != null) {
                        f199538k.add(str);
                    }
                } else if (z16 && str2.startsWith("files/")) {
                    f199543p.add(str2.substring(6));
                } else {
                    f199542o.add(str2);
                }
            }
        }
    }

    public static void i(b1 b1Var) {
        synchronized (f199534g) {
            ((HashSet) f199544q).add(b1Var);
        }
    }

    public static boolean j() {
        int iO = x8.O(qy1.d.g().j("clicfg_vfs_statistics_sampling_factor", String.valueOf(1024), false, false), 1024);
        return ((rg0.j1.b().h() ^ f199533f) ^ com.tencent.mm.sdk.platformtools.z.f182623h) % (iO != 0 ? iO : 1024) == 0;
    }

    public static void k(long j16, String str) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "reportPercentageHeavyUser, wechatTotalSize = " + j16 + ", info = " + str, null);
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long availableBytes = statFs.getAvailableBytes();
            long blockSizeLong = statFs.getBlockSizeLong() * statFs.getBlockCountLong();
            StatFs statFs2 = new StatFs(vj0.b.f0());
            long availableBytes2 = statFs2.getAvailableBytes();
            long blockSizeLong2 = statFs2.getBlockSizeLong() * statFs2.getBlockCountLong();
            int iRound = Math.round((j16 * 100.0f) / Math.max(blockSizeLong, blockSizeLong2));
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "reportPercentageHeavyUser, dataFreeSpace = " + availableBytes + ", sdcardFreeSpace = " + availableBytes2, null);
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "reportPercentageHeavyUser, dataTotalSpace = " + blockSizeLong + ", sdcardTotalSpace = " + blockSizeLong2, null);
            com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "reportPercentageHeavyUser, percentageData = " + iRound + ", percentageSdcard = " + iRound, null);
            com.tencent.mm.sdk.platformtools.r4.G().y("daily_storage_available_bytes", availableBytes);
            if (iRound > 50) {
                com.tencent.mm.sdk.platformtools.r4.G().x("extreme_storage_wechat_percentage", iRound);
            } else {
                com.tencent.mm.sdk.platformtools.r4.G().x("extreme_storage_wechat_percentage", -1);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VFS.DiskFileStatistics", "reportPercentageHeavyUser error : " + th6.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.vfs.v5
    public void a(String str, FileSystem fileSystem, int i16, Map map) {
        String str2 = (String) map.get("relPath");
        boolean zEquals = Boolean.TRUE.equals(map.get("recursive"));
        if (str2 == null) {
            return;
        }
        boolean zIsEmpty = str2.isEmpty();
        String str3 = this.f199548a;
        if (!zIsEmpty) {
            str3 = str3 + '/' + str2;
        } else if (!zEquals) {
            str3 = str3 + "/(root)";
        }
        g(str3 + '|' + str, new a1(str, this.f199549b, this.f199550c, str3, ((Long) map.get("totalSize")).longValue(), ((Integer) map.get("fileCount")).intValue(), ((Integer) map.get("dirCount")).intValue(), ((Integer) map.get("maxDepth")).intValue(), ((Long) map.get("maxFileSize")).longValue(), ((Long) map.get("averageAge")).longValue(), this.f199551d, this.f199552e));
    }
}

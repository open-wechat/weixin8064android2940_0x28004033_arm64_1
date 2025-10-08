package com.tencent.mm.plugin.sns.model;

import android.os.Looper;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.mv5;
import wq4.q84;

/* loaded from: classes4.dex */
public class m0 implements yw3.e {

    /* renamed from: a */
    public final com.tencent.mm.sdk.platformtools.q3 f154680a;

    /* renamed from: b */
    public long f154681b = 0;

    /* renamed from: c */
    public int f154682c = 0;

    /* renamed from: d */
    public int f154683d = 2;

    /* renamed from: e */
    public final LinkedList f154684e = new LinkedList();

    /* renamed from: f */
    public final HashMap f154685f = new HashMap();

    /* renamed from: g */
    public final byte[] f154686g = new byte[0];

    /* renamed from: h */
    public final HashMap f154687h = new HashMap();

    /* renamed from: i */
    public boolean f154688i = true;

    /* renamed from: j */
    public final Set f154689j;

    /* renamed from: k */
    public final Set f154690k;

    /* renamed from: l */
    public final LinkedList f154691l;

    /* renamed from: m */
    public final HashMap f154692m;

    /* renamed from: n */
    public final Map f154693n;

    /* renamed from: o */
    public final Map f154694o;

    /* renamed from: p */
    public final ConcurrentHashMap f154695p;

    /* renamed from: q */
    public final ConcurrentHashMap f154696q;

    /* renamed from: r */
    public final ConcurrentHashMap f154697r;

    /* renamed from: s */
    public final CopyOnWriteArrayList f154698s;

    public m0() {
        this.f154680a = null;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f154689j = copyOnWriteArraySet;
        copyOnWriteArraySet.add(new a0(this));
        this.f154690k = new HashSet();
        this.f154691l = new LinkedList();
        this.f154692m = new HashMap();
        this.f154693n = new ConcurrentHashMap();
        this.f154694o = new HashMap();
        this.f154695p = new ConcurrentHashMap();
        this.f154696q = new ConcurrentHashMap();
        this.f154697r = new ConcurrentHashMap();
        this.f154698s = new CopyOnWriteArrayList();
        this.f154680a = l4.sd();
        o();
    }

    public static boolean a(m0 m0Var) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.DownloadManager");
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pullFile", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (m0Var.f154686g) {
            try {
                LinkedList linkedList = m0Var.f154684e;
                z16 = false;
                if (linkedList == null || linkedList.size() <= 0) {
                    SnsMethodCalculate.markEndTimeMs("pullFile", "com.tencent.mm.plugin.sns.model.DownloadManager");
                } else {
                    s.e.a(m0Var.f154684e.remove());
                    new o7().f(null);
                    SnsMethodCalculate.markEndTimeMs("pullFile", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    z16 = true;
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("pullFile", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return z16;
    }

    public void A(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMaxThread", "com.tencent.mm.plugin.sns.model.DownloadManager");
        this.f154683d = i16;
        try {
            String strD = com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) ? ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsImgDownloadConcurrentCountForWifi") : ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsImgDownloadConcurrentCountForNotWifi");
            if (x8.K0(strD) && vs4.c.a()) {
                strD = "00:00-18:30-1-3;19:30-23:00-1-2;23:00-23:59-1-3;18:30-19:30-3-5;";
            }
            if (!x8.K0(strD)) {
                String[] strArrSplit = new SimpleDateFormat("HH:mm").format(new Date()).split(":");
                int iD1 = (x8.D1(strArrSplit[0], 0) * 60) + x8.D1(strArrSplit[1], 0);
                Vibrator vibrator = pw3.x0.f331597a;
                SnsMethodCalculate.markStartTimeMs("getTimeZoneDis", "com.tencent.mm.plugin.sns.data.SnsUtil");
                long rawOffset = ((int) (TimeZone.getDefault().getRawOffset() / 60000)) / 60;
                SnsMethodCalculate.markEndTimeMs("getTimeZoneDis", "com.tencent.mm.plugin.sns.data.SnsUtil");
                int i17 = iD1 - ((((int) rawOffset) - 8) * 60);
                if (i17 < 0) {
                    i17 += 1440;
                } else if (i17 >= 1440) {
                    i17 -= 1440;
                }
                String[] strArrSplit2 = strD.split(";");
                for (int i18 = 0; i18 < strArrSplit2.length; i18++) {
                    if (!x8.K0(strArrSplit2[i18])) {
                        String[] strArrSplit3 = strArrSplit2[i18].split("-");
                        if (strArrSplit3 == null || strArrSplit3.length < 4) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "setMaxThread Err i%d :%s", Integer.valueOf(i18), strD);
                        } else {
                            String[] strArrSplit4 = strArrSplit3[0].split(":");
                            int iD12 = (x8.D1(strArrSplit4[0], 0) * 60) + x8.D1(strArrSplit4[1], 0);
                            String[] strArrSplit5 = strArrSplit3[1].split(":");
                            int iD13 = (x8.D1(strArrSplit5[0], 0) * 60) + x8.D1(strArrSplit5[1], 0);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "setMaxThread i:%d [%d,%d] now:%d threadcnt:[%s,%s]", Integer.valueOf(i18), Integer.valueOf(iD12), Integer.valueOf(iD13), Integer.valueOf(i17), strArrSplit3[2], strArrSplit3[3]);
                            if (i17 <= iD13 && i17 > iD12) {
                                int iD14 = x8.D1(z16 ? strArrSplit3[2] : strArrSplit3[3], 0);
                                if (iD14 > 0) {
                                    this.f154683d = iD14;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "setMaxThread :%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "setMaxThread Res:%d ", Integer.valueOf(this.f154683d));
        SnsMethodCalculate.markEndTimeMs("setMaxThread", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:314:0x0273 A[Catch: all -> 0x065d, TryCatch #2 {all -> 0x065d, blocks: (B:248:0x0093, B:250:0x00a1, B:252:0x00b4, B:254:0x0109, B:257:0x0113, B:259:0x0161, B:261:0x0166, B:263:0x0170, B:266:0x017c, B:268:0x01d4, B:281:0x01e9, B:312:0x0268, B:314:0x0273, B:319:0x0285, B:321:0x028b, B:322:0x0295, B:325:0x029f, B:327:0x02bf, B:329:0x02c9, B:335:0x0311, B:338:0x031f, B:339:0x0340, B:343:0x034e, B:347:0x037b, B:367:0x03ec, B:369:0x03fd, B:353:0x0388, B:355:0x0390, B:357:0x03a8, B:359:0x03b0, B:363:0x03d8, B:364:0x03e2, B:362:0x03d6, B:344:0x035a, B:317:0x027e, B:284:0x01f4, B:286:0x0207, B:288:0x0210, B:293:0x0224, B:296:0x022d, B:297:0x0232, B:299:0x023a, B:301:0x0241, B:303:0x0249, B:304:0x024b, B:306:0x0254, B:308:0x025b), top: B:454:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x028b A[Catch: all -> 0x065d, TryCatch #2 {all -> 0x065d, blocks: (B:248:0x0093, B:250:0x00a1, B:252:0x00b4, B:254:0x0109, B:257:0x0113, B:259:0x0161, B:261:0x0166, B:263:0x0170, B:266:0x017c, B:268:0x01d4, B:281:0x01e9, B:312:0x0268, B:314:0x0273, B:319:0x0285, B:321:0x028b, B:322:0x0295, B:325:0x029f, B:327:0x02bf, B:329:0x02c9, B:335:0x0311, B:338:0x031f, B:339:0x0340, B:343:0x034e, B:347:0x037b, B:367:0x03ec, B:369:0x03fd, B:353:0x0388, B:355:0x0390, B:357:0x03a8, B:359:0x03b0, B:363:0x03d8, B:364:0x03e2, B:362:0x03d6, B:344:0x035a, B:317:0x027e, B:284:0x01f4, B:286:0x0207, B:288:0x0210, B:293:0x0224, B:296:0x022d, B:297:0x0232, B:299:0x023a, B:301:0x0241, B:303:0x0249, B:304:0x024b, B:306:0x0254, B:308:0x025b), top: B:454:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x029f A[Catch: all -> 0x065d, TRY_ENTER, TryCatch #2 {all -> 0x065d, blocks: (B:248:0x0093, B:250:0x00a1, B:252:0x00b4, B:254:0x0109, B:257:0x0113, B:259:0x0161, B:261:0x0166, B:263:0x0170, B:266:0x017c, B:268:0x01d4, B:281:0x01e9, B:312:0x0268, B:314:0x0273, B:319:0x0285, B:321:0x028b, B:322:0x0295, B:325:0x029f, B:327:0x02bf, B:329:0x02c9, B:335:0x0311, B:338:0x031f, B:339:0x0340, B:343:0x034e, B:347:0x037b, B:367:0x03ec, B:369:0x03fd, B:353:0x0388, B:355:0x0390, B:357:0x03a8, B:359:0x03b0, B:363:0x03d8, B:364:0x03e2, B:362:0x03d6, B:344:0x035a, B:317:0x027e, B:284:0x01f4, B:286:0x0207, B:288:0x0210, B:293:0x0224, B:296:0x022d, B:297:0x0232, B:299:0x023a, B:301:0x0241, B:303:0x0249, B:304:0x024b, B:306:0x0254, B:308:0x025b), top: B:454:0x0093 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B() {
        /*
            Method dump skipped, instructions count: 1758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.m0.B():void");
    }

    public void C(String str) {
        SnsMethodCalculate.markStartTimeMs("unFinishBySceneDown", "com.tencent.mm.plugin.sns.model.DownloadManager");
        l4.sd().post(new f0(this, str));
        SnsMethodCalculate.markEndTimeMs("unFinishBySceneDown", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void D(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (this.f154686g) {
            try {
                Thread.currentThread().getId();
                pw3.l lVar = (pw3.l) ((HashMap) this.f154694o).get(str);
                if (lVar != null) {
                    SnsMethodCalculate.markStartTimeMs("getRequestType", "com.tencent.mm.plugin.sns.data.DownloaderLockElment");
                    SnsMethodCalculate.markEndTimeMs("getRequestType", "com.tencent.mm.plugin.sns.data.DownloaderLockElment");
                    if (9 == lVar.f331531b) {
                        SnsMethodCalculate.markStartTimeMs("getDecodeElements", "com.tencent.mm.plugin.sns.data.DownloaderLockElment");
                        SnsMethodCalculate.markEndTimeMs("getDecodeElements", "com.tencent.mm.plugin.sns.data.DownloaderLockElment");
                        pw3.q0 q0Var = (pw3.q0) lVar.f331532c.get(i16);
                        if (q0Var != null) {
                            l4.Na().e(q0Var, str);
                        }
                    } else {
                        SnsMethodCalculate.markStartTimeMs("getDecodeInfo", "com.tencent.mm.plugin.sns.data.DownloaderLockElment");
                        SnsMethodCalculate.markEndTimeMs("getDecodeInfo", "com.tencent.mm.plugin.sns.data.DownloaderLockElment");
                        pw3.q0 q0Var2 = lVar.f331530a;
                        if (q0Var2 != null) {
                            l4.Na().e(q0Var2, str);
                        }
                    }
                }
                if (z16) {
                    ((HashMap) this.f154694o).remove(str);
                    z(str);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("unLockDownLoad", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r17, android.util.SparseArray r18, android.util.SparseArray r19, com.tencent.mm.storage.w6 r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.m0.b(java.lang.String, android.util.SparseArray, android.util.SparseArray, com.tencent.mm.storage.w6, int, int):void");
    }

    public void c(h0 h0Var) {
        SnsMethodCalculate.markStartTimeMs("addDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
        this.f154680a.post(new b0(this, h0Var));
        SnsMethodCalculate.markEndTimeMs("addDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public boolean d(q84 q84Var, int i16, pw3.q0 q0Var, com.tencent.mm.storage.w6 w6Var) {
        SnsMethodCalculate.markStartTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        boolean zE = e(q84Var, i16, q0Var, w6Var, null);
        SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return zE;
    }

    public boolean e(q84 q84Var, int i16, pw3.q0 q0Var, com.tencent.mm.storage.w6 w6Var, String str) {
        SnsMethodCalculate.markStartTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markStartTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        boolean zF = f(q84Var, i16, q0Var, w6Var, str, "", "", 0);
        SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return zF;
    }

    public boolean f(q84 q84Var, int i16, pw3.q0 q0Var, com.tencent.mm.storage.w6 w6Var, String str, String str2, String str3, int i17) {
        SnsMethodCalculate.markStartTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        if (q84Var == null) {
            StringBuilder sb6 = new StringBuilder("unknow case media is null ");
            boolean z16 = x8.f182599a;
            sb6.append(com.tencent.mm.sdk.platformtools.c4.b(true));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
            return false;
        }
        synchronized (this.f154686g) {
            try {
                w7.f(q84Var.f408099d);
                int i18 = (w6Var.equals(com.tencent.mm.storage.w6.f183857c) && i17 == 0) ? 2 : i17;
                String str4 = q84Var.f408099d;
                SnsMethodCalculate.markStartTimeMs("setScene", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
                v7 v7VarB = w7.b(str4);
                if (v7VarB != null) {
                    v7VarB.f154969g = i18;
                }
                SnsMethodCalculate.markEndTimeMs("setScene", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
                h(q84Var, i16, q0Var, w6Var, null, null, str, str2, str3);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addDownLoadSns", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return true;
    }

    public boolean g(q84 q84Var, int i16, pw3.q0 q0Var, com.tencent.mm.storage.w6 w6Var, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("addDownLoadSnsAd", "com.tencent.mm.plugin.sns.model.DownloadManager");
        if (q84Var == null) {
            StringBuilder sb6 = new StringBuilder("unknow case media is null ");
            boolean z16 = x8.f182599a;
            sb6.append(com.tencent.mm.sdk.platformtools.c4.b(true));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("addDownLoadSnsAd", "com.tencent.mm.plugin.sns.model.DownloadManager");
            return false;
        }
        synchronized (this.f154686g) {
            try {
                w7.f(q84Var.f408099d);
                SnsMethodCalculate.markStartTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
                h(q84Var, i16, q0Var, w6Var, str, str2, null, "", "");
                SnsMethodCalculate.markEndTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("addDownLoadSnsAd", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addDownLoadSnsAd", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return true;
    }

    public final boolean h(q84 q84Var, int i16, pw3.q0 q0Var, com.tencent.mm.storage.w6 w6Var, String str, String str2, String str3, String str4, String str5) {
        int iIncrementAndGet;
        SnsMethodCalculate.markStartTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s] run addDownLoadSnsImpl type:%d start", "[image-flow]", q84Var.f408099d, Integer.valueOf(i16));
        if (!pw3.x0.l0(l4.fa())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "[%s][media:%s] run addDownLoadSnsImpl isHasSdcard is false accpath %s sdcard: %s", "[image-flow]", q84Var.f408099d, l4.fa(), vj0.b.f0());
            SnsMethodCalculate.markEndTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
            return false;
        }
        if (q84Var.f408099d.startsWith("Locall_path") || q84Var.f408099d.startsWith("pre_temp_sns_pic")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "[%s][media:%s] is a local img not need download", "[image-flow]", q84Var.f408099d);
            SnsMethodCalculate.markEndTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
            return false;
        }
        String strI = pw3.x0.I(i16, q84Var.f408099d);
        synchronized (this.f154686g) {
            try {
                if (((HashMap) this.f154694o).containsKey(strI)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "[%s][media:%s] run addDownLoadSnsImpl what are u doing?", "[image-flow]", q84Var.f408099d);
                    Iterator it = this.f154691l.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        pw3.r0 r0Var = (pw3.r0) it.next();
                        if (r0Var.c() != null && r0Var.c().f408099d.equals(q84Var.f408099d)) {
                            SnsMethodCalculate.markStartTimeMs("getRequestType", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                            SnsMethodCalculate.markEndTimeMs("getRequestType", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                            if (r0Var.f331550b == i16) {
                                if (this.f154691l.remove(r0Var)) {
                                    this.f154691l.addLast(r0Var);
                                }
                            }
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s] run addDownLoadSnsImpl add to net lists:%s", "[image-flow]", q84Var.f408099d, q());
                    HashMap map = this.f154692m;
                    String str6 = q84Var.f408099d;
                    boolean z16 = x8.f182599a;
                    map.put(str6, Long.valueOf(SystemClock.elapsedRealtime()));
                    ((HashMap) this.f154694o).put(strI, new pw3.l(q0Var, i16));
                    pw3.r0 r0Var2 = new pw3.r0(q84Var, i16, strI, w6Var, str, str2, str4, str5);
                    SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                    r0Var2.f331557i = str3;
                    SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                    this.f154691l.add(r0Var2);
                    String mediaId = q84Var.f408099d;
                    int size = this.f154691l.size();
                    int size2 = ((ConcurrentHashMap) this.f154693n).size();
                    gx3.r0 r0Var3 = gx3.r0.f256900a;
                    SnsMethodCalculate.markStartTimeMs("enqueueDownloadList", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                    ah0.v.N("SnsImageLoadReporter", new gx3.a0(mediaId, size, size2));
                    SnsMethodCalculate.markEndTimeMs("enqueueDownloadList", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    if (!x8.K0(str3)) {
                        String strX = pw3.x0.x(9, str3);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "snsId: %s, mediaId: %s, batchKey: %s.", str3, q84Var.f408099d, strX);
                        if (this.f154695p.containsKey(strX)) {
                            AtomicInteger atomicInteger = (AtomicInteger) this.f154695p.get(strX);
                            if (atomicInteger == null) {
                                atomicInteger = new AtomicInteger(0);
                            }
                            iIncrementAndGet = atomicInteger.incrementAndGet();
                        } else {
                            AtomicInteger atomicInteger2 = new AtomicInteger(0);
                            int iIncrementAndGet2 = atomicInteger2.incrementAndGet();
                            this.f154695p.put(strX, atomicInteger2);
                            iIncrementAndGet = iIncrementAndGet2;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "res: %s.", Integer.valueOf(iIncrementAndGet));
                        this.f154696q.put(strI, strX);
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "tryStartNetscene size %s Tsize : %s, list:%s", Integer.valueOf(l4.Hb().n()), Integer.valueOf(((ConcurrentHashMap) this.f154693n).size()), q());
        ((HashMap) this.f154694o).size();
        this.f154684e.size();
        if (Looper.myLooper() != null) {
            Looper.myQueue().addIdleHandler(new l0(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DownloadManager", "Looper.myLooper() == null", null);
        }
        n();
        m();
        if (this.f154691l.size() > 0) {
            B();
        }
        SnsMethodCalculate.markEndTimeMs("addDownLoadSnsImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return true;
    }

    public void i(String str, String str2, String str3, int i16, boolean z16, int i17, boolean z17, dm.m mVar) {
        SnsMethodCalculate.markStartTimeMs("addDownloadStreamVideoTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_DownloadManager";
        nVar.field_mediaId = str;
        nVar.D1 = str2;
        nVar.f214980y1 = 1;
        nVar.field_fileType = 100;
        nVar.W = 5;
        nVar.f214961q1 = i16;
        nVar.Z = 3;
        nVar.field_fullpath = str3;
        nVar.f214973y = z17;
        nVar.T1 = mVar;
        if (i16 == 1) {
            nVar.Z = 10;
            SnsMethodCalculate.markStartTimeMs("checkAdDeviceSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            if ((nVar.W == 5) && !TextUtils.isEmpty(nVar.D1)) {
                try {
                    if (nVar.D1.contains("svpuseh265flag=1")) {
                        boolean zGa = mu0.r.ga(6);
                        if (zGa) {
                            nVar.field_requestVideoFormat = 2;
                        } else {
                            nVar.field_requestVideoFormat = 1;
                            try {
                                pw3.d0.a("dev_disable_hevc", vn.w0.m().toLowerCase(), 0, 0, "");
                            } catch (Throwable th6) {
                                com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "checkAdDeviceSupportH265 report exp=" + th6.toString(), null);
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "checkAppendAdH265Flag, isDeviceSupportHevc=" + zGa + ", requestVideoFormat=" + nVar.field_requestVideoFormat + ", url=" + nVar.D1, null);
                        nr3.e0.f(nVar.f214961q1, true, zGa);
                    } else {
                        nVar.field_requestVideoFormat = 1;
                        com.tencent.mm.sdk.platformtools.m2.j("AdH265Helper", "checkAppendAdH265Flag, url has no h265 flag, url=" + nVar.D1, null);
                        nr3.e0.f(nVar.f214961q1, false, false);
                    }
                } catch (Throwable th7) {
                    nVar.field_requestVideoFormat = 1;
                    com.tencent.mm.sdk.platformtools.m2.e("AdH265Helper", "checkAppendAdH265Flag, exp=" + th7.toString(), null);
                }
            }
            SnsMethodCalculate.markEndTimeMs("checkAdDeviceSupportH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            if (z16) {
                nVar.f214980y1 = 2;
                nVar.field_preloadRatio = i17;
            }
        }
        aw0.m2.ga().d(nVar, false);
        synchronized (this.f154687h) {
            try {
                this.f154687h.put(str, str3);
            } catch (Throwable th8) {
                SnsMethodCalculate.markEndTimeMs("addDownloadStreamVideoTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th8;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addDownloadStreamVideoTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void j(String str) {
        SnsMethodCalculate.markStartTimeMs("addMediaId", "com.tencent.mm.plugin.sns.model.DownloadManager");
        this.f154698s.add(str);
        SnsMethodCalculate.markEndTimeMs("addMediaId", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(java.lang.String r7, com.tencent.mm.plugin.sns.model.k0 r8) {
        /*
            r6 = this;
            java.lang.String r0 = "addReporter"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.DownloadManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r2 != 0) goto L36
            if (r8 == 0) goto L36
            java.util.concurrent.ConcurrentHashMap r2 = r6.f154697r
            java.lang.Object r3 = r2.get(r7)
            com.tencent.mm.plugin.sns.model.k0 r3 = (com.tencent.mm.plugin.sns.model.k0) r3
            if (r3 == 0) goto L33
            java.lang.String r4 = "access$400"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            java.lang.String r3 = r3.f154576a
            java.lang.String r4 = r8.f154576a
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L36
        L33:
            r2.put(r7, r8)
        L36:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.m0.k(java.lang.String, com.tencent.mm.plugin.sns.model.k0):void");
    }

    public boolean l(String str) {
        SnsMethodCalculate.markStartTimeMs("checkBigMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (this.f154686g) {
            try {
                if (!((ConcurrentHashMap) this.f154693n).containsKey(pw3.x0.I(2, str))) {
                    if (!((ConcurrentHashMap) this.f154693n).containsKey(pw3.x0.I(10, str))) {
                        if (!((ConcurrentHashMap) this.f154693n).containsKey(pw3.x0.I(11, str))) {
                            if (!((ConcurrentHashMap) this.f154693n).containsKey(pw3.x0.I(8, str))) {
                                SnsMethodCalculate.markEndTimeMs("checkBigMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                                return false;
                            }
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("checkBigMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                return true;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("checkBigMediaIdDownloading", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
    }

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("checkDownloadingItem", "com.tencent.mm.plugin.sns.model.DownloadManager");
        LinkedList<String> linkedList = new LinkedList();
        synchronized (this.f154686g) {
            try {
                Iterator it = ((ConcurrentHashMap) this.f154693n).entrySet().iterator();
                while (it.hasNext()) {
                    linkedList.add((String) ((Map.Entry) it.next()).getKey());
                }
                for (String str : linkedList) {
                    if (((ConcurrentHashMap) this.f154693n).containsKey(str) && x8.H1(((Long) ((ConcurrentHashMap) this.f154693n).get(str)).longValue()) * 1000 > 300000) {
                        ((ConcurrentHashMap) this.f154693n).remove(str);
                        ((HashMap) this.f154694o).remove(str);
                        z(str);
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("checkDownloadingItem", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkDownloadingItem", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public final void n() {
        SnsMethodCalculate.markStartTimeMs("checkIdleFile", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markStartTimeMs("expired", "com.tencent.mm.plugin.sns.model.DownloadManager");
        boolean z16 = x8.H1(this.f154681b) * 1000 > 300000;
        SnsMethodCalculate.markEndTimeMs("expired", "com.tencent.mm.plugin.sns.model.DownloadManager");
        if (z16) {
            this.f154680a.postDelayed(new e0(this), 500L);
        }
        SnsMethodCalculate.markEndTimeMs("checkIdleFile", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("cleanQueue", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (this.f154686g) {
            try {
                this.f154691l.clear();
                this.f154694o.clear();
                this.f154693n.clear();
                this.f154684e.clear();
                this.f154685f.clear();
                this.f154695p.clear();
                this.f154696q.clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("cleanQueue", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("cleanQueue", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void p() {
        SnsMethodCalculate.markStartTimeMs("cleanTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (this.f154686g) {
            try {
                LinkedList linkedList = new LinkedList();
                Iterator it = this.f154691l.iterator();
                while (it.hasNext()) {
                    pw3.r0 r0Var = (pw3.r0) it.next();
                    r0Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("getRequestType", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                    SnsMethodCalculate.markEndTimeMs("getRequestType", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                    if (r0Var.f331550b != 6) {
                        Map map = this.f154694o;
                        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
                        ((HashMap) map).remove(r0Var.f331551c);
                        linkedList.add(r0Var);
                    }
                }
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    this.f154691l.remove((pw3.r0) it5.next());
                }
                this.f154695p.clear();
                this.f154696q.clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("cleanTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("cleanTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String q() {
        /*
            r8 = this;
            java.lang.String r0 = "dumpDownloadListsId"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.DownloadManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.util.LinkedList r2 = r8.f154691l
            int r3 = r2.size()
            java.lang.String r4 = ""
            if (r3 <= 0) goto L6d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L65
            java.lang.Object r4 = r2.next()
            pw3.r0 r4 = (pw3.r0) r4
            if (r4 == 0) goto L1a
            java.lang.String r5 = "getMediaObjs"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.data.SnsDownLoadElment"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            android.util.SparseArray r7 = r4.f331558j
            if (r7 == 0) goto L50
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            int r5 = r7.size()
            if (r5 <= 0) goto L50
            java.lang.String r5 = "getSnsId"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            java.lang.String r4 = r4.f331557i
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            r3.append(r4)
            goto L5f
        L50:
            wq4.q84 r5 = r4.c()
            if (r5 == 0) goto L5f
            wq4.q84 r4 = r4.c()
            java.lang.String r4 = r4.f408099d
            r3.append(r4)
        L5f:
            java.lang.String r4 = ","
            r3.append(r4)
            goto L1a
        L65:
            java.lang.String r2 = r3.toString()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L6d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.m0.q():java.lang.String");
    }

    public final String r() {
        SnsMethodCalculate.markStartTimeMs("dumpDownloadingListId", "com.tencent.mm.plugin.sns.model.DownloadManager");
        Map map = this.f154693n;
        if (((ConcurrentHashMap) map).size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("dumpDownloadingListId", "com.tencent.mm.plugin.sns.model.DownloadManager");
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        for (String str : ((ConcurrentHashMap) map).keySet()) {
            if (!x8.K0(str)) {
                sb6.append(str);
                sb6.append(",");
            }
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("dumpDownloadingListId", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return string;
    }

    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isRun", "com.tencent.mm.plugin.sns.model.DownloadManager");
        boolean z16 = this.f154688i;
        SnsMethodCalculate.markEndTimeMs("isRun", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return z16;
    }

    public final void t(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("logDownloadCostTime", "com.tencent.mm.plugin.sns.model.DownloadManager");
        String[] strArrSplit = str.split("-");
        String strSubstring = (strArrSplit == null || strArrSplit.length != 2 || str.contains("sns_table_")) ? str.substring(2) : strArrSplit[1].trim();
        HashMap map = this.f154692m;
        if (map.containsKey(strSubstring)) {
            long jLongValue = ((Long) map.get(strSubstring)).longValue();
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - jLongValue;
            if (jElapsedRealtime > 2000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "mediaId:%s download cost:%sms too long!", strSubstring, Long.valueOf(jElapsedRealtime));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "mediaId:%s download cost:%sms", strSubstring, Long.valueOf(jElapsedRealtime));
            }
            if (z16) {
                map.remove(strSubstring);
            }
        }
        SnsMethodCalculate.markEndTimeMs("logDownloadCostTime", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void u(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.model.DownloadManager");
        l4.sd().post(new d0(this, str, str2));
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void v(int i16, q84 q84Var, int i17, boolean z16, String str, int i18, int i19, boolean z17) {
        boolean z18;
        int i26;
        SnsMethodCalculate.markStartTimeMs("onTaskFinish", "com.tencent.mm.plugin.sns.model.DownloadManager");
        String str2 = q84Var == null ? "" : q84Var.f408099d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]onTaskFinish state:%d, reqDownloadType:%d, isThumb:%b,requestKey:%s, totalSize:%d", "[image-flow]", str2, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), str, Integer.valueOf(i18));
        if (!l4.Fd()) {
            rg0.j1.i();
            if (rg0.j1.b().m()) {
                int i27 = 2;
                if (i16 != 2) {
                    this.f154682c += i18;
                }
                synchronized (this.f154686g) {
                    try {
                        z18 = false;
                        if (this.f154682c > 512000 && this.f154691l.size() == 0) {
                            nt0.c8 c8Var = nt0.x7.f314543a;
                            if (c8Var != null) {
                                ((com.tencent.mm.modelstat.v0) c8Var).a(this.f154682c, 0, 0);
                            }
                            this.f154682c = 0;
                        }
                        i26 = 3;
                        if (9 == i17) {
                            if ((i16 == 1 || i16 == 3) && z17) {
                                this.f154685f.put(str, Long.valueOf(System.currentTimeMillis()));
                            }
                        } else if (i16 == 1 || i16 == 3) {
                            this.f154685f.put(str, Long.valueOf(System.currentTimeMillis()));
                        }
                    } finally {
                        SnsMethodCalculate.markEndTimeMs("onTaskFinish", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    }
                }
                if (i16 != 3 && i16 == 1 && i17 != 3 && q84Var != null) {
                    i1 i1VarNa = l4.Na();
                    i1VarNa.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    com.tencent.mm.memory.r rVar = (com.tencent.mm.memory.r) i1VarNa.f154485c.get(pw3.x0.y(1, q84Var.f408099d));
                    if (pw3.x0.g(rVar)) {
                        rVar.f64965g.decrementAndGet();
                        rVar.f();
                        l4.rd().execute(new j1(i1VarNa, q84Var));
                        SnsMethodCalculate.markEndTimeMs("updateCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("updateCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]SnsImageLoadReporter callbackToUI", "[image-flow]", str2);
                if (q84Var != null) {
                    gx3.r0.h(q84Var.f408099d, this.f154691l.size(), ((ConcurrentHashMap) this.f154693n).size());
                }
                SnsMethodCalculate.markStartTimeMs("onDownLoadFinishByCdn", "com.tencent.mm.plugin.sns.model.DownloadManager");
                synchronized (this.f154686g) {
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "onDownLoadFinish by cdn %s, taskDone %s.", str, Boolean.valueOf(z17));
                        t(str, z17);
                        if (z17) {
                            ((ConcurrentHashMap) this.f154693n).remove(str);
                        }
                    } catch (Throwable th6) {
                        SnsMethodCalculate.markEndTimeMs("onDownLoadFinishByCdn", "com.tencent.mm.plugin.sns.model.DownloadManager");
                        throw th6;
                    }
                }
                B();
                SnsMethodCalculate.markEndTimeMs("onDownLoadFinishByCdn", "com.tencent.mm.plugin.sns.model.DownloadManager");
                D(str, i19, z17);
                SnsMethodCalculate.markStartTimeMs("onReport", "com.tencent.mm.plugin.sns.model.DownloadManager");
                synchronized (this.f154686g) {
                    if (q84Var != null) {
                        try {
                            k0 k0VarY = y(q84Var.f408099d);
                            if (k0VarY != null) {
                                SnsMethodCalculate.markStartTimeMs("isDownloadFinished", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
                                boolean z19 = k0VarY.f154580e;
                                SnsMethodCalculate.markEndTimeMs("isDownloadFinished", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
                                if (z19) {
                                    SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
                                    if (k0VarY.f154580e) {
                                        long j16 = k0VarY.f154578c;
                                        boolean z26 = x8.f182599a;
                                        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
                                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                        g0Var.B(1040L, 0L, jCurrentTimeMillis);
                                        g0Var.y(1040, 1);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
                                }
                            }
                        } catch (Throwable th7) {
                            SnsMethodCalculate.markEndTimeMs("onReport", "com.tencent.mm.plugin.sns.model.DownloadManager");
                            throw th7;
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onReport", "com.tencent.mm.plugin.sns.model.DownloadManager");
                Iterator it = ((CopyOnWriteArraySet) this.f154689j).iterator();
                while (it.hasNext()) {
                    h0 h0Var = (h0) it.next();
                    if (h0Var != null) {
                        if (i16 == i27 || q84Var == null) {
                            if ((i17 == i27 || i17 == 10 || i17 == 11 || i17 == 8) && q84Var != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]listener onImageFinish[false] listener:%s", "[image-flow]", str2, h0Var);
                                h0Var.onImageFinish(q84Var.f408099d, i17, z18);
                            } else if ((i17 == 4 || i17 == 6) && q84Var != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]listener onSightFinish[false] listener:%s", "[image-flow]", str2, h0Var);
                                h0Var.onSightFinish(q84Var.f408099d, z18);
                            } else if ((h0Var instanceof i0) && i17 == 1) {
                                SnsMethodCalculate.markStartTimeMs("onThumbFinishFail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentMediaLoadManager", "onThumbFail id:" + str2, null);
                                HashSet hashSet = (HashSet) kotlin.jvm.internal.m0.c(com.tencent.mm.plugin.sns.ui.widget.n2.f161366e).remove(str2);
                                if (hashSet == null) {
                                    SnsMethodCalculate.markEndTimeMs("onThumbFinishFail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                                } else {
                                    Iterator it5 = hashSet.iterator();
                                    while (it5.hasNext()) {
                                        com.tencent.mm.plugin.sns.ui.widget.h2 h2Var = (com.tencent.mm.plugin.sns.ui.widget.h2) it5.next();
                                        com.tencent.mm.plugin.sns.ui.widget.o2 o2Var = com.tencent.mm.plugin.sns.ui.widget.o2.f161372a;
                                        h2Var.getClass();
                                        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
                                        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
                                        String str3 = h2Var.f161292a;
                                        SnsMethodCalculate.markStartTimeMs("getComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
                                        SnsMethodCalculate.markEndTimeMs("getComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
                                        mv5 mv5Var = h2Var.f161293b;
                                        SnsMethodCalculate.markStartTimeMs("reportCommentShowFail$default", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                                        o2Var.f(str3, mv5Var, -1);
                                        SnsMethodCalculate.markEndTimeMs("reportCommentShowFail$default", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                                    }
                                    SnsMethodCalculate.markEndTimeMs("onThumbFinishFail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                                }
                            }
                        } else if (i17 == i26) {
                            h0Var.onSetbg();
                        } else if (i17 == 1 || i17 == 9 || i17 == 5 || i17 == 7) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]listener onThumbFinish listener:%s", "[image-flow]", str2, h0Var);
                            h0Var.onThumbFinish(q84Var.f408099d);
                        } else if (i17 == i27 || i17 == 10 || i17 == 11 || i17 == 8) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]listener onImageFinish[true] listener:%s", "[image-flow]", str2, h0Var);
                            h0Var.onImageFinish(q84Var.f408099d, i17, true);
                        } else if (i17 == 4 || i17 == 6) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]listener onSightFinish[true] listener:%s", "[image-flow]", str2, h0Var);
                            h0Var.onSightFinish(q84Var.f408099d, true);
                        }
                        i27 = 2;
                        i26 = 3;
                        z18 = false;
                    }
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "[%s][media:%s]onTaskFinish account().hasInitialized", "[image-flow]", str2);
        o();
        SnsMethodCalculate.markEndTimeMs("onTaskFinish", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void w(h0 h0Var) {
        SnsMethodCalculate.markStartTimeMs("removeDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
        this.f154680a.post(new c0(this, h0Var));
        SnsMethodCalculate.markEndTimeMs("removeDownLoadEndListener", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public void x(String str, Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("removeDownloadStreamVideoTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
        aw0.m2.ga().f(str, objArr);
        synchronized (this.f154687h) {
            try {
                this.f154687h.remove(str);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("removeDownloadStreamVideoTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeDownloadStreamVideoTask", "com.tencent.mm.plugin.sns.model.DownloadManager");
    }

    public k0 y(String str) {
        SnsMethodCalculate.markStartTimeMs("removeReporter", "com.tencent.mm.plugin.sns.model.DownloadManager");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("removeReporter", "com.tencent.mm.plugin.sns.model.DownloadManager");
            return null;
        }
        k0 k0Var = (k0) this.f154697r.remove(str);
        if (k0Var != null) {
            k0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("decPicNum", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
            synchronized (k0Var.f154581f) {
                try {
                    int i16 = k0Var.f154577b;
                    if (i16 > 0) {
                        k0Var.f154577b = i16 - 1;
                    }
                    if (k0Var.f154577b == 0) {
                        k0Var.f154580e = true;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("decPicNum", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
                    throw th6;
                }
            }
            SnsMethodCalculate.markEndTimeMs("decPicNum", "com.tencent.mm.plugin.sns.model.DownloadManager$SingleImgDownloadByFeedReporter");
        }
        SnsMethodCalculate.markEndTimeMs("removeReporter", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return k0Var;
    }

    public final boolean z(String str) {
        SnsMethodCalculate.markStartTimeMs("removeRequestMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
        boolean z16 = false;
        if (!x8.K0(str)) {
            ConcurrentHashMap concurrentHashMap = this.f154696q;
            if (concurrentHashMap.containsKey(str)) {
                String str2 = (String) concurrentHashMap.remove(str);
                if (!x8.K0(str2)) {
                    SnsMethodCalculate.markStartTimeMs("decBatchRetryRecordMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    ConcurrentHashMap concurrentHashMap2 = this.f154695p;
                    if (concurrentHashMap2.containsKey(str2)) {
                        AtomicInteger atomicInteger = (AtomicInteger) concurrentHashMap2.get(str2);
                        if (atomicInteger != null) {
                            int iDecrementAndGet = atomicInteger.decrementAndGet();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "unLockDownLoad, key: %s, v: %s.", str2, Integer.valueOf(iDecrementAndGet));
                            if (iDecrementAndGet == 0) {
                                concurrentHashMap2.remove(str2);
                            }
                            SnsMethodCalculate.markEndTimeMs("decBatchRetryRecordMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
                            z16 = true;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadManager", "unLockDownLoad, key: %s, value is null.", str2);
                            SnsMethodCalculate.markEndTimeMs("decBatchRetryRecordMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("decBatchRetryRecordMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    }
                    SnsMethodCalculate.markEndTimeMs("removeRequestMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
                    return z16;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("removeRequestMap", "com.tencent.mm.plugin.sns.model.DownloadManager");
        return false;
    }
}

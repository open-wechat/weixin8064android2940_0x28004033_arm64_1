package com.tencent.mm.plugin.sns.model;

import android.util.Base64;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import wq4.b85;
import wq4.gx5;
import wq4.kc5;
import wq4.mv5;
import wq4.nh5;
import wq4.oh5;
import wq4.pu5;
import wq4.s06;
import wq4.t06;
import wq4.uu5;
import wq4.vu5;

/* loaded from: classes4.dex */
public abstract class x {

    /* renamed from: a */
    public static final Object f154994a = new Object();

    /* renamed from: b */
    public static final String f154995b;

    /* renamed from: c */
    public static LinkedHashMap f154996c;

    /* renamed from: d */
    public static final Comparator f154997d;

    static {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().h());
        sb6.append("sns_recvd_ad");
        f154995b = sb6.toString();
        f154997d = new v();
    }

    public static void A(AdSnsInfo adSnsInfo, ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("updateStatExtInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        TimeLineObject timeLine = adSnsInfo.getTimeLine();
        s06 s06Var = new s06();
        t06 t06Var = new t06();
        s06Var.f409490d = t06Var;
        t06Var.f410368f = aDInfo.uxInfo;
        t06Var.f410367e = timeLine.Id;
        t06Var.f410369g = adSnsInfo.getSource();
        t06 t06Var2 = s06Var.f409490d;
        t06Var2.f410370h = com.tencent.mm.modelstat.n0.g(t06Var2);
        int i16 = timeLine.ContentObj.f408747e;
        if (i16 == 1) {
            s06Var.f409490d.f410366d = 1;
        } else if (i16 == 15) {
            s06Var.f409490d.f410366d = 2;
        } else {
            s06Var.f409490d.f410366d = 0;
        }
        s06Var.f409490d.f410371i = adSnsInfo.getExpId();
        try {
            String strReplace = Base64.encodeToString(s06Var.toByteArray(), 0).replace("\n", "");
            t06 t06Var3 = s06Var.f409490d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "replace newly add snsId:%s, statExtStr:%s(id=%s,uxInfo=%s)", timeLine.Id, strReplace, t06Var3.f410367e, t06Var3.f410368f);
            timeLine.statExtStr = strReplace;
            adSnsInfo.setTimeLine(timeLine);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AdSnsInfoStorageLogic", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("updateStatExtInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static void a(long j16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("addRecvdAd", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("addRecvdAd", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        if (f154996c == null) {
            l();
        }
        f154996c.put(Long.valueOf(j16), 0);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(f154996c);
                objectOutputStream.flush();
                up4.a.i(f154995b, byteArrayOutputStream.toByteArray());
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                SnsMethodCalculate.markEndTimeMs("addRecvdAd", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            }
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfoStorageLogic", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:305:0x0289 A[Catch: Exception -> 0x0393, TryCatch #8 {Exception -> 0x0393, blocks: (B:302:0x027c, B:303:0x0283, B:305:0x0289, B:307:0x0293, B:309:0x0299, B:312:0x02a0, B:315:0x02a8, B:316:0x02b4, B:318:0x02ba, B:320:0x02c4, B:322:0x02c8, B:325:0x02cf, B:326:0x02d2, B:329:0x030f, B:331:0x031d, B:333:0x0323, B:335:0x0354, B:337:0x035a, B:339:0x0364, B:341:0x036a, B:342:0x0385, B:343:0x038a), top: B:368:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x02ba A[Catch: Exception -> 0x0393, TryCatch #8 {Exception -> 0x0393, blocks: (B:302:0x027c, B:303:0x0283, B:305:0x0289, B:307:0x0293, B:309:0x0299, B:312:0x02a0, B:315:0x02a8, B:316:0x02b4, B:318:0x02ba, B:320:0x02c4, B:322:0x02c8, B:325:0x02cf, B:326:0x02d2, B:329:0x030f, B:331:0x031d, B:333:0x0323, B:335:0x0354, B:337:0x035a, B:339:0x0364, B:341:0x036a, B:342:0x0385, B:343:0x038a), top: B:368:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x030d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(long r29, wq4.vu5 r31, int r32, int r33, int r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.x.b(long, wq4.vu5, int, int, int, boolean):boolean");
    }

    public static wq4.x4 c(b85 b85Var) {
        SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (b85Var == null) {
            SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return null;
        }
        wq4.x4 x4Var = new wq4.x4();
        oh5 oh5Var = b85Var.f395367e;
        x4Var.f413982e = oh5Var;
        if (oh5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "recObject.RecommendInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return null;
        }
        x4Var.f413981d = d(b85Var.f395366d);
        SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return x4Var;
    }

    public static pu5 d(gx5 gx5Var) {
        SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (gx5Var == null) {
            SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return null;
        }
        pu5 pu5Var = new pu5();
        oh5 oh5Var = gx5Var.f400364e;
        pu5Var.f407657e = oh5Var;
        if (oh5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "recommendObj.RecommendXml is null", null);
        }
        pu5Var.f407656d = gx5Var.f400363d;
        SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return pu5Var;
    }

    public static LinkedList e(LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("convertRecObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            wq4.x4 x4VarC = c((b85) it.next());
            if (x4VarC != null) {
                linkedList2.add(x4VarC);
            }
        }
        SnsMethodCalculate.markEndTimeMs("convertRecObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return linkedList2;
    }

    public static void f(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("deleteAdWithNoCheck", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        try {
            String strT0 = pw3.x0.t0(j16);
            AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j16);
            if (adSnsInfoX0 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "deleteAdWithNoCheck, adSnsInfo is null, snsId=" + strT0, null);
                SnsMethodCalculate.markEndTimeMs("deleteAdWithNoCheck", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "deleteAdWithNoCheck, snsId=" + strT0, null);
            try {
                pw3.b0.b(i16, j16, adSnsInfoX0.getAdInfo(), adSnsInfoX0.getAdXml());
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfoStorageLogic", "reportAdDelException: " + th6.toString(), null);
            }
            bv3.n.d(adSnsInfoX0);
            SnsMethodCalculate.markEndTimeMs("deleteAdWithNoCheck", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfoStorageLogic", "deleteAdWithNoCheck, snsId=" + pw3.x0.t0(j16) + ", exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("deleteAdWithNoCheck", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        }
    }

    public static int g(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("getCreateTime", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        SnsInfo snsInfoE1 = l4.ic().e1(snsObject.Id);
        int i16 = snsInfoE1 == null ? snsObject.CreateTime : snsInfoE1.field_createTime;
        SnsMethodCalculate.markEndTimeMs("getCreateTime", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return i16;
    }

    public static int h() {
        SnsMethodCalculate.markStartTimeMs("getDynamicGraySwitch", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        int iSa = 1;
        try {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_timeline_dynamic_snsobject_enable_android, 1);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfoStorageLogic", "getDynamicGraySwitch, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getDynamicGraySwitch", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return iSa;
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x039e A[Catch: all -> 0x03aa, TRY_LEAVE, TryCatch #4 {all -> 0x03aa, blocks: (B:226:0x038e, B:228:0x039e), top: B:265:0x038e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(java.util.List r37, java.util.List r38, boolean r39, int r40) {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.x.i(java.util.List, java.util.List, boolean, int):void");
    }

    public static void j(LinkedList linkedList, LinkedList linkedList2) throws Throwable {
        int i16;
        SnsMethodCalculate.markStartTimeMs("insertRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (linkedList != null) {
            LinkedList linkedListE = e(linkedList);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "convert " + linkedListE.size() + " recObj to AdvertiseObj", null);
            Iterator it = linkedListE.iterator();
            while (it.hasNext()) {
                wq4.x4 x4Var = (wq4.x4) it.next();
                if (k(x4Var.f413981d.f407656d.Id)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdSnsInfoStorageLogic", "ignore recvd ad filter by snsId " + x4Var.f413981d.f407656d.Id, null);
                    it.remove();
                }
            }
            SnsMethodCalculate.markStartTimeMs("insertTestAD", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            if (linkedList2 == null || linkedList2.size() == 0) {
                SnsMethodCalculate.markEndTimeMs("insertTestAD", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            } else {
                int iG = g((SnsObject) linkedList2.get(linkedList2.size() - 1));
                for (int i17 = 0; i17 < linkedListE.size(); i17++) {
                    wq4.x4 x4Var2 = (wq4.x4) linkedListE.get(i17);
                    if (x4Var2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "ad is null", null);
                    } else {
                        pu5 pu5Var = x4Var2.f413981d;
                        if (pu5Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "item.SnsADObject is null", null);
                        } else if (pu5Var.f407656d == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "item.SnsADObject.SnsObject is null", null);
                        } else {
                            String strG = yy0.j1.g(x4Var2.f413982e);
                            String strG2 = yy0.j1.g(x4Var2.f413981d.f407657e);
                            String strF = yy0.j1.f(x4Var2.f413981d.f407656d.ObjectDesc);
                            ADInfo aDInfo = new ADInfo(strG);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "skXml " + strG, null);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "adXml " + strG2, null);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "snsXml " + strF + APLogFileUtil.SEPARATOR_LINE, null);
                            ADXml aDXml = new ADXml(strG2);
                            long j16 = aDXml.originSnsId;
                            if (j16 == 0 || !k(j16)) {
                                int iG2 = iG + 1;
                                if (aDInfo.ad_sns_pos >= linkedList2.size() || (i16 = aDInfo.ad_sns_pos) < 0) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdSnsInfoStorageLogic", "invalid ad.pos " + aDInfo.ad_sns_pos, null);
                                } else {
                                    iG2 = g((SnsObject) linkedList2.get(i16)) + 1;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "create adinfo time  " + iG2 + " pos " + aDInfo.ad_sns_pos, null);
                                }
                                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "gettime " + iCurrentTimeMillis, null);
                                o(x4Var2, iG2, iCurrentTimeMillis);
                                a(x4Var2.f413981d.f407656d.Id);
                                a(aDXml.originSnsId);
                                u(x4Var2.f413981d.f407656d.Id, aDInfo);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdSnsInfoStorageLogic", "ignore recvd ad filter by originSnsId " + aDXml.originSnsId, null);
                            }
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("insertTestAD", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1697L, 76L, linkedList.size());
        }
        SnsMethodCalculate.markEndTimeMs("insertRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static boolean k(long j16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("isRecvdAd", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        l();
        boolean z16 = f154996c.get(Long.valueOf(j16)) != null;
        SnsMethodCalculate.markEndTimeMs("isRecvdAd", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return z16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0043, code lost:
    
        if (r5 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0062, code lost:
    
        if (r5 == null) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l() throws java.lang.Throwable {
        /*
            java.lang.String r0 = "MicroMsg.AdSnsInfoStorageLogic"
            java.lang.String r1 = "loadRecvdAd"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.util.LinkedHashMap r3 = com.tencent.mm.plugin.sns.model.x.f154996c
            if (r3 != 0) goto L8f
            java.lang.String r3 = com.tencent.mm.plugin.sns.model.x.f154995b
            byte[] r3 = up4.a.g(r3)
            if (r3 == 0) goto L6e
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
            r4.<init>(r3)
            r3 = 0
            java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L36 java.lang.ClassNotFoundException -> L38 java.io.IOException -> L49 java.io.StreamCorruptedException -> L57
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L36 java.lang.ClassNotFoundException -> L38 java.io.IOException -> L49 java.io.StreamCorruptedException -> L57
            java.lang.Object r4 = r5.readObject()     // Catch: java.lang.Throwable -> L2d java.lang.ClassNotFoundException -> L30 java.io.IOException -> L32 java.io.StreamCorruptedException -> L34
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4     // Catch: java.lang.Throwable -> L2d java.lang.ClassNotFoundException -> L30 java.io.IOException -> L32 java.io.StreamCorruptedException -> L34
            com.tencent.mm.plugin.sns.model.x.f154996c = r4     // Catch: java.lang.Throwable -> L2d java.lang.ClassNotFoundException -> L30 java.io.IOException -> L32 java.io.StreamCorruptedException -> L34
            r5.close()     // Catch: java.io.IOException -> L6e
            goto L6e
        L2d:
            r0 = move-exception
            r3 = r5
            goto L65
        L30:
            r4 = move-exception
            goto L3a
        L32:
            r4 = move-exception
            goto L4b
        L34:
            r4 = move-exception
            goto L59
        L36:
            r0 = move-exception
            goto L65
        L38:
            r4 = move-exception
            r5 = r3
        L3a:
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L2d
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.c4.c(r4)     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L6e
        L45:
            r5.close()     // Catch: java.io.IOException -> L6e
            goto L6e
        L49:
            r4 = move-exception
            r5 = r3
        L4b:
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L2d
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.c4.c(r4)     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L6e
            goto L45
        L57:
            r4 = move-exception
            r5 = r3
        L59:
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L2d
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.c4.c(r4)     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L6e
            goto L45
        L65:
            if (r3 == 0) goto L6a
            r3.close()     // Catch: java.io.IOException -> L6a
        L6a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r0
        L6e:
            java.util.LinkedHashMap r0 = com.tencent.mm.plugin.sns.model.x.f154996c
            if (r0 != 0) goto L8f
            java.lang.String r0 = "instanceRecvdAd"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r2)
            com.tencent.mm.plugin.sns.model.w r3 = new com.tencent.mm.plugin.sns.model.w
            r4 = 4649075278012743680(0x4084d55560000000, double:666.6666870117188)
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            int r4 = r4 + 1
            r5 = 1061158912(0x3f400000, float:0.75)
            r3.<init>(r4, r5)
            com.tencent.mm.plugin.sns.model.x.f154996c = r3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
        L8f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.x.l():void");
    }

    public static void m(LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("preDownloadAdLandingPagesRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (linkedList != null && !linkedList.isEmpty()) {
            LinkedList linkedListE = e(linkedList);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "convert " + linkedListE.size() + " recObj to AdvertiseObj", null);
            mx3.f1.a(linkedListE, true);
        }
        SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesRec", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:429:0x0454 A[Catch: all -> 0x0476, TryCatch #0 {all -> 0x0476, blocks: (B:427:0x044e, B:429:0x0454, B:430:0x0458, B:432:0x045e, B:433:0x0468), top: B:439:0x044e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.sns.storage.AdSnsInfo n(wq4.pu5 r18, int r19) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.x.n(wq4.pu5, int):com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public static void o(wq4.x4 x4Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        p(x4Var, i16, i17, 0);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static void p(wq4.x4 x4Var, int i16, int i17, int i18) {
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (x4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "error adobj", null);
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        pu5 pu5Var = x4Var.f413981d;
        if (pu5Var == null || (snsObject = pu5Var.f407656d) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "error adobj", null);
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        AdSnsInfo adSnsInfoN = n(pu5Var, i18);
        if (adSnsInfoN == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdSnsInfoStorageLogic", "adSnsInfo is null!", null);
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        String strG = yy0.j1.g(x4Var.f413982e);
        if (i18 == 1 && !x8.K0(adSnsInfoN.field_adinfo)) {
            strG = adSnsInfoN.field_adinfo;
        }
        A(adSnsInfoN, new ADInfo(strG));
        adSnsInfoN.field_createTime = i16;
        adSnsInfoN.field_createAdTime = i17;
        String strG2 = yy0.j1.g(x4Var.f413981d.f407657e);
        if (!x8.K0(strG2)) {
            adSnsInfoN.field_recxml = strG2;
        }
        String str = adSnsInfoN.field_recxml;
        SnsMethodCalculate.markStartTimeMs("filterAdxml", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        SnsMethodCalculate.markEndTimeMs("filterAdxml", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        adSnsInfoN.field_adxml = str;
        if (i18 == 0) {
            adSnsInfoN.field_adinfo = yy0.j1.g(x4Var.f413982e);
        } else if (i18 == 1) {
            if (x8.K0(adSnsInfoN.field_adinfo)) {
                adSnsInfoN.field_adinfo = yy0.j1.g(x4Var.f413982e);
            }
        } else if (i18 == 2 && !x8.K0(yy0.j1.g(x4Var.f413982e))) {
            adSnsInfoN.field_adinfo = yy0.j1.g(x4Var.f413982e);
        }
        or3.a.e(adSnsInfoN, "replace");
        l4.Ba().e1(snsObject.Id, adSnsInfoN);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static void q(wq4.x4 x4Var, int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("replaceAtObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (x4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "advertiseObject null", null);
            SnsMethodCalculate.markEndTimeMs("replaceAtObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        pu5 pu5Var = x4Var.f413981d;
        if (pu5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "advertiseObject.SnsADObject is null ", null);
            SnsMethodCalculate.markEndTimeMs("replaceAtObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        SnsObject snsObject = pu5Var.f407656d;
        if (snsObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "advertiseObject.SnsADObject.SnsObject is null", null);
            SnsMethodCalculate.markEndTimeMs("replaceAtObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        String strT0 = pw3.x0.t0(snsObject.Id);
        if (l4.Ba().d1(x4Var.f413981d.f407656d.Id)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "replaceAtObj, update, snsId=" + strT0, null);
            r(x4Var.f413981d, "", i16, true);
        } else {
            SnsObject snsObject2 = x4Var.f413981d.f407656d;
            int i18 = snsObject2.CommentUserListCount;
            LinkedList<mv5> linkedList = snsObject2.CommentUserList;
            SnsMethodCalculate.markStartTimeMs("getAdCreateTimeByComments", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            if (i18 > 0 && linkedList != null) {
                Iterator<mv5> it = linkedList.iterator();
                while (it.hasNext()) {
                    mv5 next = it.next();
                    if (!com.tencent.mm.plugin.sns.ui.widget.q2.g(next.f405217t, 32) && iCurrentTimeMillis > (i17 = next.f405209i)) {
                        iCurrentTimeMillis = i17;
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("getAdCreateTimeByComments", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "replaceAtObj, insert at adObject, snsId=" + strT0 + ", createTime=" + iCurrentTimeMillis, null);
            p(x4Var, iCurrentTimeMillis, iCurrentTimeMillis, i16);
            AdSnsInfo adSnsInfoX0 = l4.Ba().x0(x4Var.f413981d.f407656d.Id);
            if (adSnsInfoX0 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "set at ad invisible", null);
                adSnsInfoX0.setLocalInvisible();
                l4.Ba().e1(adSnsInfoX0.field_snsId, adSnsInfoX0);
            }
        }
        y(x4Var.f413981d);
        AdSnsInfo adSnsInfoX02 = l4.Ba().x0(x4Var.f413981d.f407656d.Id);
        if (adSnsInfoX02 != null) {
            String str = adSnsInfoX02.field_atAdinfo;
            adSnsInfoX02.field_atAdinfo = yy0.j1.g(x4Var.f413982e);
            if (i16 == 1 && !x8.K0(str)) {
                adSnsInfoX02.field_atAdinfo = str;
            }
            wq4.i3 remindInfoGroup = adSnsInfoX02.getRemindInfoGroup();
            if (remindInfoGroup == null) {
                remindInfoGroup = new wq4.i3();
            }
            kc5 kc5Var = x4Var.f413984g;
            remindInfoGroup.f401304e = kc5Var;
            if (kc5Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "update atFriend remindInfo, aid64 %d, aid %d", Long.valueOf(kc5Var.f403040i), Integer.valueOf(remindInfoGroup.f401304e.f403035d));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfoStorageLogic", "atFriendRemindInfo == null", null);
            }
            adSnsInfoX02.setRemindInfoGroup(remindInfoGroup);
            or3.a.e(adSnsInfoX02, "replaceAtObj");
            l4.Ba().e1(adSnsInfoX02.field_snsId, adSnsInfoX02);
        }
        SnsMethodCalculate.markEndTimeMs("replaceAtObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static void r(pu5 pu5Var, String str, int i16, boolean z16) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (pu5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "replaceObj, error adobj", null);
            SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        SnsObject snsObject = pu5Var.f407656d;
        if (snsObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "replaceObj, error adobj", null);
            SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        String strT0 = pw3.x0.t0(snsObject.Id);
        AdSnsInfo adSnsInfoN = n(pu5Var, i16);
        if (!z16 && i16 == 2 && adSnsInfoN != null && !x8.K0(str)) {
            adSnsInfoN.field_adinfo = str;
        }
        if (!z16 && i16 == 2 && adSnsInfoN != null && !x8.K0(adSnsInfoN.field_adinfo)) {
            A(adSnsInfoN, new ADInfo(adSnsInfoN.field_adinfo));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "adDynamic replaceObj, snsId=" + strT0 + "isAt=" + z16 + ", replaceDynamicMode=" + i16 + ", dynamicAdinfoStr=" + str, null);
        l4.Ba().e1(pu5Var.f407656d.Id, adSnsInfoN);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).R3(com.tencent.mm.plugin.sns.storage.r2.m(adSnsInfoN.getLocalid()), kt4.b.f294021d);
        SnsMethodCalculate.markEndTimeMs("replaceObj", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static boolean s(long j16, vu5 vu5Var) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        uu5 uu5Var = vu5Var.f412868f;
        int i16 = uu5Var.f411970h;
        if (i16 != 7 && i16 != 8 && i16 != 16) {
            SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return false;
        }
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j16);
        if (adSnsInfoX0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "pass the action because the snsinfo is null " + j16, null);
            SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return false;
        }
        try {
            SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(adSnsInfoX0.field_attrBuf);
            snsObject.Id = j16;
            int i17 = uu5Var.f411970h;
            if (i17 == 7) {
                Iterator<mv5> it = snsObject.LikeUserList.iterator();
                while (it.hasNext()) {
                    mv5 next = it.next();
                    if (next.f405209i == uu5Var.f411972m && next.f405204d.equals(uu5Var.f411966d)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "like create time " + next.f405209i + " ", null);
                        SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        return false;
                    }
                }
                snsObject.LikeUserList.add(i4.l(vu5Var));
            } else if (i17 == 8 || i17 == 16) {
                Iterator<mv5> it5 = snsObject.CommentUserList.iterator();
                while (it5.hasNext()) {
                    mv5 next2 = it5.next();
                    if (next2.f405209i == uu5Var.f411972m && next2.f405204d.equals(uu5Var.f411966d)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "like create time " + next2.f405209i + " ", null);
                        SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
                        return false;
                    }
                }
                snsObject.CommentUserList.add(i4.l(vu5Var));
                com.tencent.mm.plugin.sns.ui.widget.q2.k(adSnsInfoX0, snsObject.CommentUserList);
            }
            adSnsInfoX0.setAttrBuf(snsObject.toByteArray());
            l4.Ba().e1(snsObject.Id, adSnsInfoX0);
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).R3(com.tencent.mm.plugin.sns.storage.r2.m(adSnsInfoX0.getLocalid()), kt4.b.f294021d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfoStorageLogic", "e " + e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AdSnsInfoStorageLogic", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void t(wq4.pu5 r18, wq4.nh5 r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.x.t(wq4.pu5, wq4.nh5, java.lang.String, int):void");
    }

    public static void u(long j16, ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("updateADInfoImm", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (aDInfo == null || !aDInfo.adInfoSyncBufferImm || x8.K0(aDInfo.adInfoSyncBuffer)) {
            SnsMethodCalculate.markEndTimeMs("updateADInfoImm", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        k2 k2Var = new k2(j16, 1, aDInfo.adInfoSyncBuffer);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(k2Var);
        SnsMethodCalculate.markEndTimeMs("updateADInfoImm", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static boolean v(wq4.x4 x4Var) {
        pu5 pu5Var;
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("updateAdvertiseObjDynamicField", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (x4Var == null || (pu5Var = x4Var.f413981d) == null || (snsObject = pu5Var.f407656d) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "updateAdvertiseObjDynamicField, params err", null);
            SnsMethodCalculate.markEndTimeMs("updateAdvertiseObjDynamicField", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return false;
        }
        String strT0 = pw3.x0.t0(snsObject.Id);
        pu5 pu5Var2 = x4Var.f413981d;
        if (pu5Var2.f407657e == null) {
            pu5Var2.f407657e = yy0.j1.i("");
        }
        if (x4Var.f413982e == null) {
            x4Var.f413982e = yy0.j1.i("");
        }
        SnsObject snsObject2 = x4Var.f413981d.f407656d;
        if (snsObject2.ObjectDesc == null) {
            snsObject2.ObjectDesc = yy0.j1.h("", false);
        }
        pu5 pu5Var3 = x4Var.f413981d;
        boolean zC = yy0.j1.c(pu5Var3.f407659g, pu5Var3.f407660h, pu5Var3.f407658f);
        if (zC) {
            x4Var.f413982e.c(yy0.j1.g(x4Var.f413981d.f407659g));
            pu5 pu5Var4 = x4Var.f413981d;
            pu5Var4.f407657e.c(yy0.j1.g(pu5Var4.f407660h));
            pu5 pu5Var5 = x4Var.f413981d;
            pu5Var5.f407656d.ObjectDesc.d(yy0.j1.g(pu5Var5.f407658f).getBytes(StandardCharsets.UTF_8));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "adDynamic, updateAdvertiseObjDynamicField called with: advertiseObject = [" + x4Var + "] isValid = " + zC + ", snsId=" + strT0, null);
        SnsMethodCalculate.markEndTimeMs("updateAdvertiseObjDynamicField", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return zC;
    }

    public static void w(pu5 pu5Var, AdSnsInfo adSnsInfo) {
        SnsMethodCalculate.markStartTimeMs("updateAdxmlForAdSnsInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        oh5 oh5Var = pu5Var.f407657e;
        if (oh5Var != null) {
            String strG = yy0.j1.g(oh5Var);
            if (!x8.K0(strG)) {
                adSnsInfo.field_recxml = strG;
            }
            String str = adSnsInfo.field_recxml;
            SnsMethodCalculate.markStartTimeMs("filterAdxml", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            SnsMethodCalculate.markEndTimeMs("filterAdxml", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            if (!x8.K0(str) && !str.equals(adSnsInfo.field_adxml)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "update field adxml ".concat(str), null);
                adSnsInfo.field_adxml = str;
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateAdxmlForAdSnsInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static boolean x(AdSnsInfo adSnsInfo, nh5 nh5Var) {
        SnsMethodCalculate.markStartTimeMs("updateContentForAdSnsInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        String strF = yy0.j1.f(nh5Var);
        if (x8.K0(strF)) {
            SnsMethodCalculate.markEndTimeMs("updateContentForAdSnsInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return true;
        }
        if (adSnsInfo.setContent(strF)) {
            SnsMethodCalculate.markEndTimeMs("updateContentForAdSnsInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("updateContentForAdSnsInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return true;
    }

    public static void y(pu5 pu5Var) {
        SnsMethodCalculate.markStartTimeMs("updateEmojiInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (pu5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "updateEmojiInfo >> ad is null", null);
            SnsMethodCalculate.markEndTimeMs("updateEmojiInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        SnsObject snsObject = pu5Var.f407656d;
        if (snsObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdSnsInfoStorageLogic", "updateEmojiInfo .SnsObject is null", null);
            SnsMethodCalculate.markEndTimeMs("updateEmojiInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return;
        }
        LinkedList<mv5> linkedList = snsObject.CommentUserList;
        if (linkedList != null) {
            Iterator<mv5> it = linkedList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.j(snsObject.Id, it.next());
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateEmojiInfo", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
    }

    public static boolean z(pu5 pu5Var) {
        SnsMethodCalculate.markStartTimeMs("updateSnsADObjDynamicField", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        if (pu5Var == null || pu5Var.f407656d == null) {
            SnsMethodCalculate.markEndTimeMs("updateSnsADObjDynamicField", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
            return false;
        }
        if (pu5Var.f407657e == null) {
            pu5Var.f407657e = yy0.j1.i("");
        }
        SnsObject snsObject = pu5Var.f407656d;
        if (snsObject.ObjectDesc == null) {
            snsObject.ObjectDesc = yy0.j1.h("", false);
        }
        boolean zC = yy0.j1.c(pu5Var.f407659g, pu5Var.f407660h, pu5Var.f407658f);
        if (zC) {
            pu5Var.f407657e.c(yy0.j1.g(pu5Var.f407660h));
            pu5Var.f407656d.ObjectDesc.d(yy0.j1.g(pu5Var.f407658f).getBytes(StandardCharsets.UTF_8));
        }
        SnsMethodCalculate.markEndTimeMs("updateSnsADObjDynamicField", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic");
        return zC;
    }
}

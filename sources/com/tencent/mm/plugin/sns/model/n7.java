package com.tencent.mm.plugin.sns.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.cm6;
import wq4.cv5;
import wq4.dz4;
import wq4.lw5;
import wq4.q84;

/* loaded from: classes4.dex */
public class n7 implements aw0.s0 {

    /* renamed from: b */
    public final LinkedList f154759b;

    /* renamed from: c */
    public final Map f154760c;

    /* renamed from: d */
    public final LinkedList f154761d;

    /* renamed from: e */
    public final LinkedList f154762e = new LinkedList();

    /* renamed from: f */
    public int f154763f = 3;

    /* renamed from: g */
    public int f154764g = 6;

    /* renamed from: h */
    public boolean f154765h = false;

    /* renamed from: i */
    public boolean f154766i = false;

    /* renamed from: a */
    public volatile i8 f154758a = null;

    public n7() {
        this.f154759b = null;
        this.f154760c = null;
        this.f154761d = null;
        this.f154759b = new LinkedList();
        this.f154760c = new ConcurrentHashMap();
        this.f154761d = new LinkedList();
    }

    public static /* synthetic */ LinkedList b(n7 n7Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        LinkedList linkedList = n7Var.f154762e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return linkedList;
    }

    public static /* synthetic */ LinkedList c(n7 n7Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        LinkedList linkedList = n7Var.f154759b;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return linkedList;
    }

    public static void d(n7 n7Var) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("resumePreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        synchronized (n7Var.f154762e) {
            try {
                boolean zD = qu3.l0.d();
                Iterator it = n7Var.f154762e.iterator();
                while (it.hasNext()) {
                    aw0.t0 t0Var = (aw0.t0) it.next();
                    if (t0Var.f9954q != 1) {
                        SnsInfo snsInfoJ1 = l4.ic().J1(t0Var.f9941d);
                        if (snsInfoJ1 != null) {
                            String strI = d7.i(snsInfoJ1.getLocalid(), (q84) snsInfoJ1.getTimeLine().ContentObj.f408750h.get(0));
                            if (x8.K0(strI)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_RESUME resume preload sns:[%s]", t0Var.f9941d);
                                if (t0Var.b(n7Var) < 0) {
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoService", "SNS_PRELOAD_LOAD curr preload task do scene error. hash:[%d ]", Integer.valueOf(n7Var.hashCode()));
                                    it.remove();
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_RESUME sns:[%s] , video[%s] already download finish, do nothing.", snsInfoJ1.getLocalid(), strI);
                                it.remove();
                            }
                        }
                    } else if (!zD) {
                        q84 q84VarP = n7Var.p(t0Var);
                        if (q84VarP == null) {
                            it.remove();
                            com.tencent.mm.sdk.platformtools.m2.e("SlideFullCard.MicroMsg.SnsVideoService", "resumePreload, findMediaFromMultiVideoAd is null", null);
                        } else {
                            String str = t0Var.f9941d;
                            String strI2 = d7.i(str, q84VarP);
                            if (x8.K0(strI2)) {
                                Object[] objArr = new Object[3];
                                objArr[0] = str;
                                objArr[1] = t0Var.f9942e;
                                dm.n nVar = t0Var.f9945h;
                                objArr[2] = nVar != null ? nVar.S1 : "";
                                com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "resumePreload resume preload sns fakeLocalId: [%s], cdnMediaId: [%s], mediaId: [%s]", objArr);
                                if (t0Var.b(n7Var) < 0) {
                                    com.tencent.mm.sdk.platformtools.m2.s("SlideFullCard.MicroMsg.SnsVideoService", "resumePreload current preload task do scene error. hash: [%d]", Integer.valueOf(n7Var.hashCode()));
                                    it.remove();
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "resumePreload sns fakeLocalId: [%s], video [%s] already download finish, do nothing.", str, strI2);
                                it.remove();
                            }
                        }
                    }
                }
                for (int size = n7Var.f154762e.size(); size < n7Var.f154763f; size++) {
                    n7Var.x();
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("resumePreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("resumePreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public static boolean e(n7 n7Var, PBool pBool) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkPreloadListHasMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        boolean z16 = false;
        pBool.value = false;
        synchronized (n7Var.f154761d) {
            try {
                if (bv3.b0.b(n7Var.f154761d)) {
                    SnsMethodCalculate.markEndTimeMs("checkPreloadListHasMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                } else {
                    Iterator it = n7Var.f154761d.iterator();
                    while (it.hasNext()) {
                        SnsInfo snsInfo = (SnsInfo) it.next();
                        if (su3.t0.f(snsInfo)) {
                            com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "checkPreloadListHasSlideCardAd: preloadList has slideFullCardAd", null);
                            z16 = true;
                        } else if (snsInfo != null && snsInfo.isLookbookCardAd()) {
                            com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "checkPreloadListHasSlideCardAd: preloadList has lookbookAd", null);
                            pBool.value = true;
                        }
                        if (z16 && pBool.value) {
                            break;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("checkPreloadListHasMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("checkPreloadListHasMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return z16;
    }

    public static /* synthetic */ LinkedList f(n7 n7Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        LinkedList linkedList = n7Var.f154761d;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return linkedList;
    }

    public static boolean g(n7 n7Var, SnsInfo snsInfo, PBool pBool, PInt pInt, PString pString) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        boolean z16 = true;
        if (snsInfo != null) {
            if (snsInfo.isAd()) {
                pBool.value = false;
                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            } else if (aw0.m2.ma().d(false)) {
                pBool.value = true;
                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            } else {
                SnsObject snsObjectF = s5.f(snsInfo);
                if (snsObjectF.PreDownloadInfo == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "sns obj is null or sns obj PreDownloadInfo is null", null);
                    pBool.value = true;
                    SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                } else {
                    SnsMethodCalculate.markStartTimeMs("getTimelinePreloadPercent", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
                    int i16 = zw3.a.f447792g;
                    SnsMethodCalculate.markEndTimeMs("getTimelinePreloadPercent", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
                    if (i16 <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "%d can not preload because percent <= 0", Integer.valueOf(n7Var.hashCode()));
                        pBool.value = true;
                        SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                    } else {
                        pString.value = pw3.x0.t0(snsObjectF.Id);
                        pInt.value = i16;
                        if (zw3.a.a()) {
                            pBool.value = false;
                            SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_LOAD enableTimelinePreload [false]", null);
                            pBool.value = true;
                            SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                        }
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return z16;
        }
        pBool.value = true;
        SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreloadInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        z16 = false;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return z16;
    }

    public static boolean h(n7 n7Var, SnsInfo snsInfo, PBool pBool, PInt pInt, PString pString) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        boolean z16 = true;
        if (snsInfo != null) {
            if (snsInfo.isAd()) {
                pBool.value = false;
                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            } else if (x8.H1(snsInfo.getCreateTime()) < 86400 && !aw0.m2.ma().d(false)) {
                SnsObject snsObjectF = s5.f(snsInfo);
                if (snsObjectF.PreDownloadInfo == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "sns obj is null or sns obj PreDownloadInfo is null", null);
                    pBool.value = true;
                    SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "%d check sns video[%s] preload [%d %d %s]", Integer.valueOf(n7Var.hashCode()), snsInfo.getLocalid(), Integer.valueOf(snsObjectF.PreDownloadInfo.f397786d), Integer.valueOf(snsObjectF.PreDownloadInfo.f397787e), snsObjectF.PreDownloadInfo.f397788f);
                    if (snsObjectF.PreDownloadInfo.f397786d <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "%d can not preload because percent <= 0", Integer.valueOf(n7Var.hashCode()));
                        pBool.value = true;
                        SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                    } else {
                        pString.value = pw3.x0.t0(snsObjectF.Id);
                        dz4 dz4Var = snsObjectF.PreDownloadInfo;
                        pInt.value = dz4Var.f397786d;
                        if (mu0.b.a(dz4Var.f397788f)) {
                            pBool.value = false;
                            SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                        } else {
                            if (com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                                i16 = snsObjectF.PreDownloadInfo.f397787e & 1;
                            } else if (com.tencent.mm.sdk.platformtools.w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                                i16 = snsObjectF.PreDownloadInfo.f397787e & 2;
                            } else if (com.tencent.mm.sdk.platformtools.w4.p(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                                i16 = snsObjectF.PreDownloadInfo.f397787e & 4;
                            } else {
                                pBool.value = false;
                                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                            }
                            if (i16 > 0) {
                                pBool.value = false;
                                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                            } else {
                                pBool.value = false;
                                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                            }
                        }
                    }
                }
            } else {
                pBool.value = true;
                SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            }
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return z16;
        }
        pBool.value = true;
        SnsMethodCalculate.markEndTimeMs("checkSnsVideoPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        z16 = false;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static dm.n i(com.tencent.mm.plugin.sns.model.n7 r27, com.tencent.mm.plugin.sns.storage.SnsInfo r28, com.tencent.mm.pointers.PInt r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.n7.i(com.tencent.mm.plugin.sns.model.n7, com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.pointers.PInt, java.lang.String):dm.n");
    }

    /* JADX WARN: Finally extract failed */
    public static void j(n7 n7Var, String str, List list, PInt pInt) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        n7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doPreloadAdVideos", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        for (int i16 = 0; i16 < list.size(); i16++) {
            dm.n nVar = (dm.n) list.get(i16);
            if (nVar != null) {
                String strD = pw3.l0.d(str, nVar.S1 + "_");
                aw0.t0 t0Var = new aw0.t0(nVar, strD);
                t0Var.f9952o = n7Var.f154766i;
                t0Var.f9954q = 1;
                if (t0Var.b(n7Var) < 0) {
                    Integer numValueOf = Integer.valueOf(n7Var.hashCode());
                    dm.n nVar2 = t0Var.f9945h;
                    com.tencent.mm.sdk.platformtools.m2.s("SlideFullCard.MicroMsg.SnsVideoService", "tryPreload, curr preload task do scene error. hash: [%d], localId: [%s], fakeLocalId: [%s], mediaId: [%s], cdnMediaId: [%s]", numValueOf, str, strD, nVar2 != null ? nVar2.S1 : "", t0Var.f9942e);
                } else {
                    Integer numValueOf2 = Integer.valueOf(pInt.value);
                    dm.n nVar3 = t0Var.f9945h;
                    com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "tryPreload, sns:[%s] start to preload, pPreloadPercent: %d, localId: [%s], fakeLocalId: [%s], mediaId: [%s], cdnMediaId: [%s] [success to preload]", strD, numValueOf2, str, strD, nVar3 != null ? nVar3.S1 : "", t0Var.f9942e);
                    t0Var.f9951n = System.currentTimeMillis();
                    synchronized (n7Var.f154762e) {
                        try {
                            n7Var.f154762e.add(i16, t0Var);
                        } catch (Throwable th6) {
                            SnsMethodCalculate.markEndTimeMs("doPreloadAdVideos", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                            throw th6;
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("doPreloadAdVideos", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public static byte[] q(q84 q84Var) {
        lw5 lw5Var;
        SnsMethodCalculate.markStartTimeMs("getSnsVideoCtxBuffer", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (q84Var == null || (lw5Var = q84Var.A1) == null || TextUtils.isEmpty(lw5Var.f404483e)) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoCtxBuffer", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return null;
        }
        try {
            cv5 cv5Var = new cv5();
            cv5Var.f396828d = q84Var.A1.f404483e;
            byte[] byteArray = cv5Var.toByteArray();
            SnsMethodCalculate.markEndTimeMs("getSnsVideoCtxBuffer", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return byteArray;
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsVideoService", "set getSnsVideoCtxBuffer error", null);
            SnsMethodCalculate.markEndTimeMs("getSnsVideoCtxBuffer", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return null;
        }
    }

    public static String r(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getValidVideoRule", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (q84Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "mediaObj is null", null);
            SnsMethodCalculate.markEndTimeMs("getValidVideoRule", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return "";
        }
        LinkedList linkedList = q84Var.T;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            cm6 cm6Var = (cm6) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "rule type:%s value:%s", cm6Var.f396576d, cm6Var.f396577e);
        }
        if (linkedList.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("getValidVideoRule", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return "";
        }
        cm6 cm6Var2 = (cm6) linkedList.get(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "select rule type:%s value:%s", cm6Var2.f396576d, cm6Var2.f396577e);
        String str = cm6Var2.f396577e;
        SnsMethodCalculate.markEndTimeMs("getValidVideoRule", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return str;
    }

    @Override // aw0.s0
    public void a(aw0.t0 t0Var, boolean z16, int i16, int i17) {
        aw0.t2 t2VarJ;
        aw0.t0 t0Var2;
        SnsMethodCalculate.markStartTimeMs("onPreloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (t0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsVideoService", "%d on preload finish but scene is null?", Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("onPreloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return;
        }
        synchronized (this.f154762e) {
            try {
                Iterator it = this.f154762e.iterator();
                while (true) {
                    t2VarJ = null;
                    if (!it.hasNext()) {
                        t0Var2 = null;
                        break;
                    } else if (t0Var == ((aw0.t0) it.next())) {
                        t0Var2 = t0Var;
                        break;
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onPreloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                throw th6;
            }
        }
        if (t0Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoService", "%d on preload finish, but scene callback not same object.", Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("onPreloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return;
        }
        String str = t0Var.f9945h.O1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "onPreloadFinish snsLocalId:%s media id:%s videoFlag:%s", t0Var.f9941d, t0Var.f9942e, str);
        String str2 = t0Var.f9941d;
        String str3 = t0Var.f9942e;
        com.tencent.mm.sdk.platformtools.u2 u2Var = d7.f154375a;
        SnsMethodCalculate.markStartTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str2)) {
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        } else if (TextUtils.isEmpty(str)) {
            t2VarJ = d7.j(str2, 0);
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        } else {
            String strF = d7.f(str2, str3, str, 0);
            SnsMethodCalculate.markStartTimeMs("getInfoByFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            aw0.t2 t2VarG = aw0.b3.g(strF);
            SnsMethodCalculate.markEndTimeMs("getInfoByFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            t2VarJ = t2VarG;
        }
        if (t2VarJ != null) {
            t2VarJ.f9969f = i17;
            aw0.b3.R(t2VarJ);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_DONE  preload video[%s] finish success[%b] range[%d, %d]  hash:[%d]", t0Var.c(), Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(hashCode()));
        bo.e.b("SnsVideoService", new i7(this, t0Var2));
        SnsMethodCalculate.markEndTimeMs("onPreloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public boolean k(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("addPreloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_ADD null snsInfo . [fail in queue]", null);
            SnsMethodCalculate.markEndTimeMs("addPreloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("getTimelineMaxParallelInQueue", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        int i16 = zw3.a.f447787b;
        SnsMethodCalculate.markEndTimeMs("getTimelineMaxParallelInQueue", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        this.f154763f = i16;
        SnsMethodCalculate.markStartTimeMs("getTimelineMaxPreloadInQueue", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        int i17 = zw3.a.f447786a;
        SnsMethodCalculate.markEndTimeMs("getTimelineMaxPreloadInQueue", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        this.f154764g = i17;
        synchronized (this.f154761d) {
            try {
                if (this.f154761d.size() >= this.f154764g && !snsInfo.isAd()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_ADD sns:[%s] full stack .[fail in queue], and the sns info is not ad.", snsInfo.getLocalid());
                    SnsMethodCalculate.markEndTimeMs("addPreloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                    return false;
                }
                this.f154761d.add(snsInfo);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_ADD hash(%d) sns:[%s] add preload video  [success in queue]", Integer.valueOf(hashCode()), snsInfo.getLocalid());
                SnsMethodCalculate.markEndTimeMs("addPreloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                return true;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("addPreloadVideo", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                throw th6;
            }
        }
    }

    public void l(SnsInfo snsInfo, boolean z16) {
        aw0.t0 t0Var;
        SnsMethodCalculate.markStartTimeMs("addPreloadVideoInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_ADD null snsInfo . [fail in queue]", null);
            SnsMethodCalculate.markEndTimeMs("addPreloadVideoInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return;
        }
        if (z16) {
            synchronized (this.f154762e) {
                try {
                    boolean zF = su3.t0.f(snsInfo);
                    boolean zD = qu3.l0.d();
                    boolean zIsLookbookCardAd = snsInfo.isLookbookCardAd();
                    String localid = snsInfo.getLocalid();
                    Iterator it = this.f154762e.iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        aw0.t0 t0Var2 = (aw0.t0) it.next();
                        if (zF || zIsLookbookCardAd) {
                            if ((zF && !zD) || zIsLookbookCardAd) {
                                String str = t0Var2.f9941d;
                                dm.n nVar = t0Var2.f9945h;
                                String strJ = pw3.l0.j(str, (nVar != null ? nVar.S1 : "") + "_");
                                if (!x8.N0(localid, strJ) && x8.D0(localid, strJ)) {
                                    i16++;
                                    t0Var2.f9951n = System.currentTimeMillis();
                                    Collections.sort(this.f154762e, new e7(this));
                                    com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "addPreloadVideoInTimeLine, sns fakeLocalId [%s] and localId [%s] is downloading. [already in queue]", str, localid);
                                }
                            }
                        } else if (t0Var2.f9941d.equals(snsInfo.getLocalid())) {
                            t0Var2.f9951n = System.currentTimeMillis();
                            Collections.sort(this.f154762e, new f7(this));
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_ADD sns:[%s] is downloading. [already in queue]", snsInfo.getLocalid());
                            SnsMethodCalculate.markEndTimeMs("addPreloadVideoInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                            return;
                        }
                    }
                    if (zF && !zD && i16 > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "addPreloadVideoInTimeLine, slideFullCardAd hit currentPreloadList. and hitPreloadListCount is " + i16, null);
                        SnsMethodCalculate.markEndTimeMs("addPreloadVideoInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                        return;
                    }
                    if (zIsLookbookCardAd && i16 > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "addPreloadVideoInTimeLine, lookbookAd hit currentPreloadList, hitPreloadListCount=" + i16, null);
                        SnsMethodCalculate.markEndTimeMs("addPreloadVideoInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                        return;
                    }
                    if (this.f154762e.size() >= this.f154763f && (t0Var = (aw0.t0) this.f154762e.poll()) != null) {
                        t0Var.e();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_ADD sns:[%s] cancel preload.", snsInfo.getLocalid());
                    }
                } finally {
                    SnsMethodCalculate.markEndTimeMs("addPreloadVideoInTimeLine", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                }
            }
        }
        if (k(snsInfo) && z16) {
            x();
        }
    }

    public boolean m(q84 q84Var, int i16, String str, boolean z16, boolean z17, int i17, String str2) {
        SnsMethodCalculate.markStartTimeMs("addSnsVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsVideoService", "addSnsVideoTask snsLocalId:%s mediaId:%s", str, str2);
        if (q84Var.f408103h == 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoService", "add video task, but url is weixin, do nothing", null);
            SnsMethodCalculate.markEndTimeMs("addSnsVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return false;
        }
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_timeline_jump_downloading_task, true);
        i8 i8Var = this.f154758a;
        if (zNa && i8Var != null && !TextUtils.isEmpty(i8Var.f154543b) && !TextUtils.isEmpty(i8Var.f154547f) && i8Var.f154547f.equals(str) && i8Var.f154543b.equals(str2) && z16 == i8Var.f154544c) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsVideoService", "[%s]task is downloading now.", str2);
            SnsMethodCalculate.markEndTimeMs("addSnsVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return true;
        }
        i8 i8Var2 = new i8();
        i8Var2.f154543b = d7.c(i16, q84Var);
        i8Var2.f154545d = q84Var;
        i8Var2.f154546e = i16;
        i8Var2.f154547f = str;
        i8Var2.f154544c = z16 ? 1 : 0;
        i8Var2.f154548g = i17;
        SnsMethodCalculate.markStartTimeMs("offerQueue", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        bo.e.b("SnsVideoService", new k7(this, i8Var2, z17));
        SnsMethodCalculate.markEndTimeMs("offerQueue", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (z17) {
            y();
        }
        SnsMethodCalculate.markEndTimeMs("addSnsVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return true;
    }

    public void n() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        this.f154758a = null;
        synchronized (this.f154762e) {
            try {
                this.f154762e.clear();
            } finally {
            }
        }
        ((ConcurrentHashMap) this.f154760c).clear();
        this.f154759b.clear();
        synchronized (this.f154761d) {
            try {
                this.f154761d.clear();
            } finally {
            }
        }
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("clearPreloadList", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        synchronized (this.f154761d) {
            try {
                this.f154761d.clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clearPreloadList", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("clearPreloadList", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public final q84 p(aw0.t0 t0Var) {
        SnsMethodCalculate.markStartTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        q84 q84Var = null;
        if (t0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SlideFullCard.MicroMsg.SnsVideoService", "findMediaFromMultiVideoAd, current is null", null);
            SnsMethodCalculate.markEndTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return null;
        }
        dm.n nVar = t0Var.f9945h;
        String str = nVar != null ? nVar.S1 : "";
        String str2 = t0Var.f9941d;
        String strJ = pw3.l0.j(str2, str + "_");
        com.tencent.mm.sdk.platformtools.m2.j("SlideFullCard.MicroMsg.SnsVideoService", "findMediaFromMultiVideoAd, localId is " + strJ + ", current resume preload fakeLocalId is " + str2 + ", current resume preload mediaId is " + str + ", cdnMediaId is " + t0Var.f9942e, null);
        SnsInfo snsInfoJ1 = l4.ic().J1(strJ);
        if (snsInfoJ1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SlideFullCard.MicroMsg.SnsVideoService", "findMediaFromMultiVideoAd, snsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return null;
        }
        if (!su3.t0.f(snsInfoJ1) || snsInfoJ1.getAdXml().adSliderFullCardInfo == null) {
            if (!snsInfoJ1.isLookbookCardAd()) {
                SnsMethodCalculate.markEndTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.e("SlideFullCard.MicroMsg.SnsVideoService", "findMediaFromMultiVideoAd, getLookbookAdMediaById, mediaId=" + str, null);
            q84 q84VarD = qu3.m0.d(snsInfoJ1, str);
            SnsMethodCalculate.markEndTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return q84VarD;
        }
        List<uq3.u0> list = snsInfoJ1.getAdXml().adSliderFullCardInfo.resInfoList;
        if (bv3.b0.b(list)) {
            com.tencent.mm.sdk.platformtools.m2.e("SlideFullCard.MicroMsg.SnsVideoService", "findMediaFromMultiVideoAd, adSlideFullCardItemInfoList is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return null;
        }
        Iterator<uq3.u0> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            uq3.u0 next = it.next();
            if (!x8.N0(str, next.f375038e.f408099d) && x8.D0(str, next.f375038e.f408099d)) {
                q84Var = next.f375038e;
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("findMediaFromMultiVideoAd", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return q84Var;
    }

    public boolean s(q84 q84Var, int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        i8 i8Var = this.f154758a;
        if (i8Var != null && !TextUtils.isEmpty(i8Var.f154547f) && i8Var.f154547f.equals(str)) {
            SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return true;
        }
        String strC = d7.c(i16, q84Var);
        if (TextUtils.isEmpty(strC)) {
            SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return false;
        }
        boolean zContainsKey = ((ConcurrentHashMap) this.f154760c).containsKey(strC);
        SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return zContainsKey;
    }

    public void t(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsTimelinePage", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        this.f154766i = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "set isInSnsTimeline:%b", Boolean.valueOf(z16));
        if ((this.f154766i && !zw3.a.a()) || this.f154765h) {
            v();
        }
        aw0.a2 a2VarMa = aw0.m2.ma();
        boolean z17 = this.f154766i;
        a2VarMa.f9682f = z17;
        if (z17) {
            a2VarMa.g();
        }
        SnsMethodCalculate.markEndTimeMs("setIsTimelinePage", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public void u() {
        SnsMethodCalculate.markStartTimeMs("startPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        x();
        SnsMethodCalculate.markEndTimeMs("startPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public void v() {
        SnsMethodCalculate.markStartTimeMs("stopPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        boolean z16 = x8.f182599a;
        bo.e.b("SnsVideoService", new g7(this));
        SnsMethodCalculate.markEndTimeMs("stopPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public boolean w(String str, Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("stopVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("stopVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            return false;
        }
        bo.e.b("SnsVideoService", new j7(this, str, objArr));
        SnsMethodCalculate.markEndTimeMs("stopVideoTask", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        return true;
    }

    public final synchronized void x() {
        SnsMethodCalculate.markStartTimeMs("tryPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "SNS_PRELOAD_LOAD preload size:%d  queue size:%d", Integer.valueOf(this.f154762e.size()), Integer.valueOf(this.f154761d.size()));
        bo.e.b("SnsVideoService", new h7(this));
        SnsMethodCalculate.markEndTimeMs("tryPreload", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }

    public void y() {
        SnsMethodCalculate.markStartTimeMs("tryStart", "com.tencent.mm.plugin.sns.model.SnsVideoService");
        bo.e.b("SnsVideoService", new l7(this));
        SnsMethodCalculate.markEndTimeMs("tryStart", "com.tencent.mm.plugin.sns.model.SnsVideoService");
    }
}

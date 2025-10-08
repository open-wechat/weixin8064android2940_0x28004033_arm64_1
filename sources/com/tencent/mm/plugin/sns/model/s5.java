package com.tencent.mm.plugin.sns.model;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.plugin.sns.config.RCSnsCmtEmoticonAutoLoad;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import wq4.af0;
import wq4.dz4;
import wq4.hw5;
import wq4.hx5;
import wq4.k90;
import wq4.kx5;
import wq4.mv5;
import wq4.nh5;
import wq4.q84;
import wq4.r50;
import wq4.sy5;
import wq4.tv5;
import wq4.uu5;
import wq4.vu5;
import wq4.yw5;

/* loaded from: classes4.dex */
public abstract class s5 {

    /* renamed from: a */
    public static long f154913a;

    /* renamed from: b */
    public static long f154914b;

    /* renamed from: c */
    public static long f154915c;

    /* renamed from: d */
    public static int f154916d;

    /* renamed from: e */
    public static final long f154917e;

    /* renamed from: f */
    public static final Map f154918f;

    static {
        new TreeMap(new q5());
        f154913a = 0L;
        f154914b = 0L;
        f154915c = 0L;
        f154916d = 0;
        f154917e = 86400L;
        f154918f = new ConcurrentHashMap();
    }

    public static void a(SnsInfo snsInfo, SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("checkLocalDeletedComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (snsInfo != null) {
            try {
                if (snsInfo.field_attrBuf != null) {
                    String strS = nt0.w1.s();
                    long jE = kc.e();
                    SnsObject snsObject2 = (SnsObject) new SnsObject().parseFrom(snsInfo.field_attrBuf);
                    if (snsObject2 != null && !x8.L0(snsObject2.CommentUserList) && snsObject != null) {
                        ArrayList arrayList = new ArrayList();
                        if (snsObject.CommentUserList == null) {
                            snsObject.CommentUserList = new LinkedList<>();
                        }
                        Iterator<mv5> it = snsObject.CommentUserList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(it.next().f405210m));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<mv5> it5 = snsObject2.CommentUserList.iterator();
                        while (it5.hasNext()) {
                            mv5 next = it5.next();
                            if (x8.D0(next.f405204d, strS) && next.f405216s > 0) {
                                if (jE - next.f405209i > f154917e) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "it's time to delete local comment deleted tip:[%s,%s]", Integer.valueOf(next.f405210m), next.f405204d);
                                } else if (!arrayList.contains(Integer.valueOf(next.f405210m))) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "insert a local fake comment deleted tip:[%s,%s]", Integer.valueOf(next.f405210m), next.f405204d);
                                    arrayList2.add(next);
                                }
                            }
                        }
                        if (!x8.L0(arrayList2)) {
                            snsObject.CommentUserList.addAll(arrayList2);
                        }
                        Collections.sort(snsObject.CommentUserList, new r5());
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkLocalDeletedComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
    }

    public static EmojiInfo b(tv5 tv5Var) {
        SnsMethodCalculate.markStartTimeMs("createSnsEmojiInfo", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        EmojiInfo emojiInfo = new EmojiInfo();
        if (tv5Var == null) {
            SnsMethodCalculate.markEndTimeMs("createSnsEmojiInfo", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return emojiInfo;
        }
        if (tv5Var.f411100e == null) {
            emojiInfo.field_md5 = tv5Var.f411099d;
            SnsMethodCalculate.markEndTimeMs("createSnsEmojiInfo", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return emojiInfo;
        }
        try {
            af0 af0Var = new af0();
            af0Var.parseFrom(tv5Var.f411100e.f405660f.f181696a);
            ru1.m.a(af0Var, emojiInfo);
            emojiInfo.field_temp = 1;
            emojiInfo.field_catalog = 65;
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("createSnsEmojiInfo", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return emojiInfo;
    }

    public static q84 c(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (l4.Fd()) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return null;
        }
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return null;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        r50 r50Var = timeLine.ContentObj;
        if (r50Var == null || r50Var.f408750h.size() == 0 || timeLine.ContentObj.f408750h.size() <= i16) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return null;
        }
        q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(i16);
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return q84Var;
    }

    public static q84 d(SnsInfo snsInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        TimeLineObject timeLine = snsInfo.getTimeLine();
        r50 r50Var = timeLine.ContentObj;
        if (r50Var == null || r50Var.f408750h.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return null;
        }
        Iterator it = timeLine.ContentObj.f408750h.iterator();
        while (it.hasNext()) {
            q84 q84Var = (q84) it.next();
            if (q84Var.f408099d.equals(str)) {
                SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                return q84Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return null;
    }

    public static SnsObject e(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getMergeSnsObject", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        try {
            if (snsInfo.contentByteMd5 == null) {
                snsInfo.contentByteMd5 = rj.k.g(snsInfo.field_content) + rj.k.g(snsInfo.field_attrBuf);
            }
            Map map = f154918f;
            if (((ConcurrentHashMap) map).containsKey(snsInfo.contentByteMd5)) {
                SnsObject snsObject = (SnsObject) ((ConcurrentHashMap) map).get(snsInfo.contentByteMd5);
                if (snsObject != null) {
                    l4.Hb().t(snsObject);
                    SnsMethodCalculate.markEndTimeMs("getMergeSnsObject", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                    return snsObject;
                }
            }
            SnsObject snsObject2 = (SnsObject) new SnsObject().parseFrom(snsInfo.field_attrBuf);
            ((ConcurrentHashMap) map).put(snsInfo.contentByteMd5, snsObject2);
            l4.Hb().t(snsObject2);
            SnsMethodCalculate.markEndTimeMs("getMergeSnsObject", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return snsObject2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorageLogic", "SnsObject parseFrom error", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
            SnsObject snsObject3 = new SnsObject();
            SnsMethodCalculate.markEndTimeMs("getMergeSnsObject", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return snsObject3;
        }
    }

    public static SnsObject f(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getMergeSnsObjectWithCache", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        try {
            SnsObject snsObjectT = l4.Hb().t((SnsObject) new SnsObject().parseFrom(snsInfo.field_attrBuf));
            if (snsObjectT.Id == 0) {
                long j16 = snsInfo.field_snsId;
                if (j16 != 0) {
                    snsObjectT.Id = j16;
                }
            }
            ((ConcurrentHashMap) f154918f).clear();
            SnsMethodCalculate.markEndTimeMs("getMergeSnsObjectWithCache", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return snsObjectT;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorageLogic", "SnsObject parseFrom error", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
            SnsObject snsObject = new SnsObject();
            SnsMethodCalculate.markEndTimeMs("getMergeSnsObjectWithCache", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return snsObject;
        }
    }

    public static String g(String str) {
        SnsMethodCalculate.markStartTimeMs("getTagName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        LinkedList linkedList = new LinkedList();
        Cursor cursorR0 = l4.Mc().R0();
        if (cursorR0.moveToFirst()) {
            do {
                com.tencent.mm.plugin.sns.storage.l2 l2Var = new com.tencent.mm.plugin.sns.storage.l2();
                l2Var.convertFrom(cursorR0);
                String str2 = l2Var.field_tagName;
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                linkedList.add(str2);
            } while (cursorR0.moveToNext());
        }
        cursorR0.close();
        int i16 = 1;
        String str3 = str;
        while (linkedList.contains(str3)) {
            str3 = str + i16;
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("getTagName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:283:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0029 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(java.lang.String r18, int r19, java.util.LinkedList r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.s5.h(java.lang.String, int, java.util.LinkedList, java.lang.String):void");
    }

    public static boolean i(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("isLocalPrivated", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("isLocalPrivated", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return false;
        }
        boolean z17 = i16 > 0;
        SnsMethodCalculate.markEndTimeMs("isLocalPrivated", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return z17;
    }

    public static boolean j(int i16) {
        SnsMethodCalculate.markStartTimeMs("isWsFold", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        boolean z16 = (i16 & 16) > 0;
        SnsMethodCalculate.markEndTimeMs("isWsFold", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return z16;
    }

    public static String k(List list) {
        SnsMethodCalculate.markStartTimeMs("listToString", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str.length() == 0) {
                str = str2;
            } else {
                str = str + "," + str2;
            }
        }
        SnsMethodCalculate.markEndTimeMs("listToString", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return str;
    }

    public static nh5 l(nh5 nh5Var, byte[] bArr) {
        nh5 nh5Var2;
        SnsMethodCalculate.markStartTimeMs("mergeOperation", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (bArr != null) {
            try {
                nh5Var2 = ((SnsObject) new SnsObject().parseFrom(bArr)).ObjectOperations;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("mergeOperation", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                return null;
            }
        } else {
            nh5Var2 = null;
        }
        if (nh5Var == null) {
            SnsMethodCalculate.markEndTimeMs("mergeOperation", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return nh5Var2;
        }
        yw5 yw5Var = new yw5();
        if (nh5Var2 != null) {
            yw5Var = (yw5) yw5Var.parseFrom(nh5Var2.f405660f.f181696a);
        }
        yw5 yw5Var2 = (yw5) new yw5().parseFrom(nh5Var.f405660f.f181696a);
        if (yw5Var2.f415595h == null) {
            yw5Var2.f415595h = yw5Var.f415595h;
        }
        k90 k90Var = yw5Var.f415594g;
        if (k90Var == null) {
            yw5Var2.f415594g = null;
        } else if (yw5Var2.f415594g == null) {
            yw5Var2.f415594g = k90Var;
        }
        byte[] byteArray = yw5Var2.toByteArray();
        nh5 nh5Var3 = new nh5();
        nh5Var3.d(byteArray);
        SnsMethodCalculate.markEndTimeMs("mergeOperation", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return nh5Var3;
    }

    public static void m(SnsInfo snsInfo, SnsObject snsObject) {
        SnsObject snsObject2;
        dz4 dz4Var;
        int i16;
        SnsMethodCalculate.markStartTimeMs("mergePreloadInfo", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (snsInfo.getTypeFlag() == 15 && (snsObject2 = (SnsObject) new SnsObject().parseFrom(snsInfo.field_attrBuf)) != null && (dz4Var = snsObject2.PreDownloadInfo) != null && (i16 = dz4Var.f397786d) > 0) {
                snsObject.PreDownloadInfo = dz4Var;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "mergePreloadInfo predownload info [%d %d %s] cost[%d]", Integer.valueOf(i16), Integer.valueOf(snsObject.PreDownloadInfo.f397787e), snsObject.PreDownloadInfo.f397788f, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorageLogic", "mergePreloadInfo error %s", e16.toString());
        }
        SnsMethodCalculate.markEndTimeMs("mergePreloadInfo", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
    }

    public static void n(long j16, vu5 vu5Var) {
        SnsMethodCalculate.markStartTimeMs("removeComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        uu5 uu5Var = vu5Var.f412868f;
        if (uu5Var.f411970h != 9) {
            SnsMethodCalculate.markEndTimeMs("removeComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return;
        }
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("removeComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return;
        }
        try {
            SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE1.field_attrBuf);
            snsObject.Id = j16;
            Iterator<mv5> it = snsObject.CommentUserList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                mv5 next = it.next();
                if (next.f405210m == uu5Var.f411975p && !x8.K0(next.f405204d) && next.f405204d.equals(uu5Var.f411966d)) {
                    snsObject.CommentUserList.remove(next);
                    break;
                }
            }
            snsInfoE1.setAttrBuf(snsObject.toByteArray());
            l4.ic().t4(snsObject.Id, snsInfoE1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("removeComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
    }

    public static long o(SnsInfo snsInfo, SnsObject snsObject, String str, int i16) {
        boolean z16;
        boolean z17;
        com.tencent.mm.protobuf.g gVar;
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (snsInfo == null) {
            snsInfo = new SnsInfo();
        }
        byte[] bArr = snsInfo.field_content;
        i4 i4VarHb = l4.Hb();
        long j16 = snsInfo.field_snsId;
        synchronized (i4VarHb) {
            SnsMethodCalculate.markStartTimeMs("checkNotDel", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            Iterator it = i4VarHb.f154530a.f284529h.iterator();
            while (true) {
                z16 = false;
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("checkNotDel", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    z17 = true;
                    break;
                }
                if (((jx3.m) it.next()).f284543d == j16) {
                    SnsMethodCalculate.markEndTimeMs("checkNotDel", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    z17 = false;
                    break;
                }
            }
        }
        if (!z17) {
            long j17 = snsObject.Id;
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return j17;
        }
        if (snsObject.NoChange != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "hit the filter id:" + snsObject.Id + "  " + pw3.x0.t0(snsObject.Id), null);
            if (!snsInfo.isSourceExist(i16)) {
                snsInfo.addSourceFlag(i16);
                z16 = true;
            }
            if (z16) {
                l4.ic().t4(snsObject.Id, snsInfo);
            }
            long j18 = snsObject.Id;
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return j18;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "hasChange id:%s listSize %s Stringid %s", pw3.x0.t0(snsObject.Id), Integer.valueOf(snsObject.CommentUserList.size()), pw3.x0.t0(snsObject.Id));
        nh5 nh5Var = snsObject.ObjectDesc;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "object desc is null", null);
            long j19 = snsObject.Id;
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return j19;
        }
        String str2 = new String(gVar.g());
        if (x8.K0(str2)) {
            long j26 = snsObject.Id;
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return j26;
        }
        if (!snsInfo.setContent(str2)) {
            long j27 = snsObject.Id;
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return j27;
        }
        snsObject.ObjectOperations = l(snsObject.ObjectOperations, snsInfo.field_attrBuf);
        snsObject.ObjectDesc.d(new byte[0]);
        snsInfo.setUserName(snsObject.Username);
        snsInfo.setCreateTime(snsObject.CreateTime);
        snsInfo.setLikeFlag(snsObject.LikeFlag);
        snsInfo.setSnsId(snsObject.Id);
        snsInfo.setStringSeq(snsObject.Id);
        snsInfo.field_serverExtFlag = snsObject.ExtFlag;
        snsInfo.addSourceFlag(i16);
        try {
            if (!snsInfo.isAd()) {
                a(snsInfo, snsObject);
            }
            m(snsInfo, snsObject);
            snsInfo.setAttrBuf(snsObject.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        timeLine.UserName = snsObject.Username;
        int i17 = timeLine.Privated;
        snsInfo.setPravited(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "ext flag %s  extflag %s", Long.valueOf(snsObject.Id), Integer.valueOf(snsObject.ExtFlag));
        SnsMethodCalculate.markStartTimeMs("checkClearOldVideo", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper");
        SnsMethodCalculate.markStartTimeMs("getSnsMultiVideoNeedClearOldVideoConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
        kx5 kx5VarL = fz3.d.f234378a.l();
        boolean z18 = kx5VarL != null && kx5VarL.f403572w == 1;
        SnsMethodCalculate.markEndTimeMs("getSnsMultiVideoNeedClearOldVideoConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
        if (z18) {
            ((rd5.t0) rd5.t0.f344539d).h(new iz3.b(bArr, timeLine), "sns_multi_video_clear");
        }
        SnsMethodCalculate.markEndTimeMs("checkClearOldVideo", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper");
        int i18 = snsObject.ExtFlag;
        SnsMethodCalculate.markStartTimeMs("isBIDIRFRIEND", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        boolean z19 = (i18 & 1) > 0;
        SnsMethodCalculate.markEndTimeMs("isBIDIRFRIEND", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (z19) {
            snsInfo.setExtFlag();
        } else {
            snsInfo.unSetExtFlag();
        }
        if (snsObject.WeiShangFeedType != 0) {
            snsInfo.setWsFeedTypeFlag();
        } else {
            snsInfo.clearWsFeedTypeFlag();
        }
        if (j(snsObject.ExtFlag)) {
            snsInfo.addSourceFlag(128);
            com.tencent.mm.plugin.sns.storage.n2 n2VarX0 = l4.jd().x0(snsObject.Id);
            if (n2VarX0 != null && !x8.M0(n2VarX0.field_groupStrcut)) {
                sy5 sy5Var = new sy5();
                try {
                    sy5Var.parseFrom(n2VarX0.field_groupStrcut);
                    z16 = !x8.L0(sy5Var.f410291d);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsInfoStorageLogic", "parse SnsWsGroupStruct fail:%s", e17.getMessage());
                }
            }
            if (n2VarX0 == null || !z16) {
                snsInfo.cleanWsFoldFlag();
            } else {
                snsInfo.setWsFoldFlag();
            }
        } else {
            snsInfo.cleanWsFoldFlag();
        }
        if (i17 == 1 && i16 != 4 && i16 != 16 && i16 != 64) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorageLogic", "svr error push me the private pic in timelnie or others", null);
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return 0L;
        }
        if (i17 == 1 || (!str.equals(snsObject.Username) && i16 == 4)) {
            snsInfo.setLocalPrivate();
        }
        snsInfo.setTimeLine(timeLine);
        snsInfo.setTypeFlag(timeLine.ContentObj.f408747e);
        snsInfo.setSubTypeFlag(timeLine.ContentObj.f408751i);
        if (!l4.ic().t4(snsObject.Id, snsInfo)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorageLogic", "", null);
        }
        if (qy1.d.g().c(new RCSnsCmtEmoticonAutoLoad()) == 1) {
            Iterator<mv5> it5 = snsObject.CommentUserList.iterator();
            while (it5.hasNext()) {
                Iterator it6 = it5.next().f405218u.iterator();
                while (it6.hasNext()) {
                    EmojiInfo emojiInfoB = b((tv5) it6.next());
                    if (com.tencent.mm.storage.r4.f().c().X1(emojiInfoB.field_md5) == null) {
                        com.tencent.mm.storage.r4.f().c().insert(emojiInfoB);
                        up.h.f374649a.e(emojiInfoB, null);
                    }
                }
            }
        }
        long j28 = snsObject.Id;
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return j28;
    }

    public static long p(SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        SnsInfo snsInfoE1 = l4.ic().e1(snsObject.Id);
        if (snsInfoE1 == null) {
            snsInfoE1 = new SnsInfo();
        }
        long jO = o(snsInfoE1, snsObject, "", 0);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return jO;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q(int r18) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.s5.q(int):boolean");
    }

    public static void r(int i16) {
        SnsMethodCalculate.markStartTimeMs("unsetOmitResendFlag", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        SnsInfo snsInfoG1 = l4.ic().G1(i16);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("unsetOmitResendFlag", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return;
        }
        snsInfoG1.unsetOmittedFailResend();
        l4.ic().Q4(i16, snsInfoG1);
        SnsMethodCalculate.markEndTimeMs("unsetOmitResendFlag", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
    }

    public static boolean s(long j16, vu5 vu5Var) {
        SnsMethodCalculate.markStartTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        uu5 uu5Var = vu5Var.f412868f;
        int i16 = uu5Var.f411970h;
        if (i16 != 1 && i16 != 2) {
            SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return true;
        }
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return true;
        }
        if (snsInfoE1.getTypeFlag() == 21 && !uw3.h.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "passed because close lucky", null);
            SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return false;
        }
        try {
            SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE1.field_attrBuf);
            snsObject.Id = j16;
            int i17 = uu5Var.f411970h;
            if (i17 == 1) {
                Iterator<mv5> it = snsObject.LikeUserList.iterator();
                while (it.hasNext()) {
                    mv5 next = it.next();
                    if (next.f405209i == uu5Var.f411972m && next.f405204d.equals(uu5Var.f411966d)) {
                        SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                        return true;
                    }
                }
                snsObject.LikeUserList.add(i4.l(vu5Var));
            } else if (i17 == 2) {
                Iterator<mv5> it5 = snsObject.CommentUserList.iterator();
                while (it5.hasNext()) {
                    mv5 next2 = it5.next();
                    if (next2.f405209i == uu5Var.f411972m && next2.f405204d.equals(uu5Var.f411966d)) {
                        SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                        return true;
                    }
                }
                snsObject.CommentUserList.add(i4.l(vu5Var));
            }
            snsInfoE1.setAttrBuf(snsObject.toByteArray());
            l4.ic().t4(snsObject.Id, snsInfoE1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("updataComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        return true;
    }

    public static void t(long j16, vu5 vu5Var) {
        SnsMethodCalculate.markStartTimeMs("updataHbAction", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        uu5 uu5Var = vu5Var.f412868f;
        if (uu5Var.f411970h != 13) {
            SnsMethodCalculate.markEndTimeMs("updataHbAction", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return;
        }
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        if (snsInfoE1 == null) {
            SnsMethodCalculate.markEndTimeMs("updataHbAction", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            return;
        }
        try {
            SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE1.field_attrBuf);
            snsObject.Id = j16;
            if (snsObject.SnsRedEnvelops == null) {
                snsObject.SnsRedEnvelops = new hx5();
            }
            if (uu5Var.f411970h == 13) {
                Iterator it = snsObject.SnsRedEnvelops.f401133e.iterator();
                while (it.hasNext()) {
                    if (((hw5) it.next()).f401112d.equals(uu5Var.f411966d)) {
                        SnsMethodCalculate.markEndTimeMs("updataHbAction", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                        return;
                    }
                }
                hw5 hw5Var = new hw5();
                hw5Var.f401114f = uu5Var.f411979t;
                hw5Var.f401113e = uu5Var.f411972m;
                hw5Var.f401112d = uu5Var.f411966d;
                snsObject.SnsRedEnvelops.f401133e.add(hw5Var);
                hx5 hx5Var = snsObject.SnsRedEnvelops;
                hx5Var.f401132d = hx5Var.f401133e.size();
            }
            snsInfoE1.setAttrBuf(snsObject.toByteArray());
            l4.ic().t4(snsObject.Id, snsInfoE1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsInfoStorageLogic", "error for update hbaction " + e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("updataHbAction", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
    }

    public static void u(LinkedList linkedList, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateSnsSearchIndicator", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (i16 == 0) {
            f154913a = ((SnsObject) linkedList.getFirst()).Id;
            f154914b = ((SnsObject) linkedList.getLast()).Id;
        } else if (i16 == 1) {
            f154913a = ((SnsObject) linkedList.getFirst()).Id;
        } else if (i16 == 2) {
            f154914b = ((SnsObject) linkedList.getLast()).Id;
        }
        SnsMethodCalculate.markEndTimeMs("updateSnsSearchIndicator", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
    }
}

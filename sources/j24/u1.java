package j24;

import android.os.SystemClock;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import wq4.x16;

/* loaded from: classes4.dex */
public final class u1 {

    /* renamed from: a */
    public static final u1 f276415a = new u1();

    /* renamed from: b */
    public static final x f276416b = new x();

    /* renamed from: c */
    public static int f276417c;

    /* renamed from: d */
    public static int f276418d;

    /* renamed from: e */
    public static int f276419e;

    /* renamed from: f */
    public static final Map f276420f;

    /* renamed from: g */
    public static final Map f276421g;

    /* renamed from: h */
    public static final Set f276422h;

    /* renamed from: i */
    public static final List f276423i;

    /* renamed from: j */
    public static int f276424j;

    /* renamed from: k */
    public static o1 f276425k;

    /* renamed from: l */
    public static volatile String f276426l;

    /* renamed from: m */
    public static volatile Long f276427m;

    /* renamed from: n */
    public static long f276428n;

    /* renamed from: o */
    public static long f276429o;

    /* renamed from: p */
    public static long f276430p;

    static {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        kotlin.jvm.internal.o.f(mapSynchronizedMap, "synchronizedMap(...)");
        f276420f = mapSynchronizedMap;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        kotlin.jvm.internal.o.f(mapSynchronizedMap2, "synchronizedMap(...)");
        f276421g = mapSynchronizedMap2;
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        kotlin.jvm.internal.o.f(setSynchronizedSet, "synchronizedSet(...)");
        f276422h = setSynchronizedSet;
        List listSynchronizedList = Collections.synchronizedList(new LinkedList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        f276423i = listSynchronizedList;
        f276424j = 3;
        f276425k = new o1(new ArrayList(), 0, 0, null, false, 16, null);
    }

    public static final void a(u1 u1Var, String str) {
        u1Var.getClass();
        m2.o("MicroMsg.StoryVideoPreloadMgr", "onVideoSourceChange: " + str, new Object[0]);
        z14.h hVar = (z14.h) f276420f.get(str);
        if (hVar != null) {
            u1Var.d(hVar);
            e24.o oVarB = v14.k0.f377867a.b(hVar);
            oVarB.field_cacheSize = 0;
            oVarB.field_totalSize = 0;
            v14.w.f377876t.k().O0(oVarB);
            w6.h(oVarB.field_filePath);
        }
    }

    public static void b(u1 u1Var, List videoItemList, int i16, int i17, Object obj) {
        int iIntValue;
        Object next;
        int i18 = 0;
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        u1Var.getClass();
        kotlin.jvm.internal.o.g(videoItemList, "videoItemList");
        m2.o("MicroMsg.StoryVideoPreloadMgr", "addPreloadVideo withList " + videoItemList.size(), new Object[0]);
        m2.j("MicroMsg.StoryVideoPreloadMgr", "addPreloadVideo withList, isGoodNetwork:" + u1Var.h() + ", isBadNetwork:" + u1Var.g() + ", currentSpeed:" + CdnLogic.getRecentAverageSpeed(2) + " preloadRunningSet " + f276423i.size() + " downloadExpect " + i16, null);
        boolean zG = u1Var.g();
        x xVar = f276416b;
        List list = zG ? xVar.f276443d : xVar.f276442c;
        synchronized (videoItemList) {
            Iterator it = videoItemList.iterator();
            while (it.hasNext()) {
                z14.h hVar = (z14.h) it.next();
                u1 u1Var2 = f276415a;
                if (u1Var2.j(hVar)) {
                    if (i16 > 0) {
                        iIntValue = i16;
                    } else {
                        iIntValue = ((Number) (i18 < list.size() ? list.get(i18) : ph5.n0.g0(list))).intValue();
                    }
                    int iN = u1Var2.n(i18);
                    v14.k0 k0Var = v14.k0.f377867a;
                    String strA = k0Var.a(hVar.f441077c, hVar.f441080f.f413919f);
                    int iC = u1Var2.c(strA, hVar.f441080f, iIntValue, u1Var2.h());
                    e24.o oVarB = k0Var.b(hVar);
                    Iterator it5 = f276423i.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it5.next();
                            if (kotlin.jvm.internal.o.b(((q1) next).f276405c, strA)) {
                                break;
                            }
                        }
                    }
                    if (next != null) {
                        m2.j("MicroMsg.StoryVideoPreloadMgr", "addPreloadVideo withList, " + strA + ", already prealoding!", null);
                    } else if (oVarB.D0() || (oVarB.field_cacheSize / oVarB.field_totalSize) * 100 >= iC) {
                        m2.j("MicroMsg.StoryVideoPreloadMgr", "addPreloadVideo withList, " + strA + ", already reach cache size! cacheSize:" + oVarB.field_cacheSize + ", totalSize:" + oVarB.field_totalSize + ", cachePercent:" + ((oVarB.field_cacheSize / oVarB.field_totalSize) * 100), null);
                    } else {
                        if (f276415a.k(hVar, iC, iN, new q1(0, i18, hVar, iIntValue, iN))) {
                            i18++;
                        }
                    }
                }
            }
        }
        m2.j("MicroMsg.StoryVideoPreloadMgr", "finish addPreloadVideo withList, total pull video task:" + i18 + " preloadRunningSet " + f276423i.size(), null);
    }

    public static boolean l(u1 u1Var, List groupItems, int i16, int i17, boolean z16, int i18, Object obj) {
        int i19;
        z14.f fVar;
        z14.h hVar;
        boolean z17 = (i18 & 8) != 0 ? true : z16;
        u1Var.getClass();
        kotlin.jvm.internal.o.g(groupItems, "groupItems");
        m2.j("MicroMsg.StoryVideoPreloadMgr", "setPreloadQueueFromGallery, galleryItems size:" + groupItems.size() + ", positionV:" + i16 + "  positionH:" + i17 + ", skipPosition:" + z17, null);
        o1 o1Var = f276425k;
        o1Var.getClass();
        if (!(!o1Var.b(groupItems) && o1Var.f276371b == i17 && o1Var.f276370a == i16)) {
            if (i16 >= 0 && i17 >= 0 && i16 < groupItems.size() && i17 < ((List) groupItems.get(i16)).size() && (fVar = (z14.f) ((List) groupItems.get(i16)).get(i17)) != null && (hVar = fVar.f441069e) != null) {
                f276428n = hVar.f441076b;
            }
            f276429o = 0L;
            f276424j = 0;
            f276425k = new o1(groupItems, i16, i17, f276425k, z17);
            ArrayList arrayList = new ArrayList();
            synchronized (groupItems) {
                int i26 = 0;
                for (Object obj2 : groupItems) {
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    List list = (List) obj2;
                    if (i26 >= i16 && list.size() > 0) {
                        arrayList.add(Integer.valueOf(((z14.f) list.get(0)).f441069e.f441075a));
                    }
                    i26 = i27;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (i16 < groupItems.size() && i17 < ((List) groupItems.get(i16)).size()) {
                int size = ((List) groupItems.get(i16)).size();
                while (i17 < size) {
                    arrayList2.add(Integer.valueOf(((z14.f) ((List) groupItems.get(i16)).get(i17)).f441069e.f441075a));
                    i17++;
                }
            }
            List list2 = f276423i;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                q1 q1Var = (q1) obj3;
                if ((arrayList.contains(Integer.valueOf(q1Var.f276403a.f441075a)) || arrayList2.contains(Integer.valueOf(q1Var.f276403a.f441075a))) ? false : true) {
                    arrayList3.add(obj3);
                }
            }
            synchronized (arrayList3) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    f276415a.d(((q1) it.next()).f276403a);
                }
            }
            f276417c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_story_preload_strategy, 1);
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_story_preload_speed_good, 450);
            int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_story_preload_speed_bad, 200);
            f276418d = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_story_preload_force_preload, 0);
            f276419e = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_story_preload_force_canload, 100);
            x xVar = f276416b;
            xVar.f276440a = iSa;
            xVar.f276441b = iSa2;
            int recentAverageSpeed = CdnLogic.getRecentAverageSpeed(2);
            m2.j("MicroMsg.StoryVideoPreloadMgr", "setPreloadQueueFromGallery clicfg_story_preload_strategy " + f276417c + " clicfg_story_preload_speed_good:" + iSa + " clicfg_story_preload_speed_bad:" + iSa2 + " clicfg_story_preload_force_preload " + f276418d + "  clicfg_story_preload_force_canload: " + f276419e + " speed:" + recentAverageSpeed, null);
            if (recentAverageSpeed > 0 && (i19 = f276419e) > 0 && recentAverageSpeed < i19) {
                m2.s("MicroMsg.StoryVideoPreloadMgr", "setPreloadQueueFromGallery speed too low then pass " + recentAverageSpeed + " clicfg_story_preload_force_canload: " + f276419e, null);
                LinkedList linkedList = new LinkedList();
                linkedList.addAll(f276423i);
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    u1Var.d(((q1) it5.next()).f276403a);
                }
            }
        }
        return false;
    }

    public final int c(String str, x16 x16Var, int i16, boolean z16) {
        int iMax;
        float f16 = x16Var.f413936z;
        m2.j("MicroMsg.StoryVideoPreloadMgr", "calcPreloadPercent, cacheSecondsDowngrade:" + i16 + ", mediaId:" + str + ", duration:" + f16 + ", isGoodNetwork:" + z16 + " media:" + x16Var.f413936z, null);
        int i17 = z16 ? 5 : 3;
        x xVar = f276416b;
        if (f16 <= 0.0f) {
            xVar.getClass();
            iMax = 30;
        } else {
            iMax = (f16 > ((float) i17) || i16 > 0) ? (int) ((Math.max(3, i16) / f16) * 100.0d) : 100;
        }
        xVar.getClass();
        if (iMax > 30) {
            return iMax;
        }
        xVar.getClass();
        return 30;
    }

    public final void d(z14.h videoItem) {
        String strB;
        kotlin.jvm.internal.o.g(videoItem, "videoItem");
        String str = videoItem.f441080f.f413919f;
        int i16 = videoItem.f441077c;
        if (str == null) {
            strB = "story_local_video_" + i16;
        } else {
            strB = hu0.x1.b("storyvideo", i16, "story", str);
        }
        Object obj = null;
        if (x8.K0(strB)) {
            strB = null;
        }
        m2.j("MicroMsg.StoryVideoPreloadMgr", "cancelPreloadTask, videoItem:" + strB, null);
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(strB);
        List list = f276423i;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((q1) next).f276405c, strB)) {
                obj = next;
                break;
            }
        }
        q1 q1Var = (q1) obj;
        if (q1Var != null) {
            list.remove(q1Var);
            int i17 = f276424j;
            if (i17 > 0) {
                f276424j = i17 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(z14.h r6) {
        /*
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "checkPreLoad "
            r0.<init>(r1)
            r0.append(r6)
            r1 = 32
            r0.append(r1)
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.c4.a()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.StoryVideoPreloadMgr"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            boolean r0 = r5.i(r6)
            r3 = 0
            if (r0 == 0) goto L36
            java.lang.String r6 = "checkPreLoad checkCanPlay isLocalVideo"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
            r5.m(r3)
            return
        L36:
            v14.k0 r0 = v14.k0.f377867a
            e24.o r6 = r0.b(r6)
            boolean r0 = r6.D0()
            r4 = 1
            if (r0 == 0) goto L44
            goto L5e
        L44:
            int r0 = r6.field_totalSize
            if (r0 > 0) goto L49
            goto L5f
        L49:
            int r6 = r6.field_cacheSize
            float r6 = (float) r6
            float r0 = (float) r0
            float r6 = r6 / r0
            r0 = 100
            float r0 = (float) r0
            float r6 = r6 * r0
            j24.x r0 = j24.u1.f276416b
            r0.getClass()
            r0 = 30
            float r0 = (float) r0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 < 0) goto L5f
        L5e:
            r3 = r4
        L5f:
            if (r3 != r4) goto L6a
            java.lang.String r6 = "checkPreLoad checkCanPlay true"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
            r5.m(r4)
            return
        L6a:
            int r6 = j24.u1.f276418d
            if (r6 != r4) goto L71
            r5.m(r4)
        L71:
            java.lang.String r6 = "nothing can checkPreLoad"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j24.u1.e(z14.h):void");
    }

    public final dm.n f(String str, String str2, String str3, int i16, int i17) {
        m2.j("MicroMsg.StoryVideoPreloadMgr", "createVideoPreloadCDNTask, mediaId:" + str + ", path:" + str3 + ", url:" + str2 + ", preloadPercent:" + i16 + ", connectionCount:" + i17, null);
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_StoryVideoPreloadMgr";
        nVar.field_mediaId = str;
        nVar.D1 = str2;
        nVar.V = 2;
        nVar.f214980y1 = 2;
        nVar.W = 6;
        nVar.M1 = i16;
        nVar.field_preloadRatio = i16;
        nVar.Z = 4;
        nVar.field_fullpath = str3;
        nVar.f214949f = new t1();
        boolean z16 = x8.f182599a;
        nVar.X = new s1(SystemClock.elapsedRealtime());
        nVar.Y = i17;
        nVar.field_fileType = CdnLogic.kMediaTypeAppVideo;
        nVar.field_requestVideoFormat = ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).da(2, str3);
        return nVar;
    }

    public final boolean g() {
        int i16 = f276416b.f276441b;
        int recentAverageSpeed = CdnLogic.getRecentAverageSpeed(2);
        return 1 <= recentAverageSpeed && recentAverageSpeed <= i16;
    }

    public final boolean h() {
        return CdnLogic.getRecentAverageSpeed(2) >= f276416b.f276440a;
    }

    public final boolean i(z14.h hVar) {
        if (hVar.a()) {
            return true;
        }
        v14.k0 k0Var = v14.k0.f377867a;
        long jL = w6.l(k0Var.d(hVar.f441080f));
        String str = hVar.f441078d;
        if (jL > 0) {
            m2.j("MicroMsg.StoryVideoPreloadMgr", "isLocalVideo video downloadDone " + hVar.f441080f.A + " username:" + str, null);
            return true;
        }
        if (!k0Var.b(hVar).D0()) {
            return false;
        }
        m2.j("MicroMsg.StoryVideoPreloadMgr", " isLocalVideo video download finish " + hVar.f441080f.A + " username:" + str, null);
        return true;
    }

    public final boolean j(z14.h hVar) {
        String strB;
        if (i(hVar) || hVar.a()) {
            m2.j("MicroMsg.StoryVideoPreloadMgr", "addPreloadVideo fail, " + hVar + " isLocalVideo or fake video", null);
            return false;
        }
        int i16 = hVar.f441077c;
        String str = hVar.f441080f.f413919f;
        if (str == null) {
            strB = "story_local_video_" + i16;
        } else {
            strB = hu0.x1.b("storyvideo", i16, "story", str);
        }
        if (x8.K0(strB)) {
            strB = null;
        }
        if (!x8.K0(strB) && !x8.K0(hVar.f441080f.f413919f) && !wk5.i0.o(f276426l, strB, false, 2, null)) {
            return true;
        }
        m2.j("MicroMsg.StoryVideoPreloadMgr", "addPreloadVideo:" + strB + ", already request preload or url " + hVar.f441080f.f413919f, null);
        return false;
    }

    public final synchronized boolean k(z14.h videoItem, int i16, int i17, q1 taskInfo) {
        kotlin.jvm.internal.o.g(videoItem, "videoItem");
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        int i18 = 0;
        if (!videoItem.a() && !x8.K0(videoItem.f441080f.f413919f)) {
            if (i(videoItem)) {
                m2.j("MicroMsg.StoryVideoPreloadMgr", "preloadVideoWithPercent, isLocalVideo: " + videoItem.f441080f.f413919f, null);
                return false;
            }
            String str = videoItem.f441080f.f413919f;
            String str2 = taskInfo.f276405c;
            e24.o oVarB = v14.k0.f377867a.b(videoItem);
            m2.j("MicroMsg.StoryVideoPreloadMgr", "preloadVideoWithPercent, " + str2 + ", " + i16 + ", playingMediaId:" + f276426l + ", " + oVarB.field_filePath + ", " + str + "  videoCache " + oVarB, null);
            if (str2 == null || wk5.i0.o(f276426l, str2, false, 2, null)) {
                return false;
            }
            String str3 = videoItem.f441078d;
            String strI = w6.i(v14.c0.f377846a.a(str3).concat("video/"), true);
            kotlin.jvm.internal.o.d(strI);
            m2.j("MicroMsg.StoryVideoLogic", "get story video dir %s username %s", strI, str3);
            w6.v(strI);
            kotlin.jvm.internal.o.d(str);
            String field_filePath = oVarB.field_filePath;
            kotlin.jvm.internal.o.f(field_filePath, "field_filePath");
            dm.n nVarF = f(str2, str, field_filePath, i16, i17);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(nVarF);
            m2.j("MicroMsg.StoryVideoPreloadMgr", "preloadVideoWithPercent:" + nVarF + ", currentSpeed:" + CdnLogic.getRecentAverageSpeed(2), null);
            f276420f.put(str2, videoItem);
            f276421g.put(str2, Integer.valueOf(i16));
            Iterator it = f276423i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((q1) it.next()).f276405c, taskInfo.f276405c)) {
                    break;
                }
                i18++;
            }
            if (i18 > 0) {
                f276423i.set(i18, taskInfo);
            } else {
                f276423i.add(taskInfo);
            }
            f276422h.remove(str2);
            return true;
        }
        return false;
    }

    public final void m(boolean z16) {
        String str;
        List list;
        boolean z17;
        int i16;
        Object next;
        List list2;
        int i17;
        int i18;
        boolean zH = h();
        boolean zG = g();
        int recentAverageSpeed = CdnLogic.getRecentAverageSpeed(2);
        oh5.l lVar = null;
        if (z16 && recentAverageSpeed > 0 && (i18 = f276419e) > 0 && recentAverageSpeed < i18) {
            m2.s("MicroMsg.StoryVideoPreloadMgr", "speed too low then pass " + recentAverageSpeed + " clicfg_story_preload_force_canload: " + f276419e + " callerFrom " + c4.a(), null);
            return;
        }
        int i19 = zG ? 1 : 3;
        if (f276417c == 1) {
            i19 = 1;
        }
        StringBuilder sb6 = new StringBuilder("startPreloadQueue, isGoodNetwork:");
        sb6.append(zH);
        sb6.append(", isBadNetwork:");
        sb6.append(zG);
        sb6.append(", currentSpeed:");
        sb6.append(CdnLogic.getRecentAverageSpeed(2));
        sb6.append(" preloadRunningSet ");
        List list3 = f276423i;
        sb6.append(list3.size());
        sb6.append(" maxTaskNum ");
        sb6.append(i19);
        String str2 = " totalPreLoadOneItemSelect ";
        sb6.append(" totalPreLoadOneItemSelect ");
        sb6.append(f276424j);
        sb6.append(" checkNet ");
        sb6.append(z16);
        sb6.append(" callerFrom ");
        sb6.append(c4.a());
        m2.j("MicroMsg.StoryVideoPreloadMgr", sb6.toString(), null);
        boolean zG2 = g();
        x xVar = f276416b;
        List list4 = zG2 ? xVar.f276443d : xVar.f276442c;
        int i26 = 0;
        for (int i27 = 3; list3.size() < i19 && i26 < list4.size() && f276424j < i27; i27 = 3) {
            int iIntValue = ((Number) list4.get(i26)).intValue();
            int iN = n(i26);
            while (true) {
                o1 o1Var = f276425k;
                oh5.l lVar2 = lVar;
                int i28 = 0;
                while (true) {
                    List list5 = o1Var.f276379j;
                    if (i28 >= list5.size() || lVar2 != null) {
                        break;
                    }
                    try {
                        i17 = o1Var.f276376g;
                        list2 = list4;
                    } catch (Exception e16) {
                        e = e16;
                        list2 = list4;
                    }
                    try {
                    } catch (Exception e17) {
                        e = e17;
                        m2.n("MicroMsg.GroupData.StoryVideoPreloadMgr", e, "error on produce", new Object[0]);
                        lVar2 = null;
                        m2.j("MicroMsg.GroupData.StoryVideoPreloadMgr", "produceVideoItem walkVertical:" + o1Var.f276374e + "  walkHorizontal:" + o1Var.f276375f + " positionV:" + o1Var.f276370a + " positionH:" + o1Var.f276371b + ", ret:" + lVar2, null);
                        i28++;
                        list4 = list2;
                    }
                    if (i17 > o1Var.f276373d) {
                        m2.j("MicroMsg.GroupData.StoryVideoPreloadMgr", "stop preload now " + o1Var.f276376g, null);
                        lVar2 = null;
                        m2.j("MicroMsg.GroupData.StoryVideoPreloadMgr", "produceVideoItem walkVertical:" + o1Var.f276374e + "  walkHorizontal:" + o1Var.f276375f + " positionV:" + o1Var.f276370a + " positionH:" + o1Var.f276371b + ", ret:" + lVar2, null);
                        i28++;
                        list4 = list2;
                    } else {
                        lVar2 = (oh5.l) ((di5.a) list5.get(i17 % list5.size())).invoke();
                        o1Var.f276376g++;
                        m2.j("MicroMsg.GroupData.StoryVideoPreloadMgr", "produceVideoItem walkVertical:" + o1Var.f276374e + "  walkHorizontal:" + o1Var.f276375f + " positionV:" + o1Var.f276370a + " positionH:" + o1Var.f276371b + ", ret:" + lVar2, null);
                        i28++;
                        list4 = list2;
                    }
                }
                list = list4;
                z17 = false;
                if (lVar2 == null) {
                    str = str2;
                    i16 = i19;
                    break;
                }
                z14.h hVar = (z14.h) lVar2.f319907d;
                Object obj = lVar2.f319908e;
                q1 q1Var = (q1) obj;
                String str3 = q1Var.f276405c;
                StringBuilder sb7 = new StringBuilder("try preload mediaId ");
                sb7.append(str3);
                sb7.append(" videoItem:");
                sb7.append(hVar);
                sb7.append(" pos:");
                sb7.append(obj);
                sb7.append("  groupinfo ");
                o1 o1Var2 = f276425k;
                sb7.append("positionV:" + o1Var2.f276370a + ", positionH:" + o1Var2.f276371b + ", walkVertical:" + o1Var2.f276374e + ", walkHorizontal:" + o1Var2.f276375f);
                sb7.append(" quota:");
                sb7.append(iIntValue);
                sb7.append("  fromTag:startPreLoad");
                m2.j("MicroMsg.StoryVideoPreloadMgr", sb7.toString(), null);
                Iterator it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((q1) next).f276405c, str3)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                q1 q1Var2 = (q1) next;
                if (q1Var2 == null || iIntValue > q1Var2.f276404b) {
                    if ((!(str3.length() == 0) ? str3 : null) != null) {
                        int iC = c(str3, hVar.f441080f, iIntValue, h());
                        e24.o oVarB = v14.k0.f377867a.b(hVar);
                        i16 = i19;
                        if (oVarB.D0()) {
                            str = str2;
                        } else {
                            str = str2;
                            if ((oVarB.field_cacheSize / oVarB.field_totalSize) * 100 < iC) {
                                if (k(hVar, iC, iN, q1Var)) {
                                    q1Var.f276404b = iIntValue;
                                    z17 = true;
                                    break;
                                } else {
                                    list4 = list;
                                    i19 = i16;
                                    str2 = str;
                                }
                            }
                        }
                        m2.j("MicroMsg.StoryVideoPreloadMgr", "pull preload video, " + str3 + ", already reach cache size! cacheSize:" + oVarB.field_cacheSize + ", totalSize:" + oVarB.field_totalSize + ", cachePercent:" + ((oVarB.field_cacheSize / oVarB.field_totalSize) * 100) + "  fromTag:startPreLoad", null);
                        lVar = null;
                        list4 = list;
                        i19 = i16;
                        str2 = str;
                    } else {
                        list4 = list;
                    }
                    lVar = null;
                } else {
                    m2.j("MicroMsg.StoryVideoPreloadMgr", "no need add quota " + iIntValue + " cur:" + q1Var2.f276404b + " fromTag:startPreLoad", null);
                    lVar = null;
                    list4 = list;
                }
            }
            if (!z17) {
                break;
            }
            i26++;
            f276424j++;
            list4 = list;
            i19 = i16;
            str2 = str;
            lVar = null;
        }
        str = str2;
        m2.j("MicroMsg.StoryVideoPreloadMgr", "startPreloadQueue finish loop preload queue, current queue size: " + list3.size() + ", pullPreloadTaskNum:0, preloadVideoNum:" + i26 + " preloadRunningSet " + list3.size() + str + f276424j + ' ', null);
    }

    public final int n(int i16) {
        m2.j("MicroMsg.StoryVideoPreloadMgr", "taskConnectionCount: " + i16, null);
        x xVar = f276416b;
        List list = xVar.f276444e;
        if (i16 >= list.size()) {
            i16 = xVar.f276444e.size() - 1;
        }
        return ((Number) list.get(i16)).intValue();
    }
}

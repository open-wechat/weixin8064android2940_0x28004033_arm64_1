package pq3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.SnsRemoveFinderEvent;
import com.tencent.mm.autogen.events.SnsRetryEditTipExpiredEvent;
import com.tencent.mm.mj_template.api.MaasAlbumTemplateSnsFeedInfo;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import dz0.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import pp2.f5;
import wq4.a72;
import wq4.c40;
import wq4.i24;

/* loaded from: classes13.dex */
public final class g3 {

    /* renamed from: a */
    public static final g3 f329942a = new g3();

    /* renamed from: b */
    public static final HashMap f329943b = new HashMap();

    /* renamed from: c */
    public static final HashMap f329944c = new HashMap();

    /* renamed from: d */
    public static final com.tencent.mm.sdk.platformtools.r4 f329945d;

    /* renamed from: e */
    public static int f329946e;

    /* renamed from: f */
    public static final int f329947f;

    /* renamed from: g */
    public static final boolean f329948g;

    static {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("details_finder_entry");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        f329945d = r4VarH;
        f329947f = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_photo_count_share_finder, 0);
        f329948g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_poi_finder_post, true);
    }

    public static final void a(g3 g3Var, String str) {
        SnsMethodCalculate.markStartTimeMs("access$clearSelectCacheData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        g3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("clearSelectCacheData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "clearSelectCacheData localSnsId:" + str, null);
        f329943b.remove(str);
        HashMap map = f329944c;
        de5.c cVar = (de5.c) map.get(str);
        if (cVar != null) {
            cVar.cancel(false);
        }
        map.remove(str);
        new SnsRetryEditTipExpiredEvent().e();
        SnsRemoveFinderEvent snsRemoveFinderEvent = new SnsRemoveFinderEvent();
        snsRemoveFinderEvent.f52172g.f213618a = str;
        snsRemoveFinderEvent.e();
        SnsMethodCalculate.markEndTimeMs("clearSelectCacheData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        SnsMethodCalculate.markEndTimeMs("access$clearSelectCacheData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
    }

    public final boolean b(String str) {
        SnsMethodCalculate.markStartTimeMs("appendDetailsShowCount", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        SnsMethodCalculate.markStartTimeMs("getKVKey", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        String str2 = "details_sc_" + str;
        SnsMethodCalculate.markEndTimeMs("getKVKey", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        com.tencent.mm.sdk.platformtools.r4 r4Var = f329945d;
        boolean z16 = false;
        int i16 = r4Var.getInt(str2, 0);
        if (i16 >= f329946e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "[checkDetailsShowCount] showCount touch limit: showCount = " + i16 + ", maxCount = " + f329946e, null);
        } else {
            z16 = true;
            int i17 = i16 + 1;
            r4Var.putInt(str2, i17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "[checkDetailsShowCount] showCount inc: showCount = " + i17 + ", maxCount = " + f329946e, null);
        }
        SnsMethodCalculate.markEndTimeMs("appendDetailsShowCount", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "canShowSnsPostEntrance"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.SnsFinderPostManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "getFinderPostData"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            r3 = 0
            if (r11 != 0) goto L14
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            r4 = r3
            goto L1f
        L14:
            java.util.HashMap r4 = pq3.g3.f329943b
            java.lang.Object r4 = r4.get(r11)
            pq3.v3 r4 = (pq3.v3) r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L1f:
            r2 = 0
            if (r4 != 0) goto L26
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L26:
            fz3.d r5 = fz3.d.f234378a
            boolean r5 = r5.u()
            if (r5 == 0) goto L3a
            pq3.w3 r5 = r4.b()
            pq3.w3 r6 = pq3.w3.f330106f
            if (r5 != r6) goto L3a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L3a:
            java.lang.Class<f60.v> r5 = f60.v.class
            bv4.m r5 = bv4.n0.c(r5)
            f60.v r5 = (f60.v) r5
            r5.getClass()
            java.lang.Class<w00.e> r5 = w00.e.class
            bv4.m r5 = bv4.n0.c(r5)
            w00.e r5 = (w00.e) r5
            pq3.w3 r6 = r4.b()
            pq3.w3 r7 = pq3.w3.f330106f
            r8 = 1
            if (r6 != r7) goto L58
            r6 = r8
            goto L59
        L58:
            r6 = r2
        L59:
            rj2.p r5 = (rj2.p) r5
            boolean r5 = r5.aa(r6)
            java.lang.String r6 = "MicroMsg.SnsFinderPostManager"
            if (r5 != 0) goto L6c
            java.lang.String r11 = "canShowSnsPostEntrance false by IFinderPublishFeatureService"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r11, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L6c:
            pq3.w3 r5 = r4.b()
            if (r5 != r7) goto Ld2
            java.lang.String r5 = "getPhotos"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.SnsPostFinderData"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r7)
            java.util.ArrayList r5 = r4.f330098f
            if (r5 != 0) goto L84
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L84:
            boolean r7 = r5.isEmpty()
            if (r7 == 0) goto L8e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L8e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "canShowSnsPostEntrance: result="
            r7.<init>(r9)
            r7.append(r4)
            java.lang.String r9 = ", localSnsId="
            r7.append(r9)
            r7.append(r11)
            java.lang.String r9 = ", containData="
            r7.append(r9)
            boolean r11 = r10.f(r11)
            r7.append(r11)
            java.lang.String r11 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r11, r3)
            int r11 = pq3.g3.f329947f
            int r5 = r5.size()
            if (r11 <= r5) goto Lcd
            boolean r11 = pq3.g3.f329948g
            if (r11 == 0) goto Lce
            wq4.i24 r11 = r4.a()
            if (r11 == 0) goto Lc7
            java.lang.String r3 = r11.f401273g
        Lc7:
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r11 != 0) goto Lce
        Lcd:
            r2 = r8
        Lce:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        Ld2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: pq3.g3.c(java.lang.String):boolean");
    }

    public final boolean d(String str, int i16, int i17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("canShowSnsPostEntranceInDetails", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        ((f60.v) bv4.n0.c(f60.v.class)).getClass();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_details_show_finder_entry, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "canShowSnsPostEntranceInDetails entry = " + zNa + ", isPrivate = " + z16 + ", localSnsId = " + str + ", guide = " + i16 + ", typeFlag = " + i17, null);
        if (!zNa) {
            SnsMethodCalculate.markEndTimeMs("canShowSnsPostEntranceInDetails", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return false;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("canShowSnsPostEntranceInDetails", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return false;
        }
        if (!(SnsInfo.isPhotoType(i17) || i17 == 15)) {
            SnsMethodCalculate.markEndTimeMs("canShowSnsPostEntranceInDetails", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return false;
        }
        boolean z17 = (i16 & 1) > 0;
        SnsMethodCalculate.markStartTimeMs("getShowCount", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        SnsMethodCalculate.markStartTimeMs("getKVKey", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        SnsMethodCalculate.markEndTimeMs("getKVKey", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        int i18 = f329945d.getInt("details_sc_" + str, 0);
        SnsMethodCalculate.markEndTimeMs("getShowCount", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        if (i18 != 0) {
            boolean zB = b(str);
            SnsMethodCalculate.markEndTimeMs("canShowSnsPostEntranceInDetails", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return zB;
        }
        if (z17) {
            b(str);
        }
        SnsMethodCalculate.markEndTimeMs("canShowSnsPostEntranceInDetails", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return z17;
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("clearCacheData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "clearCacheData: ", null);
        f329943b.clear();
        HashMap map = f329944c;
        for (Map.Entry entry : map.entrySet()) {
            ((de5.c) entry.getValue()).cancel(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "cancel " + ((String) entry.getKey()), null);
        }
        map.clear();
        SnsMethodCalculate.markEndTimeMs("clearCacheData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
    }

    public final boolean f(String str) {
        SnsMethodCalculate.markStartTimeMs("contains", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        boolean zContainsKey = f329943b.containsKey(str);
        SnsMethodCalculate.markEndTimeMs("contains", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return zContainsKey;
    }

    public final MaasAlbumTemplateSnsFeedInfo g(String desc, long j16, long j17, String str) {
        SnsMethodCalculate.markStartTimeMs("getMaasSnsInfo", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        kotlin.jvm.internal.o.g(desc, "desc");
        HashMap map = f329943b;
        if (map.get(str) == null) {
            SnsMethodCalculate.markEndTimeMs("getMaasSnsInfo", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return null;
        }
        v3 v3Var = (v3) map.get(str);
        i24 i24VarA = v3Var != null ? v3Var.a() : null;
        a72 a72Var = new a72();
        if (i24VarA != null) {
            a72Var.set(0, Float.valueOf(i24VarA.f401270d));
            a72Var.set(1, Float.valueOf(i24VarA.f401271e));
            a72Var.set(2, i24VarA.f401272f);
            a72Var.set(3, i24VarA.f401273g);
            a72Var.set(4, i24VarA.f401274h);
            a72Var.set(5, i24VarA.f401275i);
            a72Var.set(6, Integer.valueOf(i24VarA.f401276m));
            a72Var.set(9, i24VarA.f401285v);
        }
        SnsMethodCalculate.markStartTimeMs("getVideoSourceScene$default", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        int i16 = i(false);
        SnsMethodCalculate.markEndTimeMs("getVideoSourceScene$default", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        byte[] bArrC = ah0.v.C(a72Var);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.F6).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderPublishFeatureService", "templateEditSelectNoTemplate: ret " + z16, null);
        MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo = new MaasAlbumTemplateSnsFeedInfo(desc, i16, bArrC, j16, j17, z16);
        SnsMethodCalculate.markEndTimeMs("getMaasSnsInfo", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return maasAlbumTemplateSnsFeedInfo;
    }

    public final ArrayList h(String str) {
        SnsMethodCalculate.markStartTimeMs("getPhotosDataAsMediaItem", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        ArrayList arrayList = null;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("getPhotosDataAsMediaItem", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return null;
        }
        v3 v3Var = (v3) f329943b.get(str);
        if (v3Var != null) {
            SnsMethodCalculate.markStartTimeMs("getPhotos", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            SnsMethodCalculate.markEndTimeMs("getPhotos", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            ArrayList<String> arrayList2 = v3Var.f330098f;
            if (arrayList2 != null) {
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
                for (String str2 : arrayList2) {
                    arrayList3.add(GalleryItem$MediaItem.b(1, 0L, str2, str2, ""));
                }
                arrayList = new ArrayList(arrayList3);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getPhotosDataAsMediaItem", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return arrayList;
    }

    public final int i(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getVideoSourceScene", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("getVideoSourceScene", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return 4;
        }
        Integer num = (Integer) yi3.h.f437076a.l().b("KEY_MEDIA_SOURCE_INT", -1);
        int i16 = (num == null || num.intValue() != 1) ? (num != null && num.intValue() == 2) ? 3 : 1 : 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "[getVideoSourceScene] videoSource:" + i16 + " isFromMJ:" + z16, null);
        SnsMethodCalculate.markEndTimeMs("getVideoSourceScene", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return i16;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:339|(1:345)(1:344)|346|(1:350)|351|(1:353)(1:354)|355|(1:357)(1:358)|359|(5:362|(1:364)(1:365)|(3:559|367|562)(1:561)|560|360)|558|368|(5:370|(4:373|(2:375|566)(2:376|565)|(3:564|378|(2:384|(5:386|(1:388)|389|(1:392)|393)))(1:567)|371)|563|394|395)(5:396|(5:399|(1:401)(1:402)|(3:574|404|578)(1:577)|576|397)|575|405|(3:407|420|(1:422)(9:424|425|(5:428|(1:430)(1:431)|(2:433|569)(1:570)|434|426)|568|435|543|436|437|(3:537|439|(6:441|(28:444|445|(1:447)(2:448|(1:450)(24:452|453|454|554|455|456|545|457|458|547|459|460|541|461|(2:552|463)(1:465)|(1:471)(2:469|470)|472|473|539|474|(1:476)|477|(2:479|573)(2:480|572)|481))|451|453|454|554|455|456|545|457|458|547|459|460|541|461|(0)(0)|(2:467|471)(0)|472|473|539|474|(0)|477|(0)(0)|481|442)|571|488|550|(7:490|(3:492|493|494)(1:495)|549|500|(4:502|(2:504|(1:508))|509|(1:513))|514|(2:516|517)(5:518|(1:520)|521|(1:523)(1:524)|525))(0))(3:488|550|(0)(0)))(0)))(6:408|(6:411|(3:413|(2:415|582)|(2:579|419)(1:583))(1:416)|417|581|(0)(0)|409)|580|407|420|(0)(0)))|423|425|(1:426)|568|435|543|436|437|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(22:444|445|(7:(1:447)(2:448|(1:450)(24:452|453|454|554|455|456|545|457|458|547|459|460|541|461|(2:552|463)(1:465)|(1:471)(2:469|470)|472|473|539|474|(1:476)|477|(2:479|573)(2:480|572)|481))|539|474|(0)|477|(0)(0)|481)|451|453|454|554|455|456|545|457|458|547|459|460|541|461|(0)(0)|(2:467|471)(0)|472|473|442) */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0594, code lost:
    
        r2 = r55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0597, code lost:
    
        r53 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0599, code lost:
    
        r54 = r14;
        r2 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x059d, code lost:
    
        r53 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x05a4, code lost:
    
        r2 = r15;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x05f5, code lost:
    
        r53 = r0;
        r51 = r12;
        r13 = r14;
        r2 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:314:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0565 A[Catch: all -> 0x05f2, TryCatch #1 {all -> 0x05f2, blocks: (B:474:0x055c, B:476:0x0565, B:479:0x056b, B:488:0x05a7, B:490:0x05b7), top: B:539:0x055c }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x056b A[Catch: all -> 0x05f2, TryCatch #1 {all -> 0x05f2, blocks: (B:474:0x055c, B:476:0x0565, B:479:0x056b, B:488:0x05a7, B:490:0x05b7), top: B:539:0x055c }] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x05a7 A[Catch: all -> 0x05f2, PHI: r0 r1 r12 r13 r14 r15
  0x05a7: PHI (r0v34 java.lang.String) = (r0v2 java.lang.String), (r0v2 java.lang.String), (r0v21 java.lang.String) binds: [B:438:0x046f, B:440:0x0473, B:571:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05a7: PHI (r1v64 java.util.ArrayList) = (r1v33 java.util.ArrayList), (r1v33 java.util.ArrayList), (r1v50 java.util.ArrayList) binds: [B:438:0x046f, B:440:0x0473, B:571:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05a7: PHI (r12v16 wq4.c40) = (r12v2 wq4.c40), (r12v2 wq4.c40), (r12v7 wq4.c40) binds: [B:438:0x046f, B:440:0x0473, B:571:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05a7: PHI (r13v19 ??) = (r13v7 java.util.ArrayList), (r13v7 java.util.ArrayList), (r13v12 java.util.ArrayList) binds: [B:438:0x046f, B:440:0x0473, B:571:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05a7: PHI (r14v15 java.lang.String) = (r14v1 java.lang.String), (r14v1 java.lang.String), (r14v6 java.lang.String) binds: [B:438:0x046f, B:440:0x0473, B:571:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05a7: PHI (r15v12 java.lang.String) = (r15v1 java.lang.String), (r15v1 java.lang.String), (r15v6 java.lang.String) binds: [B:438:0x046f, B:440:0x0473, B:571:0x05a7] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x05f2, blocks: (B:474:0x055c, B:476:0x0565, B:479:0x056b, B:488:0x05a7, B:490:0x05b7), top: B:539:0x055c }] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x05b7 A[Catch: all -> 0x05f2, TryCatch #1 {all -> 0x05f2, blocks: (B:474:0x055c, B:476:0x0565, B:479:0x056b, B:488:0x05a7, B:490:0x05b7), top: B:539:0x055c }] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x05db A[Catch: all -> 0x05fb, TRY_LEAVE, TryCatch #6 {all -> 0x05fb, blocks: (B:494:0x05c0, B:495:0x05db), top: B:550:0x05b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0471 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0515 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:579:0x03dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:583:? A[LOOP:6: B:409:0x03b9->B:583:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j(android.content.Context r57, java.lang.String r58, java.lang.String r59, long r60, long r62, wq4.ky5 r64, boolean r65, boolean r66) {
        /*
            Method dump skipped, instructions count: 2255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pq3.g3.j(android.content.Context, java.lang.String, java.lang.String, long, long, wq4.ky5, boolean, boolean):boolean");
    }

    public final boolean k(Context context, String desc, long j16, long j17, String str, boolean z16, boolean z17) {
        String str2 = "postSnsPhotos";
        String str3 = "com.tencent.mm.plugin.sns.SnsFinderPostManager";
        SnsMethodCalculate.markStartTimeMs("postSnsPhotos", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(desc, "desc");
        HashMap map = f329943b;
        if (map.get(str) == null) {
            SnsMethodCalculate.markEndTimeMs("postSnsPhotos", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return false;
        }
        v3 v3Var = (v3) map.get(str);
        if (v3Var != null) {
            SnsMethodCalculate.markStartTimeMs("getPhotos", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            SnsMethodCalculate.markEndTimeMs("getPhotos", "com.tencent.mm.plugin.sns.SnsPostFinderData");
            ArrayList arrayList = v3Var.f330098f;
            if (arrayList != null) {
                v3 v3Var2 = (v3) map.get(str);
                i24 i24VarA = v3Var2 != null ? v3Var2.a() : null;
                a72 a72Var = new a72();
                if (i24VarA != null) {
                    a72Var.set(0, Float.valueOf(i24VarA.f401270d));
                    a72Var.set(1, Float.valueOf(i24VarA.f401271e));
                    a72Var.set(2, i24VarA.f401272f);
                    a72Var.set(3, i24VarA.f401273g);
                    a72Var.set(4, i24VarA.f401274h);
                    a72Var.set(5, i24VarA.f401275i);
                    a72Var.set(6, Integer.valueOf(i24VarA.f401276m));
                    a72Var.set(9, i24VarA.f401285v);
                }
                SnsMethodCalculate.markStartTimeMs("getVideoSourceScene$default", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
                int i16 = i(false);
                SnsMethodCalculate.markEndTimeMs("getVideoSourceScene$default", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
                int size = arrayList.size();
                int i17 = 0;
                while (i17 < size) {
                    Object obj = arrayList.get(i17);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    String str4 = (String) obj;
                    z7 z7VarA = z7.a(str4);
                    int i18 = size;
                    String str5 = z7VarA.f199965f;
                    String str6 = str2;
                    String str7 = str3;
                    if (str5 != null) {
                        String strK = e8.k(str5, false, false);
                        if (!str5.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsFinderPostManager", "mediaPath = %s, isExist = %s", str4, Boolean.valueOf(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)));
                    i17++;
                    size = i18;
                    str2 = str6;
                    str3 = str7;
                }
                String str8 = str2;
                String str9 = str3;
                rj2.p pVar = (rj2.p) ((w00.e) bv4.n0.c(w00.e.class));
                pVar.getClass();
                StringBuilder sb6 = new StringBuilder("postSnsPhotos: imagePathSize=");
                sb6.append(arrayList.size());
                sb6.append(", desc=");
                sb6.append(desc);
                sb6.append(" videoSource=");
                sb6.append(i16);
                sb6.append(", location=");
                String string = a72Var.getString(3);
                if (string == null) {
                    string = "";
                }
                sb6.append(string);
                com.tencent.mm.sdk.platformtools.m2.j("FinderPublishFeatureService", sb6.toString(), null);
                Intent intent = new Intent();
                ((w6) ((f5) bv4.n0.c(f5.class))).Rb(4, 29, 74, intent);
                intent.putExtra("key_finder_sns_post_type", 4);
                intent.putExtra("key_finder_post_router", 6);
                intent.putExtra("key_finder_post_from", 20);
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                int i19 = 0;
                for (Object obj2 : arrayList) {
                    int i26 = i19 + 1;
                    if (i19 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str10 = (String) obj2;
                    String strC = mt4.g.c(str10);
                    arrayList2.add(GalleryItem$MediaItem.b(1, i19, str10, "", x8.K0(strC) ? "" : strC));
                    i19 = i26;
                }
                intent.putParcelableArrayListExtra("key_finder_post_sns_photo_path_list", arrayList2);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(rg0.j1.b().j());
                sb7.append('_');
                boolean z18 = x8.f182599a;
                sb7.append(System.currentTimeMillis());
                String string2 = sb7.toString();
                intent.putExtra("post_id", string2);
                intent.putExtra("edit_id", string2);
                intent.putExtra("saveDesc", desc);
                intent.putExtra("KEY_SHOW_FINDER_ACTION_BAR_TITLE", true);
                intent.putExtra("KEY_SNS_SERVER_FEED_ID", j16);
                intent.putExtra("KEY_SNS_LOCAL_FEED_ID", j17);
                pVar.sa(intent, a72Var);
                if (z17) {
                    fk2.k2 k2Var = fk2.k2.f230402a;
                    k2Var.V(k2Var.i(context, 27, false));
                } else {
                    fk2.k2 k2Var2 = fk2.k2.f230402a;
                    k2Var2.V(k2Var2.i(context, 16, false));
                }
                fk2.k2.f230402a.A(4);
                ((f5) bv4.n0.c(f5.class)).getClass();
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(context, intent);
                String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                pVar.vb(true, j16, strYa == null ? "" : strYa, j17, true, z17);
                kotlin.jvm.internal.m0.c(map).remove(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "[postSnsPhotos] skipCheck = " + z16, null);
                if (!z16) {
                    b(str);
                }
                SnsMethodCalculate.markEndTimeMs(str8, str9);
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("postSnsPhotos", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return false;
    }

    public final void l() {
        SnsMethodCalculate.markStartTimeMs("pullMaxShowCount", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        f329946e = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_details_show_finder_max_count, 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "[pullMaxShowCount] maxShowCount = " + f329946e, null);
        SnsMethodCalculate.markEndTimeMs("pullMaxShowCount", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
    }

    public final int m(int i16) {
        SnsMethodCalculate.markStartTimeMs("resize2Even", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        if (i16 % 2 != 0) {
            i16--;
        }
        SnsMethodCalculate.markEndTimeMs("resize2Even", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(String str, i24 i24Var, Intent intent, boolean z16) {
        byte[] byteArray;
        String str2;
        String str3;
        String str4;
        Object[] objArr;
        SnsMethodCalculate.markStartTimeMs("saveFinderPostData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("saveFinderPostData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return;
        }
        int i16 = i(z16);
        if (intent.hasExtra("key_composition_info")) {
            byteArray = intent.getByteArrayExtra("key_composition_info");
        } else {
            Bundle bundleExtra = intent.getBundleExtra("key_extra_data");
            byteArray = bundleExtra != null ? bundleExtra.getByteArray("key_composition_info") : null;
        }
        if (byteArray == null) {
            str2 = "saveFinderPostData";
            str3 = "com.tencent.mm.plugin.sns.SnsFinderPostManager";
            if (intent.hasExtra("KSightPath")) {
                String stringExtra = intent.getStringExtra("KSightPath");
                boolean booleanExtra = intent.getBooleanExtra("intent_skip_video_duration_check", false);
                kk3.h.d(kk3.h.f290933a, null, null, 3, null);
                com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(stringExtra, true);
                int i17 = bVarC != null ? bVarC.f152630a : 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "saveFinderPostData: skipCheck = " + booleanExtra + " path:" + stringExtra + " length:" + com.tencent.mm.vfs.w6.l(stringExtra), null);
                if (!booleanExtra) {
                    if (!((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).da(i17)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "saveFinderPostData: localSnsId=" + str + ", durationMs=" + i17 + ", video duration is too short, 2", null);
                        f329943b.remove(str);
                        SnsMethodCalculate.markEndTimeMs(str2, str3);
                        return;
                    }
                }
                str4 = str3;
                if (stringExtra == null) {
                    SnsMethodCalculate.markEndTimeMs(str2, str4);
                    return;
                }
                HashMap map = f329943b;
                SnsMethodCalculate.markStartTimeMs("newVideoPostData", "com.tencent.mm.plugin.sns.SnsPostFinderData$Companion");
                str2 = str2;
                v3 v3Var = new v3(w3.f330104d, null, stringExtra, i24Var, i16, null, 34, null);
                SnsMethodCalculate.markEndTimeMs("newVideoPostData", "com.tencent.mm.plugin.sns.SnsPostFinderData$Companion");
                map.put(str, v3Var);
                if (fz3.d.f234378a.u()) {
                    jx3.z.f284578a.a(str, new jx3.b0(jx3.c0.f284501e, null, null, i16, stringExtra, i24Var, false, 70, null));
                }
                StringBuilder sb6 = new StringBuilder("saveFinderPostData with video path:");
                sb6.append(stringExtra);
                sb6.append(" localSnsId=");
                sb6.append(str);
                sb6.append(" videoSource:");
                sb6.append(i16);
                sb6.append(" location:");
                sb6.append(i24Var != null ? i24Var.f401273g : null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", sb6.toString(), null);
                ((rd5.t0) rd5.t0.f344539d).g(new c3(stringExtra, str));
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            d3 d3Var = new d3(str);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            de5.c cVarZ = t0Var.z(d3Var, 300000L, false);
            HashMap map2 = f329944c;
            kotlin.jvm.internal.o.d(cVarZ);
            map2.put(str, cVarZ);
            SnsMethodCalculate.markEndTimeMs(str2, str4);
        }
        c40 c40Var = new c40();
        c40Var.parseFrom(byteArray);
        long j16 = c40Var.f396128f - c40Var.f396127e;
        if (!((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).da(j16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", "saveFinderPostData: localSnsId=" + str + ", durationMs=" + j16 + ", video duration is too short, 1", null);
            f329943b.remove(str);
            SnsMethodCalculate.markEndTimeMs("saveFinderPostData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return;
        }
        HashMap map3 = f329943b;
        SnsMethodCalculate.markStartTimeMs("newVideoPostData", "com.tencent.mm.plugin.sns.SnsPostFinderData$Companion");
        str2 = "saveFinderPostData";
        str3 = "com.tencent.mm.plugin.sns.SnsFinderPostManager";
        v3 v3Var2 = new v3(w3.f330105e, c40Var.toByteArray(), null, i24Var, i16, null, 36, null);
        SnsMethodCalculate.markEndTimeMs("newVideoPostData", "com.tencent.mm.plugin.sns.SnsPostFinderData$Companion");
        map3.put(str, v3Var2);
        if (fz3.d.f234378a.u()) {
            objArr = null;
            jx3.z.f284578a.a(str, new jx3.b0(jx3.c0.f284501e, null, c40Var, i16, null, i24Var, false, 82, null));
        } else {
            objArr = null;
        }
        StringBuilder sb7 = new StringBuilder("saveFinderPostData with composition info localSnsId=");
        sb7.append(str);
        sb7.append(" videoSource:");
        sb7.append(i16);
        sb7.append(" location:");
        sb7.append(i24Var != null ? i24Var.f401273g : objArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFinderPostManager", sb7.toString(), objArr);
        ((rd5.t0) rd5.t0.f344539d).g(new b3(c40Var));
        str4 = str3;
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        d3 d3Var2 = new d3(str);
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        de5.c cVarZ2 = t0Var2.z(d3Var2, 300000L, false);
        HashMap map22 = f329944c;
        kotlin.jvm.internal.o.d(cVarZ2);
        map22.put(str, cVarZ2);
        SnsMethodCalculate.markEndTimeMs(str2, str4);
    }

    public final void o(String str, i24 i24Var, ArrayList photos, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("saveFinderPostDataOfPhotos", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
        kotlin.jvm.internal.o.g(photos, "photos");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("saveFinderPostDataOfPhotos", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            return;
        }
        HashMap map = f329943b;
        SnsMethodCalculate.markStartTimeMs("newPhotoPostData", "com.tencent.mm.plugin.sns.SnsPostFinderData$Companion");
        v3 v3Var = new v3(w3.f330106f, null, null, i24Var, 0, photos, 22, null);
        SnsMethodCalculate.markEndTimeMs("newPhotoPostData", "com.tencent.mm.plugin.sns.SnsPostFinderData$Companion");
        map.put(str, v3Var);
        rd5.u0 u0Var = rd5.t0.f344539d;
        e3 e3Var = new e3(str);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(e3Var, 300000L, false);
        HashMap map2 = f329944c;
        kotlin.jvm.internal.o.d(cVarZ);
        map2.put(str, cVarZ);
        SnsMethodCalculate.markEndTimeMs("saveFinderPostDataOfPhotos", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
    }
}

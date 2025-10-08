package qb2;

import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import wq4.a15;
import wq4.b70;
import wq4.jo1;
import wq4.jv2;
import wq4.q56;
import wq4.r56;
import wq4.rf4;
import wq4.s56;
import wq4.sf4;
import wq4.tk0;
import wq4.vo1;
import wq4.wf5;
import wq4.xo1;
import wq4.yj1;

/* loaded from: classes3.dex */
public final class w6 {

    /* renamed from: b */
    public static volatile boolean f335064b;

    /* renamed from: l */
    public static int f335074l;

    /* renamed from: p */
    public static xo1 f335078p;

    /* renamed from: q */
    public static tk0 f335079q;

    /* renamed from: r */
    public static q56 f335080r;

    /* renamed from: t */
    public static di5.p f335082t;

    /* renamed from: a */
    public static final w6 f335063a = new w6();

    /* renamed from: c */
    public static Map f335065c = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: d */
    public static final Map f335066d = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: e */
    public static final Map f335067e = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: f */
    public static final Map f335068f = Collections.synchronizedMap(new HashMap());

    /* renamed from: g */
    public static final Map f335069g = Collections.synchronizedMap(new HashMap());

    /* renamed from: h */
    public static final Map f335070h = Collections.synchronizedMap(new HashMap());

    /* renamed from: i */
    public static final Map f335071i = Collections.synchronizedMap(new HashMap());

    /* renamed from: j */
    public static final Map f335072j = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: k */
    public static final Map f335073k = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: m */
    public static final Map f335075m = Collections.synchronizedMap(new HashMap());

    /* renamed from: n */
    public static final HashMap f335076n = new HashMap();

    /* renamed from: o */
    public static final HashMap f335077o = new HashMap();

    /* renamed from: s */
    public static final Map f335081s = Collections.synchronizedMap(new HashMap());

    /* renamed from: u */
    public static final oh5.g f335083u = oh5.h.a(f6.f334354d);

    public final void a(z52.h gift) {
        kotlin.jvm.internal.o.g(gift, "gift");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "addIfNotExistGift " + gift, null);
        String str = gift.field_rewardProductId;
        boolean z16 = str == null || str.length() == 0;
        Map map = f335066d;
        if (!z16 && !map.containsKey(str)) {
            kotlin.jvm.internal.o.d(map);
            map.put(str, gift);
            l(gift, str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "addIfNotExistGift id:" + str + ", giftCache.containsKey:" + map.containsKey(str), null);
        }
    }

    public final String b(String giftId, vo1 randomItem) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        kotlin.jvm.internal.o.g(randomItem, "randomItem");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(giftId);
        sb6.append('_');
        String string = randomItem.getString(0);
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        return sb6.toString();
    }

    public final void c(String source, z52.h giftInfo, b70 customGiftInfo) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(giftInfo, "giftInfo");
        kotlin.jvm.internal.o.g(customGiftInfo, "customGiftInfo");
        yb5.f fVar = (yb5.f) bv4.n0.c(yb5.f.class);
        String string3 = customGiftInfo.getString(7);
        String str = string3 == null ? "" : string3;
        wf5 wf5Var = (wf5) customGiftInfo.getCustom(8);
        String str2 = (wf5Var == null || (string2 = wf5Var.getString(0)) == null) ? "" : string2;
        wf5 wf5Var2 = (wf5) customGiftInfo.getCustom(8);
        String str3 = (wf5Var2 == null || (string = wf5Var2.getString(1)) == null) ? "" : string;
        d6 d6Var = new d6(giftInfo, source, customGiftInfo);
        kk2.x xVar = (kk2.x) fVar;
        xVar.getClass();
        ue.e.e(new kk2.v(xVar, d6Var, str, str2, str3, false));
    }

    public final void d(String str, String str2, String str3, boolean z16, boolean z17) {
        n82.b bVar;
        if (str == null || str.length() == 0) {
            return;
        }
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null && (bVar = eVar.f363005i) != null) {
            kotlinx.coroutines.l.b(bVar, kotlinx.coroutines.p1.f293216c, null, new e6(str, z16, z17, str2, null), 2, null);
        }
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        oe2.n1 n1Var = new oe2.n1(str, str2, str3, z16, z17, null, 32, null);
        ((dz0.d2) paVar).getClass();
        com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
        n1Var.m();
    }

    public final z52.h e(String str) {
        z52.h hVar = (z52.h) f335066d.get(str);
        return hVar == null ? (z52.h) f335073k.get(str) : hVar;
    }

    public final Map f() {
        Map map;
        a15 a15Var;
        Object next;
        h62.t tVar = (h62.t) nc.f334681a.i(h62.t.class);
        Map giftPkgGiftBatchCache = f335072j;
        if (tVar != null) {
            kotlin.jvm.internal.o.f(giftPkgGiftBatchCache, "giftPkgGiftBatchCache");
            StringBuilder sb6 = new StringBuilder("mergeFreeGiftsToPkg, before merge: ");
            List list = tVar.f259311s;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            ArrayList arrayList2 = (ArrayList) list;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(h62.u.a((yj1) it.next()));
            }
            sb6.append(arrayList);
            String string = sb6.toString();
            String str = tVar.f259301f;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (ph5.n0.M(tVar.f259313u, ((yj1) next2).f415273d)) {
                    arrayList3.add(next2);
                }
            }
            Iterator it6 = arrayList3.iterator();
            while (true) {
                boolean zHasNext = it6.hasNext();
                map = f335073k;
                if (!zHasNext) {
                    break;
                }
                yj1 yj1Var = (yj1) it6.next();
                String str2 = yj1Var.f415274e;
                LinkedList linkedList = (LinkedList) giftPkgGiftBatchCache.get(str2);
                if (linkedList != null) {
                    linkedList.removeIf(new h62.o(yj1Var));
                    if (linkedList.isEmpty()) {
                        kotlin.jvm.internal.m0.c(giftPkgGiftBatchCache).remove(str2);
                        map.remove(str2);
                    }
                }
            }
            Iterator it7 = ((ArrayList) tVar.C3()).iterator();
            while (it7.hasNext()) {
                yj1 yj1Var2 = (yj1) it7.next();
                String str3 = yj1Var2.f415274e;
                if (!(str3 == null || str3.length() == 0)) {
                    if (giftPkgGiftBatchCache.containsKey(str3)) {
                        LinkedList linkedList2 = (LinkedList) giftPkgGiftBatchCache.get(str3);
                        if (linkedList2 != null) {
                            Iterator it8 = linkedList2.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it8.next();
                                if (kotlin.jvm.internal.o.b(((a15) next).getString(5), yj1Var2.f415273d)) {
                                    break;
                                }
                            }
                            a15Var = (a15) next;
                        } else {
                            a15Var = null;
                        }
                        if (a15Var == null && linkedList2 != null) {
                            linkedList2.add(0, tVar.F3(yj1Var2));
                        }
                    } else {
                        kotlin.jvm.internal.o.f(map, "<get-pkgGiftCache>(...)");
                        map.put(str3, f335066d.get(str3));
                        LinkedList linkedList3 = new LinkedList();
                        linkedList3.add(0, tVar.F3(yj1Var2));
                        giftPkgGiftBatchCache.put(str3, linkedList3);
                    }
                }
            }
            StringBuilder sb7 = new StringBuilder("mergeFreeGiftsToPkg, after merge: ");
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it9 = arrayList2.iterator();
            while (it9.hasNext()) {
                arrayList4.add(h62.u.a((yj1) it9.next()));
            }
            sb7.append(arrayList4);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        }
        return giftPkgGiftBatchCache;
    }

    public final boolean g(z52.h hVar) {
        Boolean boolValueOf = hVar != null ? Boolean.valueOf(hVar.c1()) : null;
        StringBuilder sb6 = new StringBuilder("isPreciousGift id:");
        sb6.append(hVar != null ? hVar.field_rewardProductId : null);
        sb6.append(" name:");
        sb6.append(hVar != null ? hVar.field_name : null);
        sb6.append(" animationPagUrl:");
        sb6.append(hVar != null ? hVar.field_animationPagUrl : null);
        sb6.append(", isRandomGift:");
        sb6.append(boolValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", sb6.toString(), null);
        return !com.tencent.mm.sdk.platformtools.x8.K0(hVar != null ? hVar.field_animationPagUrl : null) || kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE);
    }

    public final boolean h(String str, boolean z16) {
        z52.h hVar = (z52.h) f335066d.get(str);
        StringBuilder sb6 = new StringBuilder("isValidGift isPreview:");
        sb6.append(z16);
        sb6.append(" id:");
        sb6.append(hVar != null ? hVar.field_rewardProductId : null);
        sb6.append(" name:");
        sb6.append(hVar != null ? hVar.field_name : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", sb6.toString(), null);
        return true;
    }

    public final void i() {
        f335064b = false;
        f335066d.clear();
        List<z52.h> listX0 = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Wc().x0();
        if (listX0.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveGiftLoader", "prepareLocalGift giftList from db is nullOrNil", null);
        }
        for (z52.h hVar : listX0) {
            Map map = f335066d;
            kotlin.jvm.internal.o.d(map);
            map.put(hVar.field_rewardProductId, hVar);
        }
        f335065c.clear();
        LinkedHashMap linkedHashMapG0 = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Wc().G0();
        if (linkedHashMapG0 != null) {
            f335065c = Collections.synchronizedMap(linkedHashMapG0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "prepareLocalGift cur gift cache:" + f335066d + ", giftTabInfoList:" + f335065c, null);
    }

    public final void j(String productId) {
        long j16;
        kotlin.jvm.internal.o.g(productId, "productId");
        LinkedList linkedList = (LinkedList) f().get(productId);
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            j16 = 0;
            while (it.hasNext()) {
                j16 += ((a15) it.next()).getLong(1);
            }
        } else {
            j16 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "[removePkgGiftIfBatchEmpty] productId:" + productId + " , left_cnt_sum = " + j16, null);
        if (j16 <= 0) {
            f().remove(productId);
            f335073k.remove(productId);
        }
    }

    public final Object k(jo1 jo1Var, Continuation continuation) {
        String string = jo1Var.getString(0);
        boolean z16 = string == null || string.length() == 0;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "syncGiftResource id is empty", null);
            return f0Var;
        }
        kotlinx.coroutines.l.f(null, new q6(z52.h.J1.b(jo1Var), string, null), 1, null);
        return f0Var;
    }

    public final void l(z52.h hVar, String str) {
        n82.b bVar;
        LinkedList list;
        LinkedList<rf4> list2;
        n82.b bVar2;
        new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(hVar.field_thumbnailFileUrl, f40.f119622f)).d();
        String str2 = hVar.field_previewPagUrl;
        String field_rewardProductId = hVar.field_rewardProductId;
        kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
        String field_name = hVar.field_name;
        kotlin.jvm.internal.o.f(field_name, "field_name");
        d(str2, field_rewardProductId, field_name, true, false);
        String str3 = hVar.field_animationPagUrl;
        String field_rewardProductId2 = hVar.field_rewardProductId;
        kotlin.jvm.internal.o.f(field_rewardProductId2, "field_rewardProductId");
        String field_name2 = hVar.field_name;
        kotlin.jvm.internal.o.f(field_name2, "field_name");
        d(str3, field_rewardProductId2, field_name2, false, false);
        String str4 = hVar.field_landscapePagUrl;
        String field_rewardProductId3 = hVar.field_rewardProductId;
        kotlin.jvm.internal.o.f(field_rewardProductId3, "field_rewardProductId");
        String field_name3 = hVar.field_name;
        kotlin.jvm.internal.o.f(field_name3, "field_name");
        d(str4, field_rewardProductId3, field_name3, false, true);
        if (hVar.Z0()) {
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Wc().O0(hVar);
            sf4 sf4Var = hVar.field_multiAnimationList;
            if (sf4Var != null && (list2 = sf4Var.getList(0)) != null) {
                for (rf4 rf4Var : list2) {
                    tb2.e eVar = nc.E;
                    if (eVar != null && (bVar2 = eVar.f363005i) != null) {
                        kotlinx.coroutines.l.d(bVar2, kotlinx.coroutines.p1.f293216c, null, new b6(rf4Var, null), 2, null);
                    }
                }
            }
        } else if (hVar.c1()) {
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Wc().O0(hVar);
            String str5 = hVar.field_rewardProductId;
            if (str5 == null) {
                str5 = "";
            }
            sf4 sf4Var2 = hVar.field_multiAnimationList;
            LinkedList list3 = sf4Var2 != null ? sf4Var2.getList(0) : null;
            StringBuilder sb6 = new StringBuilder("checkAndDownloadMultiAnimation reset, multiAnimationList:");
            sb6.append(list3 != null ? Integer.valueOf(list3.size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", sb6.toString(), null);
            if (list3 == null || list3.size() <= 0) {
                StringBuilder sb7 = new StringBuilder("checkAndDownloadMultiAnimation id:");
                sb7.append(str5);
                sb7.append(" name:");
                sb7.append(hVar.field_name);
                sb7.append(" multiAnimationList is empty:");
                sb7.append(list3 != null ? Integer.valueOf(list3.size()) : null);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveGiftLoader", sb7.toString(), null);
            } else {
                kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new c6(list3, str5, hVar, null), 3, null);
            }
        }
        if (hVar.d1()) {
            r56 r56Var = hVar.field_switchSkinInfo;
            if ((r56Var == null || (list = r56Var.getList(0)) == null || !(list.isEmpty() ^ true)) ? false : true) {
                LinkedList<s56> list4 = hVar.field_switchSkinInfo.getList(0);
                kotlin.jvm.internal.o.f(list4, "getSwitch_skin_info_list(...)");
                for (s56 s56Var : list4) {
                    w6 w6Var = f335063a;
                    wf5 wf5Var = (wf5) s56Var.getCustom(1);
                    String string = wf5Var != null ? wf5Var.getString(0) : null;
                    String field_rewardProductId4 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId4, "field_rewardProductId");
                    String field_name4 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name4, "field_name");
                    w6Var.d(string, field_rewardProductId4, field_name4, false, false);
                    wf5 wf5Var2 = (wf5) s56Var.getCustom(2);
                    String string2 = wf5Var2 != null ? wf5Var2.getString(0) : null;
                    String field_rewardProductId5 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId5, "field_rewardProductId");
                    String field_name5 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name5, "field_name");
                    w6Var.d(string2, field_rewardProductId5, field_name5, false, true);
                    wf5 wf5Var3 = (wf5) s56Var.getCustom(4);
                    String string3 = wf5Var3 != null ? wf5Var3.getString(0) : null;
                    String field_rewardProductId6 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId6, "field_rewardProductId");
                    String field_name6 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name6, "field_name");
                    w6Var.d(string3, field_rewardProductId6, field_name6, true, false);
                    wf5 wf5Var4 = (wf5) s56Var.getCustom(16);
                    String string4 = wf5Var4 != null ? wf5Var4.getString(0) : null;
                    String field_rewardProductId7 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId7, "field_rewardProductId");
                    String field_name7 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name7, "field_name");
                    w6Var.d(string4, field_rewardProductId7, field_name7, false, false);
                    wf5 wf5Var5 = (wf5) s56Var.getCustom(17);
                    String string5 = wf5Var5 != null ? wf5Var5.getString(0) : null;
                    String field_rewardProductId8 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId8, "field_rewardProductId");
                    String field_name8 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name8, "field_name");
                    w6Var.d(string5, field_rewardProductId8, field_name8, false, true);
                    wf5 wf5Var6 = (wf5) s56Var.getCustom(14);
                    String string6 = wf5Var6 != null ? wf5Var6.getString(0) : null;
                    String field_rewardProductId9 = hVar.field_rewardProductId;
                    kotlin.jvm.internal.o.f(field_rewardProductId9, "field_rewardProductId");
                    String field_name9 = hVar.field_name;
                    kotlin.jvm.internal.o.f(field_name9, "field_name");
                    w6Var.d(string6, field_rewardProductId9, field_name9, true, false);
                }
            }
        }
        tb2.e eVar2 = nc.E;
        if (eVar2 != null && (bVar = eVar2.f363005i) != null) {
            kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.p1.f293216c, null, new v6(hVar, null), 2, null);
        }
        jv2 jv2Var = hVar.field_foregroundInfo;
        if (jv2Var != null) {
            Map map = f335075m;
            kotlin.jvm.internal.o.d(map);
            map.put(hVar.field_rewardProductId, jv2Var);
        }
        StringBuilder sb8 = new StringBuilder("id:");
        sb8.append(hVar.field_rewardProductId);
        sb8.append(" name:");
        sb8.append(hVar.field_name);
        sb8.append(" isFullPag:");
        sb8.append(hVar.field_giftType == 2);
        sb8.append("  isLandscapeGift:");
        sb8.append(!com.tencent.mm.sdk.platformtools.x8.K0(hVar.field_landscapePagUrl));
        sb8.append(" isSwitchSkin:");
        sb8.append(hVar.d1());
        sb8.append(",isCustomGift:");
        sb8.append(hVar.W0());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", sb8.toString(), null);
    }
}

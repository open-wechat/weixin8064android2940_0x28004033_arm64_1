package com.tencent.mm.vfs;

import android.util.Pair;
import com.tencent.mm.vfs.FastList;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes10.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public static final b2 f199493a = new b2();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f199494b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f199495c;

    /* renamed from: d, reason: collision with root package name */
    public static final List f199496d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f199497e;

    /* renamed from: f, reason: collision with root package name */
    public static final List f199498f;

    static {
        int length = l2.f199730c.length;
        int length2 = l2.f199731d.length;
        int length3 = l2.f199734g.length;
        int length4 = l2.f199735h.length;
        int length5 = l2.f199737j.length;
        int length6 = l2.f199738k.length;
        f199494b = new LinkedHashMap();
        f199495c = new LinkedHashMap();
        f199496d = new ArrayList();
        f199497e = new ArrayList();
        FastList.Tagger tagger = new FastList.Tagger();
        tagger.orTag = 3;
        oh5.l lVar = new oh5.l("/", tagger);
        FastList.Tagger tagger2 = new FastList.Tagger();
        tagger2.skip = true;
        oh5.l lVar2 = new oh5.l("${data}/lib", tagger2);
        FastList.Tagger tagger3 = new FastList.Tagger();
        tagger3.skip = true;
        oh5.l lVar3 = new oh5.l("${data}/code_cache", tagger3);
        FastList.Tagger tagger4 = new FastList.Tagger();
        tagger4.orTag = 0;
        tagger4.depth = 1;
        oh5.l lVar4 = new oh5.l("${data}/MicroMsg", tagger4);
        FastList.Tagger tagger5 = new FastList.Tagger();
        tagger5.orTag = 0;
        tagger5.depth = 1;
        oh5.l lVar5 = new oh5.l("${data}/files", tagger5);
        FastList.Tagger tagger6 = new FastList.Tagger();
        tagger6.orTag = 0;
        tagger6.depth = 1;
        oh5.l lVar6 = new oh5.l("${extData}", tagger6);
        FastList.Tagger tagger7 = new FastList.Tagger();
        tagger7.orTag = 0;
        tagger7.depth = 1;
        oh5.l lVar7 = new oh5.l("${extData}/MicroMsg", tagger7);
        FastList.Tagger tagger8 = new FastList.Tagger();
        tagger8.orTag = 3;
        tagger8.depth = 1;
        FastList.TaggerPattern taggerPattern = new FastList.TaggerPattern();
        taggerPattern.pattern = "account.bin";
        taggerPattern.orTag = 0;
        tagger8.patterns = new FastList.TaggerPattern[]{taggerPattern};
        oh5.l lVar8 = new oh5.l("${data}", tagger8);
        FastList.Tagger tagger9 = new FastList.Tagger();
        tagger9.orTag = 0;
        tagger9.depth = 1;
        FastList.TaggerPattern taggerPattern2 = new FastList.TaggerPattern();
        taggerPattern2.pattern = "PreDownloadCheck.db*";
        taggerPattern2.orTag = 3;
        tagger9.patterns = new FastList.TaggerPattern[]{taggerPattern2};
        oh5.l lVar9 = new oh5.l("${data}/MicroMsg/${account}", tagger9);
        FastList.Tagger tagger10 = new FastList.Tagger();
        tagger10.orTag = 1;
        oh5.l lVar10 = new oh5.l("${data}/MicroMsg/${accountAllOther}", tagger10);
        FastList.Tagger tagger11 = new FastList.Tagger();
        tagger11.orTag = 1;
        oh5.l lVar11 = new oh5.l("${extData}/MicroMsg/${accountAllOther}", tagger11);
        FastList.Tagger tagger12 = new FastList.Tagger();
        tagger12.orTag = 2;
        oh5.l lVar12 = new oh5.l("${data}/MicroMsg/CheckResUpdate", tagger12);
        FastList.Tagger tagger13 = new FastList.Tagger();
        tagger13.orTag = 2;
        oh5.l lVar13 = new oh5.l("${sdTo}/MicroMsg/CheckResUpdate", tagger13);
        FastList.Tagger tagger14 = new FastList.Tagger();
        tagger14.orTag = 2;
        oh5.l lVar14 = new oh5.l("${data}/files/public/maas-sdk", tagger14);
        FastList.Tagger tagger15 = new FastList.Tagger();
        tagger15.orTag = 2;
        oh5.l lVar15 = new oh5.l("${data}/files/public/live", tagger15);
        FastList.Tagger tagger16 = new FastList.Tagger();
        tagger16.orTag = 2;
        oh5.l lVar16 = new oh5.l("${data}/files/XNetLib", tagger16);
        FastList.Tagger tagger17 = new FastList.Tagger();
        tagger17.orTag = 24;
        oh5.l lVar17 = new oh5.l("${data}/tinker", tagger17);
        FastList.Tagger tagger18 = new FastList.Tagger();
        tagger18.orTag = 25;
        oh5.l lVar18 = new oh5.l("${sdTo}/MicroMsg/${account}/MassSendImg", tagger18);
        FastList.Tagger tagger19 = new FastList.Tagger();
        tagger19.orTag = 3;
        oh5.l lVar19 = new oh5.l("${dataCache}", tagger19);
        FastList.Tagger tagger20 = new FastList.Tagger();
        tagger20.orTag = 3;
        oh5.l lVar20 = new oh5.l("${extCache}", tagger20);
        FastList.Tagger tagger21 = new FastList.Tagger();
        tagger21.orTag = 0;
        oh5.l lVar21 = new oh5.l("${data}/.vfs", tagger21);
        FastList.Tagger tagger22 = new FastList.Tagger();
        tagger22.orTag = 0;
        oh5.l lVar22 = new oh5.l("${data}/shared_prefs", tagger22);
        FastList.Tagger tagger23 = new FastList.Tagger();
        tagger23.orTag = 0;
        oh5.l lVar23 = new oh5.l("${data}/.auth_cache", tagger23);
        FastList.Tagger tagger24 = new FastList.Tagger();
        tagger24.orTag = 0;
        oh5.l lVar24 = new oh5.l("${data}/cert", tagger24);
        FastList.Tagger tagger25 = new FastList.Tagger();
        tagger25.orTag = 0;
        oh5.l lVar25 = new oh5.l("${data}/files/kvcomm", tagger25);
        FastList.Tagger tagger26 = new FastList.Tagger();
        tagger26.orTag = 0;
        oh5.l lVar26 = new oh5.l("${data}/MicroMsg/last_avatar_dir", tagger26);
        FastList.Tagger tagger27 = new FastList.Tagger();
        tagger27.orTag = 0;
        oh5.l lVar27 = new oh5.l("${data}/app_lib", tagger27);
        FastList.Tagger tagger28 = new FastList.Tagger();
        tagger28.orTag = 0;
        oh5.l lVar28 = new oh5.l("${data}/app_dex", tagger28);
        FastList.Tagger tagger29 = new FastList.Tagger();
        tagger29.orTag = 0;
        oh5.l lVar29 = new oh5.l("${data}/app_recover_lib", tagger29);
        FastList.Tagger tagger30 = new FastList.Tagger();
        tagger30.orTag = 0;
        f199498f = ph5.c0.i(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, lVar17, lVar18, lVar19, lVar20, lVar21, lVar22, lVar23, lVar24, lVar25, lVar26, lVar27, lVar28, lVar29, new oh5.l("${data}/MicroMsg/recovery", tagger30));
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x010a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.vfs.y1 c(java.util.List r27, com.tencent.wcdb.support.CancellationSignal r28, boolean r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.b2.c(java.util.List, com.tencent.wcdb.support.CancellationSignal, boolean):com.tencent.mm.vfs.y1");
    }

    public static final Iterable e(boolean z16, l6 l6Var) throws IOException {
        Object[] objArr;
        char c16;
        List listA = q7.a(true);
        Map mapF = f199493a.f(listA);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i16 = 0;
        TreeMap treeMap = new TreeMap();
        ph5.c1.n(treeMap, new oh5.l[0]);
        Object obj = ((HashMap) mapF).get("account");
        int i17 = 2;
        List list = f199496d;
        Iterator it = Arrays.asList(f199497e, list).iterator();
        j65.h hVar = j65.i.f277701e;
        j65.c cVar = new j65.c(it, hVar);
        while (cVar.hasNext()) {
            oh5.l lVar = (oh5.l) cVar.next();
            String[] strArrB = new f1((String) lVar.f319907d).b(mapF);
            if (strArrB != null) {
                int length = strArrB.length;
                int i18 = i16;
                while (i18 < length) {
                    treeMap.put(strArrB[i18], lVar.f319908e);
                    i18++;
                    i16 = 0;
                }
            }
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) f199494b;
        j65.c cVar2 = new j65.c(Arrays.asList(((LinkedHashMap) f199495c).entrySet(), linkedHashMap2.entrySet()).iterator(), hVar);
        while (cVar2.hasNext()) {
            Map.Entry entry = (Map.Entry) cVar2.next();
            FileSystem fileSystem = (FileSystem) a3.f199467a.e().get(entry.getKey());
            if (fileSystem != null) {
                Integer num = (Integer) l2.f199728a.get(entry.getKey());
                if (num == null) {
                    num = (Integer) entry.getValue();
                }
                kotlin.jvm.internal.o.d(num);
                int iIntValue = num.intValue();
                Object key = entry.getKey();
                String str = (String) entry.getKey();
                Object objB = fileSystem.b(mapF);
                kotlin.jvm.internal.o.f(objB, "configure(...)");
                linkedHashMap.put(key, new m6(iIntValue, str, (q2) objB));
            }
        }
        HashMap map = new HashMap(mapF);
        Iterator it5 = ((ArrayList) listA).iterator();
        while (it5.hasNext()) {
            Pair pair = (Pair) it5.next();
            if (!kotlin.jvm.internal.o.b(pair.first, obj)) {
                map.put("account", pair.first);
                map.put("accountSalt", pair.second);
                if (kotlin.jvm.internal.o.b(pair.first, pair.second)) {
                    objArr = new String[]{pair.first};
                } else {
                    objArr = new String[i17];
                    objArr[0] = pair.first;
                    objArr[1] = pair.second;
                }
                map.put("accountSd", objArr);
                Iterator it6 = ((ArrayList) list).iterator();
                while (true) {
                    c16 = '-';
                    if (!it6.hasNext()) {
                        break;
                    }
                    oh5.l lVar2 = (oh5.l) it6.next();
                    String str2 = ((String) lVar2.f319908e) + '-' + ((String) pair.first);
                    String[] strArrB2 = new f1((String) lVar2.f319907d).b(map);
                    if (strArrB2 != null) {
                        int length2 = strArrB2.length;
                        int i19 = 0;
                        while (i19 < length2) {
                            treeMap.put(strArrB2[i19], str2);
                            i19++;
                            it5 = it5;
                        }
                    }
                    it5 = it5;
                }
                Iterator it7 = it5;
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    String str3 = ((String) entry2.getKey()) + c16 + ((String) pair.first);
                    FileSystem fileSystem2 = (FileSystem) a3.f199467a.e().get(entry2.getKey());
                    if (fileSystem2 != null) {
                        int iIntValue2 = ((Number) entry2.getValue()).intValue();
                        String str4 = (String) entry2.getKey();
                        Object objB2 = fileSystem2.b(map);
                        kotlin.jvm.internal.o.f(objB2, "configure(...)");
                        linkedHashMap.put(str3, new m6(iIntValue2, str4, (q2) objB2));
                        c16 = '-';
                    }
                }
                it5 = it7;
                i17 = 2;
            }
        }
        int i26 = 0;
        TreeMap treeMap2 = new TreeMap();
        ph5.c1.n(treeMap2, new oh5.l[0]);
        TreeMap treeMap3 = new TreeMap();
        ph5.c1.n(treeMap3, new oh5.l[0]);
        String[] strArr = l2.f199730c;
        int length3 = strArr.length;
        int i27 = 0;
        int i28 = 0;
        while (i27 < length3) {
            String str5 = strArr[i27];
            int i29 = i28 + 1;
            int i36 = l2.f199731d[i28];
            String[] strArrB3 = new f1(str5).b(mapF);
            if (strArrB3 != null) {
                for (String str6 : strArrB3) {
                    treeMap2.put(str6, Integer.valueOf(i36));
                }
            }
            i27++;
            i28 = i29;
        }
        String[] strArr2 = l2.f199734g;
        int length4 = strArr2.length;
        int i37 = 0;
        int i38 = 0;
        while (i37 < length4) {
            String str7 = strArr2[i37];
            int i39 = i38 + 1;
            di5.p pVar = l2.f199735h[i38];
            String[] strArrB4 = new f1(str7).b(mapF);
            if (strArrB4 != null) {
                for (String str8 : strArrB4) {
                    treeMap3.put(str8, pVar);
                }
            }
            i37++;
            i38 = i39;
        }
        HashMap map2 = new HashMap();
        String[] strArr3 = l2.f199737j;
        int length5 = strArr3.length;
        int i46 = 0;
        while (i26 < length5) {
            map2.put(strArr3[i26], l2.f199738k[i46]);
            i26++;
            i46++;
        }
        if (kotlin.jvm.internal.o.b(qy1.d.g().j("clicfg_clean_enable_donotclean", "1", true, true), "1")) {
            for (Map.Entry entry3 : e7.f199600d.entrySet()) {
                String str9 = (String) entry3.getKey();
                List list2 = (List) entry3.getValue();
                map2.get(str9);
                map2.put(str9, new u5(list2));
            }
        }
        return new j65.b(l2.f199729b, new a2(mapF, treeMap2, treeMap3, new g6(linkedHashMap, treeMap, treeMap2, treeMap3, map2, z16, l6Var)));
    }

    public static final String g(long j16) {
        String strZ;
        String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(j16));
        q2 q2VarB = ((r5) a3.f199467a.a()).b("xlogPrivate");
        if (q2VarB == null || (strZ = q2VarB.z("", false)) == null) {
            strZ = com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir().getPath() + "/xlog";
        }
        kotlin.jvm.internal.o.d(strZ);
        FastList.Tagger tagger = new FastList.Tagger();
        tagger.path = strZ;
        tagger.andTag = -1;
        tagger.orTag = 0;
        FastList.TaggerPattern taggerPattern = new FastList.TaggerPattern();
        taggerPattern.pattern = "*_" + str + ".xlog";
        taggerPattern.orTag = 0;
        tagger.patterns = new FastList.TaggerPattern[]{taggerPattern};
        l2.f199747t = ph5.b0.c(tagger);
        l2.f199746s = str;
        kotlin.jvm.internal.o.d(str);
        return str;
    }

    public final String a(String str) throws IOException {
        File file = new File(str);
        try {
            String canonicalPath = file.getCanonicalPath();
            kotlin.jvm.internal.o.d(canonicalPath);
            return canonicalPath;
        } catch (IOException unused) {
            String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.o.d(absolutePath);
            return absolutePath;
        }
    }

    public final List b(q2 q2Var) {
        if (q2Var instanceof h4) {
            List listSingletonList = Collections.singletonList(((h4) q2Var).f199661e);
            kotlin.jvm.internal.o.f(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        ArrayList arrayList = new ArrayList();
        for (q2 q2Var2 : e8.b(q2Var, null)) {
            if (q2Var2 instanceof h4) {
                arrayList.add(((h4) q2Var2).f199661e);
            }
        }
        return arrayList;
    }

    public final List d(List list, List list2, Map map) {
        FastList.TaggerPattern[] taggerPatternArr;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            String[] strArrB = new f1((String) lVar.f319907d).b(map);
            if (strArrB != null) {
                for (String str : strArrB) {
                    FastList.Tagger tagger = (FastList.Tagger) lVar.f319908e;
                    FastList.Tagger tagger2 = new FastList.Tagger();
                    b2 b2Var = f199493a;
                    kotlin.jvm.internal.o.d(str);
                    tagger2.path = b2Var.a(str);
                    tagger2.skip = tagger.skip;
                    tagger2.andTag = tagger.andTag;
                    tagger2.orTag = tagger.orTag;
                    tagger2.depth = tagger.depth;
                    FastList.TaggerPattern[] taggerPatternArr2 = tagger.patterns;
                    if (taggerPatternArr2 != null) {
                        Object[] objArrCopyOf = Arrays.copyOf(taggerPatternArr2, taggerPatternArr2.length);
                        kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
                        taggerPatternArr = (FastList.TaggerPattern[]) objArrCopyOf;
                    } else {
                        taggerPatternArr = null;
                    }
                    tagger2.patterns = taggerPatternArr;
                    list.add(tagger2);
                }
            }
        }
        return list;
    }

    public final Map f(List list) {
        HashMap map = new HashMap(a3.f199467a.c());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.first;
            kotlin.jvm.internal.o.f(first, "first");
            linkedHashSet.add(first);
            Object second = pair.second;
            kotlin.jvm.internal.o.f(second, "second");
            linkedHashSet.add(second);
        }
        kotlin.jvm.internal.m0.a(linkedHashSet).remove(e8.d(map, "account"));
        kotlin.jvm.internal.m0.a(linkedHashSet).remove(e8.d(map, "accountSalt"));
        linkedHashSet.remove("ee1da3ae2100e09165c2e52382cfe79f");
        map.put("accountAllOther", linkedHashSet.toArray(new String[0]));
        map.put("xwebKeepOld", l2.f199741n.toArray(new String[0]));
        return map;
    }
}

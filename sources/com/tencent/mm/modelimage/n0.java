package com.tencent.mm.modelimage;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class n0 {

    /* renamed from: a */
    public static final ArrayList f66995a = new ArrayList(3);

    /* renamed from: b */
    public static final r4 f66996b = r4.H("db_max_id_record");

    static {
        d("", "ImgInfo2", sn0.p.T0.a("ImgInfo2") ? o0.f67007s : o0.f67006r, 1L, 1000000000L);
        d("@findermsg", "finder_img_info_table", o0.X1("finder_img_info_table"), 1000000001L, 1001000001L);
        d("@gamelifesess", "gamelife_img_info_table", o0.X1("gamelife_img_info_table"), 1001000002L, 1002000002L);
        d("@bizfansmsg", "bizfans_img_info_table", o0.X1("bizfans_img_info_table"), 1002000003L, 1003000003L);
    }

    public static String a(long j16) {
        ArrayList arrayList = f66995a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            long[] jArr = m0Var.f66987d;
            if (jArr[0] <= j16 && j16 <= jArr[1]) {
                return m0Var.f66984a;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[getTableById] table=%s id=%s", ((m0) arrayList.get(0)).f66984a, Long.valueOf(j16));
        return ((m0) arrayList.get(0)).f66984a;
    }

    public static String b(String str) {
        ArrayList arrayList = f66995a;
        if (str == null) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "[getTableByTalker] talker is null %s", new c4());
            return ((m0) arrayList.get(0)).f66984a;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            if (!m0Var.f66985b.isEmpty() && str.toLowerCase().endsWith(m0Var.f66985b)) {
                return m0Var.f66984a;
            }
        }
        if (!vs4.c.f385908d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[getTableByTalker] table=%s talker=%s", ((m0) arrayList.get(0)).f66984a, str);
        }
        return ((m0) arrayList.get(0)).f66984a;
    }

    public static m0 c(String str) {
        ArrayList arrayList = f66995a;
        if (str == null) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgInfoStorage", "[getIdCreator] talker is null %s", new c4());
            return (m0) arrayList.get(0);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            if (!m0Var.f66985b.isEmpty() && str.toLowerCase().endsWith(m0Var.f66985b)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[getIdCreator] table=%s talker=%s", m0Var.f66984a, str);
                return m0Var;
            }
        }
        if (!vs4.c.f385908d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "[getIdCreator] table=%s talker=%s", ((m0) arrayList.get(0)).f66984a, str);
        }
        return (m0) arrayList.get(0);
    }

    public static void d(String str, String str2, String[] strArr, long j16, long j17) {
        f66995a.add(new m0(str.toLowerCase(), str2, strArr, j16, j17));
    }
}

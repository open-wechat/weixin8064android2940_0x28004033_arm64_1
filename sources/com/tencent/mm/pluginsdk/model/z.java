package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import nt0.g9;
import wq4.cj;
import wq4.gj;
import wq4.hj;
import wq4.jp1;
import wq4.x86;

/* loaded from: classes12.dex */
public final class z {
    public static boolean A;

    /* renamed from: a */
    public static final z f179182a;

    /* renamed from: b */
    public static final oh5.g f179183b;

    /* renamed from: c */
    public static final y3 f179184c;

    /* renamed from: d */
    public static final HashMap f179185d;

    /* renamed from: e */
    public static String f179186e;

    /* renamed from: f */
    public static com.tencent.wechat.mm.biz.q0 f179187f;

    /* renamed from: g */
    public static final HashMap f179188g;

    /* renamed from: h */
    public static final oh5.g f179189h;

    /* renamed from: i */
    public static final oh5.g f179190i;

    /* renamed from: j */
    public static final oh5.g f179191j;

    /* renamed from: k */
    public static final oh5.g f179192k;

    /* renamed from: l */
    public static final oh5.g f179193l;

    /* renamed from: m */
    public static final oh5.g f179194m;

    /* renamed from: n */
    public static final oh5.g f179195n;

    /* renamed from: o */
    public static boolean f179196o;

    /* renamed from: p */
    public static boolean f179197p;

    /* renamed from: q */
    public static int f179198q;

    /* renamed from: r */
    public static final Map f179199r;

    /* renamed from: s */
    public static IListener f179200s;

    /* renamed from: t */
    public static final oh5.g f179201t;

    /* renamed from: u */
    public static String f179202u;

    /* renamed from: v */
    public static String f179203v;

    /* renamed from: w */
    public static String f179204w;

    /* renamed from: x */
    public static e4 f179205x;

    /* renamed from: y */
    public static boolean f179206y;

    /* renamed from: z */
    public static boolean f179207z;

    static {
        z zVar = new z();
        f179182a = zVar;
        f179183b = oh5.h.a(p.f179093d);
        r4 r4VarG = zVar.g();
        kotlin.jvm.internal.o.f(r4VarG, "<get-mmkv>(...)");
        f179184c = new y3(r4VarG, 15552000L);
        f179185d = new HashMap();
        f179188g = new HashMap();
        f179189h = oh5.h.a(w.f179172d);
        f179190i = oh5.h.a(v.f179168d);
        f179191j = oh5.h.a(u.f179159d);
        f179192k = oh5.h.a(t.f179152d);
        f179193l = oh5.h.a(x.f179175d);
        f179194m = oh5.h.a(n.f179082d);
        f179195n = oh5.h.a(o.f179091d);
        f179198q = 2;
        f179199r = new LinkedHashMap();
        f179201t = oh5.h.a(m.f179074d);
    }

    public static final String f() {
        return f179182a.g().s("KeyMainCellRedDotUserName");
    }

    public final void a(String str, boolean z16, int i16, di5.q block) {
        kotlin.jvm.internal.o.g(block, "block");
        if (str == null) {
            return;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new j(z16, str, i16, block, null), 2, null);
    }

    public final void b() {
        f179188g.clear();
        ((r4) f179184c.i()).d();
    }

    public final String c(String str) {
        return "exportId-" + str;
    }

    public final Object d(int i16, LinkedList linkedList, com.tencent.mm.ipcinvoker.wx_extension.v vVar, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        gj gjVar = new gj();
        gjVar.f399960g = i16;
        if (linkedList != null) {
            gjVar.f399957d = linkedList;
        }
        z zVar = f179182a;
        zVar.g().j("FinderLiveBuffer");
        gjVar.f399959f = 30;
        lVar.f66574a = gjVar;
        lVar.f66575b = new hj();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/bizfinderlive";
        lVar.f66577d = 4703;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "getBizFinderLives scene=" + i16, null);
        zVar.s(0L);
        if (1 <= i16 && i16 < 20) {
            zVar.s(i16 + 40);
        }
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    ((r4) f179184c.i()).y("saveExportIdTime-".concat(str), System.currentTimeMillis());
                }
            }
        }
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new l(new kotlin.jvm.internal.c0(), vVar, nVar, i16));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final String e(String str) {
        if (str == null) {
            return null;
        }
        return y3.t(f179184c, c(str), null, 2, null);
    }

    public final r4 g() {
        return (r4) f179183b.getValue();
    }

    public final int h() {
        return ((Number) ((oh5.n) f179189h).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List i(java.util.LinkedList r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.z.i(java.util.LinkedList, boolean):java.util.List");
    }

    public final boolean j(com.tencent.wechat.mm.biz.q0 digestLiveInfo) {
        kotlin.jvm.internal.o.g(digestLiveInfo, "digestLiveInfo");
        String str = digestLiveInfo.f203415d;
        com.tencent.wechat.mm.biz.q0 q0Var = f179187f;
        if (kotlin.jvm.internal.o.b(str, q0Var != null ? q0Var.f203415d : null)) {
            String str2 = digestLiveInfo.f203416e;
            com.tencent.wechat.mm.biz.q0 q0Var2 = f179187f;
            if (kotlin.jvm.internal.o.b(str2, q0Var2 != null ? q0Var2.f203416e : null)) {
                com.tencent.wechat.mm.biz.p0 p0Var = digestLiveInfo.f203417f;
                com.tencent.wechat.mm.biz.q0 q0Var3 = f179187f;
                if (p0Var == (q0Var3 != null ? q0Var3.f203417f : null)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean k() {
        return ((Boolean) ((oh5.n) f179201t).getValue()).booleanValue();
    }

    public final boolean l(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str2 == null || wk5.n0.K(str2)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(y3.t(f179184c, "live_bar_expose-exportId-".concat(str), null, 2, null), str2);
    }

    public final boolean m(String str) {
        if (str == null) {
            return false;
        }
        y3 y3Var = f179184c;
        String strT = y3.t(y3Var, c(str), null, 2, null);
        if (strT == null || wk5.n0.K(strT)) {
            return false;
        }
        if (System.currentTimeMillis() - y3Var.q("saveExportIdTime-".concat(str), 0L) <= 21600000) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "isLiveNow expired live status", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:337:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(android.content.Context r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, int r31, java.util.List r32, java.lang.String r33, wq4.jp1 r34, java.lang.String r35, byte[] r36, java.lang.String r37, java.lang.String r38, final com.tencent.mm.pluginsdk.model.g r39) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 902
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.z.n(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, int, java.util.List, java.lang.String, wq4.jp1, java.lang.String, byte[], java.lang.String, java.lang.String, com.tencent.mm.pluginsdk.model.g):void");
    }

    public final void o(Context context, String str, String str2, String str3, int i16, int i17, List list, jp1 jp1Var, String str4, byte[] bArr, String str5, String str6, g gVar) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(context, "context");
        n(context, str, str2, str3, i16, i17, list, null, jp1Var, str4, bArr, str5, str6, gVar);
    }

    public final void q(LinkedList list) {
        kotlin.jvm.internal.o.g(list, "list");
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((x86) it.next()).f414101d);
        }
        linkedList.addAll(arrayList);
        if (linkedList.isEmpty()) {
            return;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new r(linkedList, null), 2, null);
    }

    public final void r() {
        String strE;
        String strF = f();
        if (strF == null || (strE = e(strF)) == null) {
            return;
        }
        ((r4) f179184c.i()).A("click-exportId-".concat(strF), strE);
        f179202u = strF;
        f179203v = strE;
    }

    public final void s(long j16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1703L, j16, 1L, false);
    }

    public final void t() {
        if (g().f("KeyMainCellRedDotUserName")) {
            g().R("KeyMainCellRedDotUserName");
            g().R("KeyMainRedDotTime");
        }
    }

    public final void u(cj cjVar) {
        String str;
        if (cjVar == null || (str = cjVar.f396447d) == null) {
            return;
        }
        y3 y3Var = f179184c;
        r4 r4Var = (r4) y3Var.i();
        String strC = c(str);
        String str2 = cjVar.f396448e;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        r4Var.A(strC, str2);
        ((r4) y3Var.i()).y("saveExportIdTime-".concat(str), System.currentTimeMillis());
        ((r4) y3Var.i()).x("refreshInterval-".concat(str), cjVar.f396449f);
        ((r4) y3Var.i()).x("live_scene-".concat(str), cjVar.f396451h);
        try {
            ((r4) y3Var.i()).D("biz_finder_live_info-".concat(str), cjVar.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFinderLiveLogic", "saveBizFinderLiveInfo ex " + e16.getMessage(), null);
        }
        boolean z17 = true;
        if (cjVar.f396453m && !f179196o) {
            f179196o = true;
            ((h4) bv4.n0.c(h4.class)).ze(r5.D);
        }
        String str3 = cjVar.f396448e;
        if (str3 != null && !wk5.n0.K(str3)) {
            z17 = false;
        }
        if (z17) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "saveBizFinderLiveInfo " + cjVar.f396447d + ' ' + cjVar.f396448e + " useWeApp:" + cjVar.f396453m, null);
    }

    public final void v(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "saveFinderLiveRedDotInfo bizUserName=" + str + ", exportId=" + str2, null);
        g().A("KeyMainCellRedDotUserName", str);
        g().y("KeyMainRedDotTime", g9.p());
    }

    public final void w(hj resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("saveLiveBarResp resp size=");
        LinkedList linkedList = resp.f400818d;
        sb6.append(linkedList != null ? linkedList.size() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", sb6.toString(), null);
        try {
            g().D("live_bar_resp_data", resp.toByteArray());
            g().x("biz_finder_live_func_flag", resp.f400823i);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizFinderLiveLogic", "saveLiveBarResp ex " + e16.getMessage(), null);
        }
    }

    public final boolean x(String str) {
        if (str == null) {
            return false;
        }
        y3 y3Var = f179184c;
        int iP = y3.p(y3Var, "refreshInterval-".concat(str), 0, 2, null);
        return System.currentTimeMillis() - y3.r(y3Var, "saveExportIdTime-".concat(str), 0L, 2, null) > ((long) ((iP < 5 ? 5 : iP) * 1000));
    }

    public final void y() {
        e4 e4Var = f179205x;
        if (e4Var != null) {
            if (e4Var != null) {
                e4Var.d();
            }
            f179205x = null;
        }
    }
}

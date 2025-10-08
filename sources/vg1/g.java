package vg1;

import android.database.Cursor;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.autogen.events.BackupResetAccUinEvent;
import com.tencent.mm.autogen.events.CleanWxFileIndexEvent;
import com.tencent.mm.autogen.events.ShouldRescanMessagesEvent;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.wear.model.u;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.o;
import nt0.n8;
import oh5.l;
import r53.i3;
import rd5.t0;
import rg0.j1;
import s53.e0;
import we3.n;
import zf1.p;
import zf1.q;
import zf1.r;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: b */
    public static boolean f381518b = true;

    /* renamed from: d */
    public static String f381520d;

    /* renamed from: j */
    public static volatile Boolean f381526j;

    /* renamed from: a */
    public static final g f381517a = new g();

    /* renamed from: c */
    public static final r4 f381519c = r4.E("RoamBackup", j1.b().h(), 1);

    /* renamed from: e */
    public static final ConcurrentSkipListSet f381521e = new ConcurrentSkipListSet();

    /* renamed from: f */
    public static final ConcurrentSkipListSet f381522f = new ConcurrentSkipListSet();

    /* renamed from: g */
    public static final ConcurrentSkipListSet f381523g = new ConcurrentSkipListSet();

    /* renamed from: h */
    public static final ConcurrentHashMap f381524h = new ConcurrentHashMap();

    /* renamed from: i */
    public static final ConcurrentHashMap f381525i = new ConcurrentHashMap();

    /* renamed from: k */
    public static final byte[] f381527k = new byte[0];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0166 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.o a(java.lang.String r36, long r37, long r39, long r41, long r43, int r45, wg1.a r46) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vg1.g.a(java.lang.String, long, long, long, long, int, wg1.a):oh5.o");
    }

    public final boolean b(String conversationId) {
        o.g(conversationId, "conversationId");
        if (f381526j != null) {
            Boolean bool = f381526j;
            o.e(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        e0 e0VarG = ig1.f.f().e().g();
        synchronized (f381527k) {
            if (f381526j == null) {
                k8 k8Var = (k8) e0VarG;
                Cursor cursorA = k8Var.f183579r.a("select msgId from " + k8Var.ya(conversationId) + "  order by createTime ASC limit 1 OFFSET 5000", null, 0);
                boolean zMoveToFirst = cursorA.moveToFirst();
                cursorA.close();
                f381526j = Boolean.valueOf(zMoveToFirst);
                System.currentTimeMillis();
            }
        }
        m2.j("MicroMsg.RoamBackupLogical", "checkFilterFlag: %s, duration: %s", f381526j, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        Boolean bool2 = f381526j;
        o.e(bool2, "null cannot be cast to non-null type kotlin.Boolean");
        return bool2.booleanValue();
    }

    public final boolean c(String talker) {
        o.g(talker, "talker");
        ConcurrentHashMap concurrentHashMap = f381525i;
        if (concurrentHashMap.containsKey(talker)) {
            Long l16 = (Long) concurrentHashMap.get(talker);
            if (l16 == null) {
                l16 = 0L;
            }
            return l16.longValue() > 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        k8 k8Var = (k8) ig1.f.f().e().g();
        k8Var.getClass();
        Cursor cursorA = k8Var.f183579r.a("SELECT COUNT(*) FROM message WHERE talker='" + talker + "' AND type = 50", null, 2);
        long j16 = cursorA.moveToFirst() ? cursorA.getLong(0) : 0L;
        cursorA.close();
        m2.j("MicroMsg.RoamBackupLogical", "conversationHasVoipMessage, talker = " + talker + ", count = " + j16 + ", duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        concurrentHashMap.put(talker, Long.valueOf(j16));
        return j16 > 0;
    }

    public final void d() {
        m2.j("MicroMsg.RoamBackupLogical", "endRecover", null);
        f381521e.clear();
        f381522f.clear();
        f381523g.clear();
        f381524h.clear();
        f381525i.clear();
        r4 mmkv = f381519c;
        o.f(mmkv, "mmkv");
        mmkv.d();
        new CleanWxFileIndexEvent().e();
        new BackupResetAccUinEvent().e();
        ig1.c cVarD = ig1.f.f().d();
        cVarD.f269887b.post(new ig1.a(cVarD));
        ((u1) ((i3) j1.s(i3.class))).Ka().Hb();
        new ShouldRescanMessagesEvent().e();
        n nVar = (n) ((xe3.e) n0.c(xe3.e.class));
        nVar.getClass();
        ((u1) ((i3) j1.s(i3.class))).Ka().s0(nVar.C, null);
        u uVarGa = com.tencent.mm.plugin.wear.model.g.ga();
        uVarGa.getClass();
        ((k8) n8.b().v()).s0(uVarGa.f171428l, null);
        new ShouldRescanMessagesEvent().e();
        m2.j("MicroMsg.RoamBackupLogical", "endRecover done", null);
        ((t0) t0.f344539d).j(e.f381513d, 3600000L);
    }

    public final void e(String str) {
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.RoamBackupLogical", "fillPayMsgKey, talker is null", null);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f381524h;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorAa = ((k8) ig1.f.f().e().g()).aa(str);
        if (cursorAa == null) {
            return;
        }
        while (cursorAa.moveToNext()) {
            Pair pairQ = com.tencent.mm.pluginsdk.model.app.t0.q(cursorAa.getString(0));
            Integer num = (Integer) pairQ.first;
            String str2 = (String) pairQ.second;
            if (str2 != null) {
                if (str2.length() > 0) {
                    arrayList.add(new l(num, str2));
                }
            }
        }
        cursorAa.close();
        concurrentHashMap.put(str, arrayList);
    }

    public final l f(String convId, ArrayList arrayList, ArrayList mediaIdList, ArrayList mediaTypeList) {
        long j16;
        ArrayList svrIdList = arrayList;
        o.g(convId, "convId");
        o.g(svrIdList, "svrIdList");
        o.g(mediaIdList, "mediaIdList");
        o.g(mediaTypeList, "mediaTypeList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        if (!b(convId)) {
            return new l(0L, arrayList2);
        }
        e0 e0VarG = ig1.f.f().e().g();
        int size = mediaIdList.size();
        int i16 = 0;
        long j17 = 0;
        i8 i8VarH2 = null;
        while (i16 < size) {
            Object obj = svrIdList.get(i16);
            o.f(obj, "get(...)");
            int i17 = size;
            long jLongValue = ((Number) obj).longValue();
            Object obj2 = mediaIdList.get(i16);
            o.f(obj2, "get(...)");
            String str = (String) obj2;
            Object obj3 = mediaTypeList.get(i16);
            o.f(obj3, "get(...)");
            int iIntValue = ((Number) obj3).intValue();
            if (i8VarH2 == null || jLongValue != i8VarH2.P0()) {
                i8VarH2 = ((k8) e0VarG).H2(convId, jLongValue);
            }
            wg1.b bVarA = d.f381511a.a(i8VarH2.getType());
            if (bVarA != null) {
                long jG = bVarA.g(i8VarH2, str, iIntValue);
                j16 = 0;
                if (jG > 0) {
                    j17 += jG;
                    arrayList2.add(str);
                }
            } else {
                j16 = 0;
            }
            i16++;
            svrIdList = arrayList;
            size = i17;
        }
        m2.j("MicroMsg.RoamBackupLogical", "ConversationId = " + convId + ", filteredSize = " + j17 + ", filteredMediaIdList.size = " + arrayList2.size() + ", duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return new l(Long.valueOf(j17), arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.storage.i8 g(java.lang.String r8, gf5.d0 r9, gf5.c0 r10, oh5.l r11, vg1.c r12) {
        /*
            r7 = this;
            java.lang.String r0 = vg1.g.f381520d
            r1 = 2
            if (r0 != 0) goto L15
            nt0.e r0 = nt0.n8.b()
            com.tencent.mm.storage.r2 r0 = r0.q()
            java.lang.String r2 = ""
            java.lang.String r0 = r0.u(r1, r2)
            vg1.g.f381520d = r0
        L15:
            java.lang.String r0 = vg1.g.f381520d
            java.lang.String r2 = r9.f239125e
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)
            if (r0 != 0) goto L40
            ig1.f r0 = ig1.f.f()
            ig1.d r0 = r0.e()
            int r2 = r0.f269902o
            if (r2 == 0) goto L3a
            s53.j0 r0 = r0.f269894g
            java.lang.String r2 = r9.f239125e
            com.tencent.mm.storage.h9 r0 = (com.tencent.mm.storage.h9) r0
            boolean r0 = r0.s0(r2)
            if (r0 == 0) goto L38
            goto L40
        L38:
            r0 = 0
            goto L41
        L3a:
            nt0.c r8 = new nt0.c
            r8.<init>()
            throw r8
        L40:
            r0 = 1
        L41:
            com.tencent.mm.storage.i8 r2 = new com.tencent.mm.storage.i8
            r2.<init>()
            int r3 = r9.f239124d
            r2.setType(r3)
            long r3 = r9.f239128h
            r2.h1(r3)
            java.lang.String r3 = r9.f239129i
            r2.r3(r3)
            long r3 = r9.f239130m
            r2.v1(r3)
            long r3 = r9.f239131n
            r2.u1(r3)
            r2.G1(r8)
            long r3 = r2.getCreateTime()
            java.lang.Object r8 = r11.f319907d
            com.tencent.mm.pointers.PLong r8 = (com.tencent.mm.pointers.PLong) r8
            long r5 = r8.value
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.Object r11 = r11.f319908e
            if (r3 != 0) goto L83
            com.tencent.mm.pointers.PLong r11 = (com.tencent.mm.pointers.PLong) r11
            long r3 = r11.value
            r5 = 1
            long r3 = r3 + r5
            r2.h1(r3)
            long r3 = r2.getCreateTime()
            r11.value = r3
            goto L91
        L83:
            long r3 = r2.getCreateTime()
            r8.value = r3
            com.tencent.mm.pointers.PLong r11 = (com.tencent.mm.pointers.PLong) r11
            long r3 = r2.getCreateTime()
            r11.value = r3
        L91:
            r2.p1(r0)
            if (r0 == 0) goto L97
            goto L98
        L97:
            r1 = 4
        L98:
            r2.C1(r1)
            vg1.d r8 = vg1.d.f381511a
            int r11 = r9.f239124d
            wg1.b r8 = r8.a(r11)
            r11 = 0
            if (r8 == 0) goto Laf
            boolean r8 = r8.b(r2, r9, r10, r12)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto Lb0
        Laf:
            r8 = r11
        Lb0:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto Lb9
            goto Lba
        Lb9:
            r2 = r11
        Lba:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vg1.g.g(java.lang.String, gf5.d0, gf5.c0, oh5.l, vg1.c):com.tencent.mm.storage.i8");
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.storage.i8 r26, vg1.a r27, boolean r28, di5.p r29) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vg1.g.h(com.tencent.mm.storage.i8, vg1.a, boolean, di5.p):void");
    }

    public final void i(String str) {
        d3 d3VarN = ((o3) n8.b().r()).n(str, true);
        if ((d3VarN == null || ((int) d3VarN.f61774x2) == 0) && !x8.K0(str)) {
            ig1.c cVarD = ig1.f.f().d();
            cVarD.f269886a.add(new ig1.b(cVarD, 2, str));
            boolean z16 = ((o3) ig1.f.f().e().c()).i0(new d3(str)) > 0;
            m2.j("MicroMsg.RoamBackupLogical", "insert contact " + str + ", res:" + z16, null);
            if (z16) {
                return;
            }
            q qVar = r.f444589a;
            r.a(zf1.n.f444571p, p.f444580e, "InsertContactFail: talker=" + str);
        }
    }

    public final void j(long j16, String fullPath) {
        o.g(fullPath, "fullPath");
        f381519c.A(String.valueOf(j16), fullPath);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:577:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0a6f  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0a67 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(java.lang.String r67, gf5.f0 r68, long r69, kotlin.coroutines.Continuation r71) {
        /*
            Method dump skipped, instructions count: 2944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vg1.g.k(java.lang.String, gf5.f0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void l() {
        f381521e.clear();
        f381522f.clear();
        f381523g.clear();
        f381524h.clear();
        f381525i.clear();
        ig1.f.f().c();
        vs4.c.f385908d = true;
        ((x) n8.f()).j(true);
        n nVar = (n) ((xe3.e) n0.c(xe3.e.class));
        nVar.getClass();
        ((u1) ((i3) j1.s(i3.class))).Ka().cb(nVar.C);
        u uVarGa = com.tencent.mm.plugin.wear.model.g.ga();
        uVarGa.getClass();
        ((k8) n8.b().v()).cb(uVarGa.f171428l);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vg1.g.m(java.lang.String):void");
    }
}

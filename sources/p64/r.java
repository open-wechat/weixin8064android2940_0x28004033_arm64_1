package p64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class r {

    /* renamed from: a */
    public static final r f325408a = new r();

    /* renamed from: b */
    public static final String f325409b;

    /* renamed from: c */
    public static final oh5.g f325410c;

    /* renamed from: d */
    public static e64.v f325411d;

    /* renamed from: e */
    public static final oh5.g f325412e;

    /* renamed from: f */
    public static final oh5.g f325413f;

    static {
        StringBuilder sb6 = new StringBuilder();
        String strA = tf1.a.a();
        kotlin.jvm.internal.o.f(strA, "username(...)");
        byte[] bytes = strA.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("RecentStatusInfoStorage");
        f325409b = sb6.toString();
        f325410c = oh5.h.a(q.f325402d);
        f325412e = oh5.h.a(p.f325396d);
        f325413f = oh5.h.a(o.f325392d);
    }

    public final boolean a(t54.k recentStatusInfo) {
        kotlin.jvm.internal.o.g(recentStatusInfo, "recentStatusInfo");
        e64.v vVarB = b();
        LinkedList info_list = vVarB.f219357d;
        kotlin.jvm.internal.o.f(info_list, "info_list");
        Iterator it = info_list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = recentStatusInfo.f361645d;
            if (!zHasNext) {
                m2.e("MicroMsg.TextStatus.RecentStatusInfoStorage", "deleteShareInfo: " + str + " is fail", null);
                return false;
            }
            e64.u uVar = (e64.u) it.next();
            if (kotlin.jvm.internal.o.b(uVar.f219350d, str)) {
                if (kotlin.jvm.internal.o.b(recentStatusInfo.f361646e, uVar.f219352f)) {
                    info_list.remove(uVar);
                    Object value = ((oh5.n) f325410c).getValue();
                    kotlin.jvm.internal.o.f(value, "getValue(...)");
                    ((r4) value).D("MMKV_KEY_RECENT_STATUS_INFO_LIST", vVarB.toByteArray());
                    f325411d = vVarB;
                    m2.j("MicroMsg.TextStatus.RecentStatusInfoStorage", "deleteShareInfo: " + str + ' ', null);
                    return true;
                }
            }
        }
    }

    public final e64.v b() {
        e64.v vVar = f325411d;
        if (vVar != null) {
            return vVar;
        }
        e64.v vVar2 = new e64.v();
        Object value = ((oh5.n) f325410c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        byte[] bArrJ = ((r4) value).j("MMKV_KEY_RECENT_STATUS_INFO_LIST");
        if (bArrJ != null) {
            vVar2.parseFrom(bArrJ);
        }
        f325411d = vVar2;
        return vVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List c() {
        /*
            r9 = this;
            e64.v r0 = r9.b()
            java.util.LinkedList r0 = r0.f219357d
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.o.f(r0, r2)
        L15:
            boolean r2 = r0.hasNext()
            r3 = 0
            if (r2 == 0) goto L9c
            int r2 = r1.size()
            r4 = 6
            if (r2 >= r4) goto L9c
            java.lang.Object r2 = r0.next()
            e64.u r2 = (e64.u) r2
            kotlin.jvm.internal.o.d(r2)
            p64.f r4 = p64.i.a()
            java.lang.String r5 = r2.f219350d
            e64.o1 r4 = r4.j(r5)
            long r5 = r2.f219351e
            long r7 = nt0.kc.c()
            long r7 = r7 - r5
            r5 = 1209600000(0x48190800, double:5.97621805E-315)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r5 >= 0) goto L48
            r5 = r6
            goto L49
        L48:
            r5 = r7
        L49:
            if (r5 == 0) goto L86
            oh5.g r5 = p64.r.f325412e
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            e64.p1 r5 = (e64.p1) r5
            java.lang.String r8 = r2.f219350d
            boolean r5 = p64.g0.i(r5, r8)
            if (r5 != 0) goto L6f
            oh5.g r5 = p64.r.f325413f
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            e64.p1 r5 = (e64.p1) r5
            java.lang.String r8 = r2.f219350d
            boolean r5 = p64.g0.i(r5, r8)
            if (r5 == 0) goto L86
        L6f:
            if (r4 == 0) goto L82
            e64.g0 r4 = p64.g0.e(r4, r6)
            if (r4 == 0) goto L79
            java.lang.String r3 = r4.f219095m
        L79:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            r3 = r3 ^ r6
            if (r3 != r6) goto L82
            r3 = r6
            goto L83
        L82:
            r3 = r7
        L83:
            if (r3 == 0) goto L86
            goto L87
        L86:
            r6 = r7
        L87:
            if (r6 == 0) goto L15
            t54.k r3 = new t54.k
            java.lang.String r4 = r2.f219350d
            java.lang.String r5 = "iconId"
            kotlin.jvm.internal.o.f(r4, r5)
            java.lang.String r2 = r2.f219352f
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L15
        L9c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "[queryLimit] userNameList size="
            r0.<init>(r2)
            int r2 = r1.size()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.TextStatus.RecentStatusInfoStorage"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "[query] list size="
            r0.<init>(r4)
            int r4 = r1.size()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.r.c():java.util.List");
    }
}

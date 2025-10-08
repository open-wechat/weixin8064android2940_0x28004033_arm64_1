package bz4;

import com.tencent.mm.autogen.mmdata.rpt.SessionMsgSearchActionLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b */
    public static String f18830b = "";

    /* renamed from: c */
    public static String f18831c = "";

    /* renamed from: d */
    public static String f18832d = "";

    /* renamed from: e */
    public static int f18833e = 0;

    /* renamed from: f */
    public static String f18834f = "";

    /* renamed from: g */
    public static int f18835g = 1;

    /* renamed from: h */
    public static long f18836h;

    /* renamed from: i */
    public static long f18837i;

    /* renamed from: k */
    public static long f18839k;

    /* renamed from: l */
    public static boolean f18840l;

    /* renamed from: m */
    public static boolean f18841m;

    /* renamed from: n */
    public static int f18842n;

    /* renamed from: a */
    public static final a f18829a = new a();

    /* renamed from: j */
    public static final HashSet f18838j = new HashSet();

    public static /* synthetic */ void d(a aVar, int i16, int i17, int i18, int i19, Object obj) {
        if ((i19 & 2) != 0) {
            i17 = 0;
        }
        if ((i19 & 4) != 0) {
            i18 = 0;
        }
        aVar.c(i16, i17, i18);
    }

    public final SessionMsgSearchActionLogStruct a() {
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStruct = new SessionMsgSearchActionLogStruct();
        sessionMsgSearchActionLogStruct.f57366d = sessionMsgSearchActionLogStruct.b("sessionid", f18830b, true);
        sessionMsgSearchActionLogStruct.f57367e = sessionMsgSearchActionLogStruct.b("searchsessionid", f18831c, true);
        sessionMsgSearchActionLogStruct.f57369g = f18833e;
        return sessionMsgSearchActionLogStruct;
    }

    public final void b(int i16) {
        m2.j("MicroMsg.FTSMultiReporter", "reportFTSLongClickAction >> " + i16 + ", " + f18833e + ", " + f18830b, null);
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStructA = a();
        sessionMsgSearchActionLogStructA.f57368f = (long) i16;
        sessionMsgSearchActionLogStructA.k();
    }

    public final void c(int i16, int i17, int i18) {
        m2.j("MicroMsg.FTSMultiReporter", "reportItemClick >> " + i16 + ", " + f18833e + ", " + f18835g, null);
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStructA = a();
        sessionMsgSearchActionLogStructA.f57368f = 5L;
        sessionMsgSearchActionLogStructA.f57370h = (long) i16;
        int i19 = f18833e;
        if (i19 == 1) {
            sessionMsgSearchActionLogStructA.f57373k = f18835g;
        }
        if (i19 == 0) {
            m2.j("MicroMsg.FTSMultiReporter", "reportItemClick currentTab is 0 to report position>> " + i17 + ", " + i18, null);
            sessionMsgSearchActionLogStructA.f57381s = (long) i17;
            sessionMsgSearchActionLogStructA.f57382t = (long) i18;
        }
        sessionMsgSearchActionLogStructA.k();
    }

    public final void e(int i16) {
        m2.j("MicroMsg.FTSMultiReporter", "reportNormalAction >> action: " + i16, null);
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStructA = a();
        sessionMsgSearchActionLogStructA.f57368f = (long) i16;
        if (i16 == 1) {
            sessionMsgSearchActionLogStructA.f57377o = sessionMsgSearchActionLogStructA.b(d4.COL_USERNAME, f18832d, true);
        } else if (i16 == 6) {
            sessionMsgSearchActionLogStructA.f57373k = f18835g;
        }
        sessionMsgSearchActionLogStructA.k();
    }

    public final void f(int i16, int i17, int i18) {
        m2.j("MicroMsg.FTSMultiReporter", "reportResultExpose >> " + i16 + ", " + i17 + ", " + f18840l + ", " + f18833e + ", " + f18831c + ", " + f18836h + ", " + f18837i + ", " + i18, null);
        HashSet hashSet = f18838j;
        if (hashSet.contains(Integer.valueOf(f18833e))) {
            m2.j("MicroMsg.FTSMultiReporter", f18833e + " is report in " + f18831c, null);
            return;
        }
        if (f18837i == 0 && f18836h != 0) {
            m2.j("MicroMsg.FTSMultiReporter", "firstShowSearchCost is 0", null);
            f18837i = System.currentTimeMillis() - f18836h;
        }
        hashSet.add(Integer.valueOf(f18833e));
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStructA = a();
        sessionMsgSearchActionLogStructA.f57368f = 7L;
        boolean z16 = f18840l;
        sessionMsgSearchActionLogStructA.f57374l = (z16 || f18841m) ? 1L : 2L;
        sessionMsgSearchActionLogStructA.f57375m = (z16 || f18841m) ? 1L : 2L;
        sessionMsgSearchActionLogStructA.f57376n = i16;
        sessionMsgSearchActionLogStructA.f57379q = i17;
        sessionMsgSearchActionLogStructA.f57372j = f18837i;
        sessionMsgSearchActionLogStructA.f57371i = sessionMsgSearchActionLogStructA.b("query", f18834f, true);
        sessionMsgSearchActionLogStructA.f57380r = i18;
        sessionMsgSearchActionLogStructA.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(int r14) {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "reportSearchResult >> "
            r0.<init>(r1)
            java.lang.String r1 = bz4.a.f18831c
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            long r2 = bz4.a.f18836h
            r0.append(r2)
            r0.append(r1)
            long r2 = bz4.a.f18839k
            r0.append(r2)
            r0.append(r1)
            r0.append(r14)
            r0.append(r1)
            int r2 = bz4.a.f18842n
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.FTSMultiReporter"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            java.lang.String r0 = bz4.a.f18831c
            int r0 = r0.length()
            r4 = 0
            r5 = 1
            if (r0 <= 0) goto L42
            r0 = r5
            goto L43
        L42:
            r0 = r4
        L43:
            if (r0 == 0) goto Lcb
            long r6 = bz4.a.f18839k
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 != 0) goto L60
            boolean r0 = bz4.a.f18840l
            if (r0 != 0) goto L60
            int r0 = bz4.a.f18842n
            if (r0 != r5) goto L60
            java.lang.String r0 = "reportSearchResult >> imageQueryDoneTimeStamp is 0"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            long r6 = java.lang.System.currentTimeMillis()
            bz4.a.f18839k = r6
        L60:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "need to report result "
            r0.<init>(r6)
            long r6 = bz4.a.f18839k
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            com.tencent.mm.autogen.mmdata.rpt.SessionMsgSearchActionLogStruct r0 = r13.a()
            r6 = 8
            r0.f57368f = r6
            boolean r6 = bz4.a.f18840l
            if (r6 != 0) goto L92
            long r6 = bz4.a.f18836h
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 == 0) goto L92
            long r10 = bz4.a.f18839k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 < 0) goto L92
            int r12 = bz4.a.f18842n
            if (r12 == r5) goto L90
            goto L92
        L90:
            long r10 = r10 - r6
            goto L93
        L92:
            r10 = r8
        L93:
            r0.f57378p = r10
            long r6 = (long) r14
            r0.f57379q = r6
            r0.k()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "resetSearchData >> "
            r14.<init>(r0)
            java.lang.String r0 = bz4.a.f18831c
            r14.append(r0)
            r14.append(r1)
            long r0 = bz4.a.f18836h
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r14, r3)
            java.lang.String r14 = ""
            bz4.a.f18831c = r14
            bz4.a.f18834f = r14
            bz4.a.f18835g = r5
            bz4.a.f18836h = r8
            bz4.a.f18837i = r8
            java.util.HashSet r14 = bz4.a.f18838j
            r14.clear()
            bz4.a.f18839k = r8
            bz4.a.f18842n = r4
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bz4.a.g(int):void");
    }

    public final void h(int i16, int i17) {
        m2.j("MicroMsg.FTSMultiReporter", "reportVerticalSearch " + i16 + ", " + i17, null);
        SessionMsgSearchActionLogStruct sessionMsgSearchActionLogStruct = new SessionMsgSearchActionLogStruct();
        sessionMsgSearchActionLogStruct.f57368f = (long) i16;
        sessionMsgSearchActionLogStruct.f57366d = sessionMsgSearchActionLogStruct.b("sessionid", f18830b, true);
        sessionMsgSearchActionLogStruct.f57383u = (long) i17;
        sessionMsgSearchActionLogStruct.k();
    }

    public final void i() {
        m2.j("MicroMsg.FTSMultiReporter", "setFirstToShowCost >> " + f18831c + ", " + f18836h, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = f18836h;
        long j17 = 0;
        if (j16 != 0 && jCurrentTimeMillis > j16) {
            j17 = jCurrentTimeMillis - j16;
        }
        f18837i = j17;
        m2.j("MicroMsg.FTSMultiReporter", "setFirstToShowCost after >> " + f18837i, null);
    }
}

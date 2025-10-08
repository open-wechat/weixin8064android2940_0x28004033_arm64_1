package com.tencent.mm.storage;

import android.net.Uri;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import wq4.aa5;
import wq4.ba5;
import wq4.ca5;
import wq4.dm;
import wq4.oa5;
import wq4.pa5;
import wq4.yq3;

/* loaded from: classes12.dex */
public final class j0 {
    public static int A = 0;

    /* renamed from: b */
    public static long f183493b = 0;

    /* renamed from: c */
    public static long f183494c = 0;

    /* renamed from: d */
    public static int f183495d = 0;

    /* renamed from: e */
    public static String f183496e = "";

    /* renamed from: f */
    public static String f183497f = null;

    /* renamed from: g */
    public static String f183498g = "";

    /* renamed from: h */
    public static aa5 f183499h = null;

    /* renamed from: i */
    public static pa5 f183500i = null;

    /* renamed from: j */
    public static String f183501j = "";

    /* renamed from: k */
    public static String f183502k = "";

    /* renamed from: m */
    public static volatile boolean f183504m;

    /* renamed from: n */
    public static final com.tencent.mm.sdk.platformtools.r4 f183505n;

    /* renamed from: o */
    public static long f183506o;

    /* renamed from: p */
    public static boolean f183507p;

    /* renamed from: q */
    public static long f183508q;

    /* renamed from: r */
    public static long f183509r;

    /* renamed from: s */
    public static long f183510s;

    /* renamed from: t */
    public static boolean f183511t;

    /* renamed from: u */
    public static String f183512u;

    /* renamed from: v */
    public static int f183513v;

    /* renamed from: w */
    public static int f183514w;

    /* renamed from: x */
    public static int f183515x;

    /* renamed from: y */
    public static long f183516y;

    /* renamed from: z */
    public static int f183517z;

    /* renamed from: a */
    public static final j0 f183492a = new j0();

    /* renamed from: l */
    public static final ConcurrentLinkedQueue f183503l = new ConcurrentLinkedQueue();

    static {
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("brandService");
        f183505n = r4VarM;
        f183506o = r4VarM.p("lastBoxExposeReaTimeReportTime", System.currentTimeMillis());
        f183508q = -1L;
        f183509r = -1L;
        f183510s = -1L;
        f183515x = -1;
        f183516y = -1L;
        f183517z = -1;
        A = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(com.tencent.mm.storage.j0 r4, boolean r5, com.tencent.mm.storage.y r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.tencent.mm.storage.z
            if (r0 == 0) goto L16
            r0 = r7
            com.tencent.mm.storage.z r0 = (com.tencent.mm.storage.z) r0
            int r1 = r0.f184806h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f184806h = r1
            goto L1b
        L16:
            com.tencent.mm.storage.z r0 = new com.tencent.mm.storage.z
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.f184804f
            uh5.a r7 = uh5.a.f373049d
            int r1 = r0.f184806h
            r2 = 1
            if (r1 == 0) goto L3c
            if (r1 != r2) goto L34
            java.lang.Object r5 = r0.f184803e
            wq4.pa5 r5 = (wq4.pa5) r5
            java.lang.Object r6 = r0.f184802d
            wq4.pa5 r6 = (wq4.pa5) r6
            kotlin.ResultKt.throwOnFailure(r4)
            r7 = r6
            goto Lb4
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r4)
            wq4.pa5 r4 = new wq4.pa5
            r4.<init>()
            com.tencent.mm.storage.y r1 = com.tencent.mm.storage.y.f183902e
            if (r6 != r1) goto L4c
            r5 = 6
            r4.f407235e = r5
            goto L9c
        L4c:
            com.tencent.mm.storage.y r1 = com.tencent.mm.storage.y.f183903f
            if (r6 != r1) goto L54
            r5 = 3
            r4.f407235e = r5
            goto L9c
        L54:
            com.tencent.mm.storage.y r1 = com.tencent.mm.storage.y.f183904g
            if (r6 != r1) goto L5c
            r5 = 7
            r4.f407235e = r5
            goto L9c
        L5c:
            if (r5 == 0) goto L61
            java.lang.String r5 = com.tencent.mm.storage.j0.f183502k
            goto L63
        L61:
            java.lang.String r5 = com.tencent.mm.storage.j0.f183501j
        L63:
            java.lang.String r6 = "BizFlutterTLFlutterViewActivity"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L6f
            r6 = 5
            r4.f407235e = r6
            goto L9a
        L6f:
            java.lang.String r6 = "MvvmAddressUIFragment"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L98
            java.lang.String r6 = "FindMoreFriendsUI"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L98
            java.lang.String r6 = "MoreTabUI"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L88
            goto L98
        L88:
            java.lang.String r6 = "ChattingUIFragment"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L94
            r6 = 2
            r4.f407235e = r6
            goto L9a
        L94:
            r6 = 4
            r4.f407235e = r6
            goto L9a
        L98:
            r4.f407235e = r2
        L9a:
            r4.f407237g = r5
        L9c:
            long r5 = java.lang.System.currentTimeMillis()
            r4.f407236f = r5
            com.tencent.mm.storage.s8 r5 = com.tencent.mm.storage.t8.f183803a
            r0.f184802d = r4
            r0.f184803e = r4
            r0.f184806h = r2
            java.lang.Object r5 = r5.c(r0)
            if (r5 != r7) goto Lb1
            goto Lb8
        Lb1:
            r7 = r4
            r4 = r5
            r5 = r7
        Lb4:
            wq4.lk r4 = (wq4.lk) r4
            r5.f407234d = r4
        Lb8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.j0.e(com.tencent.mm.storage.j0, boolean, com.tencent.mm.storage.y, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void f(j0 j0Var, x xVar, long j16) {
        j0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((xVar == x.f183876e || xVar == x.f183879h) && Math.abs(jCurrentTimeMillis - f183506o) < 300000) {
            return;
        }
        f183506o = jCurrentTimeMillis;
        f183505n.y("lastBoxExposeReaTimeReportTime", jCurrentTimeMillis);
        x xVar2 = x.f183877f;
        ConcurrentLinkedQueue concurrentLinkedQueue = f183503l;
        if (xVar == xVar2) {
            aa5 aa5Var = f183499h;
            if (aa5Var != null) {
                if (concurrentLinkedQueue.isEmpty()) {
                    concurrentLinkedQueue.add(aa5Var);
                }
                aa5Var.f394569f = xVar.f183881d;
            }
        } else if (xVar == x.f183878g) {
            aa5 aa5Var2 = new aa5();
            aa5 aa5Var3 = f183499h;
            if (aa5Var3 != null) {
                aa5Var2.parseFrom(aa5Var3.toByteArray());
            }
            aa5Var2.f394569f = xVar.f183881d;
            dm dmVar = new dm();
            dmVar.f397426g = (int) j16;
            aa5Var2.f394567d = dmVar;
            concurrentLinkedQueue.add(aa5Var2);
        }
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ba5 ba5Var = new ba5();
        ba5Var.f395396d.addAll(concurrentLinkedQueue);
        lVar.f66574a = ba5Var;
        lVar.f66575b = new ca5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/reddot_report";
        lVar.f66577d = 5171;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "realtimeReport accType = " + xVar.f183881d + ", size = " + concurrentLinkedQueue.size(), null);
        concurrentLinkedQueue.clear();
        com.tencent.mm.modelbase.c3.d(oVarA, b0.f183243d, false);
    }

    public final String a(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "lstExpTime_" + str + '}';
    }

    public final String b(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "minExpIndex_" + str + '}';
    }

    public final String c(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "totalExpCount_" + str + '}';
    }

    public final String d(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "totalExpTime_" + str + '}';
    }

    public final aa5 g(com.tencent.wechat.mm.biz.v0 v0Var, String str, int i16, x xVar) {
        boolean zJ;
        ((rj1.j) ((sj1.s) bv4.n0.c(sj1.s.class))).getClass();
        oh5.l lVar = cv.f0.f206212c;
        aa5 aa5Var = new aa5();
        yq3 yq3Var = new yq3();
        yq3Var.f415423h = v0Var.f203572r;
        ((av.m) ((yt.y2) bv4.n0.c(yt.y2.class))).getClass();
        if (!cv.w0.f206343a.j()) {
            zJ = false;
        } else if (cv.a3.f206172d) {
            zJ = com.tencent.wechat.mm.biz.c0.f203086b.j();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBizMsgBridge", "getResortBandwidthOptSwitch hasInit=" + cv.a3.f206172d, null);
            zJ = false;
        }
        yq3Var.f415425m = zJ ? v0Var.A.i() : v0Var.f203573s;
        bu0.k kVar = bu0.k.f17874g;
        j0 j0Var = f183492a;
        yq3Var.f415429q = kVar.o(j0Var.c(str), 0);
        yq3Var.f415430r = kVar.o(j0Var.d(str), 0);
        aa5Var.f394568e = yq3Var;
        dm dmVar = new dm();
        dmVar.f397427h = (String) lVar.f319907d;
        Object obj = lVar.f319908e;
        kotlin.jvm.internal.o.f(obj, "<get-second>(...)");
        dmVar.f397428i = ((Number) obj).intValue();
        dmVar.f397423d = System.currentTimeMillis();
        dmVar.f397424e = i16;
        dmVar.f397425f = f183514w == 1;
        dmVar.f397429m = d2.m();
        dmVar.f397430n = new oa5();
        dmVar.f397431o = kc.c();
        aa5Var.f394567d = dmVar;
        aa5Var.f394569f = xVar.f183881d;
        return aa5Var;
    }

    public final com.tencent.wechat.mm.biz.v0 h(long j16) {
        boolean z16;
        if (!rg0.j1.a() || !((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).sa()) {
            return null;
        }
        ((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).getClass();
        synchronized (cv.a3.f206169a) {
            z16 = cv.a3.f206172d;
        }
        if (z16) {
            return com.tencent.wechat.mm.biz.c0.f203086b.i(j16);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.storage.a9 i(com.tencent.mm.storage.y0 r17) {
        /*
            r16 = this;
            java.lang.String r0 = "info"
            r1 = r17
            kotlin.jvm.internal.o.g(r1, r0)
            wq4.m66 r0 = r17.D0()
            r1 = 0
            r3 = 0
            java.lang.String r4 = ""
            if (r0 == 0) goto L83
            int r5 = r0.f404708m
            java.lang.String r6 = r0.f404714s
            r7 = 101(0x65, float:1.42E-43)
            if (r5 == r7) goto L35
            r7 = 102(0x66, float:1.43E-43)
            if (r5 == r7) goto L35
            r7 = 103(0x67, float:1.44E-43)
            if (r5 == r7) goto L35
            r7 = 104(0x68, float:1.46E-43)
            if (r5 == r7) goto L35
            r7 = 105(0x69, float:1.47E-43)
            if (r5 == r7) goto L35
            r7 = 106(0x6a, float:1.49E-43)
            if (r5 == r7) goto L35
            r7 = 107(0x6b, float:1.5E-43)
            if (r5 != r7) goto L33
            goto L35
        L33:
            r7 = r3
            goto L36
        L35:
            r7 = 1
        L36:
            if (r7 == 0) goto L7b
            wq4.mj0 r0 = r0.f404710o
            if (r0 == 0) goto L7b
            java.util.LinkedList r0 = r0.f404928g
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.L0(r0)
            if (r7 == 0) goto L45
            goto L7b
        L45:
            java.lang.Object r0 = r0.get(r3)
            wq4.jk r0 = (wq4.jk) r0
            java.lang.String r7 = r0.f402465e
            java.util.LinkedList r0 = r0.f402471n
            java.lang.Object r0 = r0.get(r3)
            wq4.ik r0 = (wq4.ik) r0
            if (r0 == 0) goto L7c
            java.lang.String r4 = r0.A
            java.lang.String r0 = r0.f401658g
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r8 != 0) goto L7c
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r8 = "mid"
            java.lang.String r8 = r0.getQueryParameter(r8)
            long r1 = com.tencent.mm.sdk.platformtools.x8.U(r8, r1)
            java.lang.String r8 = "idx"
            java.lang.String r0 = r0.getQueryParameter(r8)
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r3)
            r3 = r0
            goto L7c
        L7b:
            r7 = r4
        L7c:
            r9 = r1
            r11 = r3
            r13 = r4
            r12 = r5
            r14 = r6
            r15 = r7
            goto L89
        L83:
            r9 = r1
            r11 = r3
            r12 = r11
            r13 = r4
            r14 = r13
            r15 = r14
        L89:
            com.tencent.mm.storage.a9 r0 = new com.tencent.mm.storage.a9
            r8 = r0
            r8.<init>(r9, r11, r12, r13, r14, r15)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.j0.i(com.tencent.mm.storage.y0):com.tencent.mm.storage.a9");
    }

    public final a9 j(com.tencent.wechat.mm.biz.v0 info) {
        long j16;
        int i16;
        int i17;
        String str;
        String str2;
        String str3;
        String str4;
        com.tencent.wechat.mm.biz.p1 p1Var;
        com.tencent.wechat.mm.biz.q1 q1Var;
        kotlin.jvm.internal.o.g(info, "info");
        long jU = 0;
        int iO = 0;
        String str5 = "";
        if (xi1.n.e(info)) {
            com.tencent.wechat.mm.biz.t1 t1VarA = xi1.n.a(info);
            String str6 = t1VarA != null ? t1VarA.f203508s : null;
            com.tencent.wechat.mm.biz.t1 t1VarA2 = xi1.n.a(info);
            str2 = str6;
            j16 = 0;
            i16 = 0;
            i17 = 0;
            str3 = "";
            str = t1VarA2 != null ? t1VarA2.f203513x : null;
        } else {
            com.tencent.wechat.mm.biz.o1 o1VarC = xi1.n.c(info);
            if (o1VarC != null) {
                int i18 = o1VarC.f203353i;
                String str7 = o1VarC.f203364w;
                if (i18 != 104 || o1VarC.f203365x.f203115e.size() <= 0) {
                    LinkedList linkedList = o1VarC.f203349e;
                    if ((linkedList == null || linkedList.isEmpty()) || linkedList == null || (p1Var = (com.tencent.wechat.mm.biz.p1) linkedList.get(0)) == null) {
                        str4 = "";
                    } else {
                        str4 = p1Var.f203381d;
                        LinkedList linkedList2 = p1Var.f203389o;
                        if (linkedList2.size() > 0 && (q1Var = (com.tencent.wechat.mm.biz.q1) linkedList2.get(0)) != null) {
                            str5 = q1Var.C;
                            String str8 = q1Var.f203421f;
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
                                Uri uri = Uri.parse(str8);
                                jU = com.tencent.mm.sdk.platformtools.x8.U(uri.getQueryParameter("mid"), 0L);
                                iO = com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("idx"), 0);
                            }
                        }
                    }
                } else {
                    str4 = "";
                    str5 = ((com.tencent.wechat.mm.biz.u2) o1VarC.f203365x.f203115e.get(0)).U;
                }
                i17 = i18;
                j16 = jU;
                i16 = iO;
                str = str5;
                str2 = str7;
                str3 = str4;
            } else {
                j16 = 0;
                i16 = 0;
                i17 = 0;
                str = "";
                str2 = str;
                str3 = str2;
            }
        }
        return new a9(j16, i16, i17, str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(java.lang.String r22, int r23, int r24, long r25, com.tencent.mm.storage.y r27) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.j0.k(java.lang.String, int, int, long, com.tencent.mm.storage.y):void");
    }

    public final void l(x actType) {
        kotlin.jvm.internal.o.g(actType, "actType");
        if (m1.f183617a.b()) {
            ((rd5.t0) rd5.t0.f344539d).h(new c0(actType), "MicroMsg.BizMainCellExposeHelper");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025b A[Catch: all -> 0x039a, TryCatch #0 {all -> 0x039a, blocks: (B:163:0x01fd, B:166:0x0209, B:169:0x0217, B:195:0x0255, B:197:0x025b, B:199:0x0277, B:201:0x0287, B:203:0x02a4, B:214:0x02e9, B:204:0x02b1, B:206:0x02b9, B:207:0x02c8, B:209:0x02ce, B:172:0x0220, B:174:0x0226, B:176:0x022c, B:182:0x0238, B:188:0x0245), top: B:220:0x01fd }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02b1 A[Catch: all -> 0x039a, TryCatch #0 {all -> 0x039a, blocks: (B:163:0x01fd, B:166:0x0209, B:169:0x0217, B:195:0x0255, B:197:0x025b, B:199:0x0277, B:201:0x0287, B:203:0x02a4, B:214:0x02e9, B:204:0x02b1, B:206:0x02b9, B:207:0x02c8, B:209:0x02ce, B:172:0x0220, B:174:0x0226, B:176:0x022c, B:182:0x0238, B:188:0x0245), top: B:220:0x01fd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(java.lang.String r38, int r39, com.tencent.mm.storage.p3 r40) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.j0.m(java.lang.String, int, com.tencent.mm.storage.p3):void");
    }

    public final void n(String str, int i16, int i17) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = f183512u;
        if (str2 == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18218, Integer.valueOf((int) (jCurrentTimeMillis / 1000)), str2, 0, 0, Integer.valueOf(i16), com.tencent.mm.sdk.platformtools.ba.a(str), Integer.valueOf(i17), 1, Long.valueOf(bu0.k.f17874g.q(a(str2), 0L)), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(d2.m()), 7, Integer.valueOf(f183514w), "", "", 0, 0, 0, "", "", "", com.tencent.mm.pluginsdk.model.z.f179182a.e(str2));
    }

    public final void o(String str, int i16, p3 p3Var, y reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        if (p3Var == null) {
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = reason;
        if (f183509r != f183510s && reason == y.f183901d) {
            h0Var.f292782d = y.f183904g;
        }
        int iG1 = p3Var.g1();
        long j16 = f183509r;
        f183510s = j16;
        ((rd5.t0) rd5.t0.f344539d).g(new f0(str, i16, p3Var, iG1, j16, h0Var));
    }

    public final void p(int i16, long j16, y yVar) {
        com.tencent.wechat.mm.biz.v0 v0VarH = h(j16);
        String strValueOf = String.valueOf(j16);
        if (v0VarH == null || v0VarH.f203561d != j16) {
            StringBuilder sb6 = new StringBuilder(" reportMainCellExposeEndForAff  info.localId != lastMsgId  info is null = ");
            sb6.append(v0VarH == null);
            sb6.append(' ');
            sb6.append(v0VarH != null ? v0VarH.f203561d : 0L);
            sb6.append(' ');
            sb6.append(f183509r);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizMainCellExposeHelper", sb6.toString(), null);
            return;
        }
        ((com.tencent.mm.ui.conversation.b2) ((yt.c3) bv4.n0.c(yt.c3.class))).getClass();
        boolean z16 = cv.w0.f206343a.i().n("reddot_expose_end_report", 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "reportMainCellExposeEndForAff reportAllCardType=" + z16, null);
        if (!xi1.n.h(v0VarH) && !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "reportMainCellExposeEndForAff no rec msg", null);
            return;
        }
        if (!m1.f183617a.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "reportMainCellExposeEndForAff no openRedDotSample", null);
            return;
        }
        aa5 aa5VarG = g(v0VarH, strValueOf, i16, x.f183879h);
        f183499h = aa5VarG;
        yq3 yq3Var = aa5VarG.f394568e;
        if (yq3Var != null) {
            yq3Var.f415424i = f183492a.j(v0VarH).f183238e;
        }
        aa5 aa5Var = f183499h;
        if (aa5Var != null) {
            f183503l.add(aa5Var);
        }
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new g0(yVar, null), 2, null);
    }

    public final void q(long j16, long j17) {
        String strValueOf = String.valueOf(j16);
        bu0.k kVar = bu0.k.f17874g;
        long jQ = kVar.q(a(strValueOf), 0L);
        if (jQ <= 0 || j17 - jQ <= 0) {
            return;
        }
        ((com.tencent.mm.sdk.platformtools.r4) kVar.i()).y(d(strValueOf), (kVar.q(d(strValueOf), 0L) + j17) - jQ);
    }
}

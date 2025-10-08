package jm2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.a02;
import wq4.al2;
import wq4.cy0;

/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: e */
    public static final d0 f281076e = new d0();

    /* renamed from: a */
    public final pj0.o f281077a = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finder_action_follow_post_quene"));

    /* renamed from: b */
    public final ConcurrentLinkedQueue f281078b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    public final ConcurrentHashMap f281079c = new ConcurrentHashMap();

    /* renamed from: d */
    public final Runnable f281080d = new c0(this);

    /* JADX WARN: Removed duplicated region for block: B:45:0x003c A[PHI: r10
  0x003c: PHI (r10v5 boolean) = (r10v4 boolean), (r10v6 boolean) binds: [B:40:0x002f, B:44:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(jm2.d0 r8, java.lang.String r9, boolean r10, boolean r11, int r12, java.lang.Object r13) {
        /*
            r13 = r12 & 2
            r0 = 0
            if (r13 == 0) goto L7
            r4 = r0
            goto L8
        L7:
            r4 = r10
        L8:
            r10 = r12 & 4
            if (r10 == 0) goto Le
            r5 = r0
            goto Lf
        Le:
            r5 = r11
        Lf:
            r8.getClass()
            if (r9 == 0) goto L3f
            java.lang.String r10 = ""
            boolean r10 = kotlin.jvm.internal.o.b(r9, r10)
            if (r10 == 0) goto L1d
            goto L3f
        L1d:
            b32.g r1 = b32.h.f11556a
            r3 = 0
            r6 = 2
            r7 = 0
            r2 = r9
            boolean r10 = b32.g.h(r1, r2, r3, r4, r5, r6, r7)
            java.util.concurrent.ConcurrentHashMap r8 = r8.f281079c
            java.lang.Object r8 = r8.get(r9)
            jm2.a0 r8 = (jm2.a0) r8
            if (r8 == 0) goto L3c
            int r9 = g32.g0.f235462v
            int r9 = r8.f281043e
            r10 = 1
            if (r9 != r10) goto L3d
            boolean r8 = r8.f281046h
            if (r8 != 0) goto L3d
        L3c:
            r0 = r10
        L3d:
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z.f182616a
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.d0.c(jm2.d0, java.lang.String, boolean, boolean, int, java.lang.Object):boolean");
    }

    public final void a(String finderUser, int i16, long j16, al2 al2Var, boolean z16, int i17, String participantFinderUsername, a02 a02Var, Integer num, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, int i18, cy0 newLifeReportInfo) {
        kotlin.jvm.internal.o.g(finderUser, "finderUser");
        kotlin.jvm.internal.o.g(participantFinderUsername, "participantFinderUsername");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        m2.j("Finder.FollowActionMgr", "doFollow finderUser = " + finderUser + " opType = " + i16 + ", feedId = " + j16 + ", scene = " + num, null);
        a0 a0Var = new a0(finderUser, i16, j16, al2Var, z16, i17, participantFinderUsername, a02Var, num, gVar, gVar2, 0, 0L, i18, newLifeReportInfo, 6144, null);
        this.f281079c.put(finderUser, a0Var);
        this.f281077a.b(new f0(a0Var), new b0(this, a0Var));
        ((v) ((g0) bv4.n0.c(g0.class))).da(1, finderUser, i16 == 2);
    }

    public final boolean d(String str) {
        boolean z16 = false;
        if (str == null || kotlin.jvm.internal.o.b(str, "")) {
            return false;
        }
        b32.s1 s1VarB = b32.h.f11556a.b(str);
        boolean z17 = s1VarB != null && s1VarB.field_follow_Flag == b32.s1.F2;
        a0 a0Var = (a0) this.f281079c.get(str);
        if (a0Var != null) {
            int i16 = g32.g0.f235462v;
            if (a0Var.f281043e == 1 && a0Var.f281046h) {
                z16 = true;
            }
            z17 = z16;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return z17;
    }

    public final void e(a0 action) {
        kotlin.jvm.internal.o.g(action, "action");
        ConcurrentHashMap concurrentHashMap = this.f281079c;
        String str = action.f281042d;
        a0 a0Var = (a0) concurrentHashMap.get(str);
        if (a0Var != null) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (action.f281177c >= a0Var.f281177c) {
                concurrentHashMap.remove(str);
            }
        }
    }

    public final void f() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f281078b;
        if (concurrentLinkedQueue.size() <= 0) {
            return;
        }
        r rVar = (r) concurrentLinkedQueue.poll();
        boolean zB = rVar.b();
        m2.j("Finder.FollowActionMgr", "tryNext isValid:" + zB + " action:" + rVar + " size:" + concurrentLinkedQueue.size(), null);
        if (!zB) {
            f();
            return;
        }
        this.f281077a.b(new f0(rVar), new b0(this, rVar));
    }
}

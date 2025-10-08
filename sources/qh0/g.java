package qh0;

import ae2.j;
import ah0.v;
import bv4.n0;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import qb2.nc;
import x52.nl;
import xd2.p;
import zd2.d4;
import zd2.k4;
import zd2.p2;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a */
    public static final g f336979a = new g();

    /* renamed from: b */
    public static final sh0.g f336980b = (sh0.g) n0.c(sh0.g.class);

    /* renamed from: c */
    public static boolean f336981c;

    /* JADX WARN: Removed duplicated region for block: B:55:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r15) {
        /*
            r14 = this;
            sh0.g r0 = qh0.g.f336980b
            r1 = 0
            if (r0 == 0) goto L9d
            md2.k4 r0 = md2.k4.f304092a
            boolean r0 = r0.B1()
            r2 = 1
            if (r0 != 0) goto L11
        Le:
            r15 = r1
            goto L9a
        L11:
            oh5.g r0 = x52.nl.f420458h
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r2) goto L28
            goto Le
        L28:
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.x0> r3 = zd2.x0.class
            androidx.lifecycle.c1 r3 = r0.i(r3)
            zd2.x0 r3 = (zd2.x0) r3
            if (r3 == 0) goto L3c
            boolean r3 = r3.S3()
            if (r3 != r2) goto L3c
            r3 = r2
            goto L3d
        L3c:
            r3 = r1
        L3d:
            if (r3 != 0) goto L40
            goto Le
        L40:
            java.lang.Class<zd2.d4> r3 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.i(r3)
            zd2.d4 r0 = (zd2.d4) r0
            r3 = 0
            if (r0 == 0) goto L72
            java.util.List r0 = r0.A
            if (r0 == 0) goto L72
            monitor-enter(r0)
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L6f
        L54:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L6f
            if (r5 == 0) goto L6a
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L6f
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = r6.f422719a     // Catch: java.lang.Throwable -> L6f
            boolean r6 = kotlin.jvm.internal.o.b(r6, r15)     // Catch: java.lang.Throwable -> L6f
            if (r6 == 0) goto L54
            goto L6b
        L6a:
            r5 = r3
        L6b:
            monitor-exit(r0)
            xd2.p r5 = (xd2.p) r5
            goto L73
        L6f:
            r15 = move-exception
            monitor-exit(r0)
            throw r15
        L72:
            r5 = r3
        L73:
            if (r5 == 0) goto L76
            goto Le
        L76:
            java.lang.String r0 = "LiveCoreModuleService"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "checkIsNeedCleanTRTCState do clean sdkUserId: "
            r4.<init>(r5)
            r4.append(r15)
            java.lang.String r15 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r15, r3)
            np2.b r4 = np2.b.f313277b
            java.lang.String r5 = "LiveTimeoutTRTCCleanState"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 124(0x7c, float:1.74E-43)
            r13 = 0
            ah0.z.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r15 = r2
        L9a:
            if (r15 != r2) goto L9d
            r1 = r2
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qh0.g.a(java.lang.String):boolean");
    }

    public final boolean b() {
        if (f336980b == null) {
            return false;
        }
        j jVar = (j) nc.f334681a.i(j.class);
        return jVar != null ? jVar.F3() : false;
    }

    public final long c(String sdkUserId) {
        d4 d4Var;
        List list;
        Object next;
        o.g(sdkUserId, "sdkUserId");
        if (f336980b == null || (d4Var = (d4) nc.f334681a.i(d4.class)) == null || (list = d4Var.f443714w) == null) {
            return 0L;
        }
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (o.b(((p) next).f422719a, sdkUserId)) {
                    break;
                }
            }
        }
        p pVar = (p) next;
        if (pVar != null) {
            return pVar.f422718J;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "uId"
            kotlin.jvm.internal.o.g(r9, r0)
            sh0.g r0 = qh0.g.f336980b
            r1 = 0
            if (r0 == 0) goto L7b
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.i(r2)
            zd2.d4 r0 = (zd2.d4) r0
            r2 = 1
            if (r0 == 0) goto L70
            java.util.List r3 = r0.f443706s
            java.lang.String r4 = "<get-anchorPkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            monitor-enter(r3)
            java.util.Iterator r4 = r3.iterator()     // Catch: java.lang.Throwable -> L75
        L23:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L75
            r6 = 0
            if (r5 == 0) goto L3a
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L75
            r7 = r5
            xd2.p r7 = (xd2.p) r7     // Catch: java.lang.Throwable -> L75
            java.lang.String r7 = r7.f422719a     // Catch: java.lang.Throwable -> L75
            boolean r7 = kotlin.jvm.internal.o.b(r7, r9)     // Catch: java.lang.Throwable -> L75
            if (r7 == 0) goto L23
            goto L3b
        L3a:
            r5 = r6
        L3b:
            monitor-exit(r3)
            xd2.p r5 = (xd2.p) r5
            if (r5 == 0) goto L43
            boolean r9 = r5.f422734p
            goto L78
        L43:
            java.util.List r0 = r0.f443714w
            java.lang.String r3 = "<get-audienceLinkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            monitor-enter(r0)
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L72
        L4f:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L65
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L72
            r5 = r4
            xd2.p r5 = (xd2.p) r5     // Catch: java.lang.Throwable -> L72
            java.lang.String r5 = r5.f422719a     // Catch: java.lang.Throwable -> L72
            boolean r5 = kotlin.jvm.internal.o.b(r5, r9)     // Catch: java.lang.Throwable -> L72
            if (r5 == 0) goto L4f
            r6 = r4
        L65:
            monitor-exit(r0)
            xd2.p r6 = (xd2.p) r6
            if (r6 == 0) goto L70
            int r9 = r6.f422723e
            if (r9 != r2) goto L70
            r9 = r2
            goto L78
        L70:
            r9 = r1
            goto L78
        L72:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        L75:
            r9 = move-exception
            monitor-exit(r3)
            throw r9
        L78:
            if (r9 != r2) goto L7b
            r1 = r2
        L7b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qh0.g.d(java.lang.String):boolean");
    }

    public final boolean e() {
        if (f336980b == null) {
            return false;
        }
        p2 p2Var = (p2) nc.f334681a.i(p2.class);
        return p2Var != null && p2Var.M3();
    }

    public final boolean f() {
        if (f336980b == null) {
            return false;
        }
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        return x0Var != null && x0Var.N3();
    }

    public final boolean g() {
        if (f336980b == null) {
            return false;
        }
        v0 v0Var = (v0) nc.f334681a.i(v0.class);
        return v.y(v0Var != null ? v0Var.W1 : 0, 524288);
    }

    public final boolean h() {
        o82.d dVar;
        if (f336980b == null) {
            return false;
        }
        k4 k4Var = (k4) nc.f334681a.i(k4.class);
        return (k4Var == null || (dVar = k4Var.f443879m) == null) ? false : o.b(dVar.getValue(), Boolean.TRUE);
    }

    public final boolean i() {
        if (f336980b == null) {
            return false;
        }
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        return x0Var != null && x0Var.E3() == 2 && x0Var.I3() == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j() {
        /*
            r5 = this;
            sh0.g r0 = qh0.g.f336980b
            r1 = 0
            if (r0 == 0) goto L41
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r3 = r0.i(r2)
            zd2.d4 r3 = (zd2.d4) r3
            r4 = 1
            if (r3 == 0) goto L1f
            java.util.List r3 = r3.f443706s
            if (r3 == 0) goto L1f
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r4
            if (r3 != r4) goto L1f
            r3 = r4
            goto L20
        L1f:
            r3 = r1
        L20:
            if (r3 != 0) goto L3d
            androidx.lifecycle.c1 r0 = r0.i(r2)
            zd2.d4 r0 = (zd2.d4) r0
            if (r0 == 0) goto L37
            java.util.List r0 = r0.f443708t
            if (r0 == 0) goto L37
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r4
            if (r0 != r4) goto L37
            r0 = r4
            goto L38
        L37:
            r0 = r1
        L38:
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r0 = r1
            goto L3e
        L3d:
            r0 = r4
        L3e:
            if (r0 != r4) goto L41
            r1 = r4
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qh0.g.j():boolean");
    }

    public final boolean k() {
        if (f336980b == null) {
            return false;
        }
        v0 v0Var = (v0) nc.f334681a.i(v0.class);
        return v.y(v0Var != null ? v0Var.f444195p : 0, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
    }

    public final boolean l() {
        if (f336980b != null) {
            return ((Number) ((o32.g) ((n) nl.f420442f).getValue()).p()).intValue() == 1;
        }
        return false;
    }

    public final boolean m() {
        if (f336980b == null) {
            return false;
        }
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        return x0Var != null && x0Var.E3() == 2 && x0Var.I3() == 1;
    }

    public final boolean n() {
        if (f336980b == null) {
            return false;
        }
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((n) nl.f420426d).getValue()).p()).intValue() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "uId"
            kotlin.jvm.internal.o.g(r8, r0)
            sh0.g r0 = qh0.g.f336980b
            r1 = 0
            if (r0 == 0) goto L83
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.i(r2)
            zd2.d4 r0 = (zd2.d4) r0
            r2 = 0
            r3 = 16
            if (r0 == 0) goto L48
            java.util.List r0 = r0.f443706s
            if (r0 == 0) goto L48
            monitor-enter(r0)
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L45
        L22:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L45
            if (r5 == 0) goto L38
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L45
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L45
            java.lang.String r6 = r6.f422719a     // Catch: java.lang.Throwable -> L45
            boolean r6 = kotlin.jvm.internal.o.b(r6, r8)     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L22
            goto L39
        L38:
            r5 = r2
        L39:
            monitor-exit(r0)
            xd2.p r5 = (xd2.p) r5
            if (r5 == 0) goto L48
            int r8 = r5.f422740v
            boolean r8 = ah0.v.y(r8, r3)
            goto L82
        L45:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        L48:
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.d4> r4 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.i(r4)
            zd2.d4 r0 = (zd2.d4) r0
            if (r0 == 0) goto L7e
            java.util.List r0 = r0.f443714w
            if (r0 == 0) goto L7e
            monitor-enter(r0)
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L7b
        L5d:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L7b
            if (r5 == 0) goto L73
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L7b
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L7b
            java.lang.String r6 = r6.f422719a     // Catch: java.lang.Throwable -> L7b
            boolean r6 = kotlin.jvm.internal.o.b(r6, r8)     // Catch: java.lang.Throwable -> L7b
            if (r6 == 0) goto L5d
            r2 = r5
        L73:
            monitor-exit(r0)
            xd2.p r2 = (xd2.p) r2
            if (r2 == 0) goto L7e
            int r1 = r2.f422740v
            goto L7e
        L7b:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        L7e:
            boolean r8 = ah0.v.y(r1, r3)
        L82:
            r1 = r8
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qh0.g.o(java.lang.String):boolean");
    }

    public final boolean p() {
        if (f336980b == null) {
            return false;
        }
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        return x0Var != null && x0Var.S3();
    }

    public final boolean q() {
        if (f336980b != null) {
            return ((Number) ((o32.g) ((n) nl.f420450g).getValue()).p()).intValue() == 1;
        }
        return false;
    }
}

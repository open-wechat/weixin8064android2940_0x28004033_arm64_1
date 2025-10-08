package ca1;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.tr5;
import wq4.xe6;

/* loaded from: classes4.dex */
public enum j2 {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final Map f21171d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f21172e = new AtomicBoolean(true);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicInteger f21173f = new AtomicInteger(0);

    /* renamed from: g, reason: collision with root package name */
    public int f21174g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f21175h = 0;

    j2() {
    }

    public static void a(j2 j2Var, LinkedList linkedList) {
        j2Var.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            xe6 xe6Var = (xe6) it.next();
            e2 e2Var = (e2) ((ConcurrentHashMap) j2Var.f21171d).get(Integer.valueOf(xe6Var.f414244d.hashCode()));
            if (e2Var == null) {
                return;
            }
            e2Var.f21136c = xe6Var.f414248h;
            e2Var.f21137d = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(ca1.j2 r10, java.util.LinkedList r11, int r12) {
        /*
            r10.getClass()
            java.util.Iterator r11 = r11.iterator()
        L7:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r11.next()
            wq4.xe6 r0 = (wq4.xe6) r0
            r1 = 1
            if (r12 != r1) goto L2f
            java.lang.String r1 = r0.f414244d
            java.util.Map r2 = r10.f21171d
            int r1 = r1.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            ca1.e2 r1 = (ca1.e2) r1
            if (r1 == 0) goto L2f
            java.lang.String r1 = r1.f21139f
            goto L31
        L2f:
            java.lang.String r1 = ""
        L31:
            java.lang.Class<vt0.q0> r2 = vt0.q0.class
            bv4.m r2 = bv4.n0.c(r2)
            vt0.q0 r2 = (vt0.q0) r2
            java.lang.String r3 = r0.f414244d
            java.lang.String r4 = r0.f414246f
            java.lang.String r5 = r0.f414247g
            int r6 = r0.f414248h
            int r0 = r0.f414249i
            ca1.k2 r2 = (ca1.k2) r2
            r2.getClass()
            java.lang.Class<vn0.f> r2 = vn0.f.class
            java.lang.Object r2 = com.tencent.mm.plugin.appbrand.app.h9.Ma(r2)
            vn0.f r2 = (vn0.f) r2
            r7 = 0
            if (r2 != 0) goto L5c
            java.lang.String r0 = "MicroMsg.WxaUpdateableMsgService"
            java.lang.String r1 = "wxaUpdateableMsgStorage is null, err"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r7)
            goto L7
        L5c:
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r8 == 0) goto L6b
            java.lang.String r0 = "MicroMsg.WxaUpdateableMsgStorage"
            java.lang.String r1 = "shareKey is null, err"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r7)
            goto L94
        L6b:
            vn0.e r7 = new vn0.e
            r7.<init>()
            int r8 = r3.hashCode()
            r7.field_shareKeyHash = r8
            r8 = 0
            java.lang.String[] r9 = new java.lang.String[r8]
            boolean r9 = r2.get(r7, r9)
            r7.field_updatePeroid = r6
            r7.field_msgState = r0
            r7.field_content = r4
            r7.field_contentColor = r5
            r7.field_msgType = r12
            r7.field_weAppSourceUserName = r1
            if (r9 == 0) goto L91
            java.lang.String[] r0 = new java.lang.String[r8]
            r2.update(r7, r0)
            goto L94
        L91:
            r2.insert(r7)
        L94:
            r3.getClass()
            goto L7
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ca1.j2.b(ca1.j2, java.util.LinkedList, int):void");
    }

    public static void c(j2 j2Var, LinkedList linkedList) {
        j2Var.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            xe6 xe6Var = (xe6) it.next();
            e2 e2Var = (e2) ((ConcurrentHashMap) j2Var.f21171d).get(Integer.valueOf(xe6Var.f414244d.hashCode()));
            if (e2Var == null) {
                return;
            }
            vt0.p0 p0Var = e2Var.f21140g;
            if (p0Var != null) {
                p0Var.a(xe6Var.f414244d, xe6Var);
            }
        }
    }

    public static void d(j2 j2Var, LinkedList linkedList, LinkedList linkedList2) {
        Map map;
        j2Var.getClass();
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = j2Var.f21171d;
            if (!zHasNext) {
                break;
            }
            e2 e2Var = (e2) ((ConcurrentHashMap) map).get(Integer.valueOf(((tr5) it.next()).f410995e.hashCode()));
            if (e2Var == null) {
                break;
            } else {
                e2Var.f21137d = System.currentTimeMillis();
            }
        }
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            e2 e2Var2 = (e2) ((ConcurrentHashMap) map).get(Integer.valueOf(((tr5) it5.next()).f410995e.hashCode()));
            if (e2Var2 == null) {
                return;
            } else {
                e2Var2.f21137d = System.currentTimeMillis();
            }
        }
    }

    public static void e(j2 j2Var) {
        synchronized (j2Var) {
            if (System.currentTimeMillis() - j2Var.f21175h > 300000) {
                j2Var.f21174g = 0;
            }
            if (j2Var.f21174g <= 1) {
                j2Var.f21175h = System.currentTimeMillis();
                j2Var.f21174g++;
                j2Var.h();
            }
        }
    }

    public final void h() {
        ((rd5.t0) rd5.t0.f344539d).b(new f2(this), "MicroMsg.WxaUpdateableMsgService");
    }
}

package mb4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public static final a f303760a = new a();

    /* renamed from: b */
    public static final r4 f303761b = r4.H("MultiMediaIDKeyStatMuxMark");

    /* renamed from: c */
    public static final int f303762c = 1;

    /* renamed from: d */
    public static final int f303763d = 2;

    /* JADX WARN: Removed duplicated region for block: B:314:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r29, long r30, boolean r32, boolean r33, boolean r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1081
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mb4.a.a(java.lang.String, long, boolean, boolean, boolean, boolean):void");
    }

    public final void b(long j16) {
        g0.INSTANCE.z(1371L, j16);
    }

    public final void c(h1 composition) {
        boolean z16;
        o.g(composition, "composition");
        ArrayList arrayList = composition.f165526c;
        boolean z17 = true;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((i1) it.next()).f165556l.f296202q.a()) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        boolean z18 = composition.f165532i;
        ArrayList arrayList2 = composition.f165526c;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            z17 = false;
        } else {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (!(((i1) it5.next()).f165556l.f296193h == 1.0f)) {
                    break;
                }
            }
            z17 = false;
        }
        if (z16) {
            g0.INSTANCE.z(1371L, 106L);
        }
        if (z18) {
            g0.INSTANCE.z(1371L, 107L);
        }
        if (z17) {
            g0.INSTANCE.z(1371L, 114L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0054 A[EDGE_INSN: B:75:0x0054->B:69:0x0054 BREAK  A[LOOP:0: B:57:0x0030->B:79:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[LOOP:0: B:57:0x0030->B:79:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.List r7) {
        /*
            r6 = this;
            java.lang.String r0 = "itemList"
            kotlin.jvm.internal.o.g(r7, r0)
            boolean r0 = r7.isEmpty()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lf
        Ld:
            r0 = r2
            goto L24
        Lf:
            java.util.Iterator r0 = r7.iterator()
        L13:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Ld
            java.lang.Object r3 = r0.next()
            kj3.a r3 = (kj3.a) r3
            boolean r3 = r3 instanceof kj3.d
            if (r3 == 0) goto L13
            r0 = r1
        L24:
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L2c
        L2a:
            r1 = r2
            goto L54
        L2c:
            java.util.Iterator r7 = r7.iterator()
        L30:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r7.next()
            kj3.a r3 = (kj3.a) r3
            boolean r4 = r3 instanceof kj3.a0
            if (r4 == 0) goto L51
            kj3.a0 r3 = (kj3.a0) r3
            java.lang.String r3 = r3.f290595k
            int r3 = r3.length()
            if (r3 <= 0) goto L4c
            r3 = r1
            goto L4d
        L4c:
            r3 = r2
        L4d:
            if (r3 == 0) goto L51
            r3 = r1
            goto L52
        L51:
            r3 = r2
        L52:
            if (r3 == 0) goto L30
        L54:
            r2 = 1371(0x55b, double:6.774E-321)
            if (r0 == 0) goto L5f
            com.tencent.mm.plugin.report.service.g0 r7 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 104(0x68, double:5.14E-322)
            r7.z(r2, r4)
        L5f:
            if (r1 == 0) goto L68
            com.tencent.mm.plugin.report.service.g0 r7 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r0 = 105(0x69, double:5.2E-322)
            r7.z(r2, r0)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mb4.a.d(java.util.List):void");
    }
}

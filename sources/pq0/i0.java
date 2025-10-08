package pq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class i0 {
    public static final void a(a0 a0Var, MJTime time) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(time, "time");
        r rVarB = b(a0Var, time);
        if (rVarB == null || kotlin.jvm.internal.o.b(rVarB, a0Var.n())) {
            return;
        }
        r rVarN = a0Var.n();
        if (rVarN != null) {
            rVarN.f329851e = lq0.b.f299244d;
        }
        rVarB.f329851e = lq0.b.f299245e;
        a0Var.M(rVarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final pq0.r b(pq0.a0 r3, com.tencent.maas.model.time.MJTime r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "time"
            kotlin.jvm.internal.o.g(r4, r0)
            androidx.lifecycle.j0 r0 = r3.f329794x
            java.lang.Object r0 = r0.getValue()
            lq0.e r0 = (lq0.e) r0
            if (r0 != 0) goto L17
            r0 = -1
            goto L1f
        L17:
            int[] r1 = pq0.b0.f329798a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L1f:
            r1 = 0
            switch(r0) {
                case 1: goto L24;
                case 2: goto L24;
                case 3: goto L24;
                case 4: goto L48;
                case 5: goto L48;
                case 6: goto L48;
                case 7: goto L48;
                default: goto L23;
            }
        L23:
            goto L48
        L24:
            pq0.r r0 = r3.n()
            boolean r1 = r3.z()
            if (r1 == 0) goto L41
            if (r0 == 0) goto L3c
            com.tencent.maas.model.time.MJTimeRange r1 = r0.i()
            boolean r1 = r1.containsTime(r4)
            r2 = 1
            if (r1 != r2) goto L3c
            goto L3d
        L3c:
            r2 = 0
        L3d:
            if (r2 == 0) goto L41
            r1 = r0
            goto L48
        L41:
            pq0.v r3 = r3.f329777g
            pq0.r r3 = r3.f(r4)
            r1 = r3
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.i0.b(pq0.a0, com.tencent.maas.model.time.MJTime):pq0.r");
    }

    public static final b c(a0 a0Var, MJID segmentID) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        r rVarG = a0Var.f329777g.g(segmentID);
        b bVar = rVarG instanceof b ? (b) rVarG : null;
        if (bVar != null) {
            return bVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public static final c d(a0 a0Var, MJTime time) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(time, "time");
        r rVarF = a0Var.f329777g.f(time);
        c cVar = rVarF instanceof c ? (c) rVarF : null;
        if (cVar != null) {
            return cVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public static final f e(a0 a0Var, MJID segmentID) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        r rVarG = a0Var.f329777g.g(segmentID);
        f fVar = rVarG instanceof f ? (f) rVarG : null;
        if (fVar != null) {
            return fVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public static final q f(a0 a0Var, MJID segmentID) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        r rVarG = a0Var.f329777g.g(segmentID);
        q qVar = rVarG instanceof q ? (q) rVarG : null;
        if (qVar != null) {
            return qVar;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return null;
    }

    public static final q g(a0 a0Var, String dummyID) {
        Object next;
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(dummyID, "dummyID");
        Iterator it = a0Var.f329777g.f329859g.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((q) next).E(), dummyID)) {
                break;
            }
        }
        return (q) next;
    }

    public static final void h(a0 a0Var, lq0.a edge) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(edge, "edge");
        lq0.e eVar = (lq0.e) a0Var.f329794x.getValue();
        int i16 = eVar == null ? -1 : b0.f329798a[eVar.ordinal()];
        if (i16 == 3) {
            a0Var.c(edge);
            a0Var.O(lq0.e.f299258g);
        } else if (i16 != 7) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else {
            a0Var.c(edge);
            a0Var.O(lq0.e.f299261m);
        }
    }

    public static final void i(a0 a0Var) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        lq0.e eVar = (lq0.e) a0Var.f329794x.getValue();
        int i16 = eVar == null ? -1 : b0.f329798a[eVar.ordinal()];
        if (i16 == 4) {
            a0Var.i();
            a0Var.O(lq0.e.f299257f);
        } else if (i16 != 5) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else {
            a0Var.i();
            a0Var.O(lq0.e.f299260i);
        }
    }

    public static final void j(a0 a0Var, MJID segmentID) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        r rVarK = a0Var.K(segmentID);
        if (rVarK == null) {
            return;
        }
        k(a0Var, rVarK);
    }

    public static final void k(a0 a0Var, r segmentVM) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        lq0.e eVar = (lq0.e) a0Var.f329794x.getValue();
        if (eVar == null) {
            return;
        }
        m2.j("TimelineViewModelEditingState", "handleSelectSegment: segmentType " + segmentVM.f329849c + " segmentUIState " + segmentVM.f329851e + " editingState " + eVar, null);
        di5.l lVar = (di5.l) a0Var.f329776f.get(Integer.valueOf(eVar.ordinal()));
        if (lVar != null) {
            lVar.invoke(segmentVM);
        }
    }

    public static final void l(a0 a0Var) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        r rVarN = a0Var.n();
        if ((rVarN != null ? rVarN.f329849c : null) != bg.m.Caption) {
            m(a0Var);
            return;
        }
        lq0.e eVar = (lq0.e) a0Var.f329794x.getValue();
        if ((eVar == null ? -1 : b0.f329798a[eVar.ordinal()]) == 7) {
            a0Var.O(lq0.e.f299259h);
        }
    }

    public static final void m(a0 a0Var) {
        kotlin.jvm.internal.o.g(a0Var, "<this>");
        if (((ArrayList) a0Var.f329777g.f329858f).isEmpty()) {
            a0Var.O(lq0.e.f299255d);
            if (a0Var.n() != null) {
                r rVarN = a0Var.n();
                if (rVarN != null) {
                    rVarN.f329851e = lq0.b.f299244d;
                }
                a0Var.M(null);
                return;
            }
            return;
        }
        a0Var.O(lq0.e.f299255d);
        if (a0Var.n() != null) {
            r rVarN2 = a0Var.n();
            if (rVarN2 != null) {
                rVarN2.f329851e = lq0.b.f299244d;
            }
            a0Var.M(null);
        }
        MJTime mJTime = (MJTime) a0Var.f329786p.getValue();
        if (mJTime == null) {
            mJTime = MJTime.InvalidTime;
        }
        kotlin.jvm.internal.o.d(mJTime);
        r rVarB = b(a0Var, mJTime);
        if (rVarB != null) {
            a0Var.l(rVarB);
        }
        if (rVarB == null) {
            return;
        }
        rVarB.f329851e = lq0.b.f299245e;
    }
}

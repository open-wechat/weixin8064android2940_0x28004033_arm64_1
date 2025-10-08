package l3;

import java.util.ArrayList;
import java.util.List;
import o2.m1;
import o2.q0;
import o2.r0;
import o2.s0;
import o2.t0;
import o2.u0;
import o2.w0;

/* loaded from: classes12.dex */
public final class u implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u f295452a = new u();

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public final t0 b(w0 Layout, List measurables, long j16) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(Layout, "$this$Layout");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        int size = measurables.size();
        if (size == 0) {
            return u0.b(Layout, 0, 0, null, r.f295449d, 4, null);
        }
        int i18 = 0;
        if (size == 1) {
            m1 m1VarP = ((q0) measurables.get(0)).p(j16);
            return u0.b(Layout, m1VarP.f316012d, m1VarP.f316013e, null, new s(m1VarP), 4, null);
        }
        ArrayList arrayList = new ArrayList(measurables.size());
        int size2 = measurables.size();
        for (int i19 = 0; i19 < size2; i19++) {
            arrayList.add(((q0) measurables.get(i19)).p(j16));
        }
        int iH = ph5.c0.h(arrayList);
        if (iH >= 0) {
            int iMax = 0;
            int iMax2 = 0;
            while (true) {
                m1 m1Var = (m1) arrayList.get(i18);
                iMax = Math.max(iMax, m1Var.f316012d);
                iMax2 = Math.max(iMax2, m1Var.f316013e);
                if (i18 == iH) {
                    break;
                }
                i18++;
            }
            i16 = iMax;
            i17 = iMax2;
        } else {
            i16 = 0;
            i17 = 0;
        }
        return u0.b(Layout, i16, i17, null, new t(arrayList), 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List list, int i16) {
        return r0.a(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List list, int i16) {
        return r0.c(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List list, int i16) {
        return r0.b(this, uVar, list, i16);
    }
}

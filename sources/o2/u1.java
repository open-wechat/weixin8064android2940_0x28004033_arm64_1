package o2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class u1 extends q2.d0 {

    /* renamed from: b, reason: collision with root package name */
    public static final u1 f316046b = new u1();

    public u1() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // o2.s0
    public t0 b(w0 measure, List measurables, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        if (measurables.isEmpty()) {
            return u0.b(measure, i3.c.j(j16), i3.c.i(j16), null, r1.f316043d, 4, null);
        }
        if (measurables.size() == 1) {
            m1 m1VarP = ((q0) measurables.get(0)).p(j16);
            return u0.b(measure, i3.d.e(j16, m1VarP.f316012d), i3.d.d(j16, m1VarP.f316013e), null, new s1(m1VarP), 4, null);
        }
        ArrayList arrayList = new ArrayList(measurables.size());
        int size = measurables.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(((q0) measurables.get(i16)).p(j16));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i17 = 0; i17 < size2; i17++) {
            m1 m1Var = (m1) arrayList.get(i17);
            iMax = Math.max(m1Var.f316012d, iMax);
            iMax2 = Math.max(m1Var.f316013e, iMax2);
        }
        return u0.b(measure, i3.d.e(j16, iMax), i3.d.d(j16, iMax2), null, new t1(arrayList), 4, null);
    }
}

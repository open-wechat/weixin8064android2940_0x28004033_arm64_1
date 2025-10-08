package g1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class m0 implements o2.s0 {

    /* renamed from: a */
    public static final m0 f234870a = new m0();

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return o2.r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public final o2.t0 b(o2.w0 Layout, List measurables, long j16) {
        kotlin.jvm.internal.o.g(Layout, "$this$Layout");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        ArrayList arrayList = new ArrayList(measurables.size());
        int size = measurables.size();
        Integer numValueOf = 0;
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(((o2.q0) measurables.get(i16)).p(j16));
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i17 = 0; i17 < size2; i17++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((o2.m1) arrayList.get(i17)).f316012d));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i18 = 0; i18 < size3; i18++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((o2.m1) arrayList.get(i18)).f316013e));
        }
        return o2.u0.b(Layout, iIntValue, numValueOf.intValue(), null, new l0(arrayList), 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List list, int i16) {
        return o2.r0.a(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List list, int i16) {
        return o2.r0.c(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List list, int i16) {
        return o2.r0.b(this, uVar, list, i16);
    }
}

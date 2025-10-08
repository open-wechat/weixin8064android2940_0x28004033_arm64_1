package u0;

import j1.p4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class h implements o2.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final q f368590a;

    public h(q scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f368590a = scope;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        Integer num = (Integer) vk5.d0.p(vk5.d0.n(ph5.n0.H(measurables), new g(i16)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v22 */
    @Override // o2.s0
    public o2.t0 b(o2.w0 measure, List measurables, long j16) {
        Object obj;
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        ArrayList arrayList = new ArrayList(ph5.d0.q(measurables, 10));
        Iterator it = measurables.iterator();
        while (it.hasNext()) {
            arrayList.add(((o2.q0) it.next()).p(j16));
        }
        o2.m1 m1Var = null;
        int i16 = 1;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int i17 = ((o2.m1) obj).f316012d;
            int iH = ph5.c0.h(arrayList);
            if (1 <= iH) {
                int i18 = 1;
                while (true) {
                    Object obj2 = arrayList.get(i18);
                    int i19 = ((o2.m1) obj2).f316012d;
                    if (i17 < i19) {
                        obj = obj2;
                        i17 = i19;
                    }
                    if (i18 == iH) {
                        break;
                    }
                    i18++;
                }
            }
        }
        o2.m1 m1Var2 = (o2.m1) obj;
        int i26 = m1Var2 != null ? m1Var2.f316012d : 0;
        if (!arrayList.isEmpty()) {
            ?? r112 = arrayList.get(0);
            int i27 = ((o2.m1) r112).f316013e;
            int iH2 = ph5.c0.h(arrayList);
            boolean z16 = r112;
            if (1 <= iH2) {
                while (true) {
                    Object obj3 = arrayList.get(i16);
                    int i28 = ((o2.m1) obj3).f316013e;
                    r112 = z16;
                    if (i27 < i28) {
                        r112 = obj3;
                        i27 = i28;
                    }
                    if (i16 == iH2) {
                        break;
                    }
                    i16++;
                    z16 = r112;
                }
            }
            m1Var = r112;
        }
        o2.m1 m1Var3 = m1Var;
        int i29 = m1Var3 != null ? m1Var3.f316013e : 0;
        ((p4) this.f368590a.f368647a).setValue(new i3.q(i3.r.a(i26, i29)));
        return o2.u0.b(measure, i26, i29, null, new e(arrayList), 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        Integer num = (Integer) vk5.d0.p(vk5.d0.n(ph5.n0.H(measurables), new c(i16)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // o2.s0
    public int d(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        Integer num = (Integer) vk5.d0.p(vk5.d0.n(ph5.n0.H(measurables), new f(i16)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // o2.s0
    public int e(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        Integer num = (Integer) vk5.d0.p(vk5.d0.n(ph5.n0.H(measurables), new d(i16)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}

package f1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class g3 implements o2.s0 {

    /* renamed from: a */
    public final /* synthetic */ j3 f225040a;

    public g3(j3 j3Var) {
        this.f225040a = j3Var;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        j3 j3Var = this.f225040a;
        j3Var.f225122d.f225028a.b(uVar.getLayoutDirection());
        if (j3Var.f225122d.f225028a.f225151i != null) {
            return (int) Math.ceil(r1.b());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    @Override // o2.s0
    public o2.t0 b(o2.w0 measure, List measurables, long j16) {
        oh5.l lVar;
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        j3 j3Var = this.f225040a;
        w2.k1 k1VarA = j3Var.f225122d.f225028a.a(j16, measure.getLayoutDirection(), j3Var.f225122d.f225032e);
        if (!kotlin.jvm.internal.o.b(j3Var.f225122d.f225032e, k1VarA)) {
            j3Var.f225122d.f225030c.invoke(k1VarA);
            w2.k1 k1Var = j3Var.f225122d.f225032e;
            if (k1Var != null && !kotlin.jvm.internal.o.b(k1Var.f388562a.f388551a, k1VarA.f388562a.f388551a)) {
                j3Var.getClass();
            }
        }
        j3Var.f225122d.f225032e = k1VarA;
        int size = measurables.size();
        List list = k1VarA.f388567f;
        if (!(size >= list.size())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i16 = 0; i16 < size2; i16++) {
            z1.g gVar = (z1.g) list.get(i16);
            if (gVar != null) {
                o2.q0 q0Var = (o2.q0) measurables.get(i16);
                float f16 = gVar.f441015c;
                float f17 = gVar.f441013a;
                float f18 = gVar.f441016d;
                lVar = new oh5.l(q0Var.p(i3.d.b(0, (int) Math.floor(f16 - f17), 0, (int) Math.floor(f18 - r8), 5, null)), new i3.m(i3.n.a(fi5.d.b(f17), fi5.d.b(gVar.f441014b))));
            } else {
                lVar = null;
            }
            if (lVar != null) {
                arrayList.add(lVar);
            }
        }
        long j17 = k1VarA.f388564c;
        return measure.R((int) (j17 >> 32), i3.q.b(j17), ph5.c1.j(new oh5.l(o2.d.f315975a, Integer.valueOf(fi5.d.b(k1VarA.f388565d))), new oh5.l(o2.d.f315976b, Integer.valueOf(fi5.d.b(k1VarA.f388566e)))), new f3(arrayList));
    }

    @Override // o2.s0
    public int c(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return i3.q.b(this.f225040a.f225122d.f225028a.a(i3.d.a(0, i16, 0, Integer.MAX_VALUE), uVar.getLayoutDirection(), null).f388564c);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return i3.q.b(this.f225040a.f225122d.f225028a.a(i3.d.a(0, i16, 0, Integer.MAX_VALUE), uVar.getLayoutDirection(), null).f388564c);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        j3 j3Var = this.f225040a;
        j3Var.f225122d.f225028a.b(uVar.getLayoutDirection());
        if (j3Var.f225122d.f225028a.f225151i != null) {
            return (int) Math.ceil(r1.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}

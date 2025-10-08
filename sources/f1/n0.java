package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class n0 implements o2.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c5 f225193a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f225194b;

    public n0(c5 c5Var, di5.l lVar) {
        this.f225193a = c5Var;
        this.f225194b = lVar;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return o2.r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public o2.t0 b(o2.w0 measure, List measurables, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        c5 c5Var = this.f225193a;
        k3 textDelegate = c5Var.f224973a;
        i3.s layoutDirection = measure.getLayoutDirection();
        d5 d5Var = c5Var.f224979g;
        w2.k1 k1Var = d5Var != null ? d5Var.f225005a : null;
        kotlin.jvm.internal.o.g(textDelegate, "textDelegate");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        w2.k1 k1VarA = textDelegate.a(j16, layoutDirection, k1Var);
        long j17 = k1VarA.f388564c;
        Integer numValueOf = Integer.valueOf((int) (j17 >> 32));
        Integer numValueOf2 = Integer.valueOf(i3.q.b(j17));
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        d5 d5Var2 = c5Var.f224979g;
        if (!kotlin.jvm.internal.o.b(d5Var2 != null ? d5Var2.f225005a : null, k1VarA)) {
            c5Var.f224979g = new d5(k1VarA);
            this.f225194b.invoke(k1VarA);
        }
        return measure.R(iIntValue, iIntValue2, ph5.c1.j(new oh5.l(o2.d.f315975a, Integer.valueOf(fi5.d.b(k1VarA.f388565d))), new oh5.l(o2.d.f315976b, Integer.valueOf(fi5.d.b(k1VarA.f388566e)))), m0.f225184d);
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
    public int e(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        c5 c5Var = this.f225193a;
        c5Var.f224973a.b(uVar.getLayoutDirection());
        if (c5Var.f224973a.f225151i != null) {
            return (int) Math.ceil(r1.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}

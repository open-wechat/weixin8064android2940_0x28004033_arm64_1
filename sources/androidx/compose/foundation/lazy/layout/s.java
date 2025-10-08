package androidx.compose.foundation.lazy.layout;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o2.j2;
import o2.k0;
import o2.m1;
import o2.q0;
import o2.t0;
import o2.w0;

/* loaded from: classes12.dex */
public final class s implements r, w0 {

    /* renamed from: d */
    public final k f6103d;

    /* renamed from: e */
    public final j2 f6104e;

    /* renamed from: f */
    public final HashMap f6105f;

    public s(k itemContentFactory, j2 subcomposeMeasureScope) {
        kotlin.jvm.internal.o.g(itemContentFactory, "itemContentFactory");
        kotlin.jvm.internal.o.g(subcomposeMeasureScope, "subcomposeMeasureScope");
        this.f6103d = itemContentFactory;
        this.f6104e = subcomposeMeasureScope;
        this.f6105f = new HashMap();
    }

    @Override // i3.f
    public long A(long j16) {
        k0 k0Var = (k0) this.f6104e;
        k0Var.getClass();
        return i3.e.e(k0Var, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        k0 k0Var = (k0) this.f6104e;
        k0Var.getClass();
        return i3.e.f(k0Var, f16);
    }

    @Override // i3.f
    public int J(float f16) {
        k0 k0Var = (k0) this.f6104e;
        k0Var.getClass();
        return i3.e.a(k0Var, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        k0 k0Var = (k0) this.f6104e;
        k0Var.getClass();
        return i3.e.d(k0Var, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * ((k0) this.f6104e).getDensity();
    }

    @Override // o2.w0
    public t0 R(int i16, int i17, Map alignmentLines, di5.l placementBlock) {
        kotlin.jvm.internal.o.g(alignmentLines, "alignmentLines");
        kotlin.jvm.internal.o.g(placementBlock, "placementBlock");
        return ((k0) this.f6104e).R(i16, i17, alignmentLines, placementBlock);
    }

    public m1[] b(int i16, long j16) {
        HashMap map = this.f6105f;
        m1[] m1VarArr = (m1[]) map.get(Integer.valueOf(i16));
        if (m1VarArr != null) {
            return m1VarArr;
        }
        k kVar = this.f6103d;
        Object objC = ((l) kVar.f6088b.invoke()).c(i16);
        List listB = ((k0) this.f6104e).b(objC, kVar.a(i16, objC));
        int size = listB.size();
        m1[] m1VarArr2 = new m1[size];
        for (int i17 = 0; i17 < size; i17++) {
            m1VarArr2[i17] = ((q0) listB.get(i17)).p(j16);
        }
        map.put(Integer.valueOf(i16), m1VarArr2);
        return m1VarArr2;
    }

    @Override // i3.f
    public long d(long j16) {
        k0 k0Var = (k0) this.f6104e;
        k0Var.getClass();
        return i3.e.c(k0Var, j16);
    }

    @Override // i3.f
    public float getDensity() {
        return ((k0) this.f6104e).f316000e;
    }

    @Override // i3.f
    public float getFontScale() {
        return ((k0) this.f6104e).f316001f;
    }

    @Override // o2.u
    public i3.s getLayoutDirection() {
        return ((k0) this.f6104e).f315999d;
    }

    @Override // i3.f
    public float r(int i16) {
        k0 k0Var = (k0) this.f6104e;
        k0Var.getClass();
        return i3.e.b(k0Var, i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / ((k0) this.f6104e).getDensity();
    }
}

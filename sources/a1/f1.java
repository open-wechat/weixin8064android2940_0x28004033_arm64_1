package a1;

import j1.p4;
import j1.r4;
import j1.u2;
import kotlin.coroutines.Continuation;
import w0.k2;
import x0.e3;
import x0.f3;

/* loaded from: classes12.dex */
public final class f1 implements f3 {

    /* renamed from: q */
    public static final s1.x f191q = s1.b.a(a1.f111d, b1.f129d);

    /* renamed from: a */
    public final z0 f192a;

    /* renamed from: d */
    public float f195d;

    /* renamed from: h */
    public androidx.compose.foundation.lazy.layout.t f199h;

    /* renamed from: i */
    public boolean f200i;

    /* renamed from: j */
    public o2.p1 f201j;

    /* renamed from: n */
    public boolean f205n;

    /* renamed from: o */
    public boolean f206o;

    /* renamed from: b */
    public final u2 f193b = r4.c(a.f106a, null, 2, null);

    /* renamed from: c */
    public final y0.o f194c = new y0.p();

    /* renamed from: e */
    public final f3 f196e = new x0.r(new e1(this));

    /* renamed from: f */
    public final boolean f197f = true;

    /* renamed from: g */
    public int f198g = -1;

    /* renamed from: k */
    public final o2.q1 f202k = new c1(this);

    /* renamed from: l */
    public final u2 f203l = r4.c(null, null, 2, null);

    /* renamed from: m */
    public long f204m = i3.d.b(0, 0, 0, 0, 15, null);

    /* renamed from: p */
    public final androidx.compose.foundation.lazy.layout.v f207p = new androidx.compose.foundation.lazy.layout.v();

    public f1(int i16, int i17) {
        this.f192a = new z0(i16, i17);
    }

    public static Object g(f1 f1Var, int i16, int i17, Continuation continuation, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        Object objA = e3.a(f1Var.f196e, null, new d1(f1Var, i16, i17, null), continuation, 1, null);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public Object a(k2 k2Var, di5.p pVar, Continuation continuation) {
        Object objA = ((x0.r) this.f196e).a(k2Var, pVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public boolean b() {
        return ((x0.r) this.f196e).b();
    }

    @Override // x0.f3
    public float c(float f16) {
        return ((x0.r) this.f196e).c(f16);
    }

    public final int d() {
        return ((Number) ((p4) this.f192a.f346c).getValue()).intValue();
    }

    public final int e() {
        return ((Number) ((p4) this.f192a.f347d).getValue()).intValue();
    }

    public final h0 f() {
        return (h0) ((p4) this.f193b).getValue();
    }

    public final void h(s itemProvider) {
        Integer num;
        kotlin.jvm.internal.o.g(itemProvider, "itemProvider");
        z0 z0Var = this.f192a;
        z0Var.getClass();
        Object obj = z0Var.f349f;
        int iIntValue = z0Var.f344a;
        if (obj != null) {
            u uVar = (u) itemProvider;
            if ((iIntValue >= uVar.e() || !kotlin.jvm.internal.o.b(obj, uVar.c(iIntValue))) && (num = (Integer) uVar.b().get(obj)) != null) {
                iIntValue = num.intValue();
            }
        }
        z0Var.a(iIntValue, z0Var.f345b);
    }
}

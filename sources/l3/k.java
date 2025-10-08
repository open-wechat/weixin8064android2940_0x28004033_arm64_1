package l3;

import java.util.List;
import o2.r0;
import o2.s0;
import o2.t0;
import o2.u0;
import o2.w0;

/* loaded from: classes12.dex */
public final class k implements s0 {

    /* renamed from: a */
    public final /* synthetic */ b0 f295435a;

    /* renamed from: b */
    public final /* synthetic */ i3.s f295436b;

    public k(b0 b0Var, i3.s sVar) {
        this.f295435a = b0Var;
        this.f295436b = sVar;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public final t0 b(w0 Layout, List list, long j16) {
        kotlin.jvm.internal.o.g(Layout, "$this$Layout");
        kotlin.jvm.internal.o.g(list, "<anonymous parameter 0>");
        this.f295435a.setParentLayoutDirection(this.f295436b);
        return u0.b(Layout, 0, 0, null, j.f295434d, 4, null);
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

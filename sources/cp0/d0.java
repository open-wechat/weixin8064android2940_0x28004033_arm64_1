package cp0;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204762e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(pq0.a0 a0Var, i1 i1Var) {
        super(1);
        this.f204761d = a0Var;
        this.f204762e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pq0.j0 transitionVM = (pq0.j0) obj;
        kotlin.jvm.internal.o.g(transitionVM, "transitionVM");
        pq0.a0 a0Var = this.f204761d;
        return Boolean.valueOf((a0Var.r() == lq0.e.f299257f || a0Var.r() == lq0.e.f299258g) ? ((ArrayList) this.f204762e.G).contains(transitionVM) : false);
    }
}

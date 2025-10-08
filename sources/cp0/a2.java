package cp0;

import android.view.View;

/* loaded from: classes6.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f204716e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f204717f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f204718g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(pq0.r rVar, float f16, d dVar, i1 i1Var) {
        super(1);
        this.f204715d = rVar;
        this.f204716e = f16;
        this.f204717f = dVar;
        this.f204718g = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        pq0.r rVar = this.f204715d;
        pq0.o oVar = rVar instanceof pq0.o ? (pq0.o) rVar : null;
        if (oVar != null) {
            oVar.B(this.f204716e);
        }
        this.f204717f.H();
        i1 i1Var = this.f204718g;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new z1(i1Var, null), 3, null);
        return Boolean.TRUE;
    }
}

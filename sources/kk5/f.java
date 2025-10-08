package kk5;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f291147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f291148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nk5.o f291149f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nk5.j f291150g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List list, b2 b2Var, nk5.o oVar, nk5.j jVar) {
        super(1);
        this.f291147d = list;
        this.f291148e = b2Var;
        this.f291149f = oVar;
        this.f291150g = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u1 runForkingPoint = (u1) obj;
        kotlin.jvm.internal.o.g(runForkingPoint, "$this$runForkingPoint");
        Iterator it = this.f291147d.iterator();
        while (it.hasNext()) {
            e eVar = new e(this.f291148e, this.f291149f, (nk5.j) it.next(), this.f291150g);
            t1 t1Var = (t1) runForkingPoint;
            if (!t1Var.f291210a) {
                t1Var.f291210a = ((Boolean) eVar.invoke()).booleanValue();
            }
        }
        return oh5.f0.f319900a;
    }
}

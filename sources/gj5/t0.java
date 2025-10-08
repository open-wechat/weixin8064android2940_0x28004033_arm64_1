package gj5;

import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes14.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f247695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(f1 f1Var) {
        super(0);
        this.f247695d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        dk5.i kindFilter = dk5.i.f212236m;
        dk5.s.f212257a.getClass();
        dk5.p pVar = dk5.p.f212254d;
        f1 f1Var = this.f247695d;
        f1Var.getClass();
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        bj5.d dVar = bj5.d.f16554g;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.a(dk5.i.f212235l)) {
            for (sj5.g gVar : f1Var.h(kindFilter, pVar)) {
                if (((Boolean) pVar.invoke(gVar)).booleanValue()) {
                    tk5.a.a(linkedHashSet, f1Var.a(gVar, dVar));
                }
            }
        }
        boolean zA = kindFilter.a(dk5.i.f212232i);
        List list = kindFilter.f212243a;
        if (zA && !list.contains(dk5.d.f212216a)) {
            for (sj5.g gVar2 : f1Var.i(kindFilter, pVar)) {
                if (((Boolean) pVar.invoke(gVar2)).booleanValue()) {
                    linkedHashSet.addAll(f1Var.d(gVar2, dVar));
                }
            }
        }
        if (kindFilter.a(dk5.i.f212233j) && !list.contains(dk5.d.f212216a)) {
            for (sj5.g gVar3 : f1Var.o(kindFilter, pVar)) {
                if (((Boolean) pVar.invoke(gVar3)).booleanValue()) {
                    linkedHashSet.addAll(f1Var.e(gVar3, dVar));
                }
            }
        }
        return ph5.n0.Q0(linkedHashSet);
    }
}

package gj5;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f247588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fj5.l f247589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, fj5.l lVar) {
        super(1);
        this.f247588d = e0Var;
        this.f247589e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g name = (sj5.g) obj;
        kotlin.jvm.internal.o.g(name, "name");
        e0 e0Var = this.f247588d;
        boolean zContains = ((Set) ((jk5.o) e0Var.f247597r).invoke()).contains(name);
        ti5.g gVar = e0Var.f247593n;
        fj5.l lVar = this.f247589e;
        if (zContains) {
            cj5.w wVar = lVar.f229900a.f229867b;
            sj5.b bVarF = ak5.f.f(gVar);
            kotlin.jvm.internal.o.d(bVarF);
            jj5.g gVarA = ((yi5.d) wVar).a(new cj5.v(bVarF.d(name), null, e0Var.f247594o, 2, null));
            if (gVarA != null) {
                fj5.l lVar2 = this.f247589e;
                r rVar = new r(lVar2, e0Var.f247593n, gVarA, null, 8, null);
                ((cj5.x) lVar2.f229900a.f229884s).getClass();
                return rVar;
            }
        } else if (((Set) ((jk5.o) e0Var.f247598s).invoke()).contains(name)) {
            List listB = ph5.b0.b();
            ((bk5.a) lVar.f229900a.f229889x).c(lVar, gVar, name, listB);
            List listA = ph5.b0.a(listB);
            int iD = ((ph5.l) listA).d();
            if (iD != 0) {
                if (iD == 1) {
                    return (ti5.g) ph5.n0.x0(listA);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
            }
        } else {
            jj5.n nVar = (jj5.n) ((Map) ((jk5.o) e0Var.f247599t).invoke()).get(name);
            if (nVar != null) {
                jk5.x xVarB = ((jk5.u) lVar.f229900a.f229866a).b(new c0(e0Var));
                fj5.d dVar = lVar.f229900a;
                return wi5.e0.u0(dVar.f229866a, e0Var.f247593n, name, xVarB, fj5.i.a(lVar, nVar), ((yi5.m) dVar.f229875j).a(nVar));
            }
        }
        return null;
    }
}

package ik5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import nj5.l1;
import ti5.b2;
import ti5.c2;
import ti5.z0;

/* loaded from: classes14.dex */
public final class j extends kk5.b {

    /* renamed from: c */
    public final jk5.x f270726c;

    /* renamed from: d */
    public final /* synthetic */ x f270727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(x xVar) {
        super(xVar.f270774r.f248040a.f248008a);
        this.f270727d = xVar;
        this.f270726c = ((jk5.u) xVar.f270774r.f248040a.f248008a).b(new i(xVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Iterable] */
    @Override // kk5.l
    public Collection c() {
        String strH;
        sj5.c cVarB;
        x xVar = this.f270727d;
        nj5.o oVar = xVar.f270767h;
        pj5.k typeTable = xVar.f270774r.f248043d;
        kotlin.jvm.internal.o.g(oVar, "<this>");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        List list = oVar.f312220n;
        boolean z16 = !list.isEmpty();
        ?? arrayList = list;
        if (!z16) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = oVar.f312221o;
            kotlin.jvm.internal.o.f(list2, "getSupertypeIdList(...)");
            arrayList = new ArrayList(ph5.d0.q(list2, 10));
            for (Integer num : list2) {
                kotlin.jvm.internal.o.d(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(xVar.f270774r.f248047h.g((l1) it.next()));
        }
        List listR0 = ph5.n0.r0(arrayList2, xVar.f270774r.f248040a.f248021n.c(xVar));
        ArrayList<z0> arrayList3 = new ArrayList();
        Iterator it5 = listR0.iterator();
        while (it5.hasNext()) {
            ti5.j jVarI = ((kk5.o0) it5.next()).w0().i();
            z0 z0Var = jVarI instanceof z0 ? (z0) jVarI : null;
            if (z0Var != null) {
                arrayList3.add(z0Var);
            }
        }
        if (!arrayList3.isEmpty()) {
            gk5.c0 c0Var = xVar.f270774r.f248040a.f248015h;
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
            for (z0 z0Var2 : arrayList3) {
                sj5.b bVarF = ak5.f.f(z0Var2);
                if (bVarF == null || (cVarB = bVarF.b()) == null || (strH = cVarB.b()) == null) {
                    strH = z0Var2.getName().h();
                }
                arrayList4.add(strH);
            }
            c0Var.a(xVar, arrayList4);
        }
        return ph5.n0.Q0(listR0);
    }

    @Override // kk5.l
    public c2 e() {
        return b2.f364852a;
    }

    @Override // kk5.c2
    public List getParameters() {
        return (List) ((jk5.o) this.f270726c).invoke();
    }

    @Override // kk5.b, kk5.c2
    public ti5.j i() {
        return this.f270727d;
    }

    @Override // kk5.c2
    public boolean j() {
        return true;
    }

    @Override // kk5.b
    /* renamed from: l */
    public ti5.g i() {
        return this.f270727d;
    }

    public String toString() {
        String str = this.f270727d.getName().f356877d;
        kotlin.jvm.internal.o.f(str, "toString(...)");
        return str;
    }
}

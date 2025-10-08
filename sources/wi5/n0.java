package wi5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f392384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var) {
        super(0);
        this.f392384d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0Var = this.f392384d;
        jk5.x xVar = o0Var.f392393i;
        ki5.v[] vVarArr = o0.f392389n;
        if (((Boolean) jk5.b0.a(xVar, o0Var, vVarArr[1])).booleanValue()) {
            return dk5.r.f212256b;
        }
        List list = (List) jk5.b0.a(o0Var.f392392h, o0Var, vVarArr[0]);
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ti5.d1) it.next()).U());
        }
        x0 x0Var = o0Var.f392390f;
        sj5.c cVar = o0Var.f392391g;
        List listS0 = ph5.n0.s0(arrayList, new k1(x0Var, cVar));
        return dk5.c.f212209d.a("package view scope for " + cVar + " in " + x0Var.getName(), listS0);
    }
}

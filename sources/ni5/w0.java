package ni5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f311796d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(f1 f1Var) {
        super(0);
        this.f311796d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        dk5.s sVarA = this.f311796d.a().A();
        kotlin.jvm.internal.o.f(sVarA, "getUnsubstitutedInnerClassesScope(...)");
        Collection collectionA = dk5.v.a(sVarA, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionA) {
            if (!wj5.i.n((ti5.m) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ti5.m mVar = (ti5.m) it.next();
            ti5.g gVar = mVar instanceof ti5.g ? (ti5.g) mVar : null;
            Class clsK = gVar != null ? o4.k(gVar) : null;
            k1 k1Var = clsK != null ? new k1(clsK) : null;
            if (k1Var != null) {
                arrayList2.add(k1Var);
            }
        }
        return arrayList2;
    }
}

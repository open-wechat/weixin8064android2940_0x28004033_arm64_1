package ni5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f311734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(q3 q3Var) {
        super(0);
        this.f311734d = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = this.f311734d;
        u1 u1Var = q3Var.f311751m;
        u1Var.getClass();
        String name = q3Var.f311752n;
        kotlin.jvm.internal.o.g(name, "name");
        String signature = q3Var.f311753o;
        kotlin.jvm.internal.o.g(signature, "signature");
        wk5.m mVarC = u1.f311776d.c(signature);
        if (mVarC != null) {
            String str = (String) ((wk5.q) mVarC).a().get(1);
            ti5.o1 o1VarM = u1Var.m(Integer.parseInt(str));
            if (o1VarM != null) {
                return o1VarM;
            }
            throw new a4("Local property #" + str + " not found in " + u1Var.f());
        }
        Collection collectionP = u1Var.p(sj5.g.k(name));
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionP) {
            if (kotlin.jvm.internal.o.b(k4.f311706a.b((ti5.o1) obj).a(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new a4("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + u1Var);
        }
        if (arrayList.size() == 1) {
            return (ti5.o1) ph5.n0.x0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ti5.g0 visibility = ((ti5.o1) next).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        Collection collectionValues = ((TreeMap) ph5.b1.f(linkedHashMap, new m1(s1.f311766d))).values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        List list = (List) ph5.n0.f0(collectionValues);
        if (list.size() == 1) {
            return (ti5.o1) ph5.n0.V(list);
        }
        String strE0 = ph5.n0.e0(u1Var.p(sj5.g.k(name)), "\n", null, null, 0, null, r1.f311760d, 30, null);
        StringBuilder sb6 = new StringBuilder("Property '");
        sb6.append(name);
        sb6.append("' (JVM signature: ");
        sb6.append(signature);
        sb6.append(") not resolved in ");
        sb6.append(u1Var);
        sb6.append(':');
        sb6.append(strE0.length() == 0 ? " no members found" : "\n".concat(strE0));
        throw new a4(sb6.toString());
    }
}

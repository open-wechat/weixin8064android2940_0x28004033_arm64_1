package wj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import ph5.n0;

/* loaded from: classes14.dex */
public abstract class b0 {
    public static final Collection a(Collection collection, di5.l descriptorByHandle) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        tk5.u uVarA = tk5.u.f365346f.a();
        while (!linkedList.isEmpty()) {
            Object objV = n0.V(linkedList);
            tk5.u uVarA2 = tk5.u.f365346f.a();
            Collection collectionG = x.g(objV, linkedList, descriptorByHandle, new a0(uVarA2));
            if (((ArrayList) collectionG).size() == 1 && uVarA2.isEmpty()) {
                Object objW0 = n0.w0(collectionG);
                kotlin.jvm.internal.o.f(objW0, "single(...)");
                uVarA.add(objW0);
            } else {
                Object objS = x.s(collectionG, descriptorByHandle);
                kotlin.jvm.internal.o.f(objS, "selectMostSpecificMember(...)");
                ti5.b bVar = (ti5.b) descriptorByHandle.invoke(objS);
                for (Object obj : collectionG) {
                    kotlin.jvm.internal.o.d(obj);
                    if (!x.k(bVar, (ti5.b) descriptorByHandle.invoke(obj))) {
                        uVarA2.add(obj);
                    }
                }
                if (!uVarA2.isEmpty()) {
                    uVarA.addAll(uVarA2);
                }
                uVarA.add(objS);
            }
        }
        return uVarA;
    }
}

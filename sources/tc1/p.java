package tc1;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.k37;
import wq4.l37;
import wq4.wi5;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f363541a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f363542b;

    public p(k37 usageInfo) {
        ArrayList arrayList;
        n nVar;
        kotlin.jvm.internal.o.g(usageInfo, "usageInfo");
        ArrayList arrayList2 = new ArrayList();
        this.f363542b = arrayList2;
        l37 wxa_item = usageInfo.f402865d;
        kotlin.jvm.internal.o.f(wxa_item, "wxa_item");
        arrayList2.add(new l(wxa_item));
        LinkedList<wi5> linkedList = usageInfo.f402865d.f403729g;
        if (linkedList != null) {
            for (wi5 wi5Var : linkedList) {
                if (wi5Var != null) {
                    ArrayList arrayList3 = this.f363542b;
                    l37 wxa_item2 = usageInfo.f402865d;
                    kotlin.jvm.internal.o.f(wxa_item2, "wxa_item");
                    arrayList3.add(new n(new t0(wxa_item2, null, wi5Var)));
                }
            }
        }
        LinkedList<l37> linkedList2 = usageInfo.f402866e;
        if (linkedList2 != null) {
            for (l37 l37Var : linkedList2) {
                if (l37Var != null) {
                    LinkedList<wi5> linkedList3 = l37Var.f403729g;
                    if (linkedList3 != null) {
                        arrayList = new ArrayList();
                        for (wi5 wi5Var2 : linkedList3) {
                            if (wi5Var2 != null) {
                                l37 wxa_item3 = usageInfo.f402865d;
                                kotlin.jvm.internal.o.f(wxa_item3, "wxa_item");
                                nVar = new n(new t0(wxa_item3, l37Var, wi5Var2));
                            } else {
                                nVar = null;
                            }
                            if (nVar != null) {
                                arrayList.add(nVar);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (!(arrayList == null || arrayList.isEmpty())) {
                        ArrayList arrayList4 = this.f363542b;
                        String str = l37Var.f403727e;
                        arrayList4.add(new m(str == null ? "" : str));
                        this.f363542b.addAll(arrayList);
                    }
                }
            }
        }
        this.f363541a = this.f363542b.size();
    }
}

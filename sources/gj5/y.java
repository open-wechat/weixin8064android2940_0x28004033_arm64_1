package gj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes14.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f247704d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(e0 e0Var) {
        super(0);
        this.f247704d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Collection collectionC = ((zi5.x) this.f247704d.f247594o).c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionC) {
            if (((zi5.d0) ((jj5.n) obj)).f445114a.isEnumConstant()) {
                arrayList.add(obj);
            }
        }
        int iC = ph5.b1.c(ph5.d0.q(arrayList, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((zi5.f0) ((jj5.n) next)).d(), next);
        }
        return linkedHashMap;
    }
}

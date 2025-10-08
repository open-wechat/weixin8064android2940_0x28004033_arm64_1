package th1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class m1 implements d90.b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f364498a;

    public m1(o1 o1Var) {
        this.f364498a = o1Var;
    }

    @Override // d90.b1
    public final void a(List list) {
        b2 b2Var;
        List list2;
        o1 o1Var = this.f364498a;
        ft4.f fVarD3 = o1Var.f364516g;
        if (fVarD3 == null) {
            fVarD3 = o1Var.D3();
            o1Var.f364516g = fVarD3;
        }
        if (fVarD3 == null || (b2Var = (b2) fVarD3.getState()) == null || (list2 = b2Var.f364426m) == null) {
            list.clear();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(((z) it.next()).f364565a);
        }
        kotlin.jvm.internal.o.d(list);
        yg1.f.b(list, new l1(hashSet));
    }
}

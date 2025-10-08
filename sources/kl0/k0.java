package kl0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public final class k0 extends bv4.w implements au0.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f291269d = oh5.h.a(j0.f291268d);

    /* JADX WARN: Removed duplicated region for block: B:45:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kl0.k0.aa(java.util.Map):void");
    }

    public final List da() {
        return (List) ((oh5.n) this.f291269d).getValue();
    }

    public List fa() {
        LinkedList<n1> linkedList;
        s1 s1Var = j1.n().f345592b;
        synchronized (s1Var.f66678p) {
            linkedList = new LinkedList(s1Var.f66672g);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (n1 n1Var : linkedList) {
            kotlin.jvm.internal.o.d(n1Var);
            arrayList.add(new au0.l0(n1Var));
        }
        return ph5.n0.Q0(arrayList);
    }

    public List ga() {
        LinkedList<n1> linkedList;
        s1 s1Var = j1.n().f345592b;
        synchronized (s1Var.f66678p) {
            linkedList = new LinkedList(s1Var.f66673h);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (n1 n1Var : linkedList) {
            kotlin.jvm.internal.o.d(n1Var);
            arrayList.add(new au0.l0(n1Var));
        }
        return ph5.n0.Q0(arrayList);
    }
}

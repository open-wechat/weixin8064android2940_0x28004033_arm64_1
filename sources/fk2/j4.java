package fk2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.al2;
import wq4.u06;

/* loaded from: classes2.dex */
public final class j4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f230385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedList f230386b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f230387c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f230388d;

    public j4(LinkedList linkedList, LinkedList linkedList2, al2 al2Var, int i16) {
        this.f230385a = linkedList;
        this.f230386b = linkedList2;
        this.f230387c = al2Var;
        this.f230388d = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66521b;
        k4 k4Var = k4.f230413a;
        al2 al2Var = this.f230387c;
        LinkedList linkedList = this.f230386b;
        LinkedList linkedList2 = this.f230385a;
        if (i16 == 0 && fVar.f66520a == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.StatLogicReporter", "successfully! size=" + linkedList2.size(), null);
            k4Var.b(linkedList, al2Var, 0);
        } else {
            int i17 = this.f230388d;
            if (i17 <= 2) {
                linkedList.addAll(0, linkedList2);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.StatLogicReporter", "failure! try next time, size=" + linkedList2.size(), null);
                k4Var.b(linkedList, al2Var, i17 + 1);
            } else {
                StringBuilder sb6 = new StringBuilder("tryCount=");
                sb6.append(i17);
                sb6.append(", throw this sendList=");
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(ah0.v.t(((u06) it.next()).getLong(0)));
                }
                sb6.append(arrayList);
                com.tencent.mm.sdk.platformtools.m2.e("Finder.StatLogicReporter", sb6.toString(), null);
            }
        }
        return oh5.f0.f319900a;
    }
}

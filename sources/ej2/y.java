package ej2;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import oh5.f0;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f221798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f221799e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f221800f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f221801g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f221802h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(LinkedList linkedList, b0 b0Var, List list, LinkedList linkedList2, LinkedList linkedList3) {
        super(0);
        this.f221798d = linkedList;
        this.f221799e = b0Var;
        this.f221800f = list;
        this.f221801g = linkedList2;
        this.f221802h = linkedList3;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList;
        b0 b0Var;
        Iterator it = this.f221798d.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (true) {
            boolean zHasNext = it.hasNext();
            boolean z16 = false;
            linkedList = this.f221801g;
            b0Var = this.f221799e;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            dj2.m mVar = (dj2.m) next;
            dj2.m mVar2 = (dj2.m) b0Var.f221745c.get(mVar.Z1);
            if (mVar2 != null) {
                if (mVar.f214971x == mVar2.f214971x && mVar.M1 == mVar2.M1 && mVar.field_requestVideoFormat == mVar2.field_requestVideoFormat && kotlin.jvm.internal.o.b(mVar.k(), mVar2.k())) {
                    z16 = true;
                }
                if (z16) {
                    it.remove();
                } else {
                    linkedList.add(mVar2.Z1);
                }
            }
        }
        for (Map.Entry entry : b0Var.f221745c.entrySet()) {
            if (!this.f221800f.contains(entry.getValue())) {
                linkedList.add(((dj2.m) entry.getValue()).Z1);
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            dj2.m mVarA = b0Var.a((String) it5.next(), false, "mergePreload");
            if (mVarA != null) {
                this.f221802h.addFirst(mVarA);
            }
        }
        return f0.f319900a;
    }
}

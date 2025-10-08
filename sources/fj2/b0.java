package fj2;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f229708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f229709e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(LinkedList linkedList, g0 g0Var) {
        super(0);
        this.f229708d = linkedList;
        this.f229709e = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        g0 g0Var = this.f229709e;
        Collection collectionValues = g0Var.f229739d.values();
        LinkedList linkedList = this.f229708d;
        linkedList.addAll(collectionValues);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            g0Var.a(((dj2.m) it.next()).Z1, true, "onClearAll");
        }
        LinkedList linkedList2 = g0Var.f229740e;
        linkedList.addAll(linkedList2);
        g0Var.f229739d.clear();
        linkedList2.clear();
        return oh5.f0.f319900a;
    }
}

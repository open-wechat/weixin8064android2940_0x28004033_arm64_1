package ej2;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f221803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f221804e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(LinkedList linkedList, b0 b0Var) {
        super(0);
        this.f221803d = linkedList;
        this.f221804e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f221804e;
        Collection collectionValues = b0Var.f221745c.values();
        LinkedList linkedList = this.f221803d;
        linkedList.addAll(collectionValues);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            b0Var.a(((dj2.m) it.next()).Z1, true, "onClearAll");
        }
        LinkedList linkedList2 = b0Var.f221746d;
        linkedList.addAll(linkedList2);
        b0Var.f221745c.clear();
        linkedList2.clear();
        return f0.f319900a;
    }
}

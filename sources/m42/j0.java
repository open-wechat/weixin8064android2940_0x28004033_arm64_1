package m42;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302324d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(g1 g1Var) {
        super(0);
        this.f302324d = g1Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        g1 g1Var = this.f302324d;
        linkedList.add((c0) ((oh5.n) g1Var.f302291l).getValue());
        linkedList.add((j1) ((oh5.n) g1Var.f302292m).getValue());
        linkedList.add((i1) ((oh5.n) g1Var.f302293n).getValue());
        linkedList.add((k1) ((oh5.n) g1Var.f302294o).getValue());
        linkedList.add((m1) ((oh5.n) g1Var.f302295p).getValue());
        linkedList.add((d0) ((oh5.n) g1Var.f302296q).getValue());
        return linkedList;
    }
}

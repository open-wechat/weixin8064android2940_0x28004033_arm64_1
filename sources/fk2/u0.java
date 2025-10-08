package fk2;

import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f230654d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(x0 x0Var) {
        super(0);
        this.f230654d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        x0 x0Var = this.f230654d;
        linkedList.addAll(x0Var.f230682x);
        x0Var.f230682x.clear();
        if (!linkedList.isEmpty()) {
            al2 al2Var = x0Var.f230518h;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "sendExtStatsReport " + linkedList.size(), null);
            rg0.j1.d().g(new g32.u4(al2Var, 18054, linkedList, (String) null));
        }
        return oh5.f0.f319900a;
    }
}

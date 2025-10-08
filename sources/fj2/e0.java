package fj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f229716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var) {
        super(0);
        this.f229716d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        g0 g0Var = this.f229716d;
        String str = g0Var.f229743h;
        StringBuilder sb6 = new StringBuilder("resetRunningTask loading:");
        HashMap map = g0Var.f229739d;
        sb6.append(map.size());
        sb6.append(" waiting:");
        LinkedList linkedList = g0Var.f229740e;
        sb6.append(linkedList.size());
        m2.j(str, sb6.toString(), null);
        LinkedList linkedList2 = new LinkedList();
        linkedList2.addAll(map.values());
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            g0Var.a(((dj2.m) it.next()).Z1, true, "resetRunningTask");
        }
        return Boolean.valueOf(linkedList.addAll(linkedList2));
    }
}

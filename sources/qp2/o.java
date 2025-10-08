package qp2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import wq4.al2;
import wq4.yq0;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class o extends j {
    public o(al2 al2Var, c65.b bVar, int i16, kotlin.jvm.internal.i iVar) {
        super((i16 & 1) != 0 ? null : al2Var, (i16 & 2) != 0 ? null : bVar);
    }

    public abstract List A(com.tencent.mm.protobuf.f fVar);

    public abstract long B();

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        List listA = A(resp);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            cl2.k.f24702a.n((FinderItem) it.next(), new cl2.i(this.f66557f.f66623d, B()));
        }
        StringBuilder sb6 = new StringBuilder("request: ");
        sb6.append(B());
        sb6.append(", allowSimpleResult: ");
        boolean z16 = this instanceof g32.n1;
        sb6.append(z16);
        sb6.append(", switch: ");
        a20 a20Var = a20.f118939a;
        sb6.append(((Boolean) a20Var.k0().p()).booleanValue());
        m2.j("FinderFeedCgi", sb6.toString(), null);
        a20Var.k0().j();
        ArrayList<FinderItem> arrayList = new ArrayList();
        Iterator it5 = listA.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            zd2 object_extend = ((FinderItem) next).getFeedObject().getObject_extend();
            if (object_extend != null && object_extend.getInteger(40) == 1) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        for (FinderItem finderItem : arrayList) {
            yq0 yq0Var = new yq0();
            m2.j("FinderFeedCgi", "getBatchFeed: ".concat(ah0.v.t(finderItem.getId())), null);
            yq0Var.set(0, Long.valueOf(finderItem.getId()));
            arrayList2.add(yq0Var);
        }
        if (((Boolean) a20.f118939a.k0().p()).booleanValue() && z16 && (!arrayList2.isEmpty())) {
            m2.j("FinderFeedCgi", "listSize: " + arrayList2.size(), null);
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(arrayList2);
            new a(linkedList, this.f338750n, 5).j().K(new n(this));
        }
    }
}

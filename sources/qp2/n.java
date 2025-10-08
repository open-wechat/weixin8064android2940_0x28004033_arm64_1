package qp2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dl.ka;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.d0;
import wk5.n0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class n implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ o f338760a;

    public n(o oVar) {
        this.f338760a = oVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LinkedList<FinderObject> list = ((zq0) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getObjects(...)");
        for (FinderObject finderObject : list) {
            cl2.k kVar = cl2.k.f24702a;
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            FinderItem finderItemA = o30Var.a(finderObject, 0);
            o oVar = this.f338760a;
            kVar.n(finderItemA, new cl2.i(oVar.f66557f.f66623d, oVar.B()));
        }
        LinkedList list2 = ((zq0) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list2, "getObjects(...)");
        ArrayList arrayList = new ArrayList(d0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
        }
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        StringBuilder sb6 = new StringBuilder("");
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            sb6.append(ah0.v.t(((Number) it5.next()).longValue()));
            sb6.append(",");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strW = n0.W(string, ",");
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213397i = strW;
        kaVar.f213390b = 33;
        return Boolean.valueOf(feedUpdateEvent.e());
    }
}

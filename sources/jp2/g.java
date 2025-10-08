package jp2;

import android.content.Context;
import android.view.View;
import gf5.k4;
import gf5.m4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;

/* loaded from: classes9.dex */
public final class g extends b {

    /* renamed from: d, reason: collision with root package name */
    public final o f281713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, z config) {
        super(context, q.f281754g, config);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        this.f281713d = new o(context, a());
    }

    @Override // jp2.b
    public View b(m4 item) {
        kotlin.jvm.internal.o.g(item, "item");
        c cVar = this.f281707c.f281778f;
        f fVar = cVar instanceof f ? (f) cVar : null;
        if (fVar == null) {
            fVar = new f(e.f281711d);
        }
        LinkedList linkedList = item.A;
        kotlin.jvm.internal.o.f(linkedList, "getShowBoxItems(...)");
        List list = (List) fVar.f281712a.invoke(linkedList);
        boolean zIsEmpty = list.isEmpty();
        o oVar = this.f281713d;
        if (zIsEmpty) {
            oVar.c();
            return null;
        }
        int i16 = this.f281707c.f281777e;
        oVar.getClass();
        oVar.c();
        oVar.f281742f = i16;
        List list2 = oVar.f281743g;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((k4) obj).f241516d == 6) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new k((k4) it.next(), oVar.f281741e.getAndIncrement(), null, null));
        }
        ArrayList arrayList3 = (ArrayList) list2;
        arrayList3.addAll(arrayList2);
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            k kVar = (k) it5.next();
            oVar.f281744h.put(Integer.valueOf(kVar.f281721b), kotlinx.coroutines.l.d(us4.m.a(oVar), null, null, new n(oVar, kVar, null), 3, null));
        }
        return oVar;
    }
}

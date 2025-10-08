package qp2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.d0;
import wk5.n0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class v implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v0 f338772a;

    /* renamed from: b */
    public final /* synthetic */ w f338773b;

    public v(v0 v0Var, w wVar) {
        this.f338772a = v0Var;
        this.f338773b = wVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LinkedList<FinderObject> list = ((zq0) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getObjects(...)");
        for (FinderObject finderObject : list) {
            StringBuilder sb6 = new StringBuilder("has contact: ");
            int type = 0;
            sb6.append(finderObject.getContact() != null);
            sb6.append(", contact nickname: ");
            FinderContact contact = finderObject.getContact();
            sb6.append(contact != null ? contact.getNickname() : null);
            sb6.append(", contact isBiz: ");
            FinderContact contact2 = finderObject.getContact();
            sb6.append((contact2 != null ? b32.d.b(contact2, false) : null) != null);
            m2.j("NetSceneFinderFeedBase", sb6.toString(), null);
            cl2.k kVar = cl2.k.f24702a;
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 0);
            v0 v0Var = this.f338772a;
            if (v0Var != null) {
                type = v0Var.getType();
            }
            kVar.n(finderItemA, new cl2.i(type, this.f338773b.P()));
        }
        LinkedList list2 = ((zq0) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list2, "getObjects(...)");
        ArrayList arrayList = new ArrayList(d0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
        }
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        StringBuilder sb7 = new StringBuilder("");
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            sb7.append(ah0.v.t(((Number) it5.next()).longValue()));
            sb7.append(",");
        }
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strW = n0.W(string, ",");
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213397i = strW;
        kaVar.f213390b = 33;
        return Boolean.valueOf(feedUpdateEvent.e());
    }
}

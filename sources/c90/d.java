package c90;

import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigChatroomRecentAt;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@cv4.b
/* loaded from: classes.dex */
public final class d extends bv4.w implements d90.s0 {
    static {
        new a(null);
    }

    public void aa(String str, String str2) {
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        if (str2 == null || wk5.n0.K(str2)) {
            return;
        }
        boolean z16 = qy1.d.g().c(new RepairerConfigChatroomRecentAt()) == 1;
        m2.j("MicroMsg.AtSomeoneRecentFeatureService", "chatroomRecentAtSwitch " + z16, null);
        if (z16) {
            ln4.a aVarA = l73.c.f296390a.a(str);
            if (aVarA == null) {
                aVarA = new ln4.a();
            }
            LinkedList linkedListO = aVarA.o();
            aVarA.k();
            aVarA.o().size();
            if (5 <= linkedListO.size()) {
                linkedListO.removeFirst();
            }
            ln4.b bVar = new ln4.b();
            List listB0 = wk5.n0.b0(str2, new String[]{","}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!kotlin.jvm.internal.o.b("notify@all", (String) next)) {
                    arrayList2.add(next);
                }
            }
            bVar.m(new LinkedList(arrayList2));
            if (bVar.k().isEmpty()) {
                return;
            }
            linkedListO.addLast(bVar);
            m2.j("MicroMsg.AtSomeoneRecentFeatureService", "updateAtSomeoneRecord " + linkedListO.size() + ' ' + str2, null);
            ah0.v.V(new c(str, linkedListO));
        }
    }
}

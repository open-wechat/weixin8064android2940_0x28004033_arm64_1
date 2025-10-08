package wt0;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class p {

    /* renamed from: a */
    public final q3 f417039a;

    /* renamed from: b */
    public final Map f417040b = new HashMap();

    /* renamed from: c */
    public final Map f417041c = new HashMap();

    public p(q3 q3Var, c cVar) {
        this.f417039a = q3Var;
    }

    public void a(String str, o oVar) {
        if (x8.K0(str) || oVar == null) {
            return;
        }
        Map map = this.f417040b;
        List linkedList = (List) ((HashMap) map).get(str);
        if (linkedList == null) {
            linkedList = new LinkedList();
            ((HashMap) map).put(str, linkedList);
        }
        linkedList.add(oVar);
    }

    public void b(String str) {
        if (x8.K0(str)) {
            return;
        }
        List list = (List) ((HashMap) this.f417040b).remove(str);
        if (x8.L0(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((o) it.next()).b();
        }
        list.clear();
    }

    public void c(String str) {
        if (x8.K0(str)) {
            return;
        }
        List list = (List) ((HashMap) this.f417040b).remove(str);
        if (x8.L0(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((o) it.next()).a();
        }
    }

    public boolean d(String str) {
        if (x8.K0(str)) {
            return false;
        }
        return ((HashMap) this.f417041c).containsKey(str);
    }

    public void e(String str) {
        if (x8.K0(str)) {
            return;
        }
        ((HashMap) this.f417041c).remove(str);
    }
}

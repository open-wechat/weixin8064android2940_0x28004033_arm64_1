package k83;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class j2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g3 f287472d;

    public j2(g3 g3Var) {
        this.f287472d = g3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object next;
        List list = (List) obj;
        l83.x xVar = this.f287472d.f287405n;
        kotlin.jvm.internal.o.d(list);
        xVar.getClass();
        int size = list.size();
        List list2 = xVar.f296675c;
        ArrayList arrayList = (ArrayList) list2;
        if (size != arrayList.size()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkAvatarLayoutAdapter", "response list change", null);
            arrayList.clear();
            arrayList.addAll(list);
            if (xVar.f296677e) {
                xVar.f296678f = true;
                xVar.f296677e = false;
            }
            xVar.f296674b.invoke();
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((com.tencent.mm.plugin.multitalk.ui.t) next).a()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z16 = next != null;
        int size2 = list.size();
        for (int i16 = 0; i16 < size2; i16++) {
            if (!kotlin.jvm.internal.o.b(ph5.n0.Y(list2, i16), list.get(i16))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkAvatarLayoutAdapter", "response list change", null);
                ArrayList arrayList2 = (ArrayList) list2;
                arrayList2.clear();
                arrayList2.addAll(list);
                if (z16 != xVar.f296677e) {
                    xVar.f296678f = true;
                    xVar.f296677e = z16;
                }
                xVar.f296674b.invoke();
                return;
            }
        }
    }
}

package cb1;

import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class r2 extends g0 {

    /* renamed from: d */
    public final LinkedList f21662d = new k2(this);

    public w0 n(e eVar, int i16) {
        l2 l2Var = new l2(this, eVar, i16);
        LinkedList linkedList = new LinkedList();
        o(l2Var);
        e eVar2 = e.HIGH;
        LinkedList linkedList2 = this.f21662d;
        if (eVar == eVar2) {
            linkedList2.addFirst(l2Var);
        } else if (eVar == e.LOW) {
            o(l2Var);
            while (linkedList2.peekFirst() != null && ((l2) linkedList2.peekFirst()).f21599f == eVar2) {
                linkedList.addFirst((l2) linkedList2.pollFirst());
            }
            linkedList2.addFirst(l2Var);
            while (linkedList.peekFirst() != null) {
                linkedList2.addFirst((l2) linkedList.pollFirst());
            }
        } else {
            linkedList2.addLast(l2Var);
        }
        return l2Var;
    }

    public final void o(l2 l2Var) {
        Map map;
        long jLongValue;
        e eVar = l2Var.f21599f;
        e eVar2 = e.TAIL;
        if (eVar == eVar2) {
            return;
        }
        LinkedList linkedList = this.f21662d;
        l2 l2Var2 = (l2) linkedList.peekFirst();
        if (l2Var2 == null || l2Var2.f21599f != eVar2 || l2Var.f21602i == l2Var2.f21602i) {
            return;
        }
        Runnable runnable = l2Var2.f21604n;
        if (runnable != null) {
            x3.l(runnable);
            l2Var2.f21604n = null;
        }
        linkedList.removeFirst();
        if (l2Var2.f21603m == 1 && (map = l2Var2.f21601h) != null && map.containsKey("key_show_duration_after_intercepted")) {
            try {
                jLongValue = ((Long) l2Var2.f21601h.get("key_show_duration_after_intercepted")).longValue();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.StackedBlinkingCapsuleBarPart", "checkInterceptTheTailPrior get duration exp:%s", e16);
                jLongValue = 0;
            }
            if (jLongValue > 0) {
                l2Var2.f21601h.put("key_show_duration", Long.valueOf(jLongValue));
                linkedList.addLast(l2Var2);
                linkedList.size();
            }
        }
    }
}

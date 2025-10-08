package t91;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class s0 {
    public s0(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = x0.N.entrySet().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                Map.Entry entry = (Map.Entry) next;
                Object key = entry.getKey();
                kotlin.jvm.internal.o.f(key, "<get-key>(...)");
                if (x0.K.containsKey((String) key) && x0.P != null) {
                    arrayList.add(entry.getValue());
                    it.remove();
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            try {
                ((Runnable) it5.next()).run();
            } catch (Exception e16) {
                m2.e("MicroMsg.MagicSclMBFrameBiz", "Error executing runnable", e16);
            }
        }
    }
}

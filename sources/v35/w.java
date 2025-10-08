package v35;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class w implements wb5.f {
    public void b(String hostRoomId) {
        kotlin.jvm.internal.o.g(hostRoomId, "hostRoomId");
        ArrayList arrayList = k.f378087h;
        Iterator it = k.f378087h.iterator();
        while (it.hasNext()) {
            j jVar = (j) ((wb5.e) it.next());
            jVar.getClass();
            k kVar = jVar.f378086a;
            if (kotlin.jvm.internal.o.b(kVar.f186947d.v(), hostRoomId)) {
                ArrayList arrayList2 = k.f378087h;
                m2.j("Finder.FinderLiveTipsBarProcessor", "finderLiveTipsNotifier hostRoomId:".concat(hostRoomId), null);
                ah0.v.V(new i(kVar));
            }
        }
    }
}

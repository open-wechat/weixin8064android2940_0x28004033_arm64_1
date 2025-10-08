package g92;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import pj0.p;
import pj0.u;

/* loaded from: classes13.dex */
public final class e implements p {

    /* renamed from: a */
    public final /* synthetic */ g f236855a;

    /* renamed from: b */
    public final /* synthetic */ a f236856b;

    public e(g gVar, a aVar) {
        this.f236855a = gVar;
        this.f236856b = aVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, u status) {
        ArrayList<a> arrayList;
        j task = (j) dVar;
        o.g(task, "task");
        o.g(status, "status");
        g gVar = g.f236858e;
        m2.j("Finder.FinderLiveLikeActionMgr", "task callback " + status, null);
        u uVar = u.f327774f;
        g gVar2 = this.f236855a;
        if (status != uVar) {
            x3.l(gVar2.f236862d);
            x3.i(gVar2.f236862d, jm2.a.f281041a);
            return;
        }
        gVar2.getClass();
        a aVar = this.f236856b;
        boolean z16 = aVar instanceof c;
        ConcurrentLinkedQueue concurrentLinkedQueue = gVar2.f236860b;
        if (z16) {
            arrayList = new ArrayList();
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                a aVar2 = (a) next;
                if ((aVar2 instanceof c ? (c) aVar2 : null) != null && aVar.f236848c > aVar2.f236848c) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            for (a aVar3 : arrayList) {
                m2.j("Finder.FinderLiveLikeActionMgr", "drop action now action " + aVar + ' ' + aVar3, null);
                concurrentLinkedQueue.remove(aVar3);
            }
        }
        gVar2.a();
    }
}

package pj0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f327732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f327733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f327734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f327735g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, d dVar, boolean z16, p pVar) {
        super(0);
        this.f327732d = oVar;
        this.f327733e = dVar;
        this.f327734f = z16;
        this.f327735g = pVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        d dVar;
        Object next;
        Object next2;
        o oVar = this.f327732d;
        Iterator it = oVar.f327757e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dVar = this.f327733e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((d) ((q) next).f327759a).d(), dVar.d())) {
                break;
            }
        }
        q qVar = (q) next;
        p pVar = this.f327735g;
        if (qVar != null) {
            boolean zC = ((d) qVar.f327759a).c(dVar);
            Queue queue = qVar.f327760b;
            if (zC) {
                queue.clear();
            }
            if (pVar != null) {
                queue.add(pVar);
            }
            m2.j("MicroMsg.Loader.DefaultTaskLoader", oVar.f() + "this task already in task in mPendingQueue " + dVar + ' ' + dVar.d() + " callback=" + pVar + " callback size=" + queue.size(), null);
            oVar.c();
        } else {
            Iterator it5 = oVar.f327758f.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                if (kotlin.jvm.internal.o.b(((d) ((q) next2).f327759a).d(), dVar.d())) {
                    break;
                }
            }
            q qVar2 = (q) next2;
            if (qVar2 != null) {
                boolean zC2 = ((d) qVar2.f327759a).c(dVar);
                Queue queue2 = qVar2.f327760b;
                if (zC2) {
                    queue2.clear();
                }
                if (pVar != null) {
                    queue2.add(pVar);
                }
                m2.j("MicroMsg.Loader.DefaultTaskLoader", oVar.f() + "this task already in task in mRunningQueue " + dVar + ' ' + dVar.d() + " callback=" + pVar + " callback size=" + queue2.size(), null);
                oVar.c();
            } else {
                m2.j("MicroMsg.Loader.DefaultTaskLoader", oVar.f() + " task in mRunningQueue %s %s", dVar, dVar.d());
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                if (pVar != null) {
                    concurrentLinkedQueue.add(pVar);
                }
                boolean z16 = this.f327734f;
                LinkedList linkedList = oVar.f327757e;
                if (z16) {
                    linkedList.addFirst(new q(dVar, concurrentLinkedQueue));
                } else {
                    linkedList.add(new q(dVar, concurrentLinkedQueue));
                }
                oVar.c();
            }
        }
        return f0.f319900a;
    }
}

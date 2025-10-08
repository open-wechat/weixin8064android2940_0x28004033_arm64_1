package pj0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes7.dex */
public final class o implements c {

    /* renamed from: a */
    public final qj0.e f327753a;

    /* renamed from: b */
    public a f327754b;

    /* renamed from: c */
    public a f327755c;

    /* renamed from: d */
    public final LinkedList f327756d;

    /* renamed from: e */
    public final LinkedList f327757e;

    /* renamed from: f */
    public final LinkedList f327758f;

    public o(qj0.e configuration) {
        kotlin.jvm.internal.o.g(configuration, "configuration");
        this.f327753a = configuration;
        this.f327756d = new LinkedList();
        this.f327757e = new LinkedList();
        this.f327758f = new LinkedList();
    }

    public final void a(d t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        b(t16, null);
    }

    public final void b(d t16, p pVar) {
        kotlin.jvm.internal.o.g(t16, "t");
        ah0.v.V(new e(this, t16, false, pVar));
    }

    public final boolean c() throws Throwable {
        LinkedList linkedList = this.f327757e;
        if (linkedList.size() <= 0) {
            m2.j("MicroMsg.Loader.DefaultTaskLoader", f() + "DefaultTaskLoader mPendingQueue is empty", null);
            return false;
        }
        LinkedList linkedList2 = this.f327758f;
        int size = linkedList2.size();
        qj0.e eVar = this.f327753a;
        if (size >= ((qj0.g) eVar).f337591d) {
            return false;
        }
        Object objRemove = linkedList.remove(0);
        kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
        q qVar = (q) objRemove;
        linkedList2.add(qVar);
        boolean zA = ((qj0.g) eVar).f337588a.a((d) qVar.f327759a);
        Object obj = qVar.f327759a;
        if (zA) {
            d(new w((d) obj, this, new h(this)));
            return true;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f());
        sb6.append(" block retryStrategy ");
        sb6.append(obj);
        sb6.append(" callback size=");
        Queue<p> queue = qVar.f327760b;
        sb6.append(queue.size());
        m2.s("MicroMsg.Loader.DefaultTaskLoader", sb6.toString(), null);
        for (p pVar : queue) {
            if (pVar != null) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type T of com.tencent.mm.loader.loader.LoaderCore.callPrepareInUI$lambda$1");
                pVar.a((d) obj, u.f327773e);
            }
        }
        return true;
    }

    public void d(Runnable runnable) throws Throwable {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        if (this.f327754b == null) {
            qj0.g gVar = (qj0.g) this.f327753a;
            StringBuilder sb6 = new StringBuilder("pool light poolSize ");
            qj0.h hVar = gVar.f337589b;
            sb6.append(hVar.f337594a);
            sb6.append(" priority ");
            int i16 = hVar.f337594a;
            sb6.append(i16);
            sb6.append(" name: ");
            String str = gVar.f337592e;
            sb6.append(str);
            m2.j(gVar.f337593f, sb6.toString(), null);
            this.f327754b = new qj0.c(str, i16, i16, new uj0.a());
        }
        a aVar = this.f327754b;
        if (aVar != null) {
            ((qj0.c) aVar).execute(runnable);
        }
    }

    public final boolean e(d t16) {
        Object next;
        kotlin.jvm.internal.o.g(t16, "t");
        Iterator it = this.f327758f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((d) ((q) next).f327759a).d(), t16.d())) {
                break;
            }
        }
        return ((q) next) != null;
    }

    public final String f() {
        return "name:" + ((qj0.g) this.f327753a).f337592e + "_this:" + hashCode() + '_';
    }

    public final void g(p callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new k(this, callback));
    }
}

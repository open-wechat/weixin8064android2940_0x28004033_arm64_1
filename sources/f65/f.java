package f65;

import e65.m;
import e65.p;
import e65.q;
import e65.r;
import java.util.Stack;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a65.a f226145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f226146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RuntimeException f226147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f226148g;

    public f(h hVar, a65.a aVar, Object obj, RuntimeException runtimeException) {
        this.f226148g = hVar;
        this.f226145d = aVar;
        this.f226146e = obj;
        this.f226147f = runtimeException;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f226148g.f226150b != null) {
            e65.h hVar = (e65.h) this.f226148g.f226150b;
            hVar.getClass();
            ThreadLocal threadLocal = r.f219460b.f219461a;
            Stack stack = (Stack) threadLocal.get();
            if (stack == null) {
                stack = new Stack();
                threadLocal.set(stack);
            }
            stack.push(hVar.f219417a);
        }
        try {
            Object objCall = this.f226145d.call(this.f226146e);
            if (this.f226148g.f226150b != null) {
                e65.h hVar2 = (e65.h) this.f226148g.f226150b;
                hVar2.getClass();
                ((Stack) r.f219460b.f219461a.get()).pop();
                synchronized (hVar2.f219417a) {
                    q qVar = hVar2.f219417a;
                    m mVar = qVar.f219448o;
                    qVar.f219448o = null;
                    if (!qVar.f219445i) {
                        hVar2.f219417a.A(objCall);
                    }
                    hVar2.f219417a.getClass();
                    if (hVar2.f219417a.f219441e == p.Interrupted) {
                        d65.b.b("Vending.Pipeline", "interrupted, just return", new Object[0]);
                        return;
                    }
                    if (hVar2.f219417a.f219441e == p.Pausing) {
                        d65.b.b("Vending.Pipeline", "pausing, just return.", new Object[0]);
                        return;
                    }
                    d65.b.b("Vending.Pipeline", "last one resolved, dequeue next.", new Object[0]);
                    hVar2.f219417a.f219441e = p.Resolved;
                    synchronized (hVar2.f219417a) {
                    }
                    hVar2.f219417a.d();
                }
            }
        } catch (ClassCastException e16) {
            this.f226147f.initCause(e16);
            throw this.f226147f;
        }
    }
}

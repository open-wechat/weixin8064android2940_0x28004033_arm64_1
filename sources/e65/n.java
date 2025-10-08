package e65;

import android.util.Pair;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class n implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f219432a;

    public n(q qVar) {
        this.f219432a = qVar;
    }

    @Override // e65.b
    public void a(Object obj) {
        synchronized (this.f219432a) {
            if (this.f219432a.f219441e == p.Interrupted) {
                d65.b.b("Vending.Pipeline", "interrupted, skip this interrupt.", new Object[0]);
                return;
            }
            q qVar = this.f219432a;
            if (!(qVar.f219448o != null) && qVar.f219441e != p.Pausing) {
                d65.b.b("Vending.Pipeline", "interrupt not in func scope or pending, skip this retryOrInterrupt.", new Object[0]);
                return;
            }
            d65.b.b("Vending.Pipeline", "interrupt Pipeline(%s)", this.f219432a);
            this.f219432a.e(false);
            q qVar2 = this.f219432a;
            qVar2.f219457x = true;
            qVar2.f219459z = obj;
            List list = qVar2.f219454u;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.f219432a.g((Pair) it.next(), obj);
                }
            }
        }
    }

    @Override // e65.b
    public void b() {
        synchronized (this.f219432a) {
            d();
        }
    }

    @Override // e65.b
    public void c(Object... objArr) {
        Object obj;
        Object obj2;
        synchronized (this.f219432a) {
            if (this.f219432a.f219441e != p.Pausing) {
                d65.b.b("Vending.Pipeline", "state is not pausing %s, skip this wormhole", this.f219432a.f219441e);
                return;
            }
            q qVar = this.f219432a;
            if (objArr.length == 0) {
                obj = null;
            } else if (objArr.length == 1) {
                obj = objArr[0];
            } else {
                h65.k kVar = new h65.k();
                kVar.f259497a = objArr;
                obj = kVar;
            }
            qVar.A(obj);
            Object[] objArr2 = new Object[2];
            q qVar2 = this.f219432a;
            objArr2[0] = qVar2;
            synchronized (qVar2) {
                obj2 = qVar2.f219446m;
            }
            objArr2[1] = obj2 != null ? String.valueOf(obj2.hashCode()) : null;
            d65.b.b("Vending.Pipeline", "pipline(%s) wormhole(%s).", objArr2);
            resume();
        }
    }

    public final void d() {
        synchronized (this.f219432a) {
            if (this.f219432a.f219441e != p.Interrupted && this.f219432a.f219441e != p.Idle) {
                q qVar = this.f219432a;
                if (!(qVar.f219448o != null)) {
                    d65.b.a("Vending.Pipeline", "you are using mario().pause() out of a functional scope on %s!", qVar);
                    return;
                }
                if (qVar.f219451r == u.b()) {
                    this.f219432a.f219441e = p.Pausing;
                    return;
                } else {
                    d65.b.a("Vending.Pipeline", "you are using mario().pause() out of calling thread on %s!", this.f219432a);
                    return;
                }
            }
            d65.b.c("Vending.Pipeline", "current is state(%s), ignore pause.", this.f219432a.f219441e);
        }
    }

    @Override // e65.b
    public void resume() {
        synchronized (this.f219432a) {
            boolean z16 = true;
            if (this.f219432a.f219441e != p.Pausing) {
                d65.b.a("Vending.Pipeline", "this Pipeline(%s) is not pausing! why call resume?", this.f219432a);
                return;
            }
            q qVar = this.f219432a;
            if (qVar.f219448o != null) {
                qVar.f219441e = p.Invoking;
            } else {
                qVar.f219441e = p.Resolved;
            }
            synchronized (this.f219432a) {
            }
            if (this.f219432a.f219451r != u.b()) {
                z16 = false;
            }
            if (!z16) {
                this.f219432a.d();
            }
        }
    }
}

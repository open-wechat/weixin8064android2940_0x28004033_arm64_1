package i6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes15.dex */
public class m {

    /* renamed from: f, reason: collision with root package name */
    public static final ExecutorService f267158f;

    /* renamed from: g, reason: collision with root package name */
    public static final Executor f267159g;

    /* renamed from: h, reason: collision with root package name */
    public static final Executor f267160h;

    /* renamed from: a, reason: collision with root package name */
    public final Object f267161a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f267162b;

    /* renamed from: c, reason: collision with root package name */
    public Object f267163c;

    /* renamed from: d, reason: collision with root package name */
    public Exception f267164d;

    /* renamed from: e, reason: collision with root package name */
    public List f267165e;

    static {
        f fVar = f.f267147c;
        f267158f = fVar.f267148a;
        f267159g = fVar.f267149b;
        f267160h = c.f267142b.f267145a;
        new m((Object) null);
        new m(Boolean.TRUE);
        new m(Boolean.FALSE);
        new m(true);
    }

    public m() {
        this.f267161a = new Object();
        this.f267165e = new ArrayList();
    }

    public m a(h hVar, Executor executor, g gVar) {
        boolean z16;
        n nVar = new n();
        synchronized (this.f267161a) {
            synchronized (this.f267161a) {
                z16 = this.f267162b;
            }
            if (!z16) {
                ((ArrayList) this.f267165e).add(new j(this, nVar, hVar, executor, gVar));
            }
        }
        if (z16) {
            try {
                executor.execute(new k(gVar, nVar, hVar, this));
            } catch (Exception e16) {
                nVar.a(new i(e16));
            }
        }
        return nVar.f267166a;
    }

    public final void b() {
        synchronized (this.f267161a) {
            Iterator it = this.f267165e.iterator();
            while (it.hasNext()) {
                try {
                    ((h) it.next()).a(this);
                } catch (RuntimeException e16) {
                    throw e16;
                } catch (Exception e17) {
                    throw new RuntimeException(e17);
                }
            }
            this.f267165e = null;
        }
    }

    public boolean c(Object obj) {
        synchronized (this.f267161a) {
            if (this.f267162b) {
                return false;
            }
            this.f267162b = true;
            this.f267163c = obj;
            this.f267161a.notifyAll();
            b();
            return true;
        }
    }

    public m(Object obj) {
        this.f267161a = new Object();
        this.f267165e = new ArrayList();
        c(obj);
    }

    public m(boolean z16) {
        Object obj = new Object();
        this.f267161a = obj;
        this.f267165e = new ArrayList();
        if (z16) {
            synchronized (obj) {
                if (!this.f267162b) {
                    this.f267162b = true;
                    obj.notifyAll();
                    b();
                }
            }
            return;
        }
        c(null);
    }
}

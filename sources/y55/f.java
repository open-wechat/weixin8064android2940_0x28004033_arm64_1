package y55;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public abstract class f implements c65.b {

    /* renamed from: d */
    public final c65.c f430108d = new c65.c();

    /* renamed from: e */
    public final c65.c f430109e;

    /* renamed from: f */
    public final Map f430110f;

    /* renamed from: g */
    public final byte[] f430111g;

    /* renamed from: h */
    public final com.tencent.mm.vending.base.a f430112h;

    /* renamed from: i */
    public final AtomicBoolean f430113i;

    /* renamed from: m */
    public volatile boolean f430114m;

    /* renamed from: n */
    public final Map f430115n;

    /* renamed from: o */
    public b65.a f430116o;

    /* renamed from: p */
    public Context f430117p;

    public f() {
        c65.c cVar = new c65.c();
        this.f430109e = cVar;
        this.f430110f = new ConcurrentHashMap();
        this.f430111g = new byte[0];
        a aVar = new a(this);
        this.f430112h = aVar;
        this.f430113i = new AtomicBoolean(false);
        this.f430114m = false;
        this.f430115n = new HashMap();
        cVar.keep(aVar);
        aVar.addVendingDataResolvedCallback(new b(this));
    }

    public void a(Class cls, e eVar) {
        HashMap map = (HashMap) this.f430115n;
        z55.a cVar = (z55.d) map.get(cls);
        if (cVar == null) {
            cVar = new c(this, f65.d.f226142a);
            map.put(cls, cVar);
        }
        z55.b bVar = new z55.b(eVar, cVar);
        synchronized (cVar) {
            cVar.f442006d.add(bVar);
        }
        Object objPeek = this.f430112h.peek(cls);
        if (objPeek != null) {
            eVar.a(objPeek);
        }
    }

    public final void b() {
        if (Looper.myLooper() != this.f430112h.getLooper() || this.f430113i.get()) {
            return;
        }
        d65.b.a("Vending.Interactor", "This interactor has not call onCreate() yet! Interactor : %s", this);
    }

    public Object c(Class cls) {
        b();
        if (Looper.myLooper() == Looper.getMainLooper() && !this.f430114m) {
            synchronized (this.f430111g) {
                if (!this.f430114m) {
                    try {
                        this.f430111g.wait();
                    } catch (InterruptedException e16) {
                        Object[] objArr = new Object[0];
                        if (d65.b.f208441a != null) {
                            m2.n("Vending.Interactor", e16, "", objArr);
                        }
                    }
                }
            }
        }
        return this.f430112h.get(cls);
    }

    public void d() {
        this.f430113i.set(true);
    }

    public void e() {
        this.f430108d.dead();
        this.f430109e.dead();
    }

    public void f(Class cls) {
        b();
        this.f430112h.request(cls);
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f430108d.keep(aVar);
    }
}

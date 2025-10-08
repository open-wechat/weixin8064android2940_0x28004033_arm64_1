package h85;

import android.util.ArrayMap;
import android.util.SparseArray;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class j implements Closeable {

    /* renamed from: d */
    public final x0 f259941d;

    /* renamed from: e */
    public final SparseArray f259942e;

    /* renamed from: f */
    public final ArrayMap f259943f;

    /* renamed from: g */
    public volatile boolean f259944g;

    public j(x0 glScope) {
        o.g(glScope, "glScope");
        this.f259941d = glScope;
        this.f259942e = new SparseArray();
        this.f259943f = new ArrayMap();
    }

    public final synchronized void a(int i16, h infoProvider) {
        o.g(infoProvider, "infoProvider");
        if (this.f259944g) {
            n85.c.f309425a.i("MicroMsg.MTR.RenderTargetHolder", "already closed", new Object[0]);
            return;
        }
        g gVar = (g) this.f259942e.get(i16);
        if (gVar != null) {
            n85.c.f309425a.w("MicroMsg.MTR.RenderTargetHolder", "arrayMap already has " + i16 + " key", new Object[0]);
            if (o.b(gVar.a(), infoProvider)) {
                n85.c.f309425a.i("MicroMsg.MTR.RenderTargetHolder", "already has same targetHolder register", new Object[0]);
                return;
            }
            l.d(this.f259941d, null, null, new i(gVar, null), 3, null);
        }
        this.f259942e.put(i16, new g(i16, new WeakReference(infoProvider), null, null, false, 28, null));
    }

    public final synchronized void b(int i16, h infoProvider) {
        o.g(infoProvider, "infoProvider");
        g gVar = (g) this.f259942e.get(i16);
        f0 f0Var = null;
        if (gVar != null) {
            if (!o.b(gVar.a(), infoProvider)) {
                gVar = null;
            }
            if (gVar != null) {
                n85.c.f309425a.i("MicroMsg.MTR.RenderTargetHolder", "unbindOutput " + infoProvider + ", " + i16, new Object[0]);
                gVar.f259939e = false;
                l.d(this.f259941d, null, null, new i(gVar, null), 3, null);
                this.f259942e.remove(i16);
                f0Var = f0.f319900a;
            }
        }
        if (f0Var == null) {
            n85.c.f309425a.a("MicroMsg.MTR.RenderTargetHolder", "unbind renderTarget not match current", new Object[0]);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f259944g = true;
        this.f259943f.clear();
        this.f259942e.clear();
    }
}

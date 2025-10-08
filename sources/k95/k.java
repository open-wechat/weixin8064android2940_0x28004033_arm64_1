package k95;

import android.util.ArrayMap;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class k implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f287893d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f287894e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayMap f287895f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f287896g;

    public k(x0 glScope) {
        o.g(glScope, "glScope");
        this.f287893d = glScope;
        this.f287894e = new SparseArray();
        this.f287895f = new ArrayMap();
    }

    public final synchronized void a(int i16, h infoProvider) {
        o.g(infoProvider, "infoProvider");
        if (this.f287896g) {
            m2.j("MicroMsg.MTR.RenderTargetHolder", "already closed", null);
            return;
        }
        g gVar = (g) this.f287894e.get(i16);
        if (gVar != null) {
            m2.s("MicroMsg.MTR.RenderTargetHolder", "arrayMap already has " + i16 + " key", null);
            if (o.b(gVar.a(), infoProvider)) {
                m2.j("MicroMsg.MTR.RenderTargetHolder", "already has same targetHolder register", null);
                return;
            }
            l.d(this.f287893d, null, null, new j(gVar, null), 3, null);
        }
        g gVar2 = new g(i16, new WeakReference(infoProvider), null, null, false, 28, null);
        m2.j("MicroMsg.MTR.RenderTargetHolder", "bindOutput " + infoProvider + ", " + i16 + ',' + gVar2, null);
        this.f287894e.put(i16, gVar2);
    }

    public final synchronized g b(int i16, String info) {
        o.g(info, "info");
        m2.j("MicroMsg.MTR.RenderTargetHolder", "getRenderTarget " + i16 + " (" + info + ") and " + this.f287894e.get(i16), null);
        return (g) this.f287894e.get(i16);
    }

    public final synchronized void c(int i16, h infoProvider) {
        o.g(infoProvider, "infoProvider");
        g gVar = (g) this.f287894e.get(i16);
        f0 f0Var = null;
        if (gVar != null) {
            if (!o.b(gVar.a(), infoProvider)) {
                gVar = null;
            }
            if (gVar != null) {
                m2.j("MicroMsg.MTR.RenderTargetHolder", "unbindOutput " + infoProvider + ", " + i16, null);
                gVar.f287890e = false;
                l.d(this.f287893d, null, null, new j(gVar, null), 3, null);
                this.f287894e.remove(i16);
                f0Var = f0.f319900a;
            }
        }
        if (f0Var == null) {
            m2.o("MicroMsg.MTR.RenderTargetHolder", "unbind renderTarget not match current", new Object[0]);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f287896g = true;
        this.f287895f.clear();
        SparseArray sparseArray = this.f287894e;
        SparseArray sparseArrayClone = sparseArray.clone();
        o.f(sparseArrayClone, "clone(...)");
        sparseArray.clear();
        l.d(this.f287893d, null, null, new i(sparseArrayClone, null), 3, null);
    }
}

package d85;

import android.opengl.EGL14;
import java.io.Closeable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public final class k implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final Set f209095d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    public final e85.e f209096e;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f209097f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f209098g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f209099h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f209100i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f209101m;

    /* renamed from: n, reason: collision with root package name */
    public final i85.h f209102n;

    /* renamed from: o, reason: collision with root package name */
    public final i85.b f209103o;

    /* renamed from: p, reason: collision with root package name */
    public final h85.j f209104p;

    public k() {
        e85.e eVar = new e85.e(0, "gl_main", 1, null);
        eVar.A(EGL14.EGL_NO_CONTEXT);
        b(this, eVar, null, 1, 1, null);
        this.f209096e = eVar;
        x0 x0VarA = y0.a(eVar.plus(r3.a(null, 1, null)));
        this.f209097f = x0VarA;
        oh5.i iVar = oh5.i.f319904e;
        this.f209098g = oh5.h.b(iVar, new f(this));
        this.f209099h = oh5.h.b(iVar, new g(this));
        this.f209100i = oh5.h.b(iVar, new i(this));
        this.f209101m = oh5.h.b(iVar, new j(this));
        i85.h hVar = new i85.h(eVar);
        a(hVar, eVar, 0);
        this.f209102n = hVar;
        i85.b bVar = new i85.b();
        b(this, bVar, null, 0, 1, null);
        this.f209103o = bVar;
        h85.j jVar = new h85.j(x0VarA);
        b(this, jVar, null, 0, 3, null);
        this.f209104p = jVar;
    }

    public static /* synthetic */ Object b(k kVar, Object obj, th5.l lVar, int i16, int i17, Object obj2) {
        if ((i17 & 1) != 0) {
            lVar = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 1;
        }
        kVar.a(obj, lVar, i16);
        return obj;
    }

    public final Object a(Object obj, th5.l lVar, int i16) {
        if ((obj instanceof Closeable ? (Closeable) obj : null) != null) {
            n85.c.f309425a.i("MicroMsg.MVR.RenderComponentManager", "register " + obj, new Object[0]);
            this.f209095d.add(new b((Closeable) obj, lVar, i16));
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        n85.c.f309425a.i("MicroMsg.MVR.RenderComponentManager", "close", new Object[0]);
        kotlinx.coroutines.l.d(y0.b(), null, null, new d(this, null), 3, null);
    }
}

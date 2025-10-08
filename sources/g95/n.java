package g95;

import android.opengl.EGL14;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public final class n implements Closeable {

    /* renamed from: d */
    public final Set f236921d = new LinkedHashSet();

    /* renamed from: e */
    public final h95.e f236922e;

    /* renamed from: f */
    public final x0 f236923f;

    /* renamed from: g */
    public final oh5.g f236924g;

    /* renamed from: h */
    public final oh5.g f236925h;

    /* renamed from: i */
    public final oh5.g f236926i;

    /* renamed from: m */
    public final oh5.g f236927m;

    /* renamed from: n */
    public final l95.h f236928n;

    /* renamed from: o */
    public final l95.b f236929o;

    /* renamed from: p */
    public final k95.k f236930p;

    public n() {
        h95.e eVar = new h95.e(0, "gl_main", 1, null);
        eVar.B(EGL14.EGL_NO_CONTEXT);
        b(this, eVar, null, 1, 1, null);
        this.f236922e = eVar;
        x0 x0VarA = y0.a(eVar.plus(r3.a(null, 1, null)));
        this.f236923f = x0VarA;
        oh5.i iVar = oh5.i.f319904e;
        this.f236924g = oh5.h.b(iVar, new i(this));
        this.f236925h = oh5.h.b(iVar, new j(this));
        this.f236926i = oh5.h.b(iVar, new l(this));
        this.f236927m = oh5.h.b(iVar, new m(this));
        l95.h hVar = new l95.h(eVar);
        a(hVar, eVar, 0);
        this.f236928n = hVar;
        l95.b bVar = new l95.b();
        b(this, bVar, null, 0, 1, null);
        this.f236929o = bVar;
        k95.k kVar = new k95.k(x0VarA);
        b(this, kVar, null, 0, 1, null);
        this.f236930p = kVar;
    }

    public static /* synthetic */ Object b(n nVar, Object obj, th5.l lVar, int i16, int i17, Object obj2) {
        if ((i17 & 1) != 0) {
            lVar = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 1;
        }
        nVar.a(obj, lVar, i16);
        return obj;
    }

    public final Object a(Object obj, th5.l lVar, int i16) {
        if ((obj instanceof Closeable ? (Closeable) obj : null) != null) {
            m2.j("MicroMsg.MVR.RenderComponentManager", "register " + obj, null);
            this.f236921d.add(new b((Closeable) obj, lVar, i16));
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MVR.RenderComponentManager", "close", null);
        kotlinx.coroutines.l.d(y0.b(), null, null, new g(this, null), 3, null);
    }
}

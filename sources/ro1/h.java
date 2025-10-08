package ro1;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.y0;
import oh5.n;
import th5.l;
import to1.m;
import yo1.j;

/* loaded from: classes13.dex */
public final class h implements Closeable {

    /* renamed from: d */
    public final Set f347624d = new LinkedHashSet();

    /* renamed from: e */
    public boolean f347625e = true;

    /* renamed from: f */
    public final to1.f f347626f;

    /* renamed from: g */
    public final j f347627g;

    /* renamed from: h */
    public final yo1.b f347628h;

    /* renamed from: i */
    public final uo1.e f347629i;

    /* renamed from: m */
    public final oh5.g f347630m;

    /* renamed from: n */
    public final oh5.g f347631n;

    public h() {
        um0.h hVar;
        to1.f fVar = new to1.f();
        m2.j("MicroMsg.MTR.GLDispatcher", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        m2.j("MicroMsg.MTR.GLDispatcher", "create new worker", null);
        qo1.f fVar2 = new qo1.f(0, 1, null);
        qo1.f fVar3 = fVar.f366153e;
        EGLContext eGLContext = (fVar3 == null || (hVar = fVar3.f338361e) == null || (eGLContext = hVar.f374258c) == null) ? EGL14.EGL_NO_CONTEXT : eGLContext;
        m2.j(fVar2.f338357a, "bindGLEnvironment", null);
        ((HandlerThread) ((n) fVar2.f338359c).getValue()).start();
        ((Handler) ((n) fVar2.f338360d).getValue()).post(new qo1.b(fVar2, eGLContext));
        fVar.f366153e = fVar2;
        m2.j("MicroMsg.MTR.GLDispatcher", "create main GLThread", null);
        a(this, fVar, null, 1, 1, null);
        this.f347626f = fVar;
        j jVar = new j(fVar);
        a(this, jVar, fVar.plus(m.f366162f), 0, 2, null);
        this.f347627g = jVar;
        yo1.b bVar = new yo1.b();
        a(this, bVar, null, 0, 3, null);
        this.f347628h = bVar;
        uo1.e eVar = new uo1.e(y0.a(fVar.plus(r3.a(null, 1, null))));
        a(this, eVar, null, 0, 3, null);
        this.f347629i = eVar;
        this.f347630m = oh5.h.a(new e(this));
        this.f347631n = oh5.h.a(new g(this));
        oh5.h.a(new f(this));
    }

    public static Object a(h hVar, Object obj, l lVar, int i16, int i17, Object obj2) {
        if ((i17 & 1) != 0) {
            lVar = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        hVar.getClass();
        if ((obj instanceof Closeable ? (Closeable) obj : null) != null) {
            m2.j("MicroMsg.MTR.MTRContext", "register " + obj, null);
            hVar.f347624d.add(new b((Closeable) obj, lVar, i16));
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.MTRContext", "close", null);
        this.f347625e = false;
        kotlinx.coroutines.l.d(y0.b(), null, null, new d(this, null), 3, null);
    }
}

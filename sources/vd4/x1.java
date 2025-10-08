package vd4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class x1 {

    /* renamed from: a */
    public final di5.p f381146a;

    /* renamed from: b */
    public c0 f381147b;

    /* renamed from: c */
    public d2 f381148c;

    /* renamed from: d */
    public n0 f381149d;

    /* renamed from: e */
    public h f381150e;

    public x1(di5.p queueScope) {
        kotlin.jvm.internal.o.g(queueScope, "queueScope");
        this.f381146a = queueScope;
    }

    public final void a(q qVar, int i16) {
        if (qVar == null) {
            m2.e("MicroMsg.VoipWindowsSurfaceRenderer", "add a null surface", null);
            return;
        }
        m2.o("MicroMsg.VoipWindowsSurfaceRenderer", "add render surface renderSide " + i16 + " and :" + qVar, new Object[0]);
        d2 d2Var = this.f381148c;
        if (d2Var != null) {
            d2Var.a(qVar, i16);
        }
        n0 n0Var = this.f381149d;
        if (n0Var != null) {
            n0Var.a(qVar, i16);
        }
    }

    public final boolean b(q glSurface) {
        boolean z16;
        Object obj;
        um0.h hVar;
        kotlin.jvm.internal.o.g(glSurface, "glSurface");
        c0 c0Var = this.f381147b;
        if (c0Var == null) {
            return false;
        }
        m2.j("MicroMsg.PboSurfaceRender", "createSurface:" + glSurface, null);
        if (!glSurface.b()) {
            return false;
        }
        synchronized (glSurface.f381118f) {
            z16 = glSurface.f381117e;
        }
        if (z16 || (obj = glSurface.f381114b) == null || (hVar = c0Var.f380986d) == null) {
            return false;
        }
        m2.j("MicroMsg.PboSurfaceRender", "start createEGLSurface:" + obj.hashCode(), null);
        glSurface.f381115c = um0.i.f374260a.i(hVar.f374256a, obj);
        glSurface.c(false);
        m2.j("MicroMsg.PboSurfaceRender", "createSurface finished:" + obj.hashCode() + ", " + glSurface.a().hashCode(), null);
        return true;
    }

    public final void c(q qVar, int i16) {
        if (qVar == null) {
            m2.e("MicroMsg.VoipWindowsSurfaceRenderer", "remove a null surface", null);
            return;
        }
        d2 d2Var = this.f381148c;
        if (d2Var != null) {
            d2Var.g(qVar, i16);
        }
        n0 n0Var = this.f381149d;
        if (n0Var != null) {
            n0Var.g(qVar, i16);
        }
    }

    public final void d() {
        d2 d2Var = this.f381148c;
        if (d2Var != null) {
            d2Var.j();
        }
        n0 n0Var = this.f381149d;
        if (n0Var != null) {
            n0Var.j();
        }
    }
}

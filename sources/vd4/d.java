package vd4;

import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f381003d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(0);
        this.f381003d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        EGLSurface eGLSurface;
        m2.j("MicroMsg.EncodeWindowSurfaceRenderer", "createEGLContext create surface", null);
        h hVar = this.f381003d;
        if (hVar.f381021x) {
            um0.g gVar = um0.i.f374260a;
            EGLContext eGLContext = hVar.f381007u;
            kotlin.jvm.internal.o.d(eGLContext);
            um0.h hVarK = gVar.k(null, null, 1, 1, eGLContext);
            hVar.f381070k = hVarK;
            hd4.c cVarL = yc4.v.fa().l("ENCODE");
            if (cVarL != null) {
                cVarL.f260707d = hVarK;
            }
        } else {
            hd4.c cVarL2 = yc4.v.fa().l("CAMERA");
            hVar.f381070k = cVarL2 != null ? cVarL2.f260707d : null;
        }
        q qVar = new q(0, 0, 1, 1);
        hVar.f381069j = qVar;
        um0.h hVar2 = hVar.f381070k;
        if (hVar2 != null && (eGLSurface = hVar2.f374257b) != null) {
            qVar.f381115c = eGLSurface;
        }
        hVar.f381071l = new q0(hVar.f381073n, hVar.f381074o, 0, 0, 0, 1, true, 28, null);
        if (nd4.b0.p()) {
            h.n(hVar, new Size(hVar.f381073n, hVar.f381074o));
        } else {
            r1 r1Var = hVar.f381071l;
            if (r1Var != null) {
                r1Var.f346949s = new c(hVar);
            }
        }
        hVar.B = new Size(hVar.f381073n, hVar.f381074o);
        return oh5.f0.f319900a;
    }
}

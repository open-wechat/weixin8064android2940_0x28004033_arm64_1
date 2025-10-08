package vd4;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f381042d;

    /* renamed from: e */
    public final /* synthetic */ o f381043e;

    /* renamed from: f */
    public final /* synthetic */ int f381044f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, o oVar, int i16) {
        super(0);
        this.f381042d = qVar;
        this.f381043e = oVar;
        this.f381044f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f381043e;
        q qVar = this.f381042d;
        if (qVar != null) {
            um0.h hVar = oVar.f381070k;
            if ((hVar != null ? hVar.f374256a : null) != null) {
                if (kotlin.jvm.internal.o.b(qVar.a(), EGL14.EGL_NO_SURFACE)) {
                    um0.h hVar2 = oVar.f381070k;
                    if (!kotlin.jvm.internal.o.b(hVar2 != null ? hVar2.f374257b : null, EGL14.EGL_NO_SURFACE)) {
                        um0.h hVar3 = oVar.f381070k;
                        EGL14.eglDestroySurface(hVar3 != null ? hVar3.f374256a : null, hVar3 != null ? hVar3.f374257b : null);
                    }
                } else {
                    um0.h hVar4 = oVar.f381070k;
                    EGL14.eglDestroySurface(hVar4 != null ? hVar4.f374256a : null, qVar.a());
                }
            }
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            kotlin.jvm.internal.o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            qVar.f381115c = EGL_NO_SURFACE;
            um0.h hVar5 = oVar.f381070k;
            if (hVar5 != null) {
                hVar5.f374257b = EGL14.EGL_NO_SURFACE;
            }
            if (this.f381044f == 0) {
                if (kotlin.jvm.internal.o.b(oVar.f381066g, qVar)) {
                    oVar.f381066g = null;
                }
            } else if (kotlin.jvm.internal.o.b(oVar.f381067h, qVar)) {
                oVar.f381067h = null;
            }
            m2.j(oVar.f381063d, "remove render surface :" + qVar, null);
        } else {
            m2.e(oVar.f381063d, "remove a null surface", null);
        }
        return oh5.f0.f319900a;
    }
}

package k95;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class i extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SparseArray f287891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SparseArray sparseArray, Continuation continuation) {
        super(2, continuation);
        this.f287891d = sparseArray;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f287891d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.o("MicroMsg.MTR.RenderTargetHolder", "release all surface", new Object[0]);
        int size = this.f287891d.size();
        for (int i16 = 0; i16 < size; i16++) {
            g gVar = (g) this.f287891d.valueAt(i16);
            m2.j("MicroMsg.MTR.RenderTargetHolder", "closeArrayMap: release " + gVar, null);
            EGLSurface eGLSurface = gVar.f287888c;
            if (eGLSurface != null) {
                EGLDisplay eGLDisplay = gVar.f287889d;
                if (eGLSurface == null) {
                    eGLSurface = EGL14.EGL_NO_SURFACE;
                }
                EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
                gVar.f287888c = EGL14.EGL_NO_SURFACE;
                gVar.f287890e = false;
            }
        }
        return f0.f319900a;
    }
}

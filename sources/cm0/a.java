package cm0;

import android.opengl.EGLContext;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f25037d;

    /* renamed from: e */
    public final /* synthetic */ EGLContext f25038e;

    public a(c cVar, EGLContext eGLContext) {
        this.f25037d = cVar;
        this.f25038e = eGLContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        um0.h hVarL = um0.g.l(um0.i.f374260a, null, null, 0, 0, this.f25038e, 14, null);
        c cVar = this.f25037d;
        cVar.f25046h = hVarL;
        m2.j("MicroMsg.BaseCustomRenderCallback", "eglSetupBySurface finish,envCost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        cVar.b();
    }
}

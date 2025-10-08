package to1;

import android.opengl.EGLContext;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f366150d;

    public c(f fVar) {
        this.f366150d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        um0.h hVar;
        EGLContext eGLContext;
        f fVar = this.f366150d;
        if (fVar.f366154f == null) {
            qo1.f fVar2 = fVar.f366153e;
            if (fVar2 == null || (hVar = fVar2.f338361e) == null || (eGLContext = hVar.f374258c) == null) {
                m2.e("MicroMsg.MTR.GLDispatcher", "main gl context is null", null);
            } else {
                fVar.f366154f = fVar.z(new qo1.a(fVar.f366156h, eGLContext, new b(fVar.f366157i), -1L));
            }
        }
    }
}

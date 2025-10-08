package a83;

import android.opengl.EGLContext;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f1579d;

    public c(f fVar) {
        this.f1579d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        um0.h hVar;
        EGLContext eGLContext;
        f fVar = this.f1579d;
        if (fVar.f1583f == null) {
            x73.f fVar2 = fVar.f1582e;
            if (fVar2 == null || (hVar = fVar2.f421263e) == null || (eGLContext = hVar.f374258c) == null) {
                m2.e("MicroMsg.MTR.GLDispatcher", "main gl context is null", null);
            } else {
                fVar.f1583f = fVar.z(new x73.a(fVar.f1585h, eGLContext, new b(fVar.f1586i), -1L));
            }
        }
    }
}

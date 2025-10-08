package mn2;

import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes10.dex */
public final class n implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f305980d;

    public n(t tVar) {
        this.f305980d = tVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Looper looperMyLooper = Looper.myLooper();
        t tVar = this.f305980d;
        HandlerThread handlerThread = tVar.f305990e;
        if (!kotlin.jvm.internal.o.b(looperMyLooper, handlerThread != null ? handlerThread.getLooper() : null)) {
            tVar.b(new m(surfaceTexture, tVar));
        } else {
            surfaceTexture.updateTexImage();
            t.a(tVar, surfaceTexture.getTimestamp());
        }
    }
}

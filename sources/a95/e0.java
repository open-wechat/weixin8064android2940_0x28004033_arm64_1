package a95;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class e0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f1853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f1854e;

    public e0(di5.p pVar, u uVar) {
        this.f1853d = pVar;
        this.f1854e = uVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Integer numValueOf = Integer.valueOf(((m95.a) this.f1854e.f1951b).f303657d);
        kotlin.jvm.internal.o.d(surfaceTexture);
        this.f1853d.invoke(numValueOf, surfaceTexture);
    }
}

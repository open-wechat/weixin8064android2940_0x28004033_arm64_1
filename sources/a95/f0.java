package a95;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class f0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f1856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m95.f f1857e;

    public f0(di5.p pVar, m95.f fVar) {
        this.f1856d = pVar;
        this.f1857e = fVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Integer numValueOf = Integer.valueOf(((m95.a) this.f1857e).f303657d);
        kotlin.jvm.internal.o.d(surfaceTexture);
        this.f1856d.invoke(numValueOf, surfaceTexture);
    }
}

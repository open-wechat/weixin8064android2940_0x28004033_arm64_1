package u75;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class g3 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f370966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f370967e;

    public g3(di5.p pVar, w2 w2Var) {
        this.f370966d = pVar;
        this.f370967e = w2Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Integer numValueOf = Integer.valueOf(this.f370967e.f371249b.L());
        kotlin.jvm.internal.o.d(surfaceTexture);
        this.f370966d.invoke(numValueOf, surfaceTexture);
    }
}

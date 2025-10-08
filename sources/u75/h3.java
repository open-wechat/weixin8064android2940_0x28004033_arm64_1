package u75;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class h3 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f370989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l85.f f370990e;

    public h3(di5.p pVar, l85.f fVar) {
        this.f370989d = pVar;
        this.f370990e = fVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Integer numValueOf = Integer.valueOf(this.f370990e.L());
        kotlin.jvm.internal.o.d(surfaceTexture);
        this.f370989d.invoke(numValueOf, surfaceTexture);
    }
}

package u64;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class q implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f370344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f370345e;

    public q(r rVar, SurfaceTexture surfaceTexture) {
        this.f370344d = rVar;
        this.f370345e = surfaceTexture;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        r rVar = this.f370344d;
        m2.j(rVar.f370352g, "first frame available", null);
        rVar.l();
        this.f370345e.setOnFrameAvailableListener(null);
    }
}

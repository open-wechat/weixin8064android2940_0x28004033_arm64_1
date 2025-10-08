package af1;

import android.graphics.SurfaceTexture;
import oh5.f0;

/* loaded from: classes5.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f2865d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar) {
        super(1);
        this.f2865d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture cameraPreviewSurface = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(cameraPreviewSurface, "cameraPreviewSurface");
        a aVar = s.E;
        this.f2865d.u(cameraPreviewSurface);
        return f0.f319900a;
    }
}

package cv1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f206384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f206385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f206387g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, SurfaceTexture surfaceTexture, int i16, int i17) {
        super(0);
        this.f206384d = gVar;
        this.f206385e = surfaceTexture;
        this.f206386f = i16;
        this.f206387g = i17;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture;
        SurfaceTexture surfaceTexture2 = this.f206385e;
        g gVar = this.f206384d;
        gVar.f206398g = surfaceTexture2;
        int i16 = this.f206386f;
        int i17 = this.f206387g;
        Surface surface = new Surface(gVar.f206398g);
        gVar.f206399h = surface;
        gVar.f206397f = um0.g.l(um0.i.f374260a, surface, null, 0, 0, null, 30, null);
        hv1.n nVar = gVar.f206395d;
        nVar.onSurfaceCreated(null, null);
        nVar.t(i16, i17);
        nVar.k(true);
        m2.j("MicroMsg.CameraPreviewGLTextureView", "previewCallback?.invoke", null);
        di5.l lVar = gVar.f206402n;
        if (lVar != null) {
            synchronized (nVar) {
                surfaceTexture = nVar.f328717i;
            }
            lVar.invoke(surfaceTexture);
        }
        return f0.f319900a;
    }
}

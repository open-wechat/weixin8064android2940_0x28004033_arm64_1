package u75;

import android.util.Size;
import io.flutter.view.TextureRegistry;

/* loaded from: classes12.dex */
public final class m0 implements h85.h {

    /* renamed from: d, reason: collision with root package name */
    public final TextureRegistry.SurfaceTextureEntry f371046d;

    /* renamed from: e, reason: collision with root package name */
    public Size f371047e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f371048f;

    public m0(TextureRegistry.SurfaceTextureEntry flutterTexture) {
        kotlin.jvm.internal.o.g(flutterTexture, "flutterTexture");
        this.f371046d = flutterTexture;
        this.f371047e = new Size(0, 0);
    }

    public final void a(int i16, int i17) {
        this.f371046d.surfaceTexture().setDefaultBufferSize(i16, i17);
        this.f371048f = true;
        this.f371047e = new Size(i16, i17);
    }

    @Override // h85.h
    public boolean getNeedRecreate() {
        return this.f371048f;
    }

    @Override // h85.h
    /* renamed from: getRenderSize */
    public Size getSize() {
        return this.f371047e;
    }

    @Override // h85.h
    public Object getRenderTarget() {
        return this.f371046d.surfaceTexture();
    }

    @Override // h85.h
    public void setNeedRecreate(boolean z16) {
        this.f371048f = z16;
    }
}

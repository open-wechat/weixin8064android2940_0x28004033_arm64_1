package a95;

import android.util.Size;
import io.flutter.view.TextureRegistry;

/* loaded from: classes12.dex */
public final class a implements k95.h {

    /* renamed from: d, reason: collision with root package name */
    public final TextureRegistry.SurfaceTextureEntry f1804d;

    /* renamed from: e, reason: collision with root package name */
    public Size f1805e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1806f;

    public a(TextureRegistry.SurfaceTextureEntry flutterTexture) {
        kotlin.jvm.internal.o.g(flutterTexture, "flutterTexture");
        this.f1804d = flutterTexture;
        this.f1805e = new Size(0, 0);
    }

    public final void a(int i16, int i17) {
        this.f1804d.surfaceTexture().setDefaultBufferSize(i16, i17);
        this.f1806f = true;
        this.f1805e = new Size(i16, i17);
    }

    @Override // k95.h
    public boolean getNeedRecreate() {
        return this.f1806f;
    }

    @Override // k95.h
    public Size getRenderSize() {
        return this.f1805e;
    }

    @Override // k95.h
    public Object getRenderTarget() {
        return this.f1804d.surfaceTexture();
    }

    @Override // k95.h
    public void setNeedRecreate(boolean z16) {
        this.f1806f = z16;
    }
}

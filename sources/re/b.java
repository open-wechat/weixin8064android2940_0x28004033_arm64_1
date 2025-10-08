package re;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.m0;
import io.flutter.view.TextureRegistry;

/* loaded from: classes8.dex */
public final class b extends SurfaceTexture {

    /* renamed from: a */
    public int f344554a;

    /* renamed from: b */
    public int f344555b;

    /* renamed from: c */
    public a f344556c;

    /* renamed from: d */
    public TextureRegistry.OnFrameConsumedListener f344557d;

    @Override // android.graphics.SurfaceTexture
    public void setDefaultBufferSize(int i16, int i17) {
        if (this.f344554a == i16 && this.f344555b == i17) {
            return;
        }
        this.f344554a = i16;
        this.f344555b = i17;
        super.setDefaultBufferSize(i16, i17);
        a aVar = this.f344556c;
        if (aVar != null) {
            ((m0) aVar).a(i16, i17);
        }
    }

    @Override // android.graphics.SurfaceTexture
    public void updateTexImage() {
        super.updateTexImage();
        TextureRegistry.OnFrameConsumedListener onFrameConsumedListener = this.f344557d;
        if (onFrameConsumedListener != null) {
            onFrameConsumedListener.onFrameConsumed();
        }
    }
}

package b83;

import android.media.ImageReader;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;

/* loaded from: classes12.dex */
public final class b implements d, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public ImageReader f13041d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f13042e;

    @Override // b83.d
    public void a() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.ImageReaderWrapper", "close", null);
        ImageReader imageReader = this.f13041d;
        if (imageReader != null) {
            imageReader.close();
        }
        this.f13041d = null;
    }

    @Override // b83.d
    /* renamed from: getRenderSize */
    public Size getSize() {
        ImageReader imageReader = this.f13041d;
        return imageReader != null ? new Size(imageReader.getWidth(), imageReader.getHeight()) : new Size(0, 0);
    }

    @Override // b83.d
    public Object getRenderTarget() {
        ImageReader imageReader = this.f13041d;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        return null;
    }

    @Override // b83.d
    public void setScreenOri(int i16) {
    }
}

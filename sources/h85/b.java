package h85;

import android.media.Image;
import android.media.ImageReader;
import java.nio.ByteBuffer;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;
import u75.u;

/* loaded from: classes12.dex */
public final class b implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f259923d;

    public b(c cVar) {
        this.f259923d = cVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            c cVar = this.f259923d;
            try {
                try {
                    Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                    a aVar = cVar.f259924d;
                    ByteBuffer buffer = plane.getBuffer();
                    o.f(buffer, "getBuffer(...)");
                    ((u) aVar).a(buffer, imageReader.getWidth(), imageReader.getHeight(), plane.getRowStride(), 4);
                } catch (IllegalStateException e16) {
                    n85.c.f309425a.e("MicroMsg.MVR.ImageReaderWrapper", e16.getMessage(), new Object[0]);
                } catch (NoSuchElementException e17) {
                    n85.c.f309425a.e("MicroMsg.MVR.ImageReaderWrapper", e17.getMessage(), new Object[0]);
                }
            } finally {
                imageAcquireLatestImage.close();
            }
        }
    }
}

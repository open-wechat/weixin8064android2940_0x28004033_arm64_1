package k95;

import android.media.Image;
import android.media.ImageReader;
import b95.u;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f287874d;

    public b(c cVar) {
        this.f287874d = cVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            c cVar = this.f287874d;
            try {
                try {
                    try {
                        Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                        if (plane != null && plane.getBuffer() != null) {
                            a aVar = cVar.f287875d;
                            ByteBuffer buffer = plane.getBuffer();
                            o.f(buffer, "getBuffer(...)");
                            ((u) aVar).a(buffer, imageReader.getWidth(), imageReader.getHeight(), plane.getRowStride(), 4);
                        }
                    } catch (NoSuchElementException e16) {
                        m2.e("MicroMsg.MVR.ImageReaderWrapper", e16.getMessage(), null);
                    } catch (Exception e17) {
                        m2.e("MicroMsg.MVR.ImageReaderWrapper", e17.getMessage(), null);
                    }
                } catch (IllegalStateException e18) {
                    m2.e("MicroMsg.MVR.ImageReaderWrapper", e18.getMessage(), null);
                }
            } finally {
                imageAcquireLatestImage.close();
            }
        }
    }
}

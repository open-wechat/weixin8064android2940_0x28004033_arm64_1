package jm0;

import android.media.Image;
import android.media.ImageReader;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class u implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f281008d;

    public u(w wVar) {
        this.f281008d = wVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        if (imageAcquireNextImage != null) {
            w wVar = this.f281008d;
            try {
                try {
                    m2.j("MicroMsg.X264TransImageReaderEncoder", "nextYUVImage, size:[" + imageAcquireNextImage.getWidth() + 'x' + imageAcquireNextImage.getHeight() + "], format:" + imageAcquireNextImage.getFormat() + ", planes.size:" + imageAcquireNextImage.getPlanes().length + ", timestamp:" + imageAcquireNextImage.getTimestamp() + ", rowStride:" + imageAcquireNextImage.getPlanes()[0].getRowStride() + ", pixelStride:" + imageAcquireNextImage.getPlanes()[0].getPixelStride() + ",buffer.capacity:" + imageAcquireNextImage.getPlanes()[0].getBuffer().capacity(), null);
                    int width = imageAcquireNextImage.getWidth();
                    int height = imageAcquireNextImage.getHeight();
                    Image.Plane plane = imageAcquireNextImage.getPlanes()[0];
                    kotlin.jvm.internal.o.f(plane, "get(...)");
                    w.a(wVar, width, height, plane);
                    wVar.f281029o = wVar.f281029o + 1;
                    StringBuilder sb6 = new StringBuilder("end processImageYUVBufferToWriteYUVData, writeYuvCount:");
                    sb6.append(wVar.f281029o);
                    sb6.append(", renderYuvCount:");
                    sb6.append(wVar.f281028n);
                    m2.j("MicroMsg.X264TransImageReaderEncoder", sb6.toString(), null);
                    imageAcquireNextImage.close();
                } catch (Exception e16) {
                    m2.n("MicroMsg.X264TransImageReaderEncoder", e16, "acquireNextImage error", new Object[0]);
                    imageAcquireNextImage.close();
                }
                wVar.f281030p.release();
            } catch (Throwable th6) {
                imageAcquireNextImage.close();
                wVar.f281030p.release();
                throw th6;
            }
        }
    }
}

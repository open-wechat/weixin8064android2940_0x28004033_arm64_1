package com.tencent.mm.plugin.vlog.model;

import android.media.Image;
import android.media.ImageReader;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class t implements ImageReader.OnImageAvailableListener {

    /* renamed from: d */
    public final /* synthetic */ w f165649d;

    public t(w wVar) {
        this.f165649d = wVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage;
        w wVar = this.f165649d;
        synchronized (wVar.f165702w) {
            ImageReader imageReader2 = wVar.f165690k;
            if (imageReader2 != null && (imageAcquireNextImage = imageReader2.acquireNextImage()) != null) {
                try {
                    try {
                        m2.j("MicroMsg.CompositionSoftwareEncoder", "nextYUVImage, size:[" + imageAcquireNextImage.getWidth() + 'x' + imageAcquireNextImage.getHeight() + "], format:" + imageAcquireNextImage.getFormat() + ", planes.size:" + imageAcquireNextImage.getPlanes().length + ", timestamp:" + imageAcquireNextImage.getTimestamp() + ", rowStride:" + imageAcquireNextImage.getPlanes()[0].getRowStride() + ", pixelStride:" + imageAcquireNextImage.getPlanes()[0].getPixelStride() + ",buffer.capacity:" + imageAcquireNextImage.getPlanes()[0].getBuffer().capacity(), null);
                        int width = imageAcquireNextImage.getWidth();
                        int height = imageAcquireNextImage.getHeight();
                        Image.Plane plane = imageAcquireNextImage.getPlanes()[0];
                        kotlin.jvm.internal.o.f(plane, "get(...)");
                        wVar.e(width, height, plane, imageAcquireNextImage.getTimestamp());
                        wVar.f165705z = wVar.f165705z + 1;
                    } catch (Exception e16) {
                        m2.n("MicroMsg.CompositionSoftwareEncoder", e16, "acquireNextImage error", new Object[0]);
                    }
                    imageAcquireNextImage.close();
                } catch (Throwable th6) {
                    imageAcquireNextImage.close();
                    throw th6;
                }
            }
        }
        this.f165649d.f165703x.release();
    }
}

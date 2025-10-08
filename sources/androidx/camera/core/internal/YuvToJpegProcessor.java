package androidx.camera.core.internal;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.ImageProxyBundle;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.ExifOutputStream;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.compat.ImageWriterCompat;
import androidx.camera.core.internal.utils.ImageUtil;
import f4.h;
import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import m3.k;
import m3.m;
import m3.p;
import ma.a;

/* loaded from: classes13.dex */
public class YuvToJpegProcessor implements CaptureProcessor {
    private static final String TAG = "YuvToJpegProcessor";
    private static final Rect UNINITIALIZED_RECT = new Rect(0, 0, 0, 0);
    k mCloseCompleter;
    private a mCloseFuture;
    private ImageWriter mImageWriter;
    private final int mMaxImages;
    private int mQuality;
    private final Object mLock = new Object();
    private int mRotationDegrees = 0;
    private boolean mClosed = false;
    private int mProcessingImages = 0;
    private Rect mImageRect = UNINITIALIZED_RECT;

    public YuvToJpegProcessor(int i16, int i17) {
        this.mQuality = i16;
        this.mMaxImages = i17;
    }

    private static ExifData getExifData(ImageProxy imageProxy, int i16) {
        ExifData.Builder builderBuilderForDevice = ExifData.builderForDevice();
        imageProxy.getImageInfo().populateExifData(builderBuilderForDevice);
        builderBuilderForDevice.setOrientationDegrees(i16);
        return builderBuilderForDevice.setImageWidth(imageProxy.getWidth()).setImageHeight(imageProxy.getHeight()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$getCloseFuture$0(k kVar) {
        synchronized (this.mLock) {
            this.mCloseCompleter = kVar;
        }
        return "YuvToJpegProcessor-close";
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void close() {
        k kVar;
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            this.mClosed = true;
            if (this.mProcessingImages != 0 || this.mImageWriter == null) {
                Logger.d(TAG, "close() called while processing. Will close after completion.");
                kVar = null;
            } else {
                Logger.d(TAG, "No processing in progress. Closing immediately.");
                this.mImageWriter.close();
                kVar = this.mCloseCompleter;
            }
            if (kVar != null) {
                kVar.a(null);
            }
        }
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public a getCloseFuture() {
        a aVarNonCancellationPropagating;
        synchronized (this.mLock) {
            if (this.mClosed && this.mProcessingImages == 0) {
                aVarNonCancellationPropagating = Futures.immediateFuture(null);
            } else {
                if (this.mCloseFuture == null) {
                    this.mCloseFuture = p.a(new m() { // from class: androidx.camera.core.internal.YuvToJpegProcessor$$a
                        @Override // m3.m
                        public final Object attachCompleter(k kVar) {
                            return this.f6043a.lambda$getCloseFuture$0(kVar);
                        }
                    });
                }
                aVarNonCancellationPropagating = Futures.nonCancellationPropagating(this.mCloseFuture);
            }
        }
        return aVarNonCancellationPropagating;
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onOutputSurface(Surface surface, int i16) {
        h.e(i16 == 256, "YuvToJpegProcessor only supports JPEG output format.");
        synchronized (this.mLock) {
            if (this.mClosed) {
                Logger.w(TAG, "Cannot set output surface. Processor is closed.");
            } else {
                if (this.mImageWriter != null) {
                    throw new IllegalStateException("Output surface already set.");
                }
                this.mImageWriter = ImageWriterCompat.newInstance(surface, this.mMaxImages, i16);
            }
        }
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onResolutionUpdate(Size size) {
        synchronized (this.mLock) {
            this.mImageRect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void process(ImageProxyBundle imageProxyBundle) throws Throwable {
        ImageWriter imageWriter;
        boolean z16;
        Rect rect;
        int i16;
        int i17;
        ImageProxy imageProxy;
        Image imageDequeueInputImage;
        k kVar;
        k kVar2;
        ByteBuffer buffer;
        int iPosition;
        k kVar3;
        List<Integer> captureIds = imageProxyBundle.getCaptureIds();
        boolean z17 = false;
        h.b(captureIds.size() == 1, "Processing image bundle have single capture id, but found " + captureIds.size());
        a imageProxy2 = imageProxyBundle.getImageProxy(captureIds.get(0).intValue());
        h.a(imageProxy2.isDone());
        synchronized (this.mLock) {
            imageWriter = this.mImageWriter;
            z16 = !this.mClosed;
            rect = this.mImageRect;
            if (z16) {
                this.mProcessingImages++;
            }
            i16 = this.mQuality;
            i17 = this.mRotationDegrees;
        }
        try {
            imageProxy = (ImageProxy) imageProxy2.get();
            try {
            } catch (Exception e16) {
                e = e16;
                imageDequeueInputImage = null;
            } catch (Throwable th6) {
                th = th6;
                imageDequeueInputImage = null;
            }
        } catch (Exception e17) {
            e = e17;
            imageProxy = null;
            imageDequeueInputImage = null;
        } catch (Throwable th7) {
            th = th7;
            imageProxy = null;
            imageDequeueInputImage = null;
        }
        if (!z16) {
            Logger.w(TAG, "Image enqueued for processing on closed processor.");
            imageProxy.close();
            synchronized (this.mLock) {
                if (z16) {
                    try {
                        int i18 = this.mProcessingImages;
                        this.mProcessingImages = i18 - 1;
                        if (i18 == 0 && this.mClosed) {
                            z17 = true;
                        }
                    } finally {
                    }
                }
                kVar3 = this.mCloseCompleter;
            }
            if (z17) {
                imageWriter.close();
                Logger.d(TAG, "Closed after completion of last image processed.");
                if (kVar3 != null) {
                    kVar3.a(null);
                    return;
                }
                return;
            }
            return;
        }
        imageDequeueInputImage = imageWriter.dequeueInputImage();
        try {
            try {
                ImageProxy imageProxy3 = (ImageProxy) imageProxy2.get();
                try {
                    h.e(imageProxy3.getFormat() == 35, "Input image is not expected YUV_420_888 image format");
                    YuvImage yuvImage = new YuvImage(ImageUtil.yuv_420_888toNv21(imageProxy3), 17, imageProxy3.getWidth(), imageProxy3.getHeight(), null);
                    buffer = imageDequeueInputImage.getPlanes()[0].getBuffer();
                    iPosition = buffer.position();
                    yuvImage.compressToJpeg(rect, i16, new ExifOutputStream(new ByteBufferOutputStream(buffer), getExifData(imageProxy3, i17)));
                    imageProxy3.close();
                } catch (Exception e18) {
                    e = e18;
                    imageProxy = imageProxy3;
                } catch (Throwable th8) {
                    th = th8;
                    imageProxy = imageProxy3;
                }
                try {
                    buffer.limit(buffer.position());
                    buffer.position(iPosition);
                    imageWriter.queueInputImage(imageDequeueInputImage);
                    synchronized (this.mLock) {
                        if (z16) {
                            try {
                                int i19 = this.mProcessingImages;
                                this.mProcessingImages = i19 - 1;
                                if (i19 == 0 && this.mClosed) {
                                    z17 = true;
                                }
                            } finally {
                            }
                        }
                        kVar2 = this.mCloseCompleter;
                    }
                } catch (Exception e19) {
                    e = e19;
                    imageProxy = null;
                    if (z16) {
                        Logger.e(TAG, "Failed to process YUV -> JPEG", e);
                        imageDequeueInputImage = imageWriter.dequeueInputImage();
                        ByteBuffer buffer2 = imageDequeueInputImage.getPlanes()[0].getBuffer();
                        buffer2.rewind();
                        buffer2.limit(0);
                        imageWriter.queueInputImage(imageDequeueInputImage);
                    }
                    synchronized (this.mLock) {
                        if (z16) {
                            try {
                                int i26 = this.mProcessingImages;
                                this.mProcessingImages = i26 - 1;
                                if (i26 == 0 && this.mClosed) {
                                    z17 = true;
                                }
                            } finally {
                            }
                        }
                        kVar2 = this.mCloseCompleter;
                    }
                    if (imageDequeueInputImage != null) {
                        imageDequeueInputImage.close();
                    }
                    if (imageProxy != null) {
                        imageProxy.close();
                    }
                    if (z17) {
                        imageWriter.close();
                        Logger.d(TAG, "Closed after completion of last image processed.");
                        if (kVar2 == null) {
                            return;
                        }
                        kVar2.a(null);
                    }
                    return;
                } catch (Throwable th9) {
                    th = th9;
                    imageProxy = null;
                    synchronized (this.mLock) {
                        if (z16) {
                            try {
                                int i27 = this.mProcessingImages;
                                this.mProcessingImages = i27 - 1;
                                if (i27 == 0 && this.mClosed) {
                                    z17 = true;
                                }
                            } finally {
                            }
                        }
                        kVar = this.mCloseCompleter;
                    }
                    if (imageDequeueInputImage != null) {
                        imageDequeueInputImage.close();
                    }
                    if (imageProxy != null) {
                        imageProxy.close();
                    }
                    if (z17) {
                        imageWriter.close();
                        Logger.d(TAG, "Closed after completion of last image processed.");
                        if (kVar != null) {
                            kVar.a(null);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Exception e26) {
            e = e26;
        }
        if (z17) {
            imageWriter.close();
            Logger.d(TAG, "Closed after completion of last image processed.");
            if (kVar2 == null) {
                return;
            }
            kVar2.a(null);
        }
    }

    public void setJpegQuality(int i16) {
        synchronized (this.mLock) {
            this.mQuality = i16;
        }
    }

    public void setRotationDegrees(int i16) {
        synchronized (this.mLock) {
            this.mRotationDegrees = i16;
        }
    }

    /* loaded from: classes11.dex */
    public static final class ByteBufferOutputStream extends OutputStream {
        private final ByteBuffer mByteBuffer;

        public ByteBufferOutputStream(ByteBuffer byteBuffer) {
            this.mByteBuffer = byteBuffer;
        }

        @Override // java.io.OutputStream
        public void write(int i16) throws EOFException {
            if (!this.mByteBuffer.hasRemaining()) {
                throw new EOFException("Output ByteBuffer has no bytes remaining.");
            }
            this.mByteBuffer.put((byte) i16);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i16, int i17) throws EOFException {
            int i18;
            bArr.getClass();
            if (i16 < 0 || i16 > bArr.length || i17 < 0 || (i18 = i16 + i17) > bArr.length || i18 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i17 == 0) {
                return;
            }
            if (this.mByteBuffer.remaining() >= i17) {
                this.mByteBuffer.put(bArr, i16, i17);
                return;
            }
            throw new EOFException("Output ByteBuffer has insufficient bytes remaining.");
        }
    }
}

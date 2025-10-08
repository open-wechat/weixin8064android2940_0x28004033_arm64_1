package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
final class ImageProxyDownsampler {

    /* renamed from: androidx.camera.core.ImageProxyDownsampler$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod;

        static {
            int[] iArr = new int[DownsamplingMethod.values().length];
            $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod = iArr;
            try {
                iArr[DownsamplingMethod.NEAREST_NEIGHBOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod[DownsamplingMethod.AVERAGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum DownsamplingMethod {
        NEAREST_NEIGHBOR,
        AVERAGING
    }

    public static final class ForwardingImageProxyImpl extends ForwardingImageProxy {
        private final int mDownsampledHeight;
        private final ImageProxy.PlaneProxy[] mDownsampledPlanes;
        private final int mDownsampledWidth;

        public ForwardingImageProxyImpl(ImageProxy imageProxy, ImageProxy.PlaneProxy[] planeProxyArr, int i16, int i17) {
            super(imageProxy);
            this.mDownsampledPlanes = planeProxyArr;
            this.mDownsampledWidth = i16;
            this.mDownsampledHeight = i17;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public synchronized int getHeight() {
            return this.mDownsampledHeight;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public synchronized ImageProxy.PlaneProxy[] getPlanes() {
            return this.mDownsampledPlanes;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public synchronized int getWidth() {
            return this.mDownsampledWidth;
        }
    }

    private ImageProxyDownsampler() {
    }

    private static ImageProxy.PlaneProxy createPlaneProxy(int i16, int i17, byte[] bArr) {
        return new ImageProxy.PlaneProxy(bArr, i16, i17) { // from class: androidx.camera.core.ImageProxyDownsampler.1
            final ByteBuffer mBuffer;
            final /* synthetic */ byte[] val$data;
            final /* synthetic */ int val$pixelStride;
            final /* synthetic */ int val$rowStride;

            {
                this.val$data = bArr;
                this.val$rowStride = i16;
                this.val$pixelStride = i17;
                this.mBuffer = ByteBuffer.wrap(bArr);
            }

            @Override // androidx.camera.core.ImageProxy.PlaneProxy
            public ByteBuffer getBuffer() {
                return this.mBuffer;
            }

            @Override // androidx.camera.core.ImageProxy.PlaneProxy
            public int getPixelStride() {
                return this.val$pixelStride;
            }

            @Override // androidx.camera.core.ImageProxy.PlaneProxy
            public int getRowStride() {
                return this.val$rowStride;
            }
        };
    }

    public static ForwardingImageProxy downsample(ImageProxy imageProxy, int i16, int i17, DownsamplingMethod downsamplingMethod) {
        int i18;
        byte[] bArr;
        if (imageProxy.getFormat() != 35) {
            throw new UnsupportedOperationException("Only YUV_420_888 format is currently supported.");
        }
        if (imageProxy.getWidth() < i16 || imageProxy.getHeight() < i17) {
            throw new IllegalArgumentException("Downsampled dimension " + new Size(i16, i17) + " is not <= original dimension " + new Size(imageProxy.getWidth(), imageProxy.getHeight()) + ".");
        }
        if (imageProxy.getWidth() == i16 && imageProxy.getHeight() == i17) {
            return new ForwardingImageProxyImpl(imageProxy, imageProxy.getPlanes(), i16, i17);
        }
        int i19 = 2;
        int[] iArr = {imageProxy.getWidth(), imageProxy.getWidth() / 2, imageProxy.getWidth() / 2};
        int[] iArr2 = {imageProxy.getHeight(), imageProxy.getHeight() / 2, imageProxy.getHeight() / 2};
        int i26 = i16 / 2;
        int[] iArr3 = {i16, i26, i26};
        int i27 = i17 / 2;
        int[] iArr4 = {i17, i27, i27};
        ImageProxy.PlaneProxy[] planeProxyArr = new ImageProxy.PlaneProxy[3];
        int i28 = 0;
        while (i28 < 3) {
            ImageProxy.PlaneProxy planeProxy = imageProxy.getPlanes()[i28];
            ByteBuffer buffer = planeProxy.getBuffer();
            byte[] bArr2 = new byte[iArr3[i28] * iArr4[i28]];
            int i29 = AnonymousClass2.$SwitchMap$androidx$camera$core$ImageProxyDownsampler$DownsamplingMethod[downsamplingMethod.ordinal()];
            if (i29 == 1) {
                i18 = 1;
                bArr = bArr2;
                resizeNearestNeighbor(buffer, iArr[i28], planeProxy.getPixelStride(), planeProxy.getRowStride(), iArr2[i28], bArr, iArr3[i28], iArr4[i28]);
            } else if (i29 != i19) {
                i18 = 1;
                bArr = bArr2;
            } else {
                i18 = 1;
                bArr = bArr2;
                resizeAveraging(buffer, iArr[i28], planeProxy.getPixelStride(), planeProxy.getRowStride(), iArr2[i28], bArr, iArr3[i28], iArr4[i28]);
            }
            planeProxyArr[i28] = createPlaneProxy(iArr3[i28], i18, bArr);
            i28++;
            i19 = 2;
        }
        return new ForwardingImageProxyImpl(imageProxy, planeProxyArr, i16, i17);
    }

    private static void resizeAveraging(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, byte[] bArr, int i26, int i27) {
        float f16 = i16 / i26;
        float f17 = i19 / i27;
        byte[] bArr2 = new byte[i18];
        byte[] bArr3 = new byte[i18];
        int[] iArr = new int[i26];
        int i28 = 0;
        for (int i29 = 0; i29 < i26; i29++) {
            iArr[i29] = ((int) (i29 * f16)) * i17;
        }
        synchronized (byteBuffer) {
            byteBuffer.rewind();
            int i36 = 0;
            while (i36 < i27) {
                int i37 = (int) (i36 * f17);
                int i38 = i19 - 1;
                int iMin = Math.min(i37, i38) * i18;
                int iMin2 = Math.min(i37 + 1, i38) * i18;
                int i39 = i36 * i26;
                byteBuffer.position(iMin);
                byteBuffer.get(bArr2, i28, Math.min(i18, byteBuffer.remaining()));
                byteBuffer.position(iMin2);
                byteBuffer.get(bArr3, i28, Math.min(i18, byteBuffer.remaining()));
                for (int i46 = i28; i46 < i26; i46++) {
                    int i47 = iArr[i46];
                    bArr[i39 + i46] = (byte) ((((((bArr2[i47] & 255) + (bArr2[i47 + i17] & 255)) + (bArr3[i47] & 255)) + (bArr3[i47 + i17] & 255)) / 4) & 255);
                }
                i36++;
                i28 = 0;
            }
        }
    }

    private static void resizeNearestNeighbor(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, byte[] bArr, int i26, int i27) {
        float f16 = i16 / i26;
        float f17 = i19 / i27;
        byte[] bArr2 = new byte[i18];
        int[] iArr = new int[i26];
        for (int i28 = 0; i28 < i26; i28++) {
            iArr[i28] = ((int) (i28 * f16)) * i17;
        }
        synchronized (byteBuffer) {
            byteBuffer.rewind();
            for (int i29 = 0; i29 < i27; i29++) {
                int i36 = i29 * i26;
                byteBuffer.position(Math.min((int) (i29 * f17), i19 - 1) * i18);
                byteBuffer.get(bArr2, 0, Math.min(i18, byteBuffer.remaining()));
                for (int i37 = 0; i37 < i26; i37++) {
                    bArr[i36 + i37] = bArr2[iArr[i37]];
                }
            }
        }
    }
}

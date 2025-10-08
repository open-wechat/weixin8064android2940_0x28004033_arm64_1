package androidx.camera.core;

/* loaded from: classes13.dex */
public class ImageCaptureException extends Exception {
    private final int mImageCaptureError;

    public ImageCaptureException(int i16, String str, Throwable th6) {
        super(str, th6);
        this.mImageCaptureError = i16;
    }

    public int getImageCaptureError() {
        return this.mImageCaptureError;
    }
}

package androidx.camera.extensions.internal;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.impl.Camera2CameraCaptureResultConverter;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraCaptureResults;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.ImageProxyBundle;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes13.dex */
public final class AdaptingCaptureProcessor implements CaptureProcessor {
    private final CaptureProcessorImpl mImpl;

    public AdaptingCaptureProcessor(CaptureProcessorImpl captureProcessorImpl) {
        this.mImpl = captureProcessorImpl;
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onOutputSurface(Surface surface, int i16) {
        this.mImpl.onOutputSurface(surface, i16);
        this.mImpl.onImageFormatUpdate(i16);
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onResolutionUpdate(Size size) {
        this.mImpl.onResolutionUpdate(size);
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void process(ImageProxyBundle imageProxyBundle) {
        CameraCaptureResult cameraCaptureResultRetrieveCameraCaptureResult;
        CaptureResult captureResult;
        List<Integer> captureIds = imageProxyBundle.getCaptureIds();
        HashMap map = new HashMap();
        for (Integer num : captureIds) {
            try {
                ImageProxy imageProxy = (ImageProxy) imageProxyBundle.getImageProxy(num.intValue()).get(5L, TimeUnit.SECONDS);
                if (imageProxy.getImage() == null || (cameraCaptureResultRetrieveCameraCaptureResult = CameraCaptureResults.retrieveCameraCaptureResult(imageProxy.getImageInfo())) == null || (captureResult = Camera2CameraCaptureResultConverter.getCaptureResult(cameraCaptureResultRetrieveCameraCaptureResult)) == null) {
                    return;
                } else {
                    map.put(num, new Pair(imageProxy.getImage(), (TotalCaptureResult) captureResult));
                }
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                return;
            }
        }
        this.mImpl.process(map);
    }
}

package androidx.camera.core.internal;

import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceRequest;
import java.util.concurrent.ExecutionException;

/* loaded from: classes14.dex */
public final /* synthetic */ class CameraUseCaseAdapter$$b implements Preview.SurfaceProvider {
    @Override // androidx.camera.core.Preview.SurfaceProvider
    public final void onSurfaceRequested(SurfaceRequest surfaceRequest) throws ExecutionException, InterruptedException {
        CameraUseCaseAdapter.lambda$createExtraPreview$1(surfaceRequest);
    }
}

package androidx.camera.core.internal;

import androidx.camera.core.ZoomState;

/* loaded from: classes13.dex */
public abstract class ImmutableZoomState implements ZoomState {
    public static ZoomState create(float f16, float f17, float f18, float f19) {
        return new AutoValue_ImmutableZoomState(f16, f17, f18, f19);
    }

    @Override // androidx.camera.core.ZoomState
    public abstract float getLinearZoom();

    @Override // androidx.camera.core.ZoomState
    public abstract float getMaxZoomRatio();

    @Override // androidx.camera.core.ZoomState
    public abstract float getMinZoomRatio();

    @Override // androidx.camera.core.ZoomState
    public abstract float getZoomRatio();

    public static ZoomState create(ZoomState zoomState) {
        return new AutoValue_ImmutableZoomState(zoomState.getZoomRatio(), zoomState.getMaxZoomRatio(), zoomState.getMinZoomRatio(), zoomState.getLinearZoom());
    }
}

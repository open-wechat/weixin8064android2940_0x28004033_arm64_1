package dd0;

import io.flutter.Log;
import io.flutter.view.TextureRegistry;

/* loaded from: classes12.dex */
public final class q implements TextureRegistry.OnFrameConsumedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f210165a;

    public q(t tVar) {
        this.f210165a = tVar;
    }

    @Override // io.flutter.view.TextureRegistry.OnFrameConsumedListener
    public final void onFrameConsumed() {
        t tVar = this.f210165a;
        Log.i(tVar.f210175d, tVar + ", render");
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = tVar.f210182k;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.setOnFrameConsumedListener(null);
        }
    }
}

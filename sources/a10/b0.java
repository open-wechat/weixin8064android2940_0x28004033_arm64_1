package a10;

import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes11.dex */
public final class b0 extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MicroMsg.FlutterEngineService", "onEnterActivityForeground: ", null);
        FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FOREGROUND);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        boolean zHasOverlayWindow = OverlayWindowLifecycleOwner.INSTANCE.hasOverlayWindow();
        m2.j("MicroMsg.FlutterEngineService", "onExitActivityForeground: hasOverlay=" + zHasOverlayWindow, null);
        if (zHasOverlayWindow) {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FLOAT_WINDOW_FOREGROUND);
        } else {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.BACKGROUND);
        }
    }
}

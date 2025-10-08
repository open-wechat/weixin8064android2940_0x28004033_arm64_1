package a10;

import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes11.dex */
public final class r0 implements com.tencent.matrix.lifecycle.k {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        boolean zIsForeground = ProcessUIStartedStateOwner.INSTANCE.isForeground();
        m2.j("MicroMsg.FlutterEngineService", "onExitOverlayForeground: hasUI=" + zIsForeground, null);
        if (zIsForeground) {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FOREGROUND);
        } else {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.BACKGROUND);
        }
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        boolean zIsForeground = ProcessUIStartedStateOwner.INSTANCE.isForeground();
        m2.j("MicroMsg.FlutterEngineService", "onExitOverlayForeground: hasUI=" + zIsForeground, null);
        if (zIsForeground) {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FOREGROUND);
        } else {
            FlutterJNI.updateAppForegroundState(FlutterJNI.AppForegroundState.FLOAT_WINDOW_FOREGROUND);
        }
    }
}

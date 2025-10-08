package uf5;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.o;
import io.flutter.embedding.android.FlutterEngineConfigurator;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.platform.PlatformPlugin;

/* loaded from: classes12.dex */
public interface l extends FlutterEngineConfigurator {
    default boolean a0(Runnable runnable) {
        return false;
    }

    Activity getActivity();

    String getAppBundlePath();

    String getCachedEngineId();

    Context getContext();

    String getDartEntrypointFunctionName();

    sf5.b getFlutterActivity();

    String getInitialRoute();

    o getLifecycle();

    RenderMode getRenderMode();

    TransparencyMode getTransparencyMode();

    void onFlutterUiDisplayed();

    PlatformPlugin providePlatformPlugin(Activity activity, FlutterEngine flutterEngine);

    boolean shouldAttachEngineToActivity();
}

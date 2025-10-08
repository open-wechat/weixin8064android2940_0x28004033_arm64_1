package io.flutter.embedding.engine.deferredcomponents;

import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.systemchannels.DeferredComponentChannel;

/* loaded from: classes11.dex */
public interface DeferredComponentManager {
    void destroy();

    String getDeferredComponentInstallState(int i16, String str);

    void installDeferredComponent(int i16, String str);

    void loadAssets(int i16, String str);

    void loadDartLibrary(int i16, String str);

    void setDeferredComponentChannel(DeferredComponentChannel deferredComponentChannel);

    void setJNI(FlutterJNI flutterJNI);

    boolean uninstallDeferredComponent(int i16, String str);
}

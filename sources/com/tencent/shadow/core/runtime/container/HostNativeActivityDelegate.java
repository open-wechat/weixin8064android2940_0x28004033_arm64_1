package com.tencent.shadow.core.runtime.container;

import android.content.pm.PackageManager;
import android.view.InputQueue;
import android.view.SurfaceHolder;

/* loaded from: classes14.dex */
public interface HostNativeActivityDelegate extends HostActivityDelegate {
    PackageManager getPackageManager();

    void onGlobalLayout();

    void onInputQueueCreated(InputQueue inputQueue);

    void onInputQueueDestroyed(InputQueue inputQueue);

    void onPostSuperOnCreate();

    void onPreSuperOnCreate();

    void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18);

    void surfaceCreated(SurfaceHolder surfaceHolder);

    void surfaceDestroyed(SurfaceHolder surfaceHolder);

    void surfaceRedrawNeeded(SurfaceHolder surfaceHolder);
}

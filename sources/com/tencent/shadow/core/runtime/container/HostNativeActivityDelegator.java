package com.tencent.shadow.core.runtime.container;

import android.view.InputQueue;
import android.view.SurfaceHolder;

/* loaded from: classes14.dex */
public interface HostNativeActivityDelegator extends HostActivityDelegator {
    void superOnGlobalLayout();

    void superOnInputQueueCreated(InputQueue inputQueue);

    void superOnInputQueueDestroyed(InputQueue inputQueue);

    void superSurfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18);

    void superSurfaceCreated(SurfaceHolder surfaceHolder);

    void superSurfaceDestroyed(SurfaceHolder surfaceHolder);

    void superSurfaceRedrawNeeded(SurfaceHolder surfaceHolder);
}

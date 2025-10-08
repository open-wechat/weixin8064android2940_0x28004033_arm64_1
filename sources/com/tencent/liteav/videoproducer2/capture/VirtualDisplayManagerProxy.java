package com.tencent.liteav.videoproducer2.capture;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoproducer.capture.VirtualDisplayManager;
import com.tencent.liteav.videoproducer.capture.h;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class VirtualDisplayManagerProxy {
    private final VirtualDisplayManager mManager = VirtualDisplayManager.a(ContextUtils.getApplicationContext());

    public void startVirtualDisplaySync(Surface surface, int i16, int i17, MediaProjection mediaProjection, VirtualDisplayManager.VirtualDisplayListener virtualDisplayListener) throws InterruptedException {
        VirtualDisplayManager virtualDisplayManager = this.mManager;
        LiteavLog.i("VirtualDisplayManager", "startVirtualDisplaySync, surface:" + surface + ", width:" + i16 + ", height:" + i17 + ", mediaProjection: " + mediaProjection + ", listener:" + virtualDisplayListener);
        virtualDisplayManager.f28532a.b(com.tencent.liteav.videoproducer.capture.g.a(virtualDisplayManager, surface, i16, i17, mediaProjection, virtualDisplayListener));
    }

    public void stopVirtualDisplaySync(Surface surface) throws InterruptedException {
        VirtualDisplayManager virtualDisplayManager = this.mManager;
        LiteavLog.i("VirtualDisplayManager", "stopVirtualDisplaySync, surface:".concat(String.valueOf(surface)));
        virtualDisplayManager.f28532a.b(h.a(virtualDisplayManager, surface));
    }
}

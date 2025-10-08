package com.tencent.magicbrush.utils;

import android.graphics.SurfaceTexture;
import com.tencent.magicbrush.utils.NativeTaskHelper;

/* loaded from: classes12.dex */
public final class a extends NativeTaskHelper.NativeTaskWrapper implements SurfaceTexture.OnFrameAvailableListener {
    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            long j16 = this.f30100d;
            if (j16 != 0) {
                NativeTaskHelper.INSTANCE.doRunTask(j16);
            }
        }
    }
}

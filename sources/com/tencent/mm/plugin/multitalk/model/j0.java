package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;

/* loaded from: classes10.dex */
public final class j0 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f141216d = new j0();

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        try {
            surfaceTexture.updateTexImage();
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkCameraManager", "updateTexImage error", null);
        }
    }
}

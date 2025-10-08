package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class u2 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f141348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f141349e;

    public u2(b3 b3Var, SurfaceTexture surfaceTexture) {
        this.f141348d = b3Var;
        this.f141349e = surfaceTexture;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        b3 b3Var = this.f141348d;
        b3Var.getClass();
        b3Var.a(new x2(b3Var));
        this.f141349e.updateTexImage();
    }
}

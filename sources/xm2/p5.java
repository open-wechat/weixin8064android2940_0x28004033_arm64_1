package xm2;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class p5 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f425116d;

    public p5(q5 q5Var) {
        this.f425116d = q5Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        q5 q5Var = this.f425116d;
        try {
            surfaceTexture.updateTexImage();
            di5.a aVar = q5Var.f425130d;
            if (aVar != null) {
                aVar.invoke();
            }
        } catch (RuntimeException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Update texture image failed. " + q5Var, null);
        }
    }
}

package xm2;

import android.graphics.SurfaceTexture;

/* loaded from: classes14.dex */
public final class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f425035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f425036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f425037f;

    public l5(o5 o5Var, int i16, int i17) {
        this.f425035d = o5Var;
        this.f425036e = i16;
        this.f425037f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture;
        q5 q5Var = this.f425035d.f425101d;
        if (q5Var == null || (surfaceTexture = q5Var.f425128b) == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(this.f425036e, this.f425037f);
    }
}

package hv1;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class g implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f265268d;

    public g(j jVar) {
        this.f265268d = jVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        j jVar = this.f265268d;
        jVar.getClass();
        m2.j("MicroMsg.EmojiCaptureEGLPixelBuffer", "onVideoSurfaceFrameAvailable", null);
        jVar.f265281k.post(new i(new h(jVar)));
    }
}

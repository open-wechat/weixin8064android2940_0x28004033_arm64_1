package o65;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;

/* loaded from: classes13.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f316929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(z zVar) {
        super(0);
        this.f316929d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f316929d;
        GLES20.glDeleteTextures(1, new int[]{zVar.f316993b.f316892a}, 0);
        SurfaceTexture surfaceTexture = zVar.f316993b.f316897f;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        return oh5.f0.f319900a;
    }
}

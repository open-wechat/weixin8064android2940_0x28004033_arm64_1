package o65;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f316903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(i0 i0Var) {
        super(0);
        this.f316903d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i0 i0Var = this.f316903d;
        Iterator it = i0Var.f316932u.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            GLES20.glDeleteTextures(1, new int[]{zVar.f316993b.f316892a}, 0);
            SurfaceTexture surfaceTexture = zVar.f316993b.f316897f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
        i0Var.f316932u.clear();
        return oh5.f0.f319900a;
    }
}

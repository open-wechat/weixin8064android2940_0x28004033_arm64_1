package ld0;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import io.flutter.Log;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.t2;
import oh5.f0;

/* loaded from: classes12.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f297520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar) {
        super(0);
        this.f297520d = nVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        n nVar = this.f297520d;
        a aVar = nVar.f297532e;
        f0 f0Var = f0.f319900a;
        if (aVar != null) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(36197, iArr[0]);
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glTexParameteri(36197, Task.EXTRAS_LIMIT_BYTES, 9729);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            GLES20.glBindTexture(36197, 0);
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                Log.i("PreRenderGLUtil", "glGenTextures: GL error: 0x" + Integer.toHexString(iGlGetError));
            }
            nVar.f297533f = iArr[0];
            SurfaceTexture surfaceTexture = new SurfaceTexture(nVar.f297533f);
            surfaceTexture.setDefaultBufferSize(nVar.f297528a, nVar.f297529b);
            surfaceTexture.setOnFrameAvailableListener(new h(aVar, nVar));
            nVar.f297534g = surfaceTexture;
            ((t2) nVar.f297535h).T(f0Var);
        }
        return f0Var;
    }
}

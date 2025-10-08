package em0;

import android.content.Context;
import androidx.lifecycle.y;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import ql0.b0;

/* loaded from: classes6.dex */
public interface j extends b0 {
    static /* synthetic */ Object j0(j jVar, int i16, int i17, int i18, String str, boolean z16, Continuation continuation, int i19, Object obj) {
        if (obj == null) {
            return jVar.v((i19 & 1) != 0 ? 0 : i16, (i19 & 2) != 0 ? 0 : i17, (i19 & 4) != 0 ? 0 : i18, str, z16, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takePicture");
    }

    Object E0(Continuation continuation);

    void a();

    Object a0(boolean z16, Continuation continuation);

    void b();

    int c(int i16);

    void e(boolean z16);

    Object f(int i16, Continuation continuation);

    boolean g(float f16);

    e3 getCameraState();

    Float getHorizontalViewAngle();

    void h(float f16, float f17);

    void m0(y yVar);

    void n(Context context, am0.h hVar);

    void setCameraViewRatio(f fVar);

    void setLightTorch(boolean z16);

    void switchCamera();

    Object v(int i16, int i17, int i18, String str, boolean z16, Continuation continuation);

    Object x(int i16, int i17, int i18, boolean z16, Continuation continuation);
}

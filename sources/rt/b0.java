package rt;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public interface b0 extends bv4.m {
    static /* synthetic */ Object If(b0 b0Var, String str, String str2, float f16, Map map, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateHeadBitmap");
        }
        if ((i16 & 4) != 0) {
            f16 = 0.1f;
        }
        float f17 = f16;
        if ((i16 & 8) != 0) {
            map = null;
        }
        return ((wf1.p) b0Var).cb(str, str2, f17, map, continuation);
    }

    static /* synthetic */ Bitmap Z9(b0 b0Var, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDefaultAvatarBitmap");
        }
        if ((i16 & 1) != 0) {
            f16 = 0.1f;
        }
        return ((wf1.p) b0Var).sa(f16);
    }
}

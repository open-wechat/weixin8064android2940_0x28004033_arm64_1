package l85;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import java.io.Closeable;
import java.nio.Buffer;

/* loaded from: classes13.dex */
public interface f extends Closeable {
    static /* synthetic */ void O(f fVar, int i16, int i17, int i18, Buffer buffer, int i19, int i26, int i27, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: allocTextureMem");
        }
        if ((i27 & 4) != 0) {
            i18 = NativeBitmapStruct.GLFormat.GL_RGBA;
        }
        int i28 = i18;
        if ((i27 & 8) != 0) {
            buffer = null;
        }
        Buffer buffer2 = buffer;
        if ((i27 & 16) != 0) {
            i19 = 9729;
        }
        int i29 = i19;
        if ((i27 & 32) != 0) {
            i26 = 10497;
        }
        fVar.y0(i16, i17, i28, buffer2, i29, i26);
    }

    int L();

    void y0(int i16, int i17, int i18, Buffer buffer, int i19, int i26);
}

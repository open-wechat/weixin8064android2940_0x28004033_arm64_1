package m95;

import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.nio.Buffer;

/* loaded from: classes13.dex */
public interface f extends Closeable {
    static void K1(f fVar, int i16, int i17, int i18, Buffer buffer, int i19, int i26, int i27, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: allocTextureMem");
        }
        int i28 = (i27 & 4) != 0 ? 6408 : i18;
        Buffer buffer2 = (i27 & 8) != 0 ? null : buffer;
        int i29 = (i27 & 16) != 0 ? 9729 : i19;
        int i36 = (i27 & 32) != 0 ? 10497 : i26;
        a aVar = (a) fVar;
        if (i16 == aVar.f303658e && i17 == aVar.f303659f && i28 == aVar.f303660g && buffer2 == null) {
            return;
        }
        int i37 = aVar.f303661h;
        aVar.f303661h = i37 + 1;
        if (i37 % 50 == 0) {
            m2.j("MicroMsg.GLEnvOp", aVar.hashCode() + " allocTexMem, width:" + i16 + ", height:" + i17 + ", internalFormat:" + i28 + ", ", null);
        }
        GLES20.glBindTexture(3553, aVar.f303657d);
        GLES20.glTexImage2D(3553, 0, i28, i16, i17, 0, i28, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer2);
        float f16 = i29;
        GLES20.glTexParameterf(3553, 10241, f16);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, f16);
        float f17 = i36;
        GLES20.glTexParameterf(3553, 10242, f17);
        GLES20.glTexParameterf(3553, 10243, f17);
        aVar.f303658e = i16;
        aVar.f303659f = i17;
        aVar.f303660g = i28;
    }
}

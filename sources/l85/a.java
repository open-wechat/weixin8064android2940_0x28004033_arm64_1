package l85;

import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import java.nio.Buffer;

/* loaded from: classes13.dex */
public final class a implements f {

    /* renamed from: d, reason: collision with root package name */
    public final int f296740d;

    /* renamed from: e, reason: collision with root package name */
    public int f296741e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f296742f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f296743g = NativeBitmapStruct.GLFormat.GL_RGBA;

    /* renamed from: h, reason: collision with root package name */
    public int f296744h;

    public a(int i16) {
        this.f296740d = i16;
    }

    @Override // l85.f
    public int L() {
        return this.f296740d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        GLES20.glDeleteTextures(1, new int[]{this.f296740d}, 0);
    }

    @Override // l85.f
    public void y0(int i16, int i17, int i18, Buffer buffer, int i19, int i26) {
        if (i16 == this.f296741e && i17 == this.f296742f && i18 == this.f296743g && buffer == null) {
            return;
        }
        int i27 = this.f296744h;
        this.f296744h = i27 + 1;
        if (i27 % 50 == 0) {
            n85.c.f309425a.i("MicroMsg.GLEnvOp", hashCode() + " allocTexMem, width:" + i16 + ", height:" + i17 + ", internalFormat:" + i18 + ", ", new Object[0]);
        }
        GLES20.glBindTexture(3553, this.f296740d);
        GLES20.glTexImage2D(3553, 0, i18, i16, i17, 0, i18, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer);
        float f16 = i19;
        GLES20.glTexParameterf(3553, 10241, f16);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, f16);
        float f17 = i26;
        GLES20.glTexParameterf(3553, 10242, f17);
        GLES20.glTexParameterf(3553, 10243, f17);
        this.f296741e = i16;
        this.f296742f = i17;
        this.f296743g = i18;
    }
}

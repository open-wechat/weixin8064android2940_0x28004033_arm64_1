package m95;

import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;

/* loaded from: classes13.dex */
public final class a implements f {

    /* renamed from: d */
    public final int f303657d;

    /* renamed from: e */
    public int f303658e = -1;

    /* renamed from: f */
    public int f303659f = -1;

    /* renamed from: g */
    public int f303660g = NativeBitmapStruct.GLFormat.GL_RGBA;

    /* renamed from: h */
    public int f303661h;

    public a(int i16) {
        this.f303657d = i16;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        GLES20.glDeleteTextures(1, new int[]{this.f303657d}, 0);
    }
}

package lm0;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Process;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.io.Closeable;
import java.nio.Buffer;
import kotlin.jvm.internal.o;
import ql3.f;
import um0.g;
import um0.i;

/* loaded from: classes13.dex */
public class c implements Closeable {

    /* renamed from: d */
    public volatile boolean f298745d;

    /* renamed from: e */
    public int f298746e;

    /* renamed from: f */
    public boolean f298747f;

    /* renamed from: g */
    public final long f298748g;

    /* renamed from: h */
    public final long f298749h;

    /* renamed from: i */
    public int f298750i;

    /* renamed from: m */
    public int f298751m = -1;

    /* renamed from: n */
    public int f298752n = -1;

    /* renamed from: o */
    public int f298753o = NativeBitmapStruct.GLFormat.GL_RGBA;

    /* renamed from: p */
    public int f298754p;

    public c(boolean z16, long j16) {
        this.f298745d = true;
        this.f298746e = -1;
        this.f298748g = 2L;
        this.f298750i = -1;
        this.f298748g = j16;
        if (j16 < 0) {
            this.f298748g = 15L;
        }
        m2.j("MicroMsg.GLLeakIDKeyReport", "markGLTextureCreated", null);
        f.INSTANCE.t(1184L, 0L, 1L);
        this.f298745d = false;
        this.f298750i = Process.myTid();
        this.f298747f = z16;
        if (z16) {
            this.f298746e = i.f374260a.p();
        } else {
            g gVar = i.f374260a;
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(36197, iArr[0]);
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glTexParameteri(36197, Task.EXTRAS_LIMIT_BYTES, 9729);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            GLES20.glBindTexture(36197, 0);
            gVar.e("glGenTextures");
            this.f298746e = iArr[0];
        }
        long nativeHandle = EGL14.eglGetCurrentContext().getNativeHandle();
        this.f298749h = nativeHandle;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" create texID:");
        sb6.append(this.f298746e);
        sb6.append("  sampler2D:");
        sb6.append(z16);
        sb6.append(" tid:");
        sb6.append(this.f298750i);
        sb6.append(", context: ");
        sb6.append(nativeHandle);
        sb6.append(", stackTrace:\t");
        boolean z17 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GLTextureObject", sb6.toString(), null);
    }

    public static /* synthetic */ void b(c cVar, int i16, int i17, int i18, Buffer buffer, int i19, int i26, int i27, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: allocTexMem");
        }
        if ((i27 & 4) != 0) {
            i18 = 32856;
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
        cVar.a(i16, i17, i28, buffer2, i29, i26);
    }

    public static void c(c cVar, Bitmap bitmap, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: allocTexMemFromBitmap");
        }
        if ((i18 & 2) != 0) {
            i16 = 9729;
        }
        if ((i18 & 4) != 0) {
            i17 = 10497;
        }
        cVar.getClass();
        o.g(bitmap, "bitmap");
        if (cVar.f298751m != bitmap.getWidth() || cVar.f298752n != bitmap.getHeight()) {
            m2.j("MicroMsg.GLTextureObject", cVar.hashCode() + " allocTexMemFromBitmap, width:" + bitmap.getWidth() + ", height:" + bitmap.getHeight() + ", internalFormat:" + cVar.f298753o + ", memorySize:" + cVar.j(), null);
        }
        GLES20.glBindTexture(3553, cVar.f298746e);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        float f16 = i16;
        GLES20.glTexParameterf(3553, 10241, f16);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, f16);
        float f17 = i17;
        GLES20.glTexParameterf(3553, 10242, f17);
        GLES20.glTexParameterf(3553, 10243, f17);
        cVar.f298751m = bitmap.getWidth();
        cVar.f298752n = bitmap.getHeight();
        cVar.f298753o = GLUtils.getInternalFormat(bitmap);
    }

    public final int L() {
        return this.f298746e;
    }

    public final void a(int i16, int i17, int i18, Buffer buffer, int i19, int i26) {
        if (i16 == this.f298751m && i17 == this.f298752n && i18 == this.f298753o && buffer == null) {
            return;
        }
        int i27 = this.f298754p;
        this.f298754p = i27 + 1;
        if (i27 % 50 == 0) {
            m2.j("MicroMsg.GLTextureObject", hashCode() + " allocTexMem, width:" + i16 + ", height:" + i17 + ", internalFormat:" + i18 + ", memorySize:" + j(), null);
        }
        GLES20.glBindTexture(3553, this.f298746e);
        GLES20.glTexImage2D(3553, 0, i18 != 6403 ? i18 != 6407 ? i18 != 6408 ? i18 : 32856 : 32849 : 33321, i16, i17, 0, i18 != 32849 ? i18 != 32856 ? i18 != 33321 ? i18 : 6403 : 6408 : 6407, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, buffer);
        float f16 = i19;
        GLES20.glTexParameterf(3553, 10241, f16);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, f16);
        float f17 = i26;
        GLES20.glTexParameterf(3553, 10242, f17);
        GLES20.glTexParameterf(3553, 10243, f17);
        this.f298751m = i16;
        this.f298752n = i17;
        this.f298753o = i18;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f298745d) {
            m2.j("MicroMsg.GLTextureObject", hashCode() + " tex already close", null);
            return;
        }
        int iMyTid = Process.myTid();
        if (this.f298750i != iMyTid) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hashCode());
            sb6.append(" Leaked by different thread!!!  scene\uff1a");
            sb6.append(this.f298748g);
            sb6.append("  created in:");
            sb6.append(this.f298750i);
            sb6.append(" release in:");
            sb6.append(iMyTid);
            sb6.append(", stackTrace:\t");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.e("MicroMsg.GLTextureObject", sb6.toString(), null);
            m2.j("MicroMsg.GLLeakIDKeyReport", "markGLTextureLeakedInErrorTid", null);
            f.INSTANCE.t(1184L, 200L, 1L);
            this.f298745d = false;
            return;
        }
        this.f298745d = true;
        g gVar = i.f374260a;
        GLES20.glDeleteTextures(1, new int[]{this.f298746e}, 0);
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        if (eGLContextEglGetCurrentContext.getNativeHandle() == 0) {
            m2.e("MicroMsg.GLTextureObject", "context is destroyed, texture leaked! texID: " + this.f298746e, null);
            String str = z.f182616a;
        }
        if (eGLContextEglGetCurrentContext.getNativeHandle() != this.f298749h) {
            m2.e("MicroMsg.GLTextureObject", "release texID(" + this.f298746e + ") with current context(" + eGLContextEglGetCurrentContext.getNativeHandle() + ") which NOT equals to the origin context (" + this.f298749h + "). something wrong and causes leak!", null);
            String str2 = z.f182616a;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(hashCode());
        sb7.append(" close texID:");
        sb7.append(this.f298746e);
        sb7.append("  sampler2D:");
        sb7.append(this.f298747f);
        sb7.append(", context: ");
        sb7.append(eGLContextEglGetCurrentContext.getNativeHandle());
        sb7.append(", stacks:");
        boolean z17 = x8.f182599a;
        sb7.append(new c4());
        m2.j("MicroMsg.GLTextureObject", sb7.toString(), null);
    }

    public void f() {
        GLES20.glBindTexture(3553, this.f298746e);
    }

    public final void finalize() {
        if (this.f298745d) {
            m2.j("MicroMsg.GLTextureObject", hashCode() + " release success!", null);
            return;
        }
        m2.j("MicroMsg.GLLeakIDKeyReport", "markGLTextureLeaked", null);
        f fVar = f.INSTANCE;
        fVar.t(1184L, 1L, 1L);
        long j16 = this.f298748g;
        m2.j("MicroMsg.GLLeakIDKeyReport", "markGLTextureLeakedScene key:" + j16, null);
        fVar.t(1184L, j16, 1L);
        m2.e("MicroMsg.GLTextureObject", hashCode() + " Leaked !!!  scene\uff1a" + this.f298748g, null);
    }

    public final void i(a aVar, int i16, int i17) {
        String str;
        if (aVar != null) {
            i.f374260a.b(aVar, this, i16, i17);
        }
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            switch (iGlCheckFramebufferStatus) {
                case 36054:
                    str = "GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT";
                    break;
                case 36055:
                    str = "GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT";
                    break;
                case 36057:
                    str = "GL_FRAMEBUFFER_INCOMPLETE_DIMENSIONS";
                    break;
                case 36061:
                    str = "GL_FRAMEBUFFER_UNSUPPORTED";
                    break;
                default:
                    str = "unknown error";
                    break;
            }
            m2.e("MicroMsg.GLTextureObject", "bind framebuffer status not complete, status:" + iGlCheckFramebufferStatus + " error:" + str, null);
        }
    }

    public final int j() {
        int i16;
        if (!this.f298747f) {
            return ((this.f298751m * this.f298752n) * 3) / 2;
        }
        int i17 = this.f298751m * this.f298752n;
        switch (this.f298753o) {
            case NativeBitmapStruct.GLFormat.GL_RGBA /* 6408 */:
            case 6409:
            case 6410:
                i16 = 32;
                break;
            default:
                i16 = 24;
                break;
        }
        return i17 * i16;
    }

    public String toString() {
        return "hashcode:" + hashCode() + " texID:" + this.f298746e + " sampler2D:" + this.f298747f + " memRelease:" + this.f298745d + " scene:" + this.f298748g + " create-tid:" + this.f298750i + " width:" + this.f298751m + " height:" + this.f298752n;
    }

    public void y0(int i16, int i17, int i18, Buffer buffer, int i19, int i26) {
        a(i16, i17, i18, buffer, i19, i26);
    }
}

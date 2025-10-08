package td4;

import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    public int f363704d;

    /* renamed from: e, reason: collision with root package name */
    public int f363705e;

    /* renamed from: j, reason: collision with root package name */
    public FloatBuffer f363710j;

    /* renamed from: k, reason: collision with root package name */
    public FloatBuffer f363711k;

    /* renamed from: l, reason: collision with root package name */
    public FloatBuffer f363712l;

    /* renamed from: m, reason: collision with root package name */
    public int f363713m;

    /* renamed from: n, reason: collision with root package name */
    public int f363714n;

    /* renamed from: o, reason: collision with root package name */
    public ByteBuffer f363715o;

    /* renamed from: p, reason: collision with root package name */
    public int f363716p;

    /* renamed from: q, reason: collision with root package name */
    public int f363717q;

    /* renamed from: t, reason: collision with root package name */
    public FloatBuffer f363720t;

    /* renamed from: a, reason: collision with root package name */
    public int f363701a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f363702b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f363703c = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f363706f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f363707g = 0;

    /* renamed from: h, reason: collision with root package name */
    public lm0.a f363708h = null;

    /* renamed from: i, reason: collision with root package name */
    public lm0.c f363709i = null;

    /* renamed from: r, reason: collision with root package name */
    public final float[] f363718r = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: s, reason: collision with root package name */
    public final float[] f363719s = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    public final void a(int i16, int i17, int i18, int i19) {
        GLES20.glBindFramebuffer(36160, i16);
        if (i16 > 0) {
            GLES20.glBindTexture(3553, i17);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i18, i19, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i17, 0);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public final void b(int i16, int i17, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, boolean z16) {
        GLES20.glUseProgram(i16);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i16, "vPosition");
        this.f363713m = iGlGetAttribLocation;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(this.f363713m, 2, 5126, false, 8, (Buffer) floatBuffer);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(i16, "vTexCoord");
        this.f363714n = iGlGetAttribLocation2;
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(this.f363714n, 2, 5126, false, 8, (Buffer) floatBuffer2);
        if (z16) {
            GLES20.glUniform1f(GLES20.glGetUniformLocation(i16, "smoothDegree"), 0.5f);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(i16, "showCounter"), 0);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(i16, "showMode"), 2);
            GLES20.glUniform1f(GLES20.glGetUniformLocation(i16, "brightness"), 0.8f);
            GLES20.glUniform1f(GLES20.glGetUniformLocation(i16, "texelWidth"), this.f363716p);
            GLES20.glUniform1f(GLES20.glGetUniformLocation(i16, "texelHeight"), this.f363717q);
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i17);
        GLES20.glUniform1i(GLES20.glGetAttribLocation(i16, "inputImageTexture"), 0);
    }

    public void c() {
        if (this.f363708h == null || this.f363716p <= 0 || this.f363717q <= 0) {
            d(this.f363706f, this.f363707g);
        }
        a(this.f363708h.f298738e, this.f363709i.f298746e, this.f363716p, this.f363717q);
        b(this.f363701a, this.f363703c, this.f363710j, this.f363720t, true);
        f(true);
        a(0, 0, 0, 0);
        b(this.f363702b, this.f363709i.f298746e, this.f363712l, this.f363711k, false);
        f(false);
    }

    public final void d(int i16, int i17) {
        m2.j("MicroMsg.VoipGLSProgram", "initOutputFrameBuffer, width:%s, height:%s, frameBufferTextureOutput:%s, frameBufferOutput:%s", Integer.valueOf(i16), Integer.valueOf(i17), this.f363709i, this.f363708h);
        lm0.a aVar = this.f363708h;
        if (aVar != null) {
            aVar.close();
        }
        lm0.c cVar = this.f363709i;
        if (cVar != null) {
            cVar.close();
        }
        this.f363716p = i16;
        this.f363717q = i17;
        this.f363709i = lm0.b.b(true, 14L);
        this.f363708h = lm0.b.f298742a.a(14L);
        GLES20.glBindTexture(3553, this.f363709i.f298746e);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9729);
        GLES20.glTexParameteri(3553, 10242, 10497);
        GLES20.glTexParameteri(3553, 10243, 10497);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, this.f363716p, this.f363717q, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glBindTexture(3553, 0);
    }

    public void e() {
        m2.j("MicroMsg.VoipGLSProgram", "%s do destroy", Integer.valueOf(hashCode()));
        lm0.a aVar = this.f363708h;
        if (aVar != null) {
            aVar.close();
        }
        lm0.c cVar = this.f363709i;
        if (cVar != null) {
            cVar.close();
        }
        GLES20.glDeleteProgram(this.f363701a);
        GLES20.glDeleteProgram(this.f363702b);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glFinish();
        FloatBuffer floatBuffer = this.f363711k;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        FloatBuffer floatBuffer2 = this.f363710j;
        if (floatBuffer2 != null) {
            floatBuffer2.clear();
        }
        FloatBuffer floatBuffer3 = this.f363720t;
        if (floatBuffer3 != null) {
            floatBuffer3.clear();
        }
        this.f363720t = null;
        this.f363710j = null;
        this.f363711k = null;
        this.f363701a = 0;
        this.f363702b = 0;
        this.f363708h = null;
        this.f363709i = null;
        this.f363704d = 0;
        this.f363705e = 0;
        this.f363717q = 0;
        this.f363716p = 0;
        this.f363707g = 0;
        this.f363706f = 0;
    }

    public final void f(boolean z16) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        if (z16) {
            GLES20.glViewport(0, 0, this.f363706f, this.f363707g);
            GLES20.glDrawArrays(5, 0, 4);
            ByteBuffer byteBuffer = this.f363715o;
            if (byteBuffer == null || byteBuffer.capacity() < this.f363707g * this.f363706f * 4) {
                this.f363715o = ByteBuffer.allocateDirect(this.f363707g * this.f363706f * 4).order(ByteOrder.nativeOrder());
            }
            this.f363715o.position(0);
            GLES20.glReadPixels(0, 0, this.f363706f, this.f363707g, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f363715o);
            this.f363715o.position(0);
            this.f363715o.array();
            a(0, 0, 0, 0);
        } else {
            GLES20.glViewport(0, 0, this.f363704d, this.f363705e);
            GLES20.glDrawArrays(5, 0, 4);
        }
        GLES20.glUseProgram(0);
        GLES20.glDisableVertexAttribArray(this.f363713m);
        GLES20.glDisableVertexAttribArray(this.f363714n);
    }

    public final void g(int i16, float[] fArr) {
        if (i16 == 1) {
            float f16 = fArr[0];
            float f17 = fArr[1];
            fArr[0] = fArr[4];
            fArr[1] = fArr[5];
            fArr[4] = fArr[6];
            fArr[5] = fArr[7];
            fArr[6] = fArr[2];
            fArr[7] = fArr[3];
            fArr[2] = f16;
            fArr[3] = f17;
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            float f18 = fArr[0];
            float f19 = fArr[1];
            fArr[0] = fArr[2];
            fArr[1] = fArr[3];
            fArr[2] = fArr[6];
            fArr[3] = fArr[7];
            fArr[6] = fArr[4];
            fArr[7] = fArr[5];
            fArr[4] = f18;
            fArr[5] = f19;
            return;
        }
        float f26 = fArr[0];
        fArr[0] = fArr[6];
        fArr[6] = f26;
        float f27 = fArr[1];
        fArr[1] = fArr[7];
        fArr[7] = f27;
        float f28 = fArr[2];
        fArr[2] = fArr[4];
        fArr[4] = f28;
        float f29 = fArr[3];
        fArr[3] = fArr[5];
        fArr[5] = f29;
    }

    public void h(float[] fArr, float[] fArr2) {
        if (fArr2 == null || fArr == null) {
            return;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        g(2, fArrCopyOf);
        FloatBuffer floatBuffer = this.f363711k;
        if (floatBuffer == null || floatBuffer.capacity() < fArrCopyOf.length) {
            this.f363711k = ByteBuffer.allocateDirect(fArrCopyOf.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        this.f363711k.put(fArrCopyOf);
        this.f363711k.position(0);
        float[] fArrCopyOf2 = Arrays.copyOf(fArr, fArr.length);
        FloatBuffer floatBuffer2 = this.f363712l;
        if (floatBuffer2 == null || floatBuffer2.capacity() < fArrCopyOf2.length) {
            this.f363712l = ByteBuffer.allocateDirect(fArrCopyOf2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        this.f363712l.put(fArrCopyOf2);
        this.f363712l.position(0);
    }
}

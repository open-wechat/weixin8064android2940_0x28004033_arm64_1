package hv1;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import lc0.y;
import wm4.k4;

/* loaded from: classes13.dex */
public final class k implements GLSurfaceView.Renderer {
    public int A;
    public lm0.c B;
    public lm0.c C;
    public final FloatBuffer D;
    public final FloatBuffer E;
    public final FloatBuffer F;
    public final float[] G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public ByteBuffer f265284J;

    /* renamed from: a */
    public final boolean f265285a;

    /* renamed from: b */
    public final ou4.j f265286b;

    /* renamed from: c */
    public int f265287c;

    /* renamed from: d */
    public int f265288d;

    /* renamed from: e */
    public Bitmap f265289e;

    /* renamed from: f */
    public lm0.c f265290f;

    /* renamed from: g */
    public SurfaceTexture f265291g;

    /* renamed from: h */
    public lm0.c f265292h;

    /* renamed from: i */
    public boolean f265293i;

    /* renamed from: j */
    public int f265294j;

    /* renamed from: k */
    public int f265295k;

    /* renamed from: l */
    public int f265296l;

    /* renamed from: m */
    public int f265297m;

    /* renamed from: n */
    public int f265298n;

    /* renamed from: o */
    public int f265299o;

    /* renamed from: p */
    public int f265300p;

    /* renamed from: q */
    public int f265301q;

    /* renamed from: r */
    public int f265302r;

    /* renamed from: s */
    public int f265303s;

    /* renamed from: t */
    public int f265304t;

    /* renamed from: u */
    public int f265305u;

    /* renamed from: v */
    public int f265306v;

    /* renamed from: w */
    public int f265307w;

    /* renamed from: x */
    public int f265308x;

    /* renamed from: y */
    public int f265309y;

    /* renamed from: z */
    public k4 f265310z;

    public k(boolean z16, ou4.j jVar) {
        this.f265285a = z16;
        this.f265286b = jVar;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        kotlin.jvm.internal.o.f(floatBufferAsFloatBuffer, "asFloatBuffer(...)");
        this.D = floatBufferAsFloatBuffer;
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        kotlin.jvm.internal.o.f(floatBufferAsFloatBuffer2, "asFloatBuffer(...)");
        this.E = floatBufferAsFloatBuffer2;
        this.F = ByteBuffer.allocateDirect(8).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.G = new float[16];
        this.I = true;
        this.f265284J = ByteBuffer.allocate(this.f265287c * this.f265288d * 4);
    }

    public final void a(boolean z16) {
        lm0.c cVar = this.B;
        if (cVar == null || this.C == null) {
            return;
        }
        int i16 = this.A;
        int i17 = cVar != null ? cVar.f298746e : 0;
        GLES20.glBindFramebuffer(36160, i16);
        GLES20.glBindTexture(3553, i17);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, 640, 640, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i17, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glViewport(0, 0, 640, 640);
        lm0.c cVar2 = this.f265290f;
        FloatBuffer floatBuffer = this.E;
        FloatBuffer floatBuffer2 = this.D;
        if (cVar2 != null) {
            GLES20.glUseProgram(this.f265306v);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, cVar2.f298746e);
            GLES20.glTexParameterf(36197, 10241, 9729.0f);
            GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(36197, 10242, 33071.0f);
            GLES20.glTexParameterf(36197, 10243, 33071.0f);
            GLES20.glUniform1i(this.f265309y, 0);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f265307w, 2, 5126, false, 0, (Buffer) this.D);
            GLES20.glEnableVertexAttribArray(this.f265307w);
            floatBuffer.position(0);
            floatBuffer.put(c.f265262d);
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f265308x, 2, 5126, false, 0, (Buffer) this.E);
            GLES20.glEnableVertexAttribArray(this.f265308x);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f265307w);
            GLES20.glDisableVertexAttribArray(this.f265308x);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindTexture(36197, 0);
            GLES20.glFinish();
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glFinish();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, 640, 640);
        k4 k4Var = this.f265310z;
        if (k4Var != null) {
            lm0.c cVar3 = this.B;
            y.a(k4Var, cVar3 != null ? cVar3.f298746e : 0, false, 0, false, 14, null);
        }
        if (this.I) {
            this.I = false;
            k4 k4Var2 = this.f265310z;
            if (k4Var2 != null) {
                lm0.c cVar4 = this.B;
                y.a(k4Var2, cVar4 != null ? cVar4.f298746e : 0, false, 0, false, 14, null);
            }
        }
        lm0.c cVar5 = this.C;
        if (cVar5 != null) {
            lm0.c.b(cVar5, 640, 640, 0, null, 0, 0, 60, null);
        }
        k4 k4Var3 = this.f265310z;
        if (k4Var3 != null) {
            lm0.c cVar6 = this.B;
            int i18 = cVar6 != null ? cVar6.f298746e : 0;
            lm0.c cVar7 = this.C;
            y.c(k4Var3, i18, cVar7 != null ? cVar7.f298746e : 0, 0L, 0, false, false, false, 124, null);
        }
        lm0.c cVar8 = this.C;
        GLES20.glFinish();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.f265287c, this.f265288d);
        if (cVar8 == null) {
            return;
        }
        GLES20.glViewport(0, 0, this.f265287c, this.f265288d);
        GLES20.glUseProgram(this.f265294j);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, cVar8.f298746e);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glUniform1i(this.f265298n, 0);
        GLES20.glUniform1i(this.f265297m, 2);
        GLES20.glUniform1i(this.f265303s, 1);
        GLES20.glUniform1i(this.f265305u, this.f265285a ? 1 : 0);
        if (this.f265289e != null) {
            GLES20.glActiveTexture(33985);
            lm0.c cVar9 = this.f265292h;
            if (cVar9 != null) {
                Bitmap bitmap = this.f265289e;
                kotlin.jvm.internal.o.d(bitmap);
                lm0.c.c(cVar9, bitmap, 0, 0, 6, null);
            }
            GLES20.glUniform1i(this.f265299o, 1);
        } else {
            GLES20.glUniform1i(this.f265299o, 1);
        }
        floatBuffer2.position(0);
        GLES20.glVertexAttribPointer(this.f265295k, 2, 5126, false, 0, (Buffer) this.D);
        GLES20.glEnableVertexAttribArray(this.f265295k);
        floatBuffer.position(0);
        floatBuffer.put(c.f265261c);
        floatBuffer.position(0);
        GLES20.glVertexAttribPointer(this.f265296l, 2, 5126, false, 0, (Buffer) this.E);
        GLES20.glEnableVertexAttribArray(this.f265296l);
        float f16 = this.f265287c;
        FloatBuffer floatBuffer3 = this.F;
        floatBuffer3.put(f16);
        floatBuffer3.put(this.f265288d);
        floatBuffer3.position(0);
        GLES20.glUniform2fv(this.f265300p, 1, floatBuffer3);
        GLES20.glUniform1f(this.f265301q, Math.max(this.f265287c, this.f265288d) * 0.06666667f);
        float[] fArr = this.G;
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        GLES20.glUniformMatrix4fv(this.f265304t, 1, false, fArr, 0);
        if (this.f265289e != null) {
            GLES20.glUniform1i(this.f265302r, 1);
        } else {
            GLES20.glUniform1i(this.f265302r, 0);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f265295k);
        GLES20.glDisableVertexAttribArray(this.f265296l);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(36197, 0);
        GLES20.glFinish();
        this.f265284J.position(0);
        int i19 = this.f265287c;
        GLES20.glReadPixels(0, 0, i19, i19, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f265284J);
        GLES20.glUseProgram(0);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16640);
            GLES20.glBindFramebuffer(36160, 0);
            SurfaceTexture surfaceTexture = this.f265291g;
            if (surfaceTexture == null) {
                kotlin.jvm.internal.o.o("videoDecodeSurfaceTexture");
                throw null;
            }
            surfaceTexture.updateTexImage();
            a(this.f265293i);
            m2.j("MicroMsg.EmojiCaptureMixRenderer", "draw frame used " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.EmojiCaptureMixRenderer", e16, "EmojiCaptureMixRenderer draw frame failed", new Object[0]);
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markMixFrameDrawFailed", null);
            g0.INSTANCE.B(1012L, 27L, 1L);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        m2.j("MicroMsg.EmojiCaptureMixRenderer", "onSurfaceChanged, width:" + i16 + ", height:" + i17, null);
        this.f265287c = i16;
        this.f265288d = i17;
        this.f265284J = ByteBuffer.allocate(i16 * i17 * 4);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.j("MicroMsg.EmojiCaptureMixRenderer", "onSurfaceCreated", null);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glDisable(2929);
    }
}

package td4;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.SystemClock;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.m0;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import od4.l0;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: f */
    public static final float[] f363721f = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: g */
    public static final float[] f363722g = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: a */
    public int f363723a;

    /* renamed from: b */
    public FloatBuffer f363724b;

    /* renamed from: c */
    public FloatBuffer f363725c;

    /* renamed from: d */
    public lm0.c f363726d;

    /* renamed from: e */
    public SurfaceTexture f363727e;

    public b() {
        this.f363723a = 0;
        this.f363723a = f.a("attribute vec4 vPosition;attribute vec2 vTexCoord;varying vec2 tc;void main() {  gl_Position = vPosition;  tc = vTexCoord;}", "#extension GL_OES_EGL_image_external : require\nprecision highp float;varying vec2 tc;uniform samplerExternalOES sTexture;void main() {   gl_FragColor = texture2D(sTexture, tc);}");
    }

    public void a() {
        m2.j("MicroMsg.VoipGLHProgram", "attachGLContext", null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e eVarB = e.b();
        synchronized (eVarB) {
            m2.j("MicroMsg.VoipHardDecodeUtil", "attachGLContext ,isContextAttached %s", eVarB.f363754a);
            if (eVarB.f363755b == null) {
                lm0.c cVarB = lm0.b.b(false, 14L);
                eVarB.f363755b = cVarB;
                v2protocal.f166780q2 = cVarB;
                m2.j("MicroMsg.VoipHardDecodeUtil", "attachGLContext, texture:%s", cVarB);
            }
            if (eVarB.f363754a.compareAndSet(true, false)) {
                m2.j("MicroMsg.VoipHardDecodeUtil", "current has attach and it need to attach ", null);
            } else {
                if (eVarB.f363754a.compareAndSet(false, true)) {
                    eVarB.f363756c.attachToGLContext(eVarB.f363755b.f298746e);
                    ((m0) eVarB.f363757d).a();
                }
                eVarB.f363754a.get();
            }
        }
        m2.j("MicroMsg.VoipGLHProgram", "attachGLContext done, used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public void b() {
        l0 l0Var;
        m2.j("MicroMsg.VoipGLHProgram", "detachGLContext", null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e eVarB = e.b();
        synchronized (eVarB) {
            m2.o("MicroMsg.VoipHardDecodeUtil", "detachGLContext, isContextAttached %s", eVarB.f363754a);
            if (eVarB.f363754a.compareAndSet(false, false)) {
                m2.j("MicroMsg.VoipHardDecodeUtil", "current has attach and it need to detach ", null);
            }
            if (eVarB.f363754a.compareAndSet(true, false) && (l0Var = eVarB.f363756c) != null) {
                l0Var.detachFromGLContext();
                lm0.c cVar = eVarB.f363755b;
                if (cVar != null) {
                    cVar.close();
                    eVarB.f363755b = null;
                }
            }
        }
        m2.j("MicroMsg.VoipGLHProgram", "detachGLContext done, used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public void c() {
        SurfaceTexture surfaceTexture = this.f363727e;
        if (surfaceTexture != null) {
            try {
                try {
                    surfaceTexture.updateTexImage();
                } catch (Exception e16) {
                    m2.n("MicroMsg.VoipGLHProgram", e16, "updateTexImage error", new Object[0]);
                }
                GLES20.glUseProgram(this.f363723a);
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f363723a, "vPosition");
                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f363723a, "vTexCoord");
                int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f363723a, "sTexture");
                GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 8, (Buffer) this.f363724b);
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 8, (Buffer) this.f363725c);
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, this.f363726d.f298746e);
                GLES20.glUniform1i(iGlGetUniformLocation, 0);
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glFinish();
                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
                GLES20.glBindTexture(36197, 0);
            } catch (Exception e17) {
                m2.n("MicroMsg.VoipGLHProgram", e17, "renderThis error", new Object[0]);
            }
        }
    }
}

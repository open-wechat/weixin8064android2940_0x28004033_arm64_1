package qv3;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Iterator;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes4.dex */
public class g implements GLSurfaceView.Renderer {

    /* renamed from: a, reason: collision with root package name */
    public final Context f340528a;

    /* renamed from: b, reason: collision with root package name */
    public int f340529b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f340530c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GLViewContainer f340531d;

    public g(GLViewContainer gLViewContainer, Context context) {
        this.f340531d = gLViewContainer;
        this.f340528a = context;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        String str;
        GLViewContainer gLViewContainer;
        Iterator it;
        boolean z16;
        String str2;
        float f16;
        Bitmap bitmap;
        String str3 = "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$GLViewRenderer";
        SnsMethodCalculate.markStartTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$GLViewRenderer");
        boolean z17 = false;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLViewContainer gLViewContainer2 = this.f340531d;
        Iterator it5 = GLViewContainer.a(gLViewContainer2).iterator();
        while (it5.hasNext()) {
            a aVar = (a) it5.next();
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            float[] fArr = gLViewContainer2.f153797n;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
            if (aVar.f340517u != 0) {
                SnsMethodCalculate.markEndTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
            } else {
                if (aVar.f340506j == null || aVar.f340507k == null) {
                    str = str3;
                    gLViewContainer = gLViewContainer2;
                    it = it5;
                    z16 = z17;
                    SnsMethodCalculate.markEndTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                } else {
                    boolean z18 = aVar.f340514r;
                    if (z18) {
                        if (z18 && (bitmap = aVar.f340504h) != null && aVar.f340510n == 0) {
                            aVar.f340510n = i.b(bitmap);
                        }
                        c cVar = (c) aVar;
                        SnsMethodCalculate.markStartTimeMs("onGetMVPMatrix", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                        float[] fArr2 = new float[16];
                        float[] fArr3 = cVar.M;
                        Matrix.setIdentityM(fArr3, 0);
                        SnsMethodCalculate.markStartTimeMs("updateNormalizedTransXY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                        SnsMethodCalculate.markStartTimeMs("getParentWidth", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        int i16 = cVar.f340498b;
                        SnsMethodCalculate.markEndTimeMs("getParentWidth", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        float f17 = -(i16 - cVar.f340500d);
                        SnsMethodCalculate.markStartTimeMs("getBaseDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        gLViewContainer = gLViewContainer2;
                        float f18 = cVar.f340515s;
                        SnsMethodCalculate.markEndTimeMs("getBaseDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        float f19 = f17 / f18;
                        SnsMethodCalculate.markStartTimeMs("getParentHeight", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        it = it5;
                        int i17 = cVar.f340499c;
                        SnsMethodCalculate.markEndTimeMs("getParentHeight", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        float f26 = i17 - cVar.f340501e;
                        SnsMethodCalculate.markStartTimeMs("getBaseDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        float f27 = cVar.f340515s;
                        SnsMethodCalculate.markEndTimeMs("getBaseDimen", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                        cVar.f340522y = f19 + cVar.h(cVar.f340520w + cVar.f340519J);
                        cVar.f340523z = (f26 / f27) - cVar.h(cVar.f340521x + cVar.K);
                        if (cVar.I) {
                            float f28 = cVar.E;
                            SnsMethodCalculate.markStartTimeMs("getX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            float f29 = cVar.f340519J;
                            SnsMethodCalculate.markStartTimeMs("getTranslationX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            str2 = "onGetMVPMatrix";
                            float f36 = cVar.f340520w;
                            SnsMethodCalculate.markEndTimeMs("getTranslationX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            SnsMethodCalculate.markEndTimeMs("getX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            float f37 = -((f28 - ((f29 + f36) + (cVar.f340500d / 2.0f))) + cVar.f340520w);
                            float f38 = cVar.F;
                            SnsMethodCalculate.markStartTimeMs("getY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            float f39 = cVar.K;
                            SnsMethodCalculate.markStartTimeMs("getTranslationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            str = str3;
                            float f46 = cVar.f340521x;
                            SnsMethodCalculate.markEndTimeMs("getTranslationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            SnsMethodCalculate.markEndTimeMs("getY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                            float f47 = (f38 - ((f39 + f46) + (cVar.f340501e / 2.0f))) + cVar.f340521x;
                            cVar.G = cVar.h(f37);
                            cVar.H = cVar.h(f47);
                            f16 = 0.0f;
                        } else {
                            str = str3;
                            str2 = "onGetMVPMatrix";
                            f16 = 0.0f;
                            cVar.G = 0.0f;
                            cVar.H = 0.0f;
                        }
                        SnsMethodCalculate.markEndTimeMs("updateNormalizedTransXY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                        Matrix.translateM(fArr3, 0, cVar.f340522y, cVar.f340523z, f16);
                        Matrix.rotateM(cVar.M, 0, 0.0f, 1.0f, 0.0f, 0.0f);
                        Matrix.rotateM(cVar.M, 0, cVar.D, 0.0f, 1.0f, 0.0f);
                        Matrix.translateM(fArr3, 0, -cVar.G, -cVar.H, 0.0f);
                        Matrix.rotateM(cVar.M, 0, cVar.C, 0.0f, 0.0f, 1.0f);
                        z16 = false;
                        Matrix.translateM(fArr3, 0, cVar.G, cVar.H, 0.0f);
                        Matrix.scaleM(fArr3, 0, cVar.A, cVar.B, 1.0f);
                        Matrix.multiplyMM(fArr2, 0, fArr, 0, cVar.M, 0);
                        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                        GLES20.glUseProgram(aVar.f340511o);
                        int iGlGetAttribLocation = GLES20.glGetAttribLocation(aVar.f340511o, "aPosition");
                        aVar.f340508l = iGlGetAttribLocation;
                        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                        GLES20.glVertexAttribPointer(aVar.f340508l, 3, 5126, false, 12, (Buffer) aVar.f340506j);
                        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(aVar.f340511o, "aTextureCoord");
                        aVar.f340509m = iGlGetAttribLocation2;
                        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                        GLES20.glVertexAttribPointer(aVar.f340509m, 2, 5126, false, 8, (Buffer) aVar.f340507k);
                        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(aVar.f340511o, "uMVPMatrix"), 1, false, fArr2, 0);
                        int iGlGetUniformLocation = GLES20.glGetUniformLocation(aVar.f340511o, "uAlpha");
                        SnsMethodCalculate.markStartTimeMs("onGetAlpha", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                        float f48 = cVar.L;
                        SnsMethodCalculate.markEndTimeMs("onGetAlpha", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                        GLES20.glUniform1f(iGlGetUniformLocation, f48);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, aVar.f340510n);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glDisableVertexAttribArray(aVar.f340508l);
                        SnsMethodCalculate.markEndTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
                    }
                }
                z17 = z16;
                gLViewContainer2 = gLViewContainer;
                it5 = it;
                str3 = str;
            }
            str = str3;
            gLViewContainer = gLViewContainer2;
            it = it5;
            z16 = z17;
            z17 = z16;
            gLViewContainer2 = gLViewContainer;
            it5 = it;
            str3 = str;
        }
        String str4 = str3;
        if (this.f340529b == 0) {
            this.f340530c = System.currentTimeMillis();
        }
        int i18 = this.f340529b + 1;
        this.f340529b = i18;
        if (i18 == 20) {
            m2.j("GLViewContainer", "FrameRate=" + ((this.f340529b * 1000.0f) / (System.currentTimeMillis() - this.f340530c)), null);
            this.f340530c = 0L;
            this.f340529b = 0;
        }
        SnsMethodCalculate.markEndTimeMs("onDrawFrame", str4);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceChanged", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$GLViewRenderer");
        m2.j("GLViewContainer", "onSurfaceChanged, w=" + i16 + ", h=" + i17, null);
        GLES20.glViewport(0, 0, i16, i17);
        float f16 = ((float) i16) / ((float) i17);
        int i18 = GLViewContainer.f153789q;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        GLViewContainer gLViewContainer = this.f340531d;
        float[] fArr = gLViewContainer.f153798o;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        Matrix.orthoM(fArr, 0, -f16, f16, -1.0f, 1.0f, -10.0f, 10.0f);
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        float[] fArr2 = gLViewContainer.f153799p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        float[] fArr3 = gLViewContainer.f153797n;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        float[] fArr4 = gLViewContainer.f153798o;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        float[] fArr5 = gLViewContainer.f153799p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        Matrix.multiplyMM(fArr3, 0, fArr4, 0, fArr5, 0);
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        gLViewContainer.f153791e = i16;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        gLViewContainer.f153792f = i17;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        gLViewContainer.g(i16, i17);
        if (i16 != 0 && i17 != 0) {
            Iterator it = GLViewContainer.a(gLViewContainer).iterator();
            while (it.hasNext()) {
                ((a) it.next()).e(i16, i17);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceChanged", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$GLViewRenderer");
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceCreated", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$GLViewRenderer");
        m2.j("GLViewContainer", "onSurfaceCreated", null);
        SnsMethodCalculate.markStartTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLProgramLoader");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("loadShader", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, "attribute vec4 aPosition;attribute vec2 aTextureCoord;uniform mat4 uMVPMatrix;varying vec2 vTextureCoord;void main(){gl_Position = uMVPMatrix * aPosition;\nvTextureCoord = aTextureCoord;\n}");
        GLES20.glCompileShader(iGlCreateShader);
        SnsMethodCalculate.markEndTimeMs("loadShader", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        SnsMethodCalculate.markStartTimeMs("loadShader", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, "precision lowp float;varying vec2 vTextureCoord;uniform float uAlpha;uniform sampler2D uTexture;void main() {gl_FragColor = texture2D(uTexture, vTextureCoord);float alpha = uAlpha;gl_FragColor.a = gl_FragColor.a * alpha;gl_FragColor.r = gl_FragColor.r * alpha;gl_FragColor.g = gl_FragColor.g * alpha;gl_FragColor.b = gl_FragColor.b * alpha;}");
        GLES20.glCompileShader(iGlCreateShader2);
        SnsMethodCalculate.markEndTimeMs("loadShader", "com.tencent.mm.plugin.sns.ad.widget.gllib.Utils");
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        m2.j("GLProgramLoader", "loadProgram, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", progrom=" + iGlCreateProgram, null);
        SnsMethodCalculate.markEndTimeMs("loadProgram", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLProgramLoader");
        int i16 = GLViewContainer.f153789q;
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        GLViewContainer gLViewContainer = this.f340531d;
        gLViewContainer.f153794h = iGlCreateProgram;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        HashMap map = gLViewContainer.f153795i;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        map.clear();
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        gLViewContainer.f153793g = true;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        Iterator it = GLViewContainer.a(gLViewContainer).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            int i17 = gLViewContainer.f153794h;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            aVar.d(gLViewContainer, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceCreated", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$GLViewRenderer");
    }
}

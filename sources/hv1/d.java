package hv1;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.Surface;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f265263d;

    public d(j jVar) {
        this.f265263d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EGLConfig eGLConfig;
        int i16;
        Object obj = EGL10.EGL_DEFAULT_DISPLAY;
        j jVar = this.f265263d;
        EGL10 egl10 = jVar.f265273c;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(obj);
        jVar.f265274d = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            m2.e("MicroMsg.EmojiCaptureEGLPixelBuffer", "egl get display error: %s", GLUtils.getEGLErrorString(egl10.eglGetError()));
        }
        int i17 = 0;
        if (egl10.eglInitialize(jVar.f265274d, new int[2])) {
            EGLDisplay eGLDisplay = jVar.f265274d;
            kotlin.jvm.internal.o.f(eGLDisplay, "eGLDisplay");
            int[] iArr = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, 12344};
            int[] iArr2 = new int[1];
            egl10.eglChooseConfig(eGLDisplay, iArr, null, 0, iArr2);
            int i18 = iArr2[0];
            EGLConfig[] eGLConfigArr = new EGLConfig[i18];
            if (egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, i18, iArr2)) {
                eGLConfig = eGLConfigArr[0];
            } else {
                m2.e("MicroMsg.EmojiCaptureGLUtil", "egl choose config failed: %s", GLUtils.getEGLErrorString(egl10.eglGetError()));
                eGLConfig = null;
            }
            jVar.f265277g = eGLConfig;
            if (eGLConfig != null) {
                jVar.f265275e = egl10.eglCreateContext(jVar.f265274d, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
                EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(jVar.f265274d, eGLConfig, new int[]{12375, km.f31538e, 12374, km.f31538e, 12344});
                jVar.f265276f = eGLSurfaceEglCreatePbufferSurface;
                if (eGLSurfaceEglCreatePbufferSurface == EGL10.EGL_NO_SURFACE || jVar.f265275e == EGL10.EGL_NO_CONTEXT) {
                    if (egl10.eglGetError() == 12299) {
                        m2.e("MicroMsg.EmojiCaptureEGLPixelBuffer", "eglCreateWindowSurface returned EGL_BAD_NATIVE_WINDOW. ", null);
                    } else {
                        m2.e("MicroMsg.EmojiCaptureEGLPixelBuffer", "eglCreateWindowSurface failed : %s", GLUtils.getEGLErrorString(egl10.eglGetError()));
                    }
                    i16 = -1;
                } else {
                    i16 = 0;
                }
                if (i16 < 0) {
                    m2.e("MicroMsg.EmojiCaptureEGLPixelBuffer", "createEGLContext failed " + i16, null);
                    m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markPixelBufferInitFailed", null);
                    g0.INSTANCE.B(1012L, 25L, 1L);
                } else {
                    EGLDisplay eGLDisplay2 = jVar.f265274d;
                    EGLSurface eGLSurface = jVar.f265276f;
                    if (!egl10.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, jVar.f265275e)) {
                        m2.e("MicroMsg.EmojiCaptureEGLPixelBuffer", "eglMakeCurrent failed : " + GLUtils.getEGLErrorString(egl10.eglGetError()), null);
                        m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markPixelBufferInitFailed", null);
                        g0.INSTANCE.B(1012L, 25L, 1L);
                    }
                    GL gl6 = jVar.f265275e.getGL();
                    kotlin.jvm.internal.o.e(gl6, "null cannot be cast to non-null type javax.microedition.khronos.opengles.GL10");
                    jVar.f265278h = (GL10) gl6;
                }
            }
        } else {
            m2.e("MicroMsg.EmojiCaptureEGLPixelBuffer", "egl init error: %s", GLUtils.getEGLErrorString(egl10.eglGetError()));
            m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markPixelBufferInitFailed", null);
            g0.INSTANCE.B(1012L, 25L, 1L);
        }
        k kVar = new k(jVar.f265271a, jVar.f265272b);
        jVar.f265279i = kVar;
        if (!kVar.H) {
            m2.j("MicroMsg.EmojiCaptureMixRenderer", "init: ", null);
            lm0.c cVarB = lm0.b.b(false, -1L);
            kVar.f265291g = new SurfaceTexture(cVarB.f298746e);
            kVar.f265290f = cVarB;
            b bVar = c.f265259a;
            kVar.f265292h = lm0.b.b(true, -1L);
            int iB = bVar.b("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES videoExternalTexture;\n        uniform sampler2D videoNormalTexture;\n        uniform sampler2D emojiTexture;\n        uniform vec2 size;\n        uniform float radius;\n        uniform int hasEmojiTexture;\n        uniform int useNormalVideoTexture;\n        uniform int enableAlpha;\n\n        vec4 blendTexture(vec4 source, vec4 blend) {\n            if (blend.a <= 0.0) {\n                return source;\n            }\n            float sourceAlpha = 1.0 - blend.a;\n            float alpha = max(source.a, blend.a);\n            float r = max(0.0, min(sourceAlpha * source.r + blend.r, 1.0));\n            float g = max(0.0, min(sourceAlpha * source.g + blend.g, 1.0));\n            float b = max(0.0, min(sourceAlpha * source.b + blend.b, 1.0));\n            vec4 result = vec4(r, g, b, alpha);\n            if (alpha != 1.0) {\n                r = r + (1.0 - alpha) * 0.95;\n                g = g + (1.0 - alpha) * 0.95;\n                b = b + (1.0 - alpha) * 0.95;\n                r = max(0.0, min(r, 1.0));\n                g = max(0.0, min(g, 1.0));\n                b = max(0.0, min(b, 1.0));\n                return vec4(r, g, b, 1.0);\n            } else {\n                return vec4(r, g, b, alpha);\n            }\n        }\n\n        void main () {\n            vec2 bottomLeftCenter = vec2(radius, radius);\n            vec2 bottomRightCenter = vec2(size.x - radius, radius);\n            vec2 topLeftCenter = vec2(radius, size.y - radius);\n            vec2 topRightCenter = vec2(size.x - radius, size.y - radius);\n            if ((gl_FragCoord.x < bottomLeftCenter.x && gl_FragCoord.y < bottomLeftCenter.y && distance(gl_FragCoord.xy, bottomLeftCenter) > radius) ||\n                    (gl_FragCoord.x > bottomRightCenter.x && gl_FragCoord.y < bottomRightCenter.y && distance(gl_FragCoord.xy, bottomRightCenter) > radius) ||\n                    (gl_FragCoord.x < topLeftCenter.x && gl_FragCoord.y > topLeftCenter.y && distance(gl_FragCoord.xy, topLeftCenter) > radius) ||\n                    (gl_FragCoord.x > topRightCenter.x && gl_FragCoord.y > topRightCenter.y && distance(gl_FragCoord.xy, topRightCenter) > radius))  {\n                gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0);\n                return;\n            } else {\n                vec4 videoColor;\n                if (useNormalVideoTexture == 1) {\n                    videoColor = texture2D(videoNormalTexture, v_texCoord);\n                } else {\n                    videoColor = texture2D(videoExternalTexture, v_texCoord);\n                }\n                if (enableAlpha == 0) {\n                    if (videoColor.a < 0.3) {\n                        videoColor = vec4(0.0, 0.0, 0.0, 0.0);\n                    } else {\n                        videoColor.a = 1.0;\n                    }\n                } else {\n                    if (videoColor.a == 0.0) {\n                        videoColor = vec4(0.0, 0.0, 0.0, 0.0);\n                    }\n                }\n                if (hasEmojiTexture == 1) {\n                    gl_FragColor = blendTexture(videoColor, texture2D(emojiTexture, v_texCoord));\n                } else {\n                    gl_FragColor = videoColor;\n                }\n            }\n        }\n        ");
            kVar.f265294j = iB;
            kVar.f265295k = GLES20.glGetAttribLocation(iB, "a_position");
            kVar.f265296l = GLES20.glGetAttribLocation(kVar.f265294j, "a_texCoord");
            kVar.f265297m = GLES20.glGetUniformLocation(kVar.f265294j, "videoExternalTexture");
            kVar.f265298n = GLES20.glGetUniformLocation(kVar.f265294j, "videoNormalTexture");
            kVar.f265299o = GLES20.glGetUniformLocation(kVar.f265294j, "emojiTexture");
            kVar.f265300p = GLES20.glGetUniformLocation(kVar.f265294j, "size");
            kVar.f265301q = GLES20.glGetUniformLocation(kVar.f265294j, "radius");
            kVar.f265302r = GLES20.glGetUniformLocation(kVar.f265294j, "hasEmojiTexture");
            kVar.f265304t = GLES20.glGetUniformLocation(kVar.f265294j, "uMatrix");
            kVar.f265303s = GLES20.glGetUniformLocation(kVar.f265294j, "useNormalVideoTexture");
            kVar.f265305u = GLES20.glGetUniformLocation(kVar.f265294j, "enableAlpha");
            int iB2 = bVar.b("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        void main() {\n            gl_Position = a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
            kVar.f265306v = iB2;
            kVar.f265307w = GLES20.glGetAttribLocation(iB2, "a_position");
            kVar.f265308x = GLES20.glGetAttribLocation(kVar.f265306v, "a_texCoord");
            kVar.f265309y = GLES20.glGetUniformLocation(kVar.f265306v, "texture");
            kVar.D.put(c.f265260b);
            kVar.E.put(c.f265261c);
            int[] iArr3 = new int[1];
            GLES20.glGenFramebuffers(1, iArr3, 0);
            int i19 = iArr3[0];
            if (i19 == 0) {
                m2.e("MicroMsg.EmojiCaptureGLUtil", "gen frame buffer error", null);
            } else {
                i17 = i19;
            }
            kVar.A = i17;
            kVar.B = lm0.b.b(true, -1L);
            kVar.C = lm0.b.b(true, -1L);
            kVar.H = true;
        }
        k kVar2 = jVar.f265279i;
        if (kVar2 == null) {
            kotlin.jvm.internal.o.o("renderer");
            throw null;
        }
        SurfaceTexture surfaceTexture = kVar2.f265291g;
        if (surfaceTexture == null) {
            kotlin.jvm.internal.o.o("videoDecodeSurfaceTexture");
            throw null;
        }
        surfaceTexture.setOnFrameAvailableListener(new g(jVar));
        k kVar3 = jVar.f265279i;
        if (kVar3 == null) {
            kotlin.jvm.internal.o.o("renderer");
            throw null;
        }
        SurfaceTexture surfaceTexture2 = kVar3.f265291g;
        if (surfaceTexture2 != null) {
            jVar.f265280j = new Surface(surfaceTexture2);
        } else {
            kotlin.jvm.internal.o.o("videoDecodeSurfaceTexture");
            throw null;
        }
    }
}

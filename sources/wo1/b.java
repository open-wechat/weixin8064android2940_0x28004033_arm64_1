package wo1;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import sd4.d;
import um0.i;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public volatile d f394099a;

    /* renamed from: b, reason: collision with root package name */
    public final int f394100b;

    public b() {
        int iR = i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        void main() {\n            gl_Position = a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "#extension GL_OES_EGL_image_external : require\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform samplerExternalOES texture;\n\n        void main () {\n            gl_FragColor = texture2D(texture, v_texCoord);\n        }\n        ");
        this.f394100b = iR;
        GLES20.glGetAttribLocation(iR, "a_position");
        GLES20.glGetAttribLocation(iR, "a_texCoord");
        GLES20.glGetUniformLocation(iR, "texture");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
    }
}

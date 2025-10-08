package k65;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f286625a;

    /* renamed from: b, reason: collision with root package name */
    public final String f286626b;

    /* renamed from: c, reason: collision with root package name */
    public final String f286627c;

    /* renamed from: d, reason: collision with root package name */
    public int f286628d;

    /* renamed from: e, reason: collision with root package name */
    public int f286629e;

    /* renamed from: f, reason: collision with root package name */
    public int f286630f;

    /* renamed from: g, reason: collision with root package name */
    public int f286631g;

    /* renamed from: h, reason: collision with root package name */
    public int f286632h;

    /* renamed from: i, reason: collision with root package name */
    public int f286633i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f286634j;

    public c() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    public void a() {
    }

    public void b(int i16, int i17, int i18, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUseProgram(this.f286628d);
        h();
        if (this.f286634j) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f286629e, 2, 5126, false, 8, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f286629e);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f286631g, 2, 5126, false, 8, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f286631g);
            if (i16 != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i16);
                GLES20.glUniform1i(this.f286630f, 0);
            }
            c(i17, floatBuffer, floatBuffer2);
            d(i18, floatBuffer, floatBuffer2);
            GLES20.glViewport(0, 0, this.f286632h, this.f286633i);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f286629e);
            GLES20.glDisableVertexAttribArray(this.f286631g);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public void c(int i16, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
    }

    public void d(int i16, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
    }

    public void e() {
        int iA;
        int[] iArr = new int[1];
        int iA2 = k.a(this.f286626b, 35633);
        int i16 = 0;
        if (iA2 != 0 && (iA = k.a(this.f286627c, 35632)) != 0) {
            int iGlCreateProgram = GLES20.glCreateProgram();
            GLES20.glAttachShader(iGlCreateProgram, iA2);
            GLES20.glAttachShader(iGlCreateProgram, iA);
            GLES20.glLinkProgram(iGlCreateProgram);
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] > 0) {
                GLES20.glDeleteShader(iA2);
                GLES20.glDeleteShader(iA);
                i16 = iGlCreateProgram;
            }
        }
        this.f286628d = i16;
        this.f286629e = GLES20.glGetAttribLocation(i16, "position");
        this.f286630f = GLES20.glGetUniformLocation(this.f286628d, "inputImageTexture");
        this.f286631g = GLES20.glGetAttribLocation(this.f286628d, "inputTextureCoordinate");
        this.f286634j = true;
    }

    public void f(int i16, int i17) {
        this.f286632h = i16;
        this.f286633i = i17;
    }

    public void g(Runnable runnable) {
        synchronized (this.f286625a) {
            this.f286625a.addLast(runnable);
        }
    }

    public void h() {
        while (true) {
            LinkedList linkedList = this.f286625a;
            if (linkedList.isEmpty()) {
                return;
            } else {
                ((Runnable) linkedList.removeFirst()).run();
            }
        }
    }

    public c(String str, String str2) {
        this.f286625a = new LinkedList();
        this.f286626b = str;
        this.f286627c = str2;
    }
}

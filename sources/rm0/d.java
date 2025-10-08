package rm0;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ri0.a2;

/* loaded from: classes13.dex */
public class d extends a {
    public final lm0.c C;
    public final lm0.c D;
    public final lm0.c E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f346958J;
    public final int K;
    public final int L;
    public ByteBuffer M;
    public ByteBuffer N;
    public ByteBuffer O;
    public byte[] P;
    public e Q;
    public sm0.a R;

    public d(int i16, int i17, int i18, int i19, int i26, int i27, int i28, i iVar) {
        super(i16, i17, (i28 & 4) != 0 ? i16 : i18, (i28 & 8) != 0 ? i17 : i19, (i28 & 16) != 0 ? 1 : i26, (i28 & 32) != 0 ? 1 : i27);
        this.P = new byte[0];
        int iR = um0.i.f374260a.r("\n        attribute vec4 a_position;\n        attribute vec2 a_texCoord;\n        varying vec2 v_texCoord;\n        uniform mat4 uMatrix;\n        void main() {\n            gl_Position = uMatrix * a_position;\n            v_texCoord = a_texCoord;\n        }\n        ", "\n        #ifdef GL_ES\n        precision highp float;\n        #endif\n\n        varying vec2 v_texCoord;\n        uniform sampler2D y_texture;\n        uniform sampler2D u_texture;\n        uniform sampler2D v_texture;\n\n        void main () {\n           float r, g, b, y, u, v;\n\n        //We had put the Y values of each pixel to the R,G,B components by GL_LUMINANCE,\n        //that's why we're pulling it from the R component, we could also use G or B\n           y = texture2D(y_texture, v_texCoord).r;\n\n        //We had put the U and V values of each pixel to the A and R,G,B components of the\n        //texture respectively using GL_LUMINANCE_ALPHA. Since U,V bytes are interspread\n        //in the texture, this is probably the fastest way to use them in the shader\n        //GL_LUMINANCE_ALPHA is a luminance/alpha pair, so r correspond to v, and\n        //a correspond to u\n        //NV21 is a VUVU pair\n           v = texture2D(v_texture, v_texCoord).r;\n           u = texture2D(u_texture, v_texCoord).r;\n           u = u - 0.5;\n           v = v - 0.5;\n\n        //The numbers are just YUV to RGB conversion constants\n        //https://en.wikipedia.org/wiki/YUV#Y.E2.80.B2UV420sp_.28NV21.29_to_RGB_conversion_.28Android.29\n           r = y + 1.370705 * v;\n           g = y - 0.337633 * u - 0.698001 * v;\n           b = y + 1.732446 * u;\n\n        //We finally set the RGB color of our pixel\n           gl_FragColor = vec4(r, g, b, 1.0);\n        }\n        ");
        this.F = iR;
        if (iR == 0) {
            m2.e("MicroMsg.GLTextureRenderProcI420ToRgb", "checkInit, load program failed!", null);
        }
        this.H = GLES20.glGetAttribLocation(iR, "a_position");
        this.G = GLES20.glGetAttribLocation(iR, "a_texCoord");
        this.I = GLES20.glGetUniformLocation(iR, "y_texture");
        this.f346958J = GLES20.glGetUniformLocation(iR, "u_texture");
        this.K = GLES20.glGetUniformLocation(iR, "v_texture");
        this.L = GLES20.glGetUniformLocation(iR, "uMatrix");
        this.C = lm0.b.b(true, 5L);
        this.D = lm0.b.b(true, 5L);
        this.E = lm0.b.b(true, 5L);
    }

    @Override // rm0.a
    public void f() {
        super.f();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // rm0.a
    public void n() {
        super.n();
        this.C.close();
        this.D.close();
        e eVar = this.Q;
        if (eVar != null) {
            eVar.n();
        }
        sm0.a aVar = this.R;
        if (aVar != null) {
            ((a2) aVar).b();
        }
        this.R = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    @Override // rm0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rm0.d.p():void");
    }

    @Override // rm0.a
    public void q(byte[] frame) {
        o.g(frame, "frame");
        this.P = frame;
    }
}

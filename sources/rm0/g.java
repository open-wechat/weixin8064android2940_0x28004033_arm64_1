package rm0;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import kotlin.jvm.internal.i;

/* loaded from: classes13.dex */
public final class g extends a {
    public final Float[][] C;
    public final Float[][] D;
    public Float[][] E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J */
    public final int f346960J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public int U;
    public boolean V;
    public boolean W;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(int i16, int i17, int i18, int i19, int i26, int i27, i iVar) {
        int i28 = (i27 & 1) != 0 ? 0 : i16;
        int i29 = (i27 & 2) != 0 ? 0 : i17;
        super(i28, i29, (i27 & 4) != 0 ? i28 : i18, (i27 & 8) != 0 ? i29 : i19, (i27 & 16) != 0 ? 2 : i26, 1);
        Float fValueOf = Float.valueOf(0.0f);
        Float[] fArr = {Float.valueOf(0.299f), Float.valueOf(0.587f), Float.valueOf(0.114f), fValueOf};
        Float fValueOf2 = Float.valueOf(0.5f);
        Float[][] fArr2 = {fArr, new Float[]{Float.valueOf(-0.169f), Float.valueOf(-0.331f), fValueOf2, fValueOf}, new Float[]{fValueOf2, Float.valueOf(-0.419f), Float.valueOf(-0.081f), fValueOf}};
        this.C = fArr2;
        this.D = new Float[][]{new Float[]{Float.valueOf(0.2126f), Float.valueOf(0.7152f), Float.valueOf(0.0722f), fValueOf}, new Float[]{Float.valueOf(-0.1146f), Float.valueOf(-0.3854f), fValueOf2, fValueOf}, new Float[]{fValueOf2, Float.valueOf(-0.4542f), Float.valueOf(-0.0468f), fValueOf}};
        this.E = fArr2;
        this.U = -1;
        um0.g gVar = um0.i.f374260a;
        int iR = gVar.r("#version 300 es\n            precision highp float;\n\n            layout(location = 0) in vec4 a_position;\n            layout(location = 1) in vec2 a_texCoord;\n\n            uniform mat4 uMatrix;\n\n            out vec2 v_texCoord;\n            out float nextLine;\n\n            void main() {\n                v_texCoord = a_texCoord;\n                gl_Position = uMatrix * a_position;\n                nextLine = gl_Position.x;\n            }\n            ", "#version 300 es\n            precision highp float;\n            layout(location = 0) out vec4 outColor;\n\n            uniform int yoffset;\n            uniform vec4 preMultip;\n            uniform float inTextureWidth;\n            uniform float inTextureHeight;\n\n            uniform sampler2D inTexture;\n            in vec2 v_texCoord;\n            in float nextLine;\n\n            float getPointValue(float xCoord, int yCoord, int xOffset) {\n                vec4 color0 = texelFetch(inTexture, ivec2(int(xCoord - 1.0) + xOffset, yCoord), 0);\n                vec4 color1 = texelFetch(inTexture, ivec2(int(xCoord) + xOffset, yCoord), 0);\n                vec4 color2 = texelFetch(inTexture, ivec2(int(xCoord - 1.0) + xOffset, yCoord - 1), 0);\n                vec4 color3 = texelFetch(inTexture, ivec2(int(xCoord) + xOffset, yCoord - 1), 0);\n                vec4 values = preMultip * mat4(color0, color1, color2, color3);\n                float res = 0.0;\n                for (int i = 0; i < 4; i++) {\n                    res += values[i];\n                }\n                return res / 4.0;\n            }\n\n            void main() {\n                float nl = step(0.0, nextLine);\n                int yCoord = int((gl_FragCoord.y - float(yoffset)) * 4.0 - 1.0 + (nl * 2.0));\n                float xCoord = (gl_FragCoord.x * 8.0) - (nl * inTextureWidth);\n\n                outColor[0] = getPointValue(xCoord, yCoord, -3);\n                outColor[1] = getPointValue(xCoord, yCoord, -1);\n                outColor[2] = getPointValue(xCoord, yCoord, 1);\n                outColor[3] = getPointValue(xCoord, yCoord, 3);\n\n                outColor = outColor + 0.5;\n            }\n        ");
        this.F = iR;
        m2.j("RGB2YUVI420RenderProc", "init programIdUV:" + iR, null);
        this.G = GLES20.glGetUniformLocation(iR, "yoffset");
        this.H = GLES20.glGetUniformLocation(iR, "inTexture");
        this.I = GLES20.glGetUniformLocation(iR, "preMultip");
        this.f346960J = GLES20.glGetUniformLocation(iR, "uMatrix");
        this.K = GLES20.glGetUniformLocation(iR, "inTextureWidth");
        this.L = GLES20.glGetUniformLocation(iR, "inTextureHeight");
        int iR2 = gVar.r("#version 300 es\n            precision highp float;\n            layout(location = 0) in vec4 a_position;\n            layout(location = 1) in vec2 a_texCoord;\n            uniform mat4 uMatrix;\n            out vec2 v_texCoord;\n            void main() {\n                v_texCoord = a_texCoord;\n                gl_Position = uMatrix * a_position;\n            }\n            ", "#version 300 es\n            precision highp float;\n            layout(location = 0) out vec4 outColor;\n            uniform int yoffset;\n            uniform vec4 preMultip;\n\n            uniform sampler2D inTexture;\n            in vec2 v_texCoord;\n            uniform float inTextureWidth;\n            uniform float inTextureHeight;\n\n            void main() {\n                float xCoord = v_texCoord.x;\n                float yCoord = v_texCoord.y;\n                vec4 color;\n\n                float realx = gl_FragCoord.x * 4.0 - 0.5;\n                int realY = int(gl_FragCoord.y - float(yoffset));\n                vec4 color0 = texelFetch(inTexture, ivec2(int(realx - 1.5), realY), 0);\n\n                vec4 color1 = texelFetch(inTexture, ivec2(int(realx - 0.5), realY), 0);\n\n                vec4 color2 = texelFetch(inTexture, ivec2(int(realx + 0.5), realY), 0);\n\n                vec4 color3 = texelFetch(inTexture, ivec2(int(realx + 1.5), realY), 0);\n                outColor = preMultip * mat4(color0, color1, color2, color3);\n            }\n        ");
        this.M = iR2;
        m2.j("RGB2YUVI420RenderProc", "init programIdY:" + iR2, null);
        this.N = GLES20.glGetUniformLocation(iR2, "inTexture");
        this.O = GLES20.glGetUniformLocation(iR2, "uMatrix");
        this.P = GLES20.glGetUniformLocation(iR2, "yoffset");
        this.Q = GLES20.glGetUniformLocation(iR2, "preMultip");
        this.R = GLES20.glGetUniformLocation(iR2, "inTextureWidth");
        this.S = GLES20.glGetUniformLocation(iR2, "inTextureHeight");
        this.T = 1;
        x();
        this.f346945o = true;
    }

    @Override // rm0.a
    public void p() {
        if (this.U == -1) {
            return;
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.U);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        y(true);
        y(false);
        int i16 = this.f346934d / 3;
        GLES20.glViewport(0, i16 + 0, this.f346933c, i16 * 2);
        GLES20.glUseProgram(this.M);
        GLES20.glUniform1i(this.N, 0);
        GLES20.glUniform1f(this.R, this.f346931a);
        GLES20.glUniform1f(this.S, this.f346932b);
        GLES20.glUniform1i(this.P, (this.f346934d / 3) + 0);
        GLES20.glUniform4f(this.Q, this.E[0][0].floatValue(), this.E[0][1].floatValue(), this.E[0][2].floatValue(), this.E[0][3].floatValue());
        GLES20.glUniformMatrix4fv(this.O, 1, false, this.f346942l, 0);
        this.f346938h.position(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (Buffer) this.f346938h);
        GLES20.glEnableVertexAttribArray(0);
        this.f346937g.position(0);
        GLES20.glVertexAttribPointer(this.T, 2, 5126, false, 0, (Buffer) this.f346937g);
        int i17 = this.T;
        GLES20.glEnableVertexAttribArray(i17);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(0);
        GLES20.glDisableVertexAttribArray(i17);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindTexture(36197, 0);
    }

    @Override // rm0.a
    public void r(int i16) {
        this.U = i16;
    }

    public final void x() {
        m2.j("RGB2YUVI420RenderProc", "refreshCalculateParams: fullRange " + this.V + ", 709 " + this.W, null);
        Float[][] fArr = this.W ? this.D : this.C;
        if (!this.V) {
            Object[] objArr = (Object[]) fArr.clone();
            int length = fArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                Float[] fArr2 = fArr[i16];
                Object[] objArr2 = (Object[]) fArr2.clone();
                int length2 = fArr2.length;
                for (int i17 = 0; i17 < length2; i17++) {
                    objArr2[i17] = Float.valueOf(fArr2[i17].floatValue() * 0.875f);
                }
                objArr[i16] = (Float[]) objArr2;
            }
            fArr = (Float[][]) objArr;
            fArr[0][3] = Float.valueOf(0.0625f);
        }
        this.E = fArr;
    }

    public final void y(boolean z16) {
        GLES20.glViewport(0, (z16 ? this.f346934d / 6 : 0) + 0, this.f346933c, this.f346934d / 6);
        GLES20.glUseProgram(this.F);
        GLES20.glUniform1i(this.H, 0);
        GLES20.glUniform1i(this.G, (z16 ? this.f346934d / 6 : 0) + 0);
        GLES20.glUniform1f(this.K, this.f346931a);
        GLES20.glUniform1f(this.L, this.f346932b);
        int i16 = this.I;
        if (z16) {
            GLES20.glUniform4f(i16, this.E[1][0].floatValue(), this.E[1][1].floatValue(), this.E[1][2].floatValue(), this.E[1][3].floatValue());
        } else {
            GLES20.glUniform4f(i16, this.E[2][0].floatValue(), this.E[2][1].floatValue(), this.E[2][2].floatValue(), this.E[2][3].floatValue());
        }
        GLES20.glUniformMatrix4fv(this.f346960J, 1, false, this.f346942l, 0);
        this.f346938h.position(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, (Buffer) this.f346938h);
        GLES20.glEnableVertexAttribArray(0);
        this.f346937g.position(0);
        GLES20.glVertexAttribPointer(this.T, 2, 5126, false, 0, (Buffer) this.f346937g);
        GLES20.glEnableVertexAttribArray(this.T);
        GLES20.glDrawArrays(5, 0, 4);
    }
}

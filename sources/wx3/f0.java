package wx3;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class f0 {
    public static int a(Context context) {
        SnsMethodCalculate.markStartTimeMs("getProgram", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
        SnsMethodCalculate.markStartTimeMs("getProgram", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
        int iGlCreateProgram = GLES20.glCreateProgram();
        int iGlCreateShader = GLES20.glCreateShader(35632);
        int iGlCreateShader2 = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader2, "attribute vec4 aPosition;attribute vec2 aTextureCoord;uniform mat4 uProjectMatrix;varying vec2 vTextureCoord;void main(){gl_Position = uProjectMatrix * aPosition;\nvTextureCoord = aTextureCoord;\n}");
        GLES20.glShaderSource(iGlCreateShader, "precision mediump float;varying vec2 vTextureCoord;uniform sampler2D uTexture;void main(){gl_FragColor = texture2D(uTexture, vTextureCoord);}");
        GLES20.glCompileShader(iGlCreateShader2);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glLinkProgram(iGlCreateProgram);
        SnsMethodCalculate.markEndTimeMs("getProgram", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
        SnsMethodCalculate.markEndTimeMs("getProgram", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
        return iGlCreateProgram;
    }

    public static int b(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("initTexture", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
        if (bitmap == null) {
            m2.j("SphereImageView.Utils", "initTexture, bmp==null", null);
            SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
            return 0;
        }
        m2.j("SphereImageView.Utils", "initTexture, bmp.w=" + bitmap.getWidth() + ", bmp.h=" + bitmap.getHeight(), null);
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i16 = iArr[0];
            GLES20.glBindTexture(3553, i16);
            GLES20.glTexParameterf(3553, 10241, 9728.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9728.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
            return i16;
        } catch (Throwable th6) {
            m2.e("SphereImageView.Utils", "initTexture exp:" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("initTexture", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.Utils");
            return 0;
        }
    }
}

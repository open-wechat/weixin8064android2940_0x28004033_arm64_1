package k65;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class e extends h {

    /* renamed from: t, reason: collision with root package name */
    public int f286642t;

    public e() {
        super("varying mediump vec2 textureCoordinate;\nvarying mediump vec2 textureCoordinate2;\nvarying mediump vec2 textureCoordinate3;\n \nuniform sampler2D inputImageTexture;\nuniform sampler2D inputImageTexture2;\nuniform sampler2D inputImageTexture3;\nuniform mediump int srfControl;\nuniform mediump int srfSwitch;\nvoid main()\n{\nmediump vec4 motionMask = texture2D(inputImageTexture3, textureCoordinate3);\nmediump vec4 curFrame = texture2D(inputImageTexture, textureCoordinate);\nmediump vec4 preFrame = texture2D(inputImageTexture2,textureCoordinate2);\nmediump vec4 smoothFrame;\nif(srfSwitch == 1){\ngl_FragColor = curFrame;\n} else {\nsmoothFrame = preFrame * (1.0 - motionMask.r) + curFrame * motionMask.r;\ngl_FragColor = smoothFrame;\n}\n}\n");
    }

    @Override // k65.h, k65.j, k65.c
    public void e() {
        super.e();
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f286628d, "srfSwitch");
        this.f286642t = iGlGetUniformLocation;
        g(new a(this, iGlGetUniformLocation, 1));
    }
}

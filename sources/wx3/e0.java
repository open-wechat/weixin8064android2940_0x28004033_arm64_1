package wx3;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public class e0 implements n {

    /* renamed from: a */
    public final Context f417971a;

    /* renamed from: b */
    public int f417972b;

    /* renamed from: c */
    public int f417973c;

    /* renamed from: d */
    public int f417974d;

    /* renamed from: e */
    public int f417975e;

    /* renamed from: g */
    public int f417977g;

    /* renamed from: h */
    public FloatBuffer f417978h;

    /* renamed from: i */
    public FloatBuffer f417979i;

    /* renamed from: j */
    public int f417980j;

    /* renamed from: f */
    public final float[] f417976f = new float[16];

    /* renamed from: k */
    public float f417981k = 0.0f;

    /* renamed from: l */
    public float f417982l = 90.0f;

    /* renamed from: m */
    public final float[] f417983m = new float[16];

    /* renamed from: n */
    public final float[] f417984n = new float[16];

    /* renamed from: o */
    public float f417985o = 1.0f;

    /* renamed from: p */
    public float f417986p = 20.0f;

    /* renamed from: q */
    public float f417987q = 0.0f;

    public e0(Context context) {
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        String str4;
        long j16;
        ArrayList arrayList2;
        int size;
        double d16;
        double d17;
        double d18;
        float fSin;
        float fSin2;
        this.f417971a = context;
        String str5 = "SphereImageView.SphereRender";
        String str6 = APMidasPluginInfo.LAUNCH_INTERFACE_INIT;
        String str7 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender";
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i16 = 50;
            float f16 = 50;
            double d19 = 6.283185307179586d / f16;
            double d26 = 1.0f / f16;
            arrayList = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i17 = 0;
            while (i17 < i16) {
                int i18 = 0;
                while (i18 < i16) {
                    str = str6;
                    str2 = str7;
                    double d27 = i17;
                    int i19 = i17;
                    float f17 = (float) (d27 * d26);
                    long j17 = jCurrentTimeMillis;
                    double d28 = i18;
                    String str8 = str5;
                    float f18 = (float) (d28 * d26);
                    double d29 = i19 + 1;
                    float f19 = (float) (d29 * d26);
                    int i26 = i18 + 1;
                    double d36 = i26;
                    float f26 = (float) (d36 * d26);
                    try {
                        arrayList3.add(Float.valueOf(f18));
                        arrayList3.add(Float.valueOf(f17));
                        arrayList3.add(Float.valueOf(f18));
                        arrayList3.add(Float.valueOf(f19));
                        arrayList3.add(Float.valueOf(f26));
                        arrayList3.add(Float.valueOf(f19));
                        arrayList3.add(Float.valueOf(f26));
                        arrayList3.add(Float.valueOf(f19));
                        arrayList3.add(Float.valueOf(f26));
                        arrayList3.add(Float.valueOf(f17));
                        arrayList3.add(Float.valueOf(f18));
                        arrayList3.add(Float.valueOf(f17));
                        d16 = (d27 * d19) / 2.0d;
                        d17 = d28 * d19;
                        d18 = d26;
                        fSin = (float) (Math.sin(d16) * Math.cos(d17));
                        fSin2 = (float) (Math.sin(d16) * Math.sin(d17));
                    } catch (Throwable th6) {
                        th = th6;
                        str4 = str8;
                    }
                    try {
                        float fCos = (float) Math.cos(d16);
                        double d37 = (d29 * d19) / 2.0d;
                        float fSin3 = (float) (Math.sin(d37) * Math.cos(d17));
                        float fSin4 = (float) (Math.sin(d37) * Math.sin(d17));
                        str4 = str8;
                        ArrayList arrayList4 = arrayList3;
                        try {
                            float fCos2 = (float) Math.cos(d37);
                            double d38 = d36 * d19;
                            double d39 = d19;
                            float fSin5 = (float) (Math.sin(d37) * Math.cos(d38));
                            float fSin6 = (float) (Math.sin(d37) * Math.sin(d38));
                            float fCos3 = (float) Math.cos(d37);
                            float fSin7 = (float) (Math.sin(d16) * Math.cos(d38));
                            float fSin8 = (float) (Math.sin(d38) * Math.sin(d16));
                            float fCos4 = (float) Math.cos(d16);
                            arrayList.add(Float.valueOf(fSin));
                            arrayList.add(Float.valueOf(fCos));
                            arrayList.add(Float.valueOf(fSin2));
                            arrayList.add(Float.valueOf(fSin3));
                            arrayList.add(Float.valueOf(fCos2));
                            arrayList.add(Float.valueOf(fSin4));
                            arrayList.add(Float.valueOf(fSin5));
                            arrayList.add(Float.valueOf(fCos3));
                            arrayList.add(Float.valueOf(fSin6));
                            arrayList.add(Float.valueOf(fSin5));
                            arrayList.add(Float.valueOf(fCos3));
                            arrayList.add(Float.valueOf(fSin6));
                            arrayList.add(Float.valueOf(fSin7));
                            arrayList.add(Float.valueOf(fCos4));
                            arrayList.add(Float.valueOf(fSin8));
                            arrayList.add(Float.valueOf(fSin));
                            arrayList.add(Float.valueOf(fCos));
                            arrayList.add(Float.valueOf(fSin2));
                            arrayList3 = arrayList4;
                            i18 = i26;
                            str6 = str;
                            str7 = str2;
                            i17 = i19;
                            jCurrentTimeMillis = j17;
                            str5 = str4;
                            d26 = d18;
                            d19 = d39;
                            i16 = 50;
                        } catch (Throwable th7) {
                            th = th7;
                            str3 = str4;
                            m2.e(str3, "init, exp:" + th.toString(), null);
                            SnsMethodCalculate.markEndTimeMs(str, str2);
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str4 = str8;
                        str3 = str4;
                        m2.e(str3, "init, exp:" + th.toString(), null);
                        SnsMethodCalculate.markEndTimeMs(str, str2);
                    }
                }
                i17++;
                jCurrentTimeMillis = jCurrentTimeMillis;
                i16 = 50;
            }
            str4 = str5;
            str = str6;
            str2 = str7;
            j16 = jCurrentTimeMillis;
            arrayList2 = arrayList3;
            size = arrayList.size() / 3;
        } catch (Throwable th9) {
            th = th9;
            str = APMidasPluginInfo.LAUNCH_INTERFACE_INIT;
            str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender";
            str3 = "SphereImageView.SphereRender";
        }
        try {
            this.f417977g = size;
            int i27 = size * 2;
            float[] fArr = new float[i27];
            for (int i28 = 0; i28 < i27; i28++) {
                fArr[i28] = ((Float) arrayList2.get(i28)).floatValue();
            }
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(i27 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f417979i = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(fArr);
            this.f417979i.position(0);
            int i29 = this.f417977g * 3;
            float[] fArr2 = new float[i29];
            for (int i36 = 0; i36 < i29; i36++) {
                fArr2[i36] = ((Float) arrayList.get(i36)).floatValue();
            }
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(i29 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f417978h = floatBufferAsFloatBuffer2;
            floatBufferAsFloatBuffer2.put(fArr2);
            this.f417978h.position(0);
            str3 = str4;
            try {
                m2.j(str3, "init, timeCost=" + (System.currentTimeMillis() - j16), null);
            } catch (Throwable th10) {
                th = th10;
                m2.e(str3, "init, exp:" + th.toString(), null);
                SnsMethodCalculate.markEndTimeMs(str, str2);
            }
        } catch (Throwable th11) {
            th = th11;
            str3 = str4;
            m2.e(str3, "init, exp:" + th.toString(), null);
            SnsMethodCalculate.markEndTimeMs(str, str2);
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    public void a(GL10 gl10) {
        SnsMethodCalculate.markStartTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
        try {
            Matrix.rotateM(this.f417983m, 0, -this.f417981k, 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(this.f417983m, 0, -this.f417982l, 0.0f, 1.0f, 0.0f);
            Matrix.rotateM(this.f417983m, 0, -0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
            GLES20.glClear(16640);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f417980j);
            int i16 = this.f417974d;
            SnsMethodCalculate.markStartTimeMs("getfinalMVPMatrix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
            Matrix.multiplyMM(this.f417984n, 0, this.f417976f, 0, this.f417983m, 0);
            Matrix.setIdentityM(this.f417983m, 0);
            SnsMethodCalculate.markEndTimeMs("getfinalMVPMatrix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
            GLES20.glUniformMatrix4fv(i16, 1, false, this.f417984n, 0);
            GLES20.glDrawArrays(4, 0, this.f417977g);
        } catch (Throwable th6) {
            th6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("onDrawFrame", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
    }

    public void b(GL10 gl10, int i16, int i17) {
        long jCurrentTimeMillis;
        float[] fArr = this.f417976f;
        SnsMethodCalculate.markStartTimeMs("onSurfaceChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
        try {
            m2.j("SphereImageView.SphereRender", "onSurfaceChanged, w=" + i16 + ", h=" + i17 + "\uff0c textureID=" + this.f417980j + ", near=" + this.f417985o + ", far=" + this.f417986p + ", z=" + this.f417987q, null);
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (Throwable th6) {
            m2.e("SphereImageView.SphereRender", "onSurfaceChanged, exp=" + th6.toString(), null);
        }
        if (i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("onSurfaceChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
            return;
        }
        GLES20.glViewport(0, 0, i16, i17);
        GLES20.glEnable(2884);
        float f16 = i16 / i17;
        Matrix.frustumM(this.f417976f, 0, -f16, f16, -1.0f, 1.0f, this.f417985o, this.f417986p);
        Matrix.setIdentityM(this.f417983m, 0);
        Matrix.setIdentityM(this.f417984n, 0);
        Matrix.translateM(fArr, 0, 0.0f, 0.0f, this.f417987q);
        Matrix.scaleM(fArr, 0, 4.0f, 4.0f, 4.0f);
        int iA = f0.a(this.f417971a);
        this.f417972b = iA;
        GLES20.glUseProgram(iA);
        this.f417973c = GLES20.glGetAttribLocation(this.f417972b, "aPosition");
        this.f417974d = GLES20.glGetUniformLocation(this.f417972b, "uProjectMatrix");
        this.f417975e = GLES20.glGetAttribLocation(this.f417972b, "aTextureCoord");
        m2.j("SphereImageView.SphereRender", "aPosition:" + this.f417973c, null);
        m2.j("SphereImageView.SphereRender", "uProjectMatrix:" + this.f417974d, null);
        m2.j("SphereImageView.SphereRender", "aTextureCoord:" + this.f417975e, null);
        GLES20.glVertexAttribPointer(this.f417973c, 3, 5126, false, 0, (Buffer) this.f417978h);
        GLES20.glVertexAttribPointer(this.f417975e, 2, 5126, false, 0, (Buffer) this.f417979i);
        GLES20.glEnableVertexAttribArray(this.f417973c);
        GLES20.glEnableVertexAttribArray(this.f417975e);
        m2.j("SphereImageView.SphereRender", "onSurfaceChanged, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        SnsMethodCalculate.markEndTimeMs("onSurfaceChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereRender");
    }
}

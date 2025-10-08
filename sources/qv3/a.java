package qv3;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a */
    public final Context f340497a;

    /* renamed from: b */
    public int f340498b;

    /* renamed from: c */
    public int f340499c;

    /* renamed from: d */
    public float f340500d;

    /* renamed from: e */
    public float f340501e;

    /* renamed from: f */
    public float f340502f;

    /* renamed from: g */
    public float f340503g;

    /* renamed from: h */
    public Bitmap f340504h;

    /* renamed from: j */
    public FloatBuffer f340506j;

    /* renamed from: k */
    public FloatBuffer f340507k;

    /* renamed from: l */
    public int f340508l;

    /* renamed from: m */
    public int f340509m;

    /* renamed from: n */
    public int f340510n;

    /* renamed from: o */
    public int f340511o;

    /* renamed from: t */
    public h f340516t;

    /* renamed from: u */
    public int f340517u;

    /* renamed from: i */
    public int f340505i = 0;

    /* renamed from: p */
    public float[] f340512p = null;

    /* renamed from: q */
    public float[] f340513q = null;

    /* renamed from: r */
    public boolean f340514r = false;

    /* renamed from: s */
    public float f340515s = 1.0f;

    /* renamed from: v */
    public float f340518v = 0.0f;

    public a(Context context) {
        this.f340497a = context;
    }

    public final float a(float f16, float f17, float f18) {
        SnsMethodCalculate.markStartTimeMs("getRotatedX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        double d16 = f18;
        float fCos = (float) ((f16 * Math.cos(d16)) + (f17 * Math.sin(d16)));
        SnsMethodCalculate.markEndTimeMs("getRotatedX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        return fCos;
    }

    public final float b(float f16, float f17, float f18) {
        SnsMethodCalculate.markStartTimeMs("getRotatedY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        double d16 = f17;
        double d17 = f18;
        float fCos = (float) ((d16 * Math.cos(d17)) - (f16 * Math.sin(d17)));
        SnsMethodCalculate.markEndTimeMs("getRotatedY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        return fCos;
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("invalidate", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        h hVar = this.f340516t;
        if (hVar != null) {
            hVar.invalidate();
        }
        SnsMethodCalculate.markEndTimeMs("invalidate", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
    }

    public void d(h hVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onAttach", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        this.f340516t = hVar;
        this.f340514r = true;
        this.f340511o = i16;
        Bitmap bitmap = this.f340504h;
        if (bitmap != null) {
            this.f340510n = ((GLViewContainer) hVar).f(bitmap);
        }
        c();
        SnsMethodCalculate.markEndTimeMs("onAttach", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
    }

    public void e(int i16, int i17) {
        float[] fArr;
        float[] fArr2;
        SnsMethodCalculate.markStartTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        this.f340498b = i16;
        this.f340499c = i17;
        float f16 = i17;
        this.f340515s = f16;
        float f17 = this.f340500d;
        float f18 = f17 / f16;
        float f19 = f17 / f16;
        float f26 = this.f340501e;
        float f27 = f26 / f16;
        float f28 = -f18;
        float f29 = -(f26 / f16);
        this.f340512p = new float[]{f28, f27, 0.0f, f28, f29, 0.0f, f19, f27, 0.0f, f19, f29, 0.0f};
        SnsMethodCalculate.markStartTimeMs("updateStaticRotation", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        float radians = (float) Math.toRadians(this.f340518v);
        float f36 = -f27;
        this.f340512p = new float[]{a(f28, f27, radians), b(f28, f27, radians), 0.0f, a(f28, f36, radians), b(f28, f36, radians), 0.0f, a(f18, f27, radians), b(f18, f27, radians), 0.0f, a(f18, f36, radians), b(f18, f36, radians), 0.0f};
        SnsMethodCalculate.markEndTimeMs("updateStaticRotation", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        int i18 = this.f340505i;
        float f37 = this.f340500d;
        float f38 = this.f340501e;
        float f39 = this.f340502f;
        float f46 = this.f340503g;
        SnsMethodCalculate.markStartTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
        if (i18 == 0) {
            fArr = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
            SnsMethodCalculate.markEndTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
        } else if (i18 == 1) {
            float f47 = f39 * 1.0f;
            if ((f37 * 1.0f) / f38 > f47 / f46) {
                float f48 = ((f46 * 1.0f) * f37) / f39;
                float f49 = (f48 - f38) / 2.0f;
                float f56 = f49 / f48;
                float f57 = (f48 - f49) / f48;
                fArr2 = new float[]{0.0f, f56, 0.0f, f57, 1.0f, f56, 1.0f, f57};
                SnsMethodCalculate.markEndTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
            } else {
                float f58 = (f47 * f38) / f46;
                float f59 = (f58 - f37) / 2.0f;
                float f66 = f59 / f58;
                float f67 = (f58 - f59) / f58;
                fArr2 = new float[]{f66, 0.0f, f66, 1.0f, f67, 0.0f, f67, 1.0f};
                SnsMethodCalculate.markEndTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
            }
            fArr = fArr2;
        } else if (i18 == 2) {
            float f68 = f39 * 1.0f;
            if ((f37 * 1.0f) / f38 > f68 / f46) {
                float f69 = f38 / (((f46 * 1.0f) * f37) / f39);
                fArr = new float[]{0.0f, 0.0f, 0.0f, f69, 1.0f, 0.0f, 1.0f, f69};
                SnsMethodCalculate.markEndTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
            } else {
                float f76 = f37 / ((f68 * f38) / f46);
                fArr = new float[]{0.0f, 0.0f, 0.0f, 1.0f, f76, 0.0f, f76, 1.0f};
                SnsMethodCalculate.markEndTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
            }
        } else {
            fArr = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
            SnsMethodCalculate.markEndTimeMs("getTextureCoords", "com.tencent.mm.plugin.sns.ad.widget.gllib.ScaleTypeUtils");
        }
        this.f340513q = fArr;
        SnsMethodCalculate.markStartTimeMs("initVertex", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        FloatBuffer floatBufferPut = ByteBuffer.allocateDirect(this.f340512p.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.f340512p);
        this.f340506j = floatBufferPut;
        floatBufferPut.position(0);
        SnsMethodCalculate.markEndTimeMs("initVertex", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        SnsMethodCalculate.markStartTimeMs("initFragment", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        FloatBuffer floatBufferPut2 = ByteBuffer.allocateDirect(this.f340513q.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(this.f340513q);
        this.f340507k = floatBufferPut2;
        floatBufferPut2.position(0);
        SnsMethodCalculate.markEndTimeMs("initFragment", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        c();
        SnsMethodCalculate.markEndTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
    }

    public void f(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        this.f340504h = bitmap;
        if (bitmap != null) {
            this.f340502f = bitmap.getWidth();
            this.f340503g = bitmap.getHeight();
            if (this.f340514r) {
                this.f340510n = ((GLViewContainer) this.f340516t).f(this.f340504h);
                e(this.f340498b, this.f340499c);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
    }
}

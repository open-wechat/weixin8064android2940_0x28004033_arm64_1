package bi0;

import android.graphics.PointF;
import android.opengl.Matrix;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f16208a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f16209b = new float[16];

    /* renamed from: c, reason: collision with root package name */
    public boolean f16210c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16211d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16212e = false;

    /* renamed from: f, reason: collision with root package name */
    public final PointF f16213f = new PointF();

    /* renamed from: g, reason: collision with root package name */
    public final PointF f16214g = new PointF();

    /* renamed from: h, reason: collision with root package name */
    public int f16215h;

    /* renamed from: i, reason: collision with root package name */
    public float f16216i;

    /* renamed from: j, reason: collision with root package name */
    public float f16217j;

    /* renamed from: k, reason: collision with root package name */
    public float f16218k;

    /* renamed from: l, reason: collision with root package name */
    public float f16219l;

    /* renamed from: m, reason: collision with root package name */
    public float f16220m;

    /* renamed from: n, reason: collision with root package name */
    public float f16221n;

    /* renamed from: o, reason: collision with root package name */
    public float f16222o;

    /* renamed from: p, reason: collision with root package name */
    public float f16223p;

    /* renamed from: q, reason: collision with root package name */
    public float f16224q;

    /* renamed from: r, reason: collision with root package name */
    public int f16225r;

    /* renamed from: s, reason: collision with root package name */
    public int f16226s;

    public d() {
        this.f16208a = false;
        b();
        this.f16208a = true;
    }

    public final float a(float f16, float f17) {
        float f18 = this.f16209b[0];
        if (f18 * f17 < 1.0d) {
            return 0.0f;
        }
        float f19 = f18 - 1.0f;
        float f26 = f19 * f17;
        if (f16 > f26) {
            return f26;
        }
        float f27 = f19 * (-f17);
        return f16 < f27 ? f27 : f16;
    }

    public void b() {
        this.f16219l = 0.0f;
        this.f16220m = 0.0f;
        this.f16221n = 0.0f;
        this.f16222o = 0.0f;
        this.f16218k = 1.0f;
        this.f16223p = 1.0f;
        this.f16224q = 1.0f;
        this.f16216i = -1.0f;
        this.f16217j = -1.0f;
        this.f16213f.set(-1.0f, -1.0f);
        this.f16214g.set(-1.0f, -1.0f);
        Matrix.setIdentityM(this.f16209b, 0);
        this.f16210c = false;
        this.f16211d = false;
        String str = z.f182616a;
    }

    public final void c() {
        int i16;
        int i17 = this.f16225r;
        float[] fArr = this.f16209b;
        if (i17 <= 0 || (i16 = this.f16226s) <= 0) {
            Matrix.setIdentityM(fArr, 0);
            return;
        }
        float[] fArr2 = new float[16];
        float f16 = (this.f16219l / i17) * 2.0f;
        float f17 = ((-this.f16220m) / i16) * 2.0f;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, f16, f17, 0.0f);
        float[] fArr3 = this.f16209b;
        Matrix.multiplyMM(fArr3, 0, fArr2, 0, fArr3, 0);
        Matrix.setIdentityM(fArr2, 0);
        float f18 = this.f16218k;
        Matrix.scaleM(fArr2, 0, f18, f18, 0.0f);
        float[] fArr4 = this.f16209b;
        Matrix.multiplyMM(fArr4, 0, fArr2, 0, fArr4, 0);
        float f19 = (this.f16221n / this.f16225r) * 2.0f;
        float f26 = ((-this.f16222o) / this.f16226s) * 2.0f;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, f19, f26, 0.0f);
        float[] fArr5 = this.f16209b;
        Matrix.multiplyMM(fArr5, 0, fArr2, 0, fArr5, 0);
        fArr[12] = a(fArr[12], this.f16223p);
        fArr[13] = a(fArr[13], this.f16224q);
        this.f16218k = 1.0f;
        this.f16219l = 0.0f;
        this.f16220m = 0.0f;
        this.f16221n = 0.0f;
        this.f16222o = 0.0f;
    }
}

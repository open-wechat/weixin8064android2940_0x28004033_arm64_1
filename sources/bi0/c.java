package bi0;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.SensorEventListener;
import android.opengl.Matrix;
import android.view.GestureDetector;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: u, reason: collision with root package name */
    public static final float f16187u = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f16190c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f16191d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f16192e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f16193f;

    /* renamed from: h, reason: collision with root package name */
    public final GestureDetector f16195h;

    /* renamed from: l, reason: collision with root package name */
    public SensorEventListener f16199l;

    /* renamed from: q, reason: collision with root package name */
    public int f16204q;

    /* renamed from: r, reason: collision with root package name */
    public int f16205r;

    /* renamed from: a, reason: collision with root package name */
    public final float[] f16188a = new float[16];

    /* renamed from: b, reason: collision with root package name */
    public final float[] f16189b = new float[16];

    /* renamed from: g, reason: collision with root package name */
    public boolean f16194g = false;

    /* renamed from: i, reason: collision with root package name */
    public float f16196i = 35.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f16197j = 35.0f;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16198k = false;

    /* renamed from: m, reason: collision with root package name */
    public float f16200m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    public float f16201n = 0.0f;

    /* renamed from: o, reason: collision with root package name */
    public float f16202o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f16203p = -1.0f;

    /* renamed from: s, reason: collision with root package name */
    public float f16206s = 0.0f;

    /* renamed from: t, reason: collision with root package name */
    public float f16207t = 0.0f;

    public c(Context context) {
        float[] fArr = new float[16];
        this.f16190c = fArr;
        float[] fArr2 = new float[16];
        this.f16191d = fArr2;
        float[] fArr3 = new float[16];
        this.f16192e = fArr3;
        float[] fArr4 = new float[16];
        this.f16193f = fArr4;
        this.f16195h = null;
        Matrix.setIdentityM(fArr4, 0);
        Matrix.setIdentityM(fArr, 0);
        Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.frustumM(fArr3, 0, -1.0f, 1.0f, -1.0f, 1.0f, 1.4f, 500.0f);
        this.f16195h = new GestureDetector(context, new a(this));
    }

    public static float a(float f16, float f17, float f18, float f19) {
        return (float) Math.sqrt(Math.pow(f16 - f18, 2.0d) + Math.pow(f17 - f19, 2.0d));
    }
}

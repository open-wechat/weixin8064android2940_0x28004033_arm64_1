package ik3;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Vibrator;
import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.x0;

/* loaded from: classes10.dex */
public final class e {
    public boolean A;
    public int B;

    /* renamed from: h, reason: collision with root package name */
    public Rect f270596h;

    /* renamed from: i, reason: collision with root package name */
    public int f270597i;

    /* renamed from: j, reason: collision with root package name */
    public float f270598j;

    /* renamed from: k, reason: collision with root package name */
    public float f270599k;

    /* renamed from: o, reason: collision with root package name */
    public int f270603o;

    /* renamed from: p, reason: collision with root package name */
    public int f270604p;

    /* renamed from: s, reason: collision with root package name */
    public boolean f270607s;

    /* renamed from: w, reason: collision with root package name */
    public float f270611w;

    /* renamed from: x, reason: collision with root package name */
    public float f270612x;

    /* renamed from: y, reason: collision with root package name */
    public final Vibrator f270613y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f270614z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f270589a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f270590b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final float[] f270591c = new float[2];

    /* renamed from: d, reason: collision with root package name */
    public final float[] f270592d = new float[4];

    /* renamed from: e, reason: collision with root package name */
    public final float[] f270593e = new float[2];

    /* renamed from: f, reason: collision with root package name */
    public d f270594f = d.f270585d;

    /* renamed from: g, reason: collision with root package name */
    public Matrix f270595g = new Matrix();

    /* renamed from: l, reason: collision with root package name */
    public float[] f270600l = new float[8];

    /* renamed from: m, reason: collision with root package name */
    public final float[] f270601m = new float[8];

    /* renamed from: n, reason: collision with root package name */
    public final float[] f270602n = new float[4];

    /* renamed from: q, reason: collision with root package name */
    public float f270605q = 10.0f;

    /* renamed from: r, reason: collision with root package name */
    public float f270606r = 0.1f;

    /* renamed from: t, reason: collision with root package name */
    public final c f270608t = c.f270582d;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f270609u = true;

    /* renamed from: v, reason: collision with root package name */
    public final float f270610v = 15.0f;

    public e() {
        Object systemService = a3.f181960a.getSystemService("vibrator");
        o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.f270613y = (Vibrator) systemService;
        this.A = true;
        this.f270595g.setScale(1.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 1419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ik3.e.a(android.view.MotionEvent):boolean");
    }

    public final void b(MotionEvent motionEvent) {
        ArrayList arrayList = this.f270589a;
        Iterator it = c0.g(arrayList).iterator();
        while (it.hasNext()) {
            int iB = ((x0) it).b();
            ArrayList arrayList2 = this.f270590b;
            Object obj = arrayList.get(iB);
            o.f(obj, "get(...)");
            arrayList2.set(iB, Integer.valueOf(motionEvent.findPointerIndex(((Number) obj).intValue())));
        }
    }

    public final float c() {
        float[] fArr = this.f270601m;
        float fMax = fArr[1];
        int length = fArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            float f16 = fArr[i16];
            int i18 = i17 + 1;
            if (i17 == 3) {
                fMax = Math.max(fMax, f16);
            } else if (i17 == 5) {
                fMax = Math.max(fMax, f16);
            } else if (i17 == 7) {
                fMax = Math.max(fMax, f16);
            }
            i16++;
            i17 = i18;
        }
        return fMax;
    }

    public final float d() {
        float[] fArr = this.f270601m;
        int i16 = 0;
        float f16 = fArr[0];
        int length = fArr.length;
        float f17 = f16;
        int i17 = 0;
        while (i16 < length) {
            float f18 = fArr[i16];
            int i18 = i17 + 1;
            if (i17 == 2 || i17 == 4 || i17 == 6) {
                float fMax = Math.max(f17, f18);
                f17 = fMax;
                i16++;
                i17 = i18;
            } else {
                i16++;
                i17 = i18;
            }
        }
        return f17;
    }

    public final float e() {
        float[] fArr = this.f270601m;
        int i16 = 0;
        float f16 = fArr[0];
        int length = fArr.length;
        float f17 = f16;
        int i17 = 0;
        while (i16 < length) {
            float f18 = fArr[i16];
            int i18 = i17 + 1;
            if (i17 == 2 || i17 == 4 || i17 == 6) {
                float fMin = Math.min(f17, f18);
                f17 = fMin;
                i16++;
                i17 = i18;
            } else {
                i16++;
                i17 = i18;
            }
        }
        return f17;
    }

    public final float f() {
        float[] fArr = this.f270601m;
        float fMin = fArr[1];
        int length = fArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            float f16 = fArr[i16];
            int i18 = i17 + 1;
            if (i17 == 3) {
                fMin = Math.min(fMin, f16);
            } else if (i17 == 5) {
                fMin = Math.min(fMin, f16);
            } else if (i17 == 7) {
                fMin = Math.min(fMin, f16);
            }
            i16++;
            i17 = i18;
        }
        return fMin;
    }

    public final float g(Matrix matrix) {
        matrix.getValues(new float[9]);
        float fAtan2 = (float) (Math.atan2(r0[1], r0[0]) * 57.29577951308232d);
        float f16 = this.f270612x;
        return (f16 >= -90.0f || fAtan2 <= 0.0f) ? (f16 <= 90.0f || fAtan2 >= 0.0f) ? fAtan2 : fAtan2 + v2helper.VOIP_ENC_HEIGHT_LV1 : fAtan2 - v2helper.VOIP_ENC_HEIGHT_LV1;
    }

    public final void h(Matrix m16) {
        o.g(m16, "m");
        this.f270595g.set(m16);
        this.f270595g.mapPoints(this.f270601m, this.f270600l);
        float fE = e();
        float[] fArr = this.f270602n;
        fArr[0] = fE;
        fArr[1] = f();
        fArr[2] = d();
        fArr[3] = c();
    }

    public final void i(MotionEvent motionEvent) {
        ArrayList arrayList = this.f270589a;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f270590b;
        if (size == 1) {
            this.f270594f = d.f270586e;
            Object obj = arrayList2.get(0);
            o.f(obj, "get(...)");
            float x16 = motionEvent.getX(((Number) obj).intValue());
            float[] fArr = this.f270591c;
            fArr[0] = x16;
            Object obj2 = arrayList2.get(0);
            o.f(obj2, "get(...)");
            fArr[1] = motionEvent.getY(((Number) obj2).intValue());
            return;
        }
        if (arrayList.size() == 2) {
            this.f270594f = d.f270587f;
            if (this.f270608t == c.f270583e) {
                this.f270595g.mapPoints(this.f270593e, new float[]{this.f270604p / 2.0f, this.f270603o / 2.0f});
            }
            Matrix matrix = new Matrix();
            this.f270595g.invert(matrix);
            b(motionEvent);
            Object obj3 = arrayList2.get(0);
            o.f(obj3, "get(...)");
            if (((Number) obj3).intValue() < motionEvent.getPointerCount()) {
                Object obj4 = arrayList2.get(1);
                o.f(obj4, "get(...)");
                if (((Number) obj4).intValue() < motionEvent.getPointerCount()) {
                    Object obj5 = arrayList2.get(0);
                    o.f(obj5, "get(...)");
                    Object obj6 = arrayList2.get(0);
                    o.f(obj6, "get(...)");
                    Object obj7 = arrayList2.get(1);
                    o.f(obj7, "get(...)");
                    Object obj8 = arrayList2.get(1);
                    o.f(obj8, "get(...)");
                    matrix.mapPoints(this.f270592d, new float[]{motionEvent.getX(((Number) obj5).intValue()), motionEvent.getY(((Number) obj6).intValue()), motionEvent.getX(((Number) obj7).intValue()), motionEvent.getY(((Number) obj8).intValue())});
                }
            }
        }
    }
}

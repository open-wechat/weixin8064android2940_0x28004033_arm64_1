package androidx.core.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: classes12.dex */
public abstract class c implements View.OnTouchListener {

    /* renamed from: w, reason: collision with root package name */
    public static final int f6759w = ViewConfiguration.getTapTimeout();

    /* renamed from: d, reason: collision with root package name */
    public final a f6760d;

    /* renamed from: e, reason: collision with root package name */
    public final Interpolator f6761e;

    /* renamed from: f, reason: collision with root package name */
    public final View f6762f;

    /* renamed from: g, reason: collision with root package name */
    public Runnable f6763g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f6764h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f6765i;

    /* renamed from: m, reason: collision with root package name */
    public int f6766m;

    /* renamed from: n, reason: collision with root package name */
    public int f6767n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f6768o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f6769p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f6770q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6771r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6772s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6773t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f6774u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6775v;

    public c(View view) {
        a aVar = new a();
        this.f6760d = aVar;
        this.f6761e = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f6764h = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f6765i = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f6768o = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f6769p = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f6770q = fArr5;
        this.f6762f = view;
        float f16 = Resources.getSystem().getDisplayMetrics().density;
        float f17 = ((int) ((1575.0f * f16) + 0.5f)) / 1000.0f;
        fArr5[0] = f17;
        fArr5[1] = f17;
        float f18 = ((int) ((f16 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f18;
        fArr4[1] = f18;
        this.f6766m = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f6767n = f6759w;
        aVar.f6749a = 500;
        aVar.f6750b = 500;
    }

    public static float b(float f16, float f17, float f18) {
        return f16 > f18 ? f18 : f16 < f17 ? f17 : f16;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f6764h
            r0 = r0[r4]
            float[] r1 = r3.f6765i
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.Interpolator r0 = r3.f6761e
            if (r6 >= 0) goto L27
            float r5 = -r5
            android.view.animation.AccelerateInterpolator r0 = (android.view.animation.AccelerateInterpolator) r0
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L31
        L27:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L3a
            android.view.animation.AccelerateInterpolator r0 = (android.view.animation.AccelerateInterpolator) r0
            float r5 = r0.getInterpolation(r5)
        L31:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L3b
        L3a:
            r5 = r2
        L3b:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L40
            return r2
        L40:
            float[] r0 = r3.f6768o
            r0 = r0[r4]
            float[] r1 = r3.f6769p
            r1 = r1[r4]
            float[] r2 = r3.f6770q
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L55
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L55:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.c.a(int, float, float, float):float");
    }

    public final float c(float f16, float f17) {
        if (f17 == 0.0f) {
            return 0.0f;
        }
        int i16 = this.f6766m;
        if (i16 == 0 || i16 == 1) {
            if (f16 < f17) {
                if (f16 >= 0.0f) {
                    return 1.0f - (f16 / f17);
                }
                if (this.f6774u && i16 == 1) {
                    return 1.0f;
                }
            }
        } else if (i16 == 2 && f16 < 0.0f) {
            return f16 / (-f17);
        }
        return 0.0f;
    }

    public final void d() {
        int i16 = 0;
        if (this.f6772s) {
            this.f6774u = false;
            return;
        }
        a aVar = this.f6760d;
        aVar.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i17 = (int) (jCurrentAnimationTimeMillis - aVar.f6753e);
        int i18 = aVar.f6750b;
        if (i17 > i18) {
            i16 = i18;
        } else if (i17 >= 0) {
            i16 = i17;
        }
        aVar.f6757i = i16;
        aVar.f6756h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f6755g = jCurrentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e() {
        /*
            r9 = this;
            androidx.core.widget.a r0 = r9.f6760d
            float r1 = r0.f6752d
            float r2 = java.lang.Math.abs(r1)
            float r1 = r1 / r2
            int r1 = (int) r1
            float r0 = r0.f6751c
            float r2 = java.lang.Math.abs(r0)
            float r0 = r0 / r2
            int r0 = (int) r0
            r2 = 0
            if (r1 == 0) goto L55
            r3 = r9
            androidx.core.widget.k r3 = (androidx.core.widget.k) r3
            android.widget.ListView r3 = r3.f6778x
            int r4 = r3.getCount()
            r5 = 1
            if (r4 != 0) goto L23
        L21:
            r1 = r2
            goto L51
        L23:
            int r6 = r3.getChildCount()
            int r7 = r3.getFirstVisiblePosition()
            int r8 = r7 + r6
            if (r1 <= 0) goto L41
            if (r8 < r4) goto L50
            int r6 = r6 - r5
            android.view.View r1 = r3.getChildAt(r6)
            int r1 = r1.getBottom()
            int r3 = r3.getHeight()
            if (r1 > r3) goto L50
            goto L21
        L41:
            if (r1 >= 0) goto L21
            if (r7 > 0) goto L50
            android.view.View r1 = r3.getChildAt(r2)
            int r1 = r1.getTop()
            if (r1 < 0) goto L50
            goto L21
        L50:
            r1 = r5
        L51:
            if (r1 != 0) goto L54
            goto L55
        L54:
            r2 = r5
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.c.e():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f6775v
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r8 = 3
            if (r0 == r8) goto L16
            goto L7d
        L16:
            r7.d()
            goto L7d
        L1a:
            r7.f6773t = r2
            r7.f6771r = r1
        L1e:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r7.f6762f
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            androidx.core.widget.a r9 = r7.f6760d
            r9.f6751c = r0
            r9.f6752d = r8
            boolean r8 = r7.f6774u
            if (r8 != 0) goto L7d
            boolean r8 = r7.e()
            if (r8 == 0) goto L7d
            java.lang.Runnable r8 = r7.f6763g
            if (r8 != 0) goto L5f
            androidx.core.widget.b r8 = new androidx.core.widget.b
            r8.<init>(r7)
            r7.f6763g = r8
        L5f:
            r7.f6774u = r2
            r7.f6772s = r2
            boolean r8 = r7.f6771r
            if (r8 != 0) goto L74
            int r8 = r7.f6767n
            if (r8 <= 0) goto L74
            java.lang.Runnable r9 = r7.f6763g
            long r5 = (long) r8
            java.util.WeakHashMap r8 = g4.o1.f235921a
            g4.x0.n(r4, r9, r5)
            goto L7b
        L74:
            java.lang.Runnable r8 = r7.f6763g
            androidx.core.widget.b r8 = (androidx.core.widget.b) r8
            r8.run()
        L7b:
            r7.f6771r = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}

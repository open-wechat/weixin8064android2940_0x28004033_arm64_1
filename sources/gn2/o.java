package gn2;

import android.content.Context;
import android.graphics.PointF;
import android.util.Size;
import android.view.VelocityTracker;
import android.view.View;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import yh0.a0;

/* loaded from: classes14.dex */
public final class o {
    public float A;
    public float B;
    public float C;
    public boolean D;
    public boolean E;
    public boolean F;
    public float G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f254699J;
    public boolean K;
    public Size L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public VelocityTracker R;
    public long S;
    public long T;
    public float U;

    /* renamed from: a, reason: collision with root package name */
    public final Context f254700a;

    /* renamed from: b, reason: collision with root package name */
    public final float f254701b;

    /* renamed from: c, reason: collision with root package name */
    public final float f254702c;

    /* renamed from: d, reason: collision with root package name */
    public final float f254703d;

    /* renamed from: e, reason: collision with root package name */
    public final int f254704e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254705f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f254706g;

    /* renamed from: h, reason: collision with root package name */
    public a0 f254707h;

    /* renamed from: i, reason: collision with root package name */
    public int f254708i;

    /* renamed from: j, reason: collision with root package name */
    public int f254709j;

    /* renamed from: k, reason: collision with root package name */
    public final int f254710k;

    /* renamed from: l, reason: collision with root package name */
    public final int f254711l;

    /* renamed from: m, reason: collision with root package name */
    public final float f254712m;

    /* renamed from: n, reason: collision with root package name */
    public final float f254713n;

    /* renamed from: o, reason: collision with root package name */
    public final float f254714o;

    /* renamed from: p, reason: collision with root package name */
    public View f254715p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f254716q;

    /* renamed from: r, reason: collision with root package name */
    public PointF f254717r;

    /* renamed from: s, reason: collision with root package name */
    public int f254718s;

    /* renamed from: t, reason: collision with root package name */
    public PointF f254719t;

    /* renamed from: u, reason: collision with root package name */
    public PointF f254720u;

    /* renamed from: v, reason: collision with root package name */
    public float f254721v;

    /* renamed from: w, reason: collision with root package name */
    public float f254722w;

    /* renamed from: x, reason: collision with root package name */
    public float f254723x;

    /* renamed from: y, reason: collision with root package name */
    public float f254724y;

    /* renamed from: z, reason: collision with root package name */
    public float f254725z;

    public o(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f254700a = context;
        a20 a20Var = a20.f118939a;
        this.f254701b = ((Number) ((o32.g) ((oh5.n) a20.Hc).getValue()).p()).floatValue();
        this.f254702c = ((Number) ((o32.g) ((oh5.n) a20.Ic).getValue()).p()).floatValue();
        this.f254703d = 1.01f;
        this.f254704e = ((Number) ((o32.g) ((oh5.n) a20.Jc).getValue()).p()).intValue();
        j8 j8Var = j8.f96799a;
        int iB = j8Var.b(context);
        this.f254710k = iB;
        this.f254711l = j8Var.c();
        float f16 = (iB * 2.25f) / 40.0f;
        this.f254712m = f16;
        this.f254713n = f16;
        this.f254714o = 5.0f;
        this.f254716q = new int[2];
        this.f254717r = new PointF();
        this.f254719t = new PointF();
        this.f254720u = new PointF();
        this.f254722w = 1.0f;
        this.B = 1.0f;
        this.C = 1.0f;
        this.G = 10.0f;
        this.H = 2.0f;
        this.I = 0.1f;
        this.f254699J = 1.0f;
        zh0.c cVar = zh0.c.f444793d;
        this.L = new Size(0, 0);
    }

    public final void a(String str) {
        m2.j("FinderVideoScaleManager", str, null);
    }

    public final void b() {
        View view = this.f254715p;
        if (view != null) {
            m2.j("FinderVideoScaleManager", "checkAnimate viewScale: " + this.C + " scalePrevPoint: " + this.f254719t + " viewTransitionX: " + this.f254725z + " viewTransitionY: " + this.A, null);
            a0 a0Var = this.f254707h;
            if (a0Var != null) {
                a0Var.e0(this.C == 1.0f);
            }
            view.setScaleX(this.C);
            view.setScaleY(this.C);
            view.setTranslationX(this.f254725z);
            view.setTranslationY(this.A);
        }
    }

    public final void c(PointF pointF) {
        PointF pointF2 = this.f254719t;
        pointF2.x = pointF.x;
        pointF2.y = pointF.y;
        a("saveScalePrevPoint origin point: " + pointF.y);
        this.f254719t.y = (((float) this.f254709j) / ((float) this.f254710k)) * pointF.y;
        a("saveScalePrevPoint after point: " + this.f254719t.y);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r9, int r10, android.util.Size r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gn2.o.d(int, int, android.util.Size):void");
    }

    public final void e() {
        if (this.f254708i <= 0 || this.f254709j <= 0) {
            return;
        }
        if (this.C <= 1.0f) {
            this.f254725z = 0.0f;
            this.A = 0.0f;
            return;
        }
        this.f254725z += this.f254723x;
        this.A += this.f254724y;
        View view = this.f254715p;
        if (view != null) {
            int i16 = 1;
            float f16 = 1;
            float pivotX = view.getPivotX() * (this.C - f16);
            float f17 = this.f254713n;
            float f18 = pivotX + f17;
            float pivotX2 = ((view.getPivotX() - this.f254708i) * (this.C - f16)) - f17;
            if (this.f254725z > f18) {
                this.f254725z = f18;
            }
            if (this.f254725z < pivotX2) {
                this.f254725z = pivotX2;
            }
            float pivotY = view.getPivotY();
            float f19 = this.C;
            float f26 = pivotY * (f19 - f16);
            float f27 = this.f254716q[1] - f26;
            float f28 = this.A;
            float f29 = f27 + f28;
            float f36 = this.f254709j * f19;
            float f37 = f36 + f29;
            int i17 = this.f254710k;
            float f38 = i17;
            if (f36 <= f38) {
                this.A = f28 - this.f254724y;
                return;
            }
            float f39 = this.f254712m;
            if (f29 > f39) {
                this.A = f39 - f27;
            } else {
                i16 = 0;
            }
            float f46 = f38 - f39;
            if (f37 < f46) {
                this.A = f46 - (f27 + f36);
                i16 = 2;
            }
            a("checkOnMove hit:" + i16 + " pivotX:" + view.getPivotX() + " pivotY:" + view.getPivotY() + " yOffset:" + f26 + "yTop:" + f29 + " yBottom:" + f37 + " viewTransitionY:" + this.A + " translation[" + view.getTranslationY() + "] threshold:" + f39 + " screenHeight:" + i17 + ' ');
        }
    }

    public final void f() {
        StringBuilder sb6 = new StringBuilder("updateViewLocation animViewScreenPos: ");
        int[] iArr = this.f254716q;
        sb6.append(iArr[0]);
        sb6.append(' ');
        sb6.append(iArr[1]);
        m2.j("FinderVideoScaleManager", sb6.toString(), null);
        View view = this.f254715p;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            d(view.getMeasuredWidth(), view.getMeasuredHeight(), this.L);
        }
        m2.j("FinderVideoScaleManager", "updateViewLocation after animViewScreenPos: " + iArr[0] + ' ' + iArr[1], null);
    }
}

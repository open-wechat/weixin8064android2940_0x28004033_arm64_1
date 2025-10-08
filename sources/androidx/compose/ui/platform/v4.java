package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public final class v4 extends View implements q2.o1 {

    /* renamed from: s */
    public static final t4 f6452s = new t4(null);

    /* renamed from: t */
    public static final ViewOutlineProvider f6453t = new r4();

    /* renamed from: u */
    public static Method f6454u;

    /* renamed from: v */
    public static Field f6455v;

    /* renamed from: w */
    public static boolean f6456w;

    /* renamed from: x */
    public static boolean f6457x;

    /* renamed from: d */
    public final AndroidComposeView f6458d;

    /* renamed from: e */
    public final v2 f6459e;

    /* renamed from: f */
    public di5.l f6460f;

    /* renamed from: g */
    public di5.a f6461g;

    /* renamed from: h */
    public final q3 f6462h;

    /* renamed from: i */
    public boolean f6463i;

    /* renamed from: m */
    public Rect f6464m;

    /* renamed from: n */
    public boolean f6465n;

    /* renamed from: o */
    public boolean f6466o;

    /* renamed from: p */
    public final a2.v f6467p;

    /* renamed from: q */
    public final l3 f6468q;

    /* renamed from: r */
    public long f6469r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(AndroidComposeView ownerView, v2 container, di5.l drawBlock, di5.a invalidateParentLayer) {
        super(ownerView.getContext());
        kotlin.jvm.internal.o.g(ownerView, "ownerView");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(drawBlock, "drawBlock");
        kotlin.jvm.internal.o.g(invalidateParentLayer, "invalidateParentLayer");
        this.f6458d = ownerView;
        this.f6459e = container;
        this.f6460f = drawBlock;
        this.f6461g = invalidateParentLayer;
        this.f6462h = new q3(ownerView.getCom.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String());
        this.f6467p = new a2.v();
        this.f6468q = new l3(s4.f6415d);
        int i16 = a2.i1.f731c;
        this.f6469r = a2.i1.f730b;
        setWillNotDraw(false);
        setId(View.generateViewId());
        container.addView(this);
    }

    private final a2.p0 getManualClipPath() {
        if (getClipToOutline()) {
            q3 q3Var = this.f6462h;
            if (!(!q3Var.f6385i)) {
                q3Var.e();
                return q3Var.f6383g;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z16) {
        if (z16 != this.f6465n) {
            this.f6465n = z16;
            this.f6458d.k(this, z16);
        }
    }

    @Override // q2.o1
    public void a(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        boolean z16 = getElevation() > 0.0f;
        this.f6466o = z16;
        if (z16) {
            canvas.s();
        }
        this.f6459e.a(canvas, this, getDrawingTime());
        if (this.f6466o) {
            canvas.l();
        }
    }

    @Override // q2.o1
    public void b(di5.l drawBlock, di5.a invalidateParentLayer) {
        kotlin.jvm.internal.o.g(drawBlock, "drawBlock");
        kotlin.jvm.internal.o.g(invalidateParentLayer, "invalidateParentLayer");
        this.f6459e.addView(this);
        this.f6463i = false;
        this.f6466o = false;
        int i16 = a2.i1.f731c;
        this.f6469r = a2.i1.f730b;
        this.f6460f = drawBlock;
        this.f6461g = invalidateParentLayer;
    }

    @Override // q2.o1
    public void c(z1.d rect, boolean z16) {
        kotlin.jvm.internal.o.g(rect, "rect");
        l3 l3Var = this.f6468q;
        if (!z16) {
            a2.j0.c(l3Var.b(this), rect);
            return;
        }
        float[] fArrA = l3Var.a(this);
        if (fArrA != null) {
            a2.j0.c(fArrA, rect);
            return;
        }
        rect.f441003a = 0.0f;
        rect.f441004b = 0.0f;
        rect.f441005c = 0.0f;
        rect.f441006d = 0.0f;
    }

    @Override // q2.o1
    public long d(long j16, boolean z16) {
        l3 l3Var = this.f6468q;
        if (!z16) {
            return a2.j0.b(l3Var.b(this), j16);
        }
        float[] fArrA = l3Var.a(this);
        if (fArrA != null) {
            return a2.j0.b(fArrA, j16);
        }
        int i16 = z1.e.f441010e;
        return z1.e.f441008c;
    }

    @Override // q2.o1
    public void destroy() {
        setInvalidated(false);
        AndroidComposeView androidComposeView = this.f6458d;
        androidComposeView.A = true;
        this.f6460f = null;
        this.f6461g = null;
        androidComposeView.q(this);
        this.f6459e.removeViewInLayout(this);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        boolean z16 = false;
        setInvalidated(false);
        a2.v vVar = this.f6467p;
        a2.b bVar = vVar.f746a;
        Canvas canvas2 = bVar.f684a;
        bVar.f684a = canvas;
        a2.p0 manualClipPath = getManualClipPath();
        a2.b bVar2 = vVar.f746a;
        if (manualClipPath != null || !canvas.isHardwareAccelerated()) {
            bVar2.c();
            this.f6462h.a(bVar2);
            z16 = true;
        }
        di5.l lVar = this.f6460f;
        if (lVar != null) {
            lVar.invoke(bVar2);
        }
        if (z16) {
            bVar2.b();
        }
        bVar2.getClass();
        kotlin.jvm.internal.o.g(canvas2, "<set-?>");
        bVar2.f684a = canvas2;
    }

    @Override // q2.o1
    public void e(long j16) {
        int i16 = (int) (j16 >> 32);
        int iB = i3.q.b(j16);
        if (i16 == getWidth() && iB == getHeight()) {
            return;
        }
        long j17 = this.f6469r;
        int i17 = a2.i1.f731c;
        float f16 = i16;
        setPivotX(Float.intBitsToFloat((int) (j17 >> 32)) * f16);
        float f17 = iB;
        setPivotY(a2.i1.a(this.f6469r) * f17);
        long jA = z1.l.a(f16, f17);
        q3 q3Var = this.f6462h;
        if (!z1.k.a(q3Var.f6380d, jA)) {
            q3Var.f6380d = jA;
            q3Var.f6384h = true;
        }
        setOutlineProvider(q3Var.b() != null ? f6453t : null);
        layout(getLeft(), getTop(), getLeft() + i16, getTop() + iB);
        j();
        this.f6468q.c();
    }

    @Override // q2.o1
    public boolean f(long j16) {
        float fC = z1.e.c(j16);
        float fD = z1.e.d(j16);
        if (this.f6463i) {
            return 0.0f <= fC && fC < ((float) getWidth()) && 0.0f <= fD && fD < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f6462h.c(j16);
        }
        return true;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // q2.o1
    public void g(long j16) {
        int i16 = i3.m.f266506c;
        int i17 = (int) (j16 >> 32);
        int left = getLeft();
        l3 l3Var = this.f6468q;
        if (i17 != left) {
            offsetLeftAndRight(i17 - getLeft());
            l3Var.c();
        }
        int iB = i3.m.b(j16);
        if (iB != getTop()) {
            offsetTopAndBottom(iB - getTop());
            l3Var.c();
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final v2 getContainer() {
        return this.f6459e;
    }

    public long getLayerId() {
        return getId();
    }

    public final AndroidComposeView getOwnerView() {
        return this.f6458d;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return u4.a(this.f6458d);
        }
        return -1L;
    }

    @Override // q2.o1
    public void h() {
        if (!this.f6465n || f6457x) {
            return;
        }
        setInvalidated(false);
        f6452s.a(this);
    }

    @Override // q2.o1
    public void i(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, float f37, long j16, a2.a1 shape, boolean z16, a2.w0 w0Var, long j17, long j18, i3.s layoutDirection, i3.f density) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(shape, "shape");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(density, "density");
        this.f6469r = j16;
        setScaleX(f16);
        setScaleY(f17);
        setAlpha(f18);
        setTranslationX(f19);
        setTranslationY(f26);
        setElevation(f27);
        setRotation(f36);
        setRotationX(f28);
        setRotationY(f29);
        long j19 = this.f6469r;
        int i16 = a2.i1.f731c;
        setPivotX(Float.intBitsToFloat((int) (j19 >> 32)) * getWidth());
        setPivotY(a2.i1.a(this.f6469r) * getHeight());
        setCameraDistancePx(f37);
        a2.a1 a1Var = a2.v0.f747a;
        this.f6463i = z16 && shape == a1Var;
        j();
        boolean z17 = getManualClipPath() != null;
        setClipToOutline(z16 && shape != a1Var);
        boolean zD = this.f6462h.d(shape, getAlpha(), getClipToOutline(), getElevation(), layoutDirection, density);
        setOutlineProvider(this.f6462h.b() != null ? f6453t : null);
        boolean z18 = getManualClipPath() != null;
        if (z17 != z18 || (z18 && zD)) {
            invalidate();
        }
        if (!this.f6466o && getElevation() > 0.0f && (aVar = this.f6461g) != null) {
            aVar.invoke();
        }
        this.f6468q.c();
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 28) {
            x4 x4Var = x4.f6508a;
            x4Var.a(this, a2.a0.h(j17));
            x4Var.b(this, a2.a0.h(j18));
        }
        if (i17 >= 31) {
            y4.f6521a.a(this, w0Var);
        }
    }

    @Override // android.view.View, q2.o1
    public void invalidate() {
        if (this.f6465n) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f6458d.invalidate();
    }

    public final void j() {
        Rect rect;
        if (this.f6463i) {
            Rect rect2 = this.f6464m;
            if (rect2 == null) {
                this.f6464m = new Rect(0, 0, getWidth(), getHeight());
            } else {
                kotlin.jvm.internal.o.d(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f6464m;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
    }

    public final void setCameraDistancePx(float f16) {
        setCameraDistance(f16 * getResources().getDisplayMetrics().densityDpi);
    }
}

package com.tencent.mm.picker.base.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Future;
import ry0.b;
import sy0.d;
import sy0.e;
import ty0.a$$a;

/* loaded from: classes14.dex */
public class WheelView extends View {

    /* renamed from: x0 */
    public static final /* synthetic */ int f68197x0 = 0;
    public boolean A;
    public boolean B;
    public int C;
    public float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public final int f68198J;
    public int K;
    public int L;
    public int M;
    public float N;
    public long P;
    public int Q;
    public int R;
    public int S;
    public final Context T;
    public final AccessibilityManager U;
    public boolean V;
    public final Runnable W;

    /* renamed from: d */
    public int f68199d;

    /* renamed from: e */
    public int f68200e;

    /* renamed from: f */
    public int f68201f;

    /* renamed from: g */
    public Handler f68202g;

    /* renamed from: h */
    public GestureDetector f68203h;

    /* renamed from: i */
    public b f68204i;

    /* renamed from: m */
    public final Runnable f68205m;

    /* renamed from: n */
    public String f68206n;

    /* renamed from: o */
    public boolean f68207o;

    /* renamed from: p */
    public boolean f68208p;

    /* renamed from: p0 */
    public final Rect f68209p0;

    /* renamed from: q */
    public final sy0.b f68210q;

    /* renamed from: r */
    public Future f68211r;

    /* renamed from: s */
    public Paint f68212s;

    /* renamed from: t */
    public Paint f68213t;

    /* renamed from: u */
    public qy0.b f68214u;

    /* renamed from: v */
    public String f68215v;

    /* renamed from: w */
    public final int f68216w;

    /* renamed from: x */
    public final int f68217x;

    /* renamed from: y */
    public float f68218y;

    /* renamed from: z */
    public int f68219z;

    public WheelView(Context context) {
        this(context, null);
        this.T = context;
    }

    public void a() {
        Future future = this.f68211r;
        if (future == null || future.isCancelled()) {
            return;
        }
        this.f68211r.cancel(true);
        this.f68211r = null;
    }

    public final String b(int i16) {
        if (this.A) {
            int itemsCount = this.f68214u.getItemsCount();
            if (itemsCount == 0) {
                i16 = itemsCount;
            } else {
                i16 %= itemsCount;
                if (i16 < 0) {
                    i16 += itemsCount;
                }
            }
        }
        return this.f68214u.a(i16);
    }

    public final boolean c() {
        return this.f68212s.measureText(this.f68206n) <= ((float) ((this.L - getPaddingLeft()) - getPaddingRight()));
    }

    public final void d() {
        if (this.f68214u == null) {
            return;
        }
        float paddingBottom = this.f68199d + getPaddingBottom() + getPaddingTop();
        this.f68218y = paddingBottom;
        this.K = (int) (paddingBottom * this.f68198J);
        this.L = View.MeasureSpec.getSize(this.Q);
        int i16 = this.K;
        float f16 = this.f68218y;
        this.D = (i16 - f16) / 2.0f;
        this.E = (i16 + f16) / 2.0f;
        if (this.G == -1) {
            if (this.A) {
                this.G = (this.f68214u.getItemsCount() + 1) / 2;
            } else {
                this.G = 0;
            }
        }
        this.I = this.G;
    }

    public WheelView e(int i16) {
        this.f68200e = i16;
        this.f68212s.setColor(i16);
        this.f68201f = (int) ((((i16 >> 24) & 255) / 255.0f) * 255.0f);
        return this;
    }

    public void f(ty0.b bVar) {
        a();
        if (bVar == ty0.b.FLING || bVar == ty0.b.DAGGLE) {
            float f16 = this.F;
            float f17 = this.f68218y;
            int i16 = (int) (((f16 % f17) + f17) % f17);
            this.M = i16;
            if (i16 > f17 / 2.0f) {
                this.M = (int) (f17 - i16);
            } else {
                this.M = -i16;
            }
        }
        this.f68211r = this.f68210q.a(new e(this, this.M), 0L, 10L);
    }

    public final qy0.b getAdapter() {
        return this.f68214u;
    }

    public final int getCurrentItem() {
        int i16;
        qy0.b bVar = this.f68214u;
        if (bVar == null) {
            return 0;
        }
        if (this.B && this.H == 0) {
            return -1;
        }
        return (!this.A || ((i16 = this.H) >= 0 && i16 < bVar.getItemsCount())) ? Math.max(0, Math.min(this.H, this.f68214u.getItemsCount() - 1)) : Math.max(0, Math.min(Math.abs(Math.abs(this.H) - this.f68214u.getItemsCount()), this.f68214u.getItemsCount() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f68202g;
    }

    public int getInitPosition() {
        return this.G;
    }

    public float getItemHeight() {
        return this.f68218y;
    }

    public int getItemsCount() {
        qy0.b bVar = this.f68214u;
        if (bVar != null) {
            return bVar.getItemsCount();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.F;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x0148  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.picker.base.view.WheelView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setClassName(ScrollView.class.getName());
        accessibilityNodeInfo.setScrollable(true);
        accessibilityNodeInfo.setFocusable(true);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getResources().getText(R.string.a__));
        }
        accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_ACCESSIBILITY_FOCUS);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        this.Q = i16;
        d();
        setMeasuredDimension(this.L, this.K);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f68203h;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/picker/base/view/WheelView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean z16 = false;
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/picker/base/view/WheelView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        float f16 = (-this.G) * this.f68218y;
        float itemsCount = ((this.f68214u.getItemsCount() - 1) - this.G) * this.f68218y;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.P = System.currentTimeMillis();
            a();
            this.N = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.N - motionEvent.getRawY();
            this.N = motionEvent.getRawY();
            float f17 = this.F + rawY;
            this.F = f17;
            if (!this.A) {
                float f18 = this.f68218y;
                if ((f17 - (f18 * 0.25f) < f16 && rawY < 0.0f) || ((f18 * 0.25f) + f17 > itemsCount && rawY > 0.0f)) {
                    this.F = f17 - rawY;
                    z16 = true;
                }
            }
        } else if (!zOnTouchEvent) {
            if (System.currentTimeMillis() - this.P > 120) {
                f(ty0.b.DAGGLE);
            } else {
                int y16 = (int) (motionEvent.getY() - (this.K / 2.0f));
                int i16 = (int) (y16 > 0 ? y16 + (this.f68218y / 2.0f) : y16 - (this.f68218y / 2.0f));
                float f19 = this.f68218y;
                if (f19 != 0.0f) {
                    this.M = (int) (((int) (i16 / f19)) * f19);
                    f(ty0.b.CLICK);
                }
            }
        }
        if (!z16 && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void setAdapter(qy0.b bVar) {
        qy0.b bVar2 = this.f68214u;
        Runnable runnable = this.f68205m;
        boolean z16 = !(bVar2 == null || bVar.getItemsCount() == this.f68214u.getItemsCount()) || (Build.VERSION.SDK_INT >= 29 && getHandler() != null && getHandler().hasCallbacks(runnable));
        this.f68214u = bVar;
        removeCallbacks(runnable);
        d();
        invalidate();
        if (z16) {
            post(runnable);
        }
    }

    public final void setCurrentItem(int i16) {
        this.H = i16;
        this.G = i16;
        this.F = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z16) {
        this.A = z16;
    }

    public void setDividerColor(int i16) {
        if (i16 != 0) {
            this.f68219z = i16;
            this.f68213t.setColor(i16);
        }
    }

    public void setDividerHeight(float f16) {
        this.f68213t.setStrokeWidth(f16);
    }

    public void setGravity(int i16) {
        this.R = i16;
    }

    public void setIsOptions(boolean z16) {
        this.f68207o = z16;
    }

    public void setLabel(String str) {
        this.f68215v = str;
    }

    public void setLongTermMonthDay(boolean z16) {
    }

    public final void setOnItemSelectedListener(b bVar) {
        this.f68204i = bVar;
    }

    public void setTotalScrollY(float f16) {
        this.F = f16;
    }

    public WheelView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f68199d = 0;
        this.f68200e = Color.rgb(255, 255, 255);
        this.f68205m = new a$$a(this);
        this.f68206n = "";
        this.f68207o = false;
        this.f68208p = true;
        if (vy0.a.f387153p == null) {
            vy0.a.f387153p = new sy0.a();
        }
        this.f68210q = vy0.a.f387153p;
        this.f68198J = 5;
        this.M = 0;
        this.N = 0.0f;
        this.P = 0L;
        this.R = 17;
        this.S = 0;
        this.V = false;
        this.W = new Runnable() { // from class: ty0.a$$b
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = WheelView.f68197x0;
                WheelView wheelView = this.f368046d;
                wheelView.announceForAccessibility(wheelView.getContentDescription());
            }
        };
        this.f68209p0 = new Rect();
        this.T = context;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.a7h);
        this.f68216w = dimensionPixelSize;
        this.f68217x = getResources().getDimensionPixelSize(R.dimen.a7g);
        this.R = 17;
        this.f68219z = -2763307;
        this.U = (AccessibilityManager) context.getSystemService("accessibility");
        this.f68202g = new d(this);
        GestureDetector gestureDetector = new GestureDetector(context, new ry0.a(this));
        this.f68203h = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.A = true;
        this.F = 0.0f;
        this.G = -1;
        Paint paint = new Paint();
        this.f68212s = paint;
        paint.setColor(this.f68200e);
        this.f68212s.setAntiAlias(true);
        this.f68212s.setTextSize(dimensionPixelSize);
        Paint paint2 = new Paint();
        this.f68213t = paint2;
        paint2.setColor(this.f68219z);
        this.f68213t.setAntiAlias(true);
        setLayerType(2, null);
    }
}

package com.tencent.mm.ui.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import com.tencent.mm.ui.widget.cropview.DragExitCropLayout;
import com.tencent.mm.view.TouchableLayout;
import j55.d0;
import j55.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import org.chromium.base.BaseSwitches;
import tw4.s;
import w71.m;
import y45.k3;
import y45.l3;
import y45.m3;
import y45.n3;
import y45.o3;
import y45.p3;
import y45.q3;
import y45.r3;
import y45.s3;
import y45.t3;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003+#\u0014B\u001b\b\u0016\u0012\u0006\u0010]\u001a\u00020\\\u0012\b\u0010_\u001a\u0004\u0018\u00010^\u00a2\u0006\u0004\b`\u0010aB#\b\u0016\u0012\u0006\u0010]\u001a\u00020\\\u0012\b\u0010_\u001a\u0004\u0018\u00010^\u0012\u0006\u0010c\u001a\u00020b\u00a2\u0006\u0004\b`\u0010dJ\u0006\u0010\u0006\u001a\u00020\u0005R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\"\u0010\"\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00109\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010I\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010M\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bJ\u0010<\u001a\u0004\bK\u0010>\"\u0004\bL\u0010@R\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\t\u001a\u0004\bP\u0010QR$\u0010W\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u0010S\u001a\u0004\bT\u0010\u000b\"\u0004\bU\u0010VR\"\u0010[\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010\u000f\u001a\u0004\bY\u0010\u0011\"\u0004\bZ\u0010\u0013\u00a8\u0006e"}, d2 = {"Lcom/tencent/mm/ui/widget/TouchMediaPreviewLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/ScaleGestureDetector$OnScaleGestureListener;", "Landroid/view/GestureDetector$OnGestureListener;", "Landroid/view/GestureDetector$OnDoubleTapListener;", "", "getCurrentScale", "Landroid/view/View;", "d", "Loh5/g;", "getBackgroundView", "()Landroid/view/View;", "backgroundView", "", "g", "Z", "isPreViewMode", "()Z", "setPreViewMode", "(Z)V", "Ly45/m3;", "q", "Ly45/m3;", "getScaleListener", "()Ly45/m3;", "setScaleListener", "(Ly45/m3;)V", "scaleListener", "r", "isEnable", "setEnable", "s", "getInScaleAnimation", "setInScaleAnimation", "inScaleAnimation", "Ly45/l3;", "t", "Ly45/l3;", "getLongPressListener", "()Ly45/l3;", "setLongPressListener", "(Ly45/l3;)V", "longPressListener", "Ly45/k3;", "u", "Ly45/k3;", "getDoubleTapListener", "()Ly45/k3;", "setDoubleTapListener", "(Ly45/k3;)V", "doubleTapListener", BaseSwitches.V, "F", "getRealViewHeight", "()F", "setRealViewHeight", "(F)V", "realViewHeight", "Landroid/graphics/Rect;", "w", "Landroid/graphics/Rect;", "getViewRect", "()Landroid/graphics/Rect;", "setViewRect", "(Landroid/graphics/Rect;)V", "viewRect", "Landroid/view/VelocityTracker;", "x", "Landroid/view/VelocityTracker;", "getMVelocityTracker", "()Landroid/view/VelocityTracker;", "setMVelocityTracker", "(Landroid/view/VelocityTracker;)V", "mVelocityTracker", "y", "getDisabledRect", "setDisabledRect", "disabledRect", "Landroid/view/GestureDetector;", "z", "getTouchDetector", "()Landroid/view/GestureDetector;", "touchDetector", "Landroid/view/View;", "getTouchView", "setTouchView", "(Landroid/view/View;)V", "touchView", "H", "getAddTouchView", "setAddTouchView", "addTouchView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class TouchMediaPreviewLayout extends FrameLayout implements ScaleGestureDetector.OnScaleGestureListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public boolean A;
    public final DragExitCropLayout B;
    public ViewGroup C;
    public ViewGroup.LayoutParams D;
    public int E;

    /* renamed from: F, reason: from kotlin metadata */
    public View touchView;
    public boolean G;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean addTouchView;
    public boolean I;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g backgroundView;

    /* renamed from: e, reason: collision with root package name */
    public MotionEvent f198061e;

    /* renamed from: f, reason: collision with root package name */
    public MotionEvent f198062f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean isPreViewMode;

    /* renamed from: h, reason: collision with root package name */
    public boolean f198064h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f198065i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f198066m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f198067n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f198068o;

    /* renamed from: p, reason: collision with root package name */
    public final ScaleGestureDetector f198069p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public m3 scaleListener;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public boolean isEnable;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean inScaleAnimation;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public l3 longPressListener;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public k3 doubleTapListener;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public float realViewHeight;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public Rect viewRect;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public VelocityTracker mVelocityTracker;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Rect disabledRect;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final g touchDetector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchMediaPreviewLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.backgroundView = h.a(new o3(this));
        this.isPreViewMode = true;
        this.f198069p = new ScaleGestureDetector(getContext(), this);
        this.isEnable = true;
        this.viewRect = new Rect();
        this.touchDetector = h.a(new t3(this));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        DragExitCropLayout dragExitCropLayout = new DragExitCropLayout(context2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        dragExitCropLayout.setLayoutParams(layoutParams);
        dragExitCropLayout.setTag("TouchMediaPreviewLayout");
        dragExitCropLayout.setEnableTouch(false);
        dragExitCropLayout.setHasBorder(false);
        dragExitCropLayout.setEnableOverScroll(false);
        dragExitCropLayout.setEnableDragExit(true);
        dragExitCropLayout.setBackgroundColor(dragExitCropLayout.getContext().getResources().getColor(R.color.transparent));
        this.B = dragExitCropLayout;
        int i16 = getContext().getResources().getDisplayMetrics().heightPixels;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(d(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16711936);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getBackgroundView() {
        return (View) this.backgroundView.getValue();
    }

    private final GestureDetector getTouchDetector() {
        return (GestureDetector) this.touchDetector.getValue();
    }

    public final void b(View touchView) {
        o.g(touchView, "touchView");
        if (this.addTouchView) {
            return;
        }
        this.touchView = touchView;
        this.addTouchView = true;
        Rect rect = new Rect();
        int[] iArr = new int[2];
        touchView.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        rect.set(i16, iArr[1], touchView.getWidth() + i16, iArr[1] + touchView.getHeight());
        Rect rect2 = new Rect();
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i17 = iArr2[0];
        rect2.set(i17, iArr2[1], getWidth() + i17, iArr2[1] + getHeight());
        float fCenterX = rect.centerX() - rect2.centerX();
        float fCenterY = rect.centerY() - rect2.centerY();
        ViewParent parent = touchView.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.C = (ViewGroup) parent;
        this.D = touchView.getLayoutParams();
        ViewGroup viewGroup = this.C;
        this.E = viewGroup != null ? viewGroup.indexOfChild(touchView) : 0;
        View backgroundView = getBackgroundView();
        DragExitCropLayout dragExitCropLayout = this.B;
        dragExitCropLayout.setBgView(backgroundView);
        Rect rect3 = this.viewRect;
        if (rect3 != null) {
            int i18 = rect3.right - rect3.left;
            if (i18 > 0) {
                dragExitCropLayout.setViewWidthScale(touchView.getWidth() / i18);
            } else {
                dragExitCropLayout.setViewWidthScale(1.0f);
            }
        }
        if (this.realViewHeight > 0.0f) {
            dragExitCropLayout.setViewScale(touchView.getHeight() / this.realViewHeight);
        } else {
            dragExitCropLayout.setViewScale(1.0f);
        }
        ViewParent parent2 = dragExitCropLayout.getParent();
        if (parent2 != null) {
            ((ViewGroup) parent2).removeView(dragExitCropLayout);
        }
        ViewGroup viewGroup2 = this.C;
        if (viewGroup2 != null) {
            viewGroup2.removeView(touchView);
            viewGroup2.addView(dragExitCropLayout, 0);
        }
        dragExitCropLayout.setMinScaleFactor(1.0f);
        this.B.E(touchView, touchView.getWidth(), touchView.getHeight(), new Matrix(), k.f277378e, new n3(fCenterX, fCenterY, this));
    }

    public final void c(View view, boolean z16) {
        o.g(view, "view");
        if (view.getParent() == null || !z16) {
            ViewGroup viewGroup = (ViewGroup) view;
            View childAt = viewGroup.getChildAt(0);
            viewGroup.removeView(childAt);
            addView(childAt, 0);
            viewGroup.addView(this, 0);
            return;
        }
        ViewParent parent = view.getParent();
        o.d(parent);
        ViewGroup viewGroup2 = (ViewGroup) parent;
        int iIndexOfChild = viewGroup2.indexOfChild(view);
        viewGroup2.removeViewAt(iIndexOfChild);
        addView(view, 0);
        viewGroup2.addView(this, iIndexOfChild, new FrameLayout.LayoutParams(-1, -1));
    }

    public final float d(float f16) {
        return TypedValue.applyDimension(1, f16, getContext().getResources().getDisplayMetrics());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        if (!this.isEnable) {
            return super.dispatchTouchEvent(ev5);
        }
        Rect rect = this.disabledRect;
        if (rect != null && rect.contains((int) ev5.getRawX(), (int) ev5.getRawY())) {
            Objects.toString(this.disabledRect);
            ev5.getRawX();
            ev5.getRawY();
            return super.dispatchTouchEvent(ev5);
        }
        if (ev5.getAction() == 0) {
            TouchableLayout.f200170d = (int) ev5.getRawX();
            TouchableLayout.f200171e = (int) ev5.getRawY();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        o.d(velocityTracker);
        velocityTracker.addMovement(ev5);
        ScaleGestureDetector scaleGestureDetector = this.f198069p;
        if (scaleGestureDetector != null) {
            scaleGestureDetector.onTouchEvent(ev5);
        }
        GestureDetector touchDetector = getTouchDetector();
        if (touchDetector != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ev5);
            Collections.reverse(arrayList);
            ie0.a.d(touchDetector, arrayList.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(touchDetector, touchDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        this.f198061e = ev5;
        if (ev5.getAction() == 0) {
            m2.j("TouchMediaPreviewLayout", "[dispatchTouchEvent] down... visibility=" + getVisibility() + " isCanScale=" + this.f198064h + " isInitFinish=" + this.G, null);
            this.f198062f = MotionEvent.obtain(ev5);
        }
        if (ev5.getAction() == 1 && this.f198068o) {
            m2.j("TouchMediaPreviewLayout", "[dispatchTouchEvent] up.. isLongPress", null);
            this.f198068o = false;
            l3 l3Var = this.longPressListener;
            if (l3Var != null) {
                l3Var.b();
            }
        }
        if (!this.f198064h && (ev5.getAction() & 255) == 5 && ev5.getPointerCount() == 2) {
            m3 m3Var = this.scaleListener;
            boolean z16 = m3Var != null && m3Var.onScaleBegin(scaleGestureDetector);
            if (z16) {
                getBackgroundView().setTag(Boolean.TRUE);
                View backgroundView = getBackgroundView();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(backgroundView, arrayList2.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "onTouchScaleBegin", "(Landroid/view/ScaleGestureDetector;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                backgroundView.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(backgroundView, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "onTouchScaleBegin", "(Landroid/view/ScaleGestureDetector;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                View backgroundView2 = getBackgroundView();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(backgroundView2, arrayList3.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "onTouchScaleBegin", "(Landroid/view/ScaleGestureDetector;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                backgroundView2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(backgroundView2, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "onTouchScaleBegin", "(Landroid/view/ScaleGestureDetector;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            m2.j("TouchMediaPreviewLayout", "onTouchScaleBegin result=" + z16, null);
            this.f198064h = z16;
            if (z16) {
                MotionEvent motionEventObtain = MotionEvent.obtain(this.f198061e);
                motionEventObtain.setAction(3);
                super.dispatchTouchEvent(motionEventObtain);
            }
        }
        int pointerCount = ev5.getPointerCount();
        DragExitCropLayout dragExitCropLayout = this.B;
        if (pointerCount == 1) {
            if (ev5.getAction() == 0) {
                return super.dispatchTouchEvent(ev5);
            }
            if (ev5.getAction() == 1 && this.f198066m) {
                this.f198066m = false;
                return super.dispatchTouchEvent(ev5);
            }
            if (ev5.getAction() == 2) {
                if (dragExitCropLayout.r()) {
                    CropLayout.G(dragExitCropLayout, null, 1, null);
                }
                if (dragExitCropLayout.u()) {
                    float x16 = ev5.getX() - TouchableLayout.f200170d;
                    float y16 = ev5.getY() - TouchableLayout.f200171e;
                    VelocityTracker velocityTracker2 = this.mVelocityTracker;
                    o.d(velocityTracker2);
                    velocityTracker2.computeCurrentVelocity(1000);
                    if (Math.abs(x16) <= 250.0f && Math.abs(y16) > Math.abs(x16) && y16 > 0.0f) {
                        this.f198065i = true;
                    }
                }
            } else if (dragExitCropLayout.r()) {
                float x17 = ev5.getX();
                MotionEvent motionEvent = this.f198062f;
                o.d(motionEvent);
                if (Math.abs(x17 - motionEvent.getX()) > 100.0f) {
                    return super.dispatchTouchEvent(ev5);
                }
            }
        }
        if (!this.f198064h || this.f198065i) {
            return super.dispatchTouchEvent(ev5);
        }
        if (ev5.getAction() == 3 || ev5.getAction() == 6 || ev5.getAction() == 262 || ev5.getAction() == 1) {
            if (this.f198062f == null) {
                f();
            }
            this.isPreViewMode = dragExitCropLayout.getContentViewScale()[0] >= 1.2f;
            m2.j("TouchMediaPreviewLayout", "[onTouchScaleEnd] isPreViewMode=" + this.isPreViewMode + " isCanScale=" + this.f198064h + " isInitFinish=" + this.G, null);
            float x18 = ev5.getX();
            MotionEvent motionEvent2 = this.f198062f;
            o.d(motionEvent2);
            if ((Math.abs(x18 - motionEvent2.getX()) >= 5.0f || this.f198067n) && this.isPreViewMode) {
                dragExitCropLayout.c(ev5);
            } else {
                f();
            }
        }
        return true;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.draw(canvas);
    }

    public final void e(float f16, float f17) {
        if (this.inScaleAnimation) {
            return;
        }
        this.f198067n = true;
        DragExitCropLayout dragExitCropLayout = this.B;
        float f18 = dragExitCropLayout.getContentViewScale()[0];
        this.inScaleAnimation = true;
        if (f18 > 1.0f) {
            f();
            return;
        }
        Rect rect = this.viewRect;
        if (rect != null && !rect.isEmpty()) {
            Rect rect2 = this.viewRect;
            float f19 = rect2.top;
            if (f17 < f19 || f17 > rect2.bottom) {
                f17 = (f19 + rect2.bottom) / 2;
            } else {
                float f26 = rect2.left;
                if (f16 < f26 || f16 > rect2.right) {
                    f16 = (f26 + rect2.right) / 2;
                }
            }
        }
        float f27 = f16;
        float f28 = f17;
        dragExitCropLayout.setMaxScaleValue(5.0f);
        float f29 = dragExitCropLayout.getContentViewScale()[0];
        e0 e0Var = new e0();
        e0Var.f292774d = dragExitCropLayout.doubleTapScale;
        if (f29 > 1.0f) {
            e0Var.f292774d = 1.0f;
        }
        if (!dragExitCropLayout.getContentRectF().isEmpty()) {
            dragExitCropLayout.B(e0Var.f292774d, dragExitCropLayout.getContentViewScale()[0], f27, f28, null);
        } else {
            dragExitCropLayout.requestLayout();
            dragExitCropLayout.post(new d0(dragExitCropLayout, e0Var, f27, f28));
        }
    }

    public final void f() {
        m2.j("TouchMediaPreviewLayout", "revertViewTo isReverting=" + this.A, null);
        if (this.A) {
            return;
        }
        this.A = true;
        this.isPreViewMode = false;
        s3 s3Var = new s3(this);
        Boolean boolValueOf = Boolean.valueOf(this.I);
        boolean z16 = x8.f182599a;
        m2.j("TouchMediaPreviewLayout", "removeTouchView, isRemoving:%s, stack:%s", boolValueOf, new c4());
        if (this.I) {
            return;
        }
        float alpha = getBackgroundView().getAlpha();
        this.I = true;
        this.B.H(new q3(this, s3Var), new r3(this, alpha));
    }

    public final boolean getAddTouchView() {
        return this.addTouchView;
    }

    public final float getCurrentScale() {
        DragExitCropLayout dragExitCropLayout = this.B;
        if (dragExitCropLayout == null) {
            return 1.0f;
        }
        return dragExitCropLayout.getContentViewScale()[0];
    }

    public final Rect getDisabledRect() {
        return this.disabledRect;
    }

    public final k3 getDoubleTapListener() {
        return this.doubleTapListener;
    }

    public final boolean getInScaleAnimation() {
        return this.inScaleAnimation;
    }

    public final l3 getLongPressListener() {
        return this.longPressListener;
    }

    public final VelocityTracker getMVelocityTracker() {
        return this.mVelocityTracker;
    }

    public final float getRealViewHeight() {
        return this.realViewHeight;
    }

    public final m3 getScaleListener() {
        return this.scaleListener;
    }

    public final View getTouchView() {
        return this.touchView;
    }

    public final Rect getViewRect() {
        return this.viewRect;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.B.getContentViewScale()[0] > 1.0f) {
            f();
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        m2.j("TouchMediaPreviewLayout", "onDoubleTap!!", null);
        if (this.inScaleAnimation) {
            ie0.a.i(true, this, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            return true;
        }
        k3 k3Var = this.doubleTapListener;
        if (k3Var != null) {
            k3Var.onDoubleTap(s.b(e16, 0), s.c(e16, 0));
        }
        this.B.setOnScaleListener(new p3(this));
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e16) {
        o.g(e16, "e");
        m2.j("TouchMediaPreviewLayout", "onDoubleTapEvent!! action:%s, scale:%s", Integer.valueOf(e16.getAction()), Float.valueOf(this.B.getContentViewScale()[0]));
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        o.g(e16, "e");
        if (!this.G) {
            return true;
        }
        this.B.onDown(e16);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        if (motionEvent == null) {
            return false;
        }
        if (!this.G || !this.isPreViewMode) {
            return true;
        }
        this.B.onFling(motionEvent, e26, f16, f17);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        o.g(e16, "e");
        m2.j("TouchMediaPreviewLayout", "onLongPress! inScaleAnimation:%s", Boolean.valueOf(this.inScaleAnimation));
        if (this.inScaleAnimation || !this.isEnable) {
            ie0.a.h(this, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
            return;
        }
        this.f198068o = true;
        l3 l3Var = this.longPressListener;
        if (l3Var != null) {
            l3Var.a();
        }
        m2.j("TouchMediaPreviewLayout", "onLongPress!", null);
        ie0.a.h(this, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        if (!this.G || !this.f198064h) {
            return true;
        }
        DragExitCropLayout dragExitCropLayout = this.B;
        dragExitCropLayout.onScale(detector);
        m3 m3Var = this.scaleListener;
        if (m3Var != null) {
            m3Var.onScale(detector);
        }
        if (o.b(getBackgroundView().getTag(), Boolean.TRUE)) {
            getBackgroundView().animate().cancel();
        }
        View backgroundView = getBackgroundView();
        float f16 = (dragExitCropLayout.getContentViewScale()[0] - 1.0f) / 0.20000005f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(backgroundView, arrayList.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "onTouchScale", "(Landroid/view/ScaleGestureDetector;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        backgroundView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(backgroundView, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "onTouchScale", "(Landroid/view/ScaleGestureDetector;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        return this.f198064h;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        m3 m3Var;
        o.g(detector, "detector");
        if (this.f198067n || (m3Var = this.scaleListener) == null) {
            return;
        }
        m3Var.onScaleEnd(this.f198069p);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        if (motionEvent == null) {
            return false;
        }
        m2.j("TouchMediaPreviewLayout", "onScroll isCanScale:%s, isInitFinish:%s", Boolean.valueOf(this.f198064h), Boolean.valueOf(this.G));
        if (!this.f198064h || !this.G || !this.isEnable) {
            return true;
        }
        this.B.onScroll(motionEvent, e26, f16, f17);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        m2.j("TouchMediaPreviewLayout", "onSingleTapUp!!", null);
        this.f198066m = true;
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f198064h) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setAddTouchView(boolean z16) {
        this.addTouchView = z16;
    }

    public final void setDisabledRect(Rect rect) {
        this.disabledRect = rect;
    }

    public final void setDoubleTapListener(k3 k3Var) {
        this.doubleTapListener = k3Var;
    }

    public final void setEnable(boolean z16) {
        this.isEnable = z16;
    }

    public final void setInScaleAnimation(boolean z16) {
        this.inScaleAnimation = z16;
    }

    public final void setLongPressListener(l3 l3Var) {
        this.longPressListener = l3Var;
    }

    public final void setMVelocityTracker(VelocityTracker velocityTracker) {
        this.mVelocityTracker = velocityTracker;
    }

    public final void setPreViewMode(boolean z16) {
        this.isPreViewMode = z16;
    }

    public final void setRealViewHeight(float f16) {
        this.realViewHeight = f16;
    }

    public final void setScaleListener(m3 m3Var) {
        this.scaleListener = m3Var;
    }

    public final void setTouchView(View view) {
        this.touchView = view;
    }

    public final void setViewRect(Rect rect) {
        o.g(rect, "<set-?>");
        this.viewRect = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchMediaPreviewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.backgroundView = h.a(new o3(this));
        this.isPreViewMode = true;
        this.f198069p = new ScaleGestureDetector(getContext(), this);
        this.isEnable = true;
        this.viewRect = new Rect();
        this.touchDetector = h.a(new t3(this));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        DragExitCropLayout dragExitCropLayout = new DragExitCropLayout(context2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        dragExitCropLayout.setLayoutParams(layoutParams);
        dragExitCropLayout.setTag("TouchMediaPreviewLayout");
        dragExitCropLayout.setEnableTouch(false);
        dragExitCropLayout.setHasBorder(false);
        dragExitCropLayout.setEnableOverScroll(false);
        dragExitCropLayout.setEnableDragExit(true);
        dragExitCropLayout.setBackgroundColor(dragExitCropLayout.getContext().getResources().getColor(R.color.transparent));
        this.B = dragExitCropLayout;
        int i16 = getContext().getResources().getDisplayMetrics().heightPixels;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(d(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16711936);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchMediaPreviewLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.backgroundView = h.a(new o3(this));
        this.isPreViewMode = true;
        this.f198069p = new ScaleGestureDetector(getContext(), this);
        this.isEnable = true;
        this.viewRect = new Rect();
        this.touchDetector = h.a(new t3(this));
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        DragExitCropLayout dragExitCropLayout = new DragExitCropLayout(context2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        dragExitCropLayout.setLayoutParams(layoutParams);
        dragExitCropLayout.setTag("TouchMediaPreviewLayout");
        dragExitCropLayout.setEnableTouch(false);
        dragExitCropLayout.setHasBorder(false);
        dragExitCropLayout.setEnableOverScroll(false);
        dragExitCropLayout.setEnableDragExit(true);
        dragExitCropLayout.setBackgroundColor(dragExitCropLayout.getContext().getResources().getColor(R.color.transparent));
        this.B = dragExitCropLayout;
        int i17 = getContext().getResources().getDisplayMetrics().heightPixels;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(d(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16711936);
    }
}

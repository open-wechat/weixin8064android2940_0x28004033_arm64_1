package me.imid.swipebacklayout.lib;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.l0;
import com.tencent.mm.sdk.platformtools.q3;
import el5.a;
import el5.b;
import el5.c;
import el5.e;
import el5.g;
import el5.l;
import g4.o1;
import g4.x0;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class SwipeBackLayout extends FrameLayout {
    public static final int[] F = {1, 2, 8, 11};
    public final q3 A;
    public Runnable B;
    public float C;
    public float D;
    public MotionEvent E;

    /* renamed from: d */
    public int f304385d;

    /* renamed from: e */
    public float f304386e;

    /* renamed from: f */
    public boolean f304387f;

    /* renamed from: g */
    public View f304388g;

    /* renamed from: h */
    public final l f304389h;

    /* renamed from: i */
    public float f304390i;

    /* renamed from: m */
    public int f304391m;

    /* renamed from: n */
    public int f304392n;

    /* renamed from: o */
    public CopyOnWriteArrayList f304393o;

    /* renamed from: p */
    public Drawable f304394p;

    /* renamed from: q */
    public Drawable f304395q;

    /* renamed from: r */
    public Drawable f304396r;

    /* renamed from: s */
    public Drawable f304397s;

    /* renamed from: t */
    public float f304398t;

    /* renamed from: u */
    public int f304399u;

    /* renamed from: v */
    public boolean f304400v;

    /* renamed from: w */
    public final Rect f304401w;

    /* renamed from: x */
    public int f304402x;

    /* renamed from: y */
    public int f304403y;

    /* renamed from: z */
    public long f304404z;

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.g);
    }

    public static void b(SwipeBackLayout swipeBackLayout) {
        View view = swipeBackLayout.f304388g;
        if (view == null) {
            return;
        }
        a aVar = new a(swipeBackLayout);
        int i16 = swipeBackLayout.f304403y;
        if (i16 == 0) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), swipeBackLayout.C);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(aVar);
            objectAnimatorOfFloat.addUpdateListener(new b(swipeBackLayout));
            objectAnimatorOfFloat.start();
            swipeBackLayout.f304388g.setTranslationY(swipeBackLayout.D);
            return;
        }
        if (i16 != 1) {
            view.setTranslationX(swipeBackLayout.C);
            swipeBackLayout.f304388g.setTranslationY(swipeBackLayout.D);
            swipeBackLayout.invalidate();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), swipeBackLayout.D);
        objectAnimatorOfFloat2.setDuration(150L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.addListener(aVar);
        objectAnimatorOfFloat2.addUpdateListener(new c(swipeBackLayout));
        objectAnimatorOfFloat2.start();
        swipeBackLayout.f304388g.setTranslationX(swipeBackLayout.C);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f304398t = 1.0f - this.f304390i;
        l lVar = this.f304389h;
        if (lVar.f222023a == 2) {
            s sVar = lVar.f222039q;
            boolean zComputeScrollOffset = sVar.f6779a.computeScrollOffset();
            OverScroller overScroller = sVar.f6779a;
            int currX = overScroller.getCurrX();
            int iB = sVar.b();
            int left = currX - lVar.f222041s.getLeft();
            int top = iB - lVar.f222041s.getTop();
            if (left != 0) {
                lVar.f222041s.offsetLeftAndRight(left);
            }
            if (top != 0) {
                lVar.f222041s.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                lVar.f222040r.a(lVar.f222041s, currX, iB, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && iB == overScroller.getFinalY()) {
                sVar.a();
                zComputeScrollOffset = sVar.c();
            }
            if (!zComputeScrollOffset) {
                lVar.f222043u.post(lVar.f222044v);
            }
        }
        if (lVar.f222023a == 2) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    public void d(e eVar) {
        if (this.f304393o == null) {
            this.f304393o = new CopyOnWriteArrayList();
        }
        this.f304393o.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f304387f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f304393o;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator it = this.f304393o.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(motionEvent);
            }
        }
        l lVar = this.f304389h;
        if (lVar.f222023a == 1) {
            if (this.E != null) {
                this.E = null;
            }
            lVar.j(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.E = MotionEvent.obtain(motionEvent);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.E = null;
        }
        try {
            if (!lVar.p(motionEvent)) {
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
            motionEvent.setAction(3);
            super.dispatchTouchEvent(motionEvent);
            return true;
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | NullPointerException unused) {
            return false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        boolean z16 = view == this.f304388g;
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        if (this.f304398t > 0.0f && z16 && this.f304389h.f222023a != 0) {
            Rect rect = this.f304401w;
            view.getHitRect(rect);
            if ((this.f304385d & 1) != 0) {
                if (this.f304403y == 1) {
                    Drawable drawable = this.f304394p;
                    drawable.setBounds(rect.left, rect.top - drawable.getIntrinsicWidth(), rect.right, rect.top);
                    this.f304394p.setAlpha((int) (this.f304398t * 255.0f));
                    this.f304394p.draw(canvas);
                } else {
                    Drawable drawable2 = this.f304395q;
                    drawable2.setBounds(rect.left - drawable2.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
                    this.f304395q.setAlpha((int) (this.f304398t * 255.0f));
                    this.f304395q.draw(canvas);
                }
            }
            if ((this.f304385d & 2) != 0) {
                if (this.f304403y == 1) {
                    throw new RuntimeException("Stub!");
                }
                Drawable drawable3 = this.f304396r;
                int i16 = rect.right;
                drawable3.setBounds(i16, rect.top, drawable3.getIntrinsicWidth() + i16, rect.bottom);
                this.f304396r.setAlpha((int) (this.f304398t * 255.0f));
                this.f304396r.draw(canvas);
            }
            if ((this.f304385d & 8) != 0) {
                if (this.f304403y == 1) {
                    throw new RuntimeException("Stub!");
                }
                Drawable drawable4 = this.f304397s;
                int i17 = rect.left;
                int i18 = rect.bottom;
                drawable4.setBounds(i17, i18, rect.right, drawable4.getIntrinsicHeight() + i18);
                this.f304397s.setAlpha((int) (this.f304398t * 255.0f));
                this.f304397s.draw(canvas);
            }
            int i19 = (this.f304399u & 16777215) | (((int) ((((-16777216) & r13) >>> 24) * this.f304398t)) << 24);
            int i26 = this.f304402x;
            if ((i26 & 1) != 0) {
                canvas.clipRect(0, 0, view.getLeft(), getHeight());
            } else if ((i26 & 2) != 0) {
                canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
            } else if ((i26 & 8) != 0) {
                canvas.clipRect(view.getLeft(), view.getBottom(), getRight(), getHeight());
            }
            canvas.drawColor(i19);
        }
        return zDrawChild;
    }

    public void e() {
        this.f304390i = 0.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.f304404z = 0L;
        h();
        View view = this.f304388g;
        if (view != null) {
            view.setTranslationX(0.0f);
            this.f304388g.setTranslationY(0.0f);
        }
        l lVar = this.f304389h;
        lVar.a();
        lVar.o(0);
        if (this.f304391m == 0 && this.f304392n == 0) {
            return;
        }
        this.f304392n = 0;
        this.f304391m = 0;
        requestLayout();
    }

    public void g(int i16, int i17) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(i16);
        if ((i17 & 1) != 0) {
            this.f304395q = drawable;
        } else if ((i17 & 4) != 0) {
            this.f304394p = drawable;
        } else if ((i17 & 2) != 0) {
            this.f304396r = drawable;
        } else if ((i17 & 8) != 0) {
            this.f304397s = drawable;
        }
        invalidate();
    }

    public int getEdgeSize() {
        return this.f304389h.f222037o;
    }

    public boolean getEnableGesture() {
        return this.f304387f;
    }

    public View getTargetView() {
        return this.f304388g;
    }

    public final void h() {
        Runnable runnable = this.B;
        if (runnable != null) {
            this.A.removeCallbacks(runnable);
            this.B = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f304400v = true;
        View view = this.f304388g;
        if (view != null) {
            int i26 = this.f304391m;
            view.layout(i26, this.f304392n, view.getMeasuredWidth() + i26, this.f304392n + this.f304388g.getMeasuredHeight());
        }
        this.f304400v = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f304387f) {
            return false;
        }
        this.f304389h.j(motionEvent);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f304400v) {
            return;
        }
        super.requestLayout();
    }

    public void setContentView(View view) {
        this.f304388g = view;
    }

    public void setEdgeSize(int i16) {
        this.f304389h.f222037o = i16;
    }

    public void setEdgeTrackingEnabled(int i16) {
        this.f304385d = i16;
        this.f304389h.f222038p = i16;
    }

    public void setEnableGesture(boolean z16) {
        this.f304387f = z16;
    }

    public void setMaxVelocity(float f16) {
        this.f304389h.f222035m = f16;
    }

    public void setMinVelocity(float f16) {
        this.f304389h.f222036n = f16;
    }

    public void setOrientation(int i16) {
        this.f304403y = i16;
    }

    public void setScrimColor(int i16) {
        this.f304399u = i16;
        invalidate();
    }

    public void setScrollThresHold(float f16) {
        if (f16 >= 1.0f || f16 <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f304386e = f16;
    }

    @Deprecated
    public void setSwipeListener(e eVar) {
        d(eVar);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f304386e = 0.3f;
        this.f304387f = true;
        this.f304399u = -1728053248;
        this.f304401w = new Rect();
        this.f304403y = 0;
        this.A = new q3(Looper.getMainLooper());
        l lVar = new l(getContext(), this, new g(this, null));
        this.f304389h = lVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l0.f86494b, i16, R.style.px);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize > 0) {
            setEdgeSize(dimensionPixelSize);
        }
        setEdgeTrackingEnabled(F[typedArrayObtainStyledAttributes.getInt(0, 0)]);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, R.drawable.brk);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(5, R.drawable.d4y);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(4, R.drawable.brl);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.brj);
        g(resourceId, 1);
        g(resourceId2, 4);
        g(resourceId3, 2);
        g(resourceId4, 8);
        typedArrayObtainStyledAttributes.recycle();
        float f16 = getResources().getDisplayMetrics().density * 400.0f;
        lVar.f222036n = f16;
        lVar.f222035m = f16 * 2.0f;
    }
}

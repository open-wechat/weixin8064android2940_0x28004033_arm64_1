package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f5147d;

    /* renamed from: e, reason: collision with root package name */
    public View f5148e;

    /* renamed from: f, reason: collision with root package name */
    public View f5149f;

    /* renamed from: g, reason: collision with root package name */
    public View f5150g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f5151h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f5152i;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f5153m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f5154n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5155o;

    /* renamed from: p, reason: collision with root package name */
    public final int f5156p;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c cVar = new c(this);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.q(this, cVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234455a);
        boolean z16 = false;
        this.f5151h = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f5152i = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f5156p = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.nfc) {
            this.f5154n = true;
            this.f5153m = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f5154n ? !(this.f5151h != null || this.f5152i != null) : this.f5153m == null) {
            z16 = true;
        }
        setWillNotDraw(z16);
    }

    public final int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5151h;
        if (drawable != null && drawable.isStateful()) {
            this.f5151h.setState(getDrawableState());
        }
        Drawable drawable2 = this.f5152i;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f5152i.setState(getDrawableState());
        }
        Drawable drawable3 = this.f5153m;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f5153m.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f5148e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5151h;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5152i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f5153m;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f5149f = findViewById(R.id.f39173ef);
        this.f5150g = findViewById(R.id.f39200f3);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f5147d || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        /*
            r4 = this;
            super.onLayout(r5, r6, r7, r8, r9)
            android.view.View r5 = r4.f5148e
            r7 = 8
            r9 = 1
            r0 = 0
            if (r5 == 0) goto L13
            int r1 = r5.getVisibility()
            if (r1 == r7) goto L13
            r1 = r9
            goto L14
        L13:
            r1 = r0
        L14:
            if (r5 == 0) goto L33
            int r2 = r5.getVisibility()
            if (r2 == r7) goto L33
            int r7 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r2 = r5.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r3 = r5.getMeasuredHeight()
            int r3 = r7 - r3
            int r2 = r2.bottomMargin
            int r3 = r3 - r2
            int r7 = r7 - r2
            r5.layout(r6, r3, r8, r7)
        L33:
            boolean r6 = r4.f5154n
            if (r6 == 0) goto L4b
            android.graphics.drawable.Drawable r5 = r4.f5153m
            if (r5 == 0) goto L48
            int r6 = r4.getMeasuredWidth()
            int r7 = r4.getMeasuredHeight()
            r5.setBounds(r0, r0, r6, r7)
            goto Lbe
        L48:
            r9 = r0
            goto Lbe
        L4b:
            android.graphics.drawable.Drawable r6 = r4.f5151h
            if (r6 == 0) goto La3
            android.view.View r6 = r4.f5149f
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L75
            android.graphics.drawable.Drawable r6 = r4.f5151h
            android.view.View r7 = r4.f5149f
            int r7 = r7.getLeft()
            android.view.View r8 = r4.f5149f
            int r8 = r8.getTop()
            android.view.View r0 = r4.f5149f
            int r0 = r0.getRight()
            android.view.View r2 = r4.f5149f
            int r2 = r2.getBottom()
            r6.setBounds(r7, r8, r0, r2)
            goto La2
        L75:
            android.view.View r6 = r4.f5150g
            if (r6 == 0) goto L9d
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L9d
            android.graphics.drawable.Drawable r6 = r4.f5151h
            android.view.View r7 = r4.f5150g
            int r7 = r7.getLeft()
            android.view.View r8 = r4.f5150g
            int r8 = r8.getTop()
            android.view.View r0 = r4.f5150g
            int r0 = r0.getRight()
            android.view.View r2 = r4.f5150g
            int r2 = r2.getBottom()
            r6.setBounds(r7, r8, r0, r2)
            goto La2
        L9d:
            android.graphics.drawable.Drawable r6 = r4.f5151h
            r6.setBounds(r0, r0, r0, r0)
        La2:
            r0 = r9
        La3:
            r4.f5155o = r1
            if (r1 == 0) goto L48
            android.graphics.drawable.Drawable r6 = r4.f5152i
            if (r6 == 0) goto L48
            int r7 = r5.getLeft()
            int r8 = r5.getTop()
            int r0 = r5.getRight()
            int r5 = r5.getBottom()
            r6.setBounds(r7, r8, r0, r5)
        Lbe:
            if (r9 == 0) goto Lc3
            r4.invalidate()
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        if (this.f5149f == null && View.MeasureSpec.getMode(i17) == Integer.MIN_VALUE && (i18 = this.f5156p) >= 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(Math.min(i18, View.MeasureSpec.getSize(i17)), Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
        if (this.f5149f == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i17);
        View view = this.f5148e;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view2 = this.f5149f;
        boolean z16 = true;
        int iA = 0;
        if (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) {
            View view3 = this.f5150g;
            if (view3 != null && view3.getVisibility() != 8 && view3.getMeasuredHeight() != 0) {
                z16 = false;
            }
            if (!z16) {
                iA = a(this.f5150g);
            }
        } else {
            iA = a(this.f5149f);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f5148e), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i17) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f5151h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f5151h);
        }
        this.f5151h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f5149f;
            if (view != null) {
                this.f5151h.setBounds(view.getLeft(), this.f5149f.getTop(), this.f5149f.getRight(), this.f5149f.getBottom());
            }
        }
        boolean z16 = true;
        if (!this.f5154n ? this.f5151h != null || this.f5152i != null : this.f5153m != null) {
            z16 = false;
        }
        setWillNotDraw(z16);
        invalidate();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5153m;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f5153m);
        }
        this.f5153m = drawable;
        boolean z16 = this.f5154n;
        boolean z17 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z16 && (drawable2 = this.f5153m) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z16 ? !(this.f5151h != null || this.f5152i != null) : this.f5153m == null) {
            z17 = true;
        }
        setWillNotDraw(z17);
        invalidate();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5152i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f5152i);
        }
        this.f5152i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f5155o && (drawable2 = this.f5152i) != null) {
                drawable2.setBounds(this.f5148e.getLeft(), this.f5148e.getTop(), this.f5148e.getRight(), this.f5148e.getBottom());
            }
        }
        boolean z16 = true;
        if (!this.f5154n ? this.f5151h != null || this.f5152i != null : this.f5153m != null) {
            z16 = false;
        }
        setWillNotDraw(z16);
        invalidate();
    }

    public void setTabContainer(r1 r1Var) {
        View view = this.f5148e;
        if (view != null) {
            removeView(view);
        }
        this.f5148e = r1Var;
    }

    public void setTransitioning(boolean z16) {
        this.f5147d = z16;
        setDescendantFocusability(z16 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        boolean z16 = i16 == 0;
        Drawable drawable = this.f5151h;
        if (drawable != null) {
            drawable.setVisible(z16, false);
        }
        Drawable drawable2 = this.f5152i;
        if (drawable2 != null) {
            drawable2.setVisible(z16, false);
        }
        Drawable drawable3 = this.f5153m;
        if (drawable3 != null) {
            drawable3.setVisible(z16, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5151h;
        boolean z16 = this.f5154n;
        return (drawable == drawable2 && !z16) || (drawable == this.f5152i && this.f5155o) || ((drawable == this.f5153m && z16) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i16) {
        if (i16 != 0) {
            return super.startActionModeForChild(view, callback, i16);
        }
        return null;
    }
}

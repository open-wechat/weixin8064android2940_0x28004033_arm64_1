package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public final int A;
    public final int B;
    public final Paint C;
    public final Rect D;
    public int E;
    public boolean F;
    public boolean G;
    public final int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public float f8084J;
    public float K;
    public final int L;

    /* renamed from: w, reason: collision with root package name */
    public int f8085w;

    /* renamed from: x, reason: collision with root package name */
    public final int f8086x;

    /* renamed from: y, reason: collision with root package name */
    public final int f8087y;

    /* renamed from: z, reason: collision with root package name */
    public final int f8088z;

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.C = paint;
        this.D = new Rect();
        this.E = 255;
        this.F = false;
        this.G = false;
        int i16 = this.f8104t;
        this.f8085w = i16;
        paint.setColor(i16);
        float f16 = context.getResources().getDisplayMetrics().density;
        this.f8086x = (int) ((3.0f * f16) + 0.5f);
        this.f8087y = (int) ((6.0f * f16) + 0.5f);
        this.f8088z = (int) (64.0f * f16);
        this.B = (int) ((16.0f * f16) + 0.5f);
        this.H = (int) ((1.0f * f16) + 0.5f);
        this.A = (int) ((f16 * 32.0f) + 0.5f);
        this.L = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f8092e.setFocusable(true);
        this.f8092e.setOnClickListener(new b(this));
        this.f8094g.setFocusable(true);
        this.f8094g.setOnClickListener(new c(this));
        if (getBackground() == null) {
            this.F = true;
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void c(int i16, float f16, boolean z16) {
        int height = getHeight();
        TextView textView = this.f8093f;
        int left = textView.getLeft();
        int i17 = this.B;
        int right = textView.getRight() + i17;
        int i18 = height - this.f8086x;
        Rect rect = this.D;
        rect.set(left - i17, i18, right, height);
        super.c(i16, f16, z16);
        this.E = (int) (Math.abs(f16 - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i17, i18, textView.getRight() + i17, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.F;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.A);
    }

    public int getTabIndicatorColor() {
        return this.f8085w;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.f8093f;
        int left = textView.getLeft();
        int i16 = this.B;
        int i17 = left - i16;
        int right = textView.getRight() + i16;
        int i18 = height - this.f8086x;
        Paint paint = this.C;
        paint.setColor((this.E << 24) | (this.f8085w & 16777215));
        float f16 = right;
        float f17 = height;
        canvas.drawRect(i17, i18, f16, f17, paint);
        if (this.F) {
            paint.setColor((this.f8085w & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.H, getWidth() - getPaddingRight(), f17, paint);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction();
        if (action != 0 && this.I) {
            return false;
        }
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        if (action == 0) {
            this.f8084J = x16;
            this.K = y16;
            this.I = false;
        } else if (action == 1) {
            int left = this.f8093f.getLeft();
            int i16 = this.B;
            if (x16 < left - i16) {
                ViewPager viewPager = this.f8091d;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
            } else if (x16 > r5.getRight() + i16) {
                ViewPager viewPager2 = this.f8091d;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x16 - this.f8084J);
            int i17 = this.L;
            if (fAbs > i17 || Math.abs(y16 - this.K) > i17) {
                this.I = true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        super.setBackgroundColor(i16);
        if (this.G) {
            return;
        }
        this.F = (i16 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.G) {
            return;
        }
        this.F = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        if (this.G) {
            return;
        }
        this.F = i16 == 0;
    }

    public void setDrawFullUnderline(boolean z16) {
        this.F = z16;
        this.G = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        int i26 = this.f8087y;
        if (i19 < i26) {
            i19 = i26;
        }
        super.setPadding(i16, i17, i18, i19);
    }

    public void setTabIndicatorColor(int i16) {
        this.f8085w = i16;
        this.C.setColor(i16);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i16) {
        Context context = getContext();
        Object obj = u3.j.f369215a;
        setTabIndicatorColor(u3.f.a(context, i16));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i16) {
        int i17 = this.f8088z;
        if (i16 < i17) {
            i16 = i17;
        }
        super.setTextSpacing(i16);
    }
}

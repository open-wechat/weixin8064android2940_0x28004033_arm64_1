package androidx.slidingpanelayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.customview.widget.k;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;

/* loaded from: classes12.dex */
public class c extends k {

    /* renamed from: a */
    public final /* synthetic */ SlidingPaneLayout f8034a;

    public c(SlidingPaneLayout slidingPaneLayout) {
        this.f8034a = slidingPaneLayout;
    }

    @Override // androidx.customview.widget.k
    public int a(View view, int i16, int i17) {
        SlidingPaneLayout slidingPaneLayout = this.f8034a;
        SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) slidingPaneLayout.f8011m.getLayoutParams();
        if (slidingPaneLayout.c()) {
            int width = slidingPaneLayout.getWidth() - ((slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + slidingPaneLayout.f8011m.getWidth());
            return Math.max(Math.min(i16, width), width - slidingPaneLayout.f8014p);
        }
        int paddingLeft = slidingPaneLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        return Math.min(Math.max(i16, paddingLeft), slidingPaneLayout.f8014p + paddingLeft);
    }

    @Override // androidx.customview.widget.k
    public int b(View view, int i16, int i17) {
        return view.getTop();
    }

    @Override // androidx.customview.widget.k
    public int c(View view) {
        return this.f8034a.f8014p;
    }

    @Override // androidx.customview.widget.k
    public void e(int i16, int i17) {
        SlidingPaneLayout slidingPaneLayout = this.f8034a;
        slidingPaneLayout.f8019u.c(slidingPaneLayout.f8011m, i17);
    }

    @Override // androidx.customview.widget.k
    public void g(View view, int i16) {
        this.f8034a.e();
    }

    @Override // androidx.customview.widget.k
    public void h(int i16) {
        SlidingPaneLayout slidingPaneLayout = this.f8034a;
        if (slidingPaneLayout.f8019u.f6795a == 0) {
            if (slidingPaneLayout.f8012n != 0.0f) {
                View view = slidingPaneLayout.f8011m;
                slidingPaneLayout.sendAccessibilityEvent(32);
                slidingPaneLayout.f8020v = true;
            } else {
                slidingPaneLayout.g(slidingPaneLayout.f8011m);
                View view2 = slidingPaneLayout.f8011m;
                slidingPaneLayout.sendAccessibilityEvent(32);
                slidingPaneLayout.f8020v = false;
            }
        }
    }

    @Override // androidx.customview.widget.k
    public void i(View view, int i16, int i17, int i18, int i19) {
        SlidingPaneLayout slidingPaneLayout = this.f8034a;
        if (slidingPaneLayout.f8011m == null) {
            slidingPaneLayout.f8012n = 0.0f;
        } else {
            boolean zC = slidingPaneLayout.c();
            SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) slidingPaneLayout.f8011m.getLayoutParams();
            int width = slidingPaneLayout.f8011m.getWidth();
            if (zC) {
                i16 = (slidingPaneLayout.getWidth() - i16) - width;
            }
            float paddingRight = (i16 - ((zC ? slidingPaneLayout.getPaddingRight() : slidingPaneLayout.getPaddingLeft()) + (zC ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / slidingPaneLayout.f8014p;
            slidingPaneLayout.f8012n = paddingRight;
            if (slidingPaneLayout.f8016r != 0) {
                slidingPaneLayout.d(paddingRight);
            }
            if (layoutParams.f8027c) {
                slidingPaneLayout.a(slidingPaneLayout.f8011m, slidingPaneLayout.f8012n, slidingPaneLayout.f8005d);
            }
        }
        slidingPaneLayout.invalidate();
    }

    @Override // androidx.customview.widget.k
    public void j(View view, float f16, float f17) {
        int paddingLeft;
        SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) view.getLayoutParams();
        SlidingPaneLayout slidingPaneLayout = this.f8034a;
        if (slidingPaneLayout.c()) {
            int paddingRight = slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (f16 < 0.0f || (f16 == 0.0f && slidingPaneLayout.f8012n > 0.5f)) {
                paddingRight += slidingPaneLayout.f8014p;
            }
            paddingLeft = (slidingPaneLayout.getWidth() - paddingRight) - slidingPaneLayout.f8011m.getWidth();
        } else {
            paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + slidingPaneLayout.getPaddingLeft();
            if (f16 > 0.0f || (f16 == 0.0f && slidingPaneLayout.f8012n > 0.5f)) {
                paddingLeft += slidingPaneLayout.f8014p;
            }
        }
        slidingPaneLayout.f8019u.s(paddingLeft, view.getTop());
        slidingPaneLayout.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View view, int i16) {
        if (this.f8034a.f8015q) {
            return false;
        }
        return ((SlidingPaneLayout.LayoutParams) view.getLayoutParams()).f8026b;
    }
}

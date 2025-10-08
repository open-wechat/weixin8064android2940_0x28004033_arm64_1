package le1;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class f extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Rect f297953d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f297954e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f297955f;

    public f(Context context) {
        super(context);
        this.f297953d = new Rect();
        this.f297954e = new int[2];
        this.f297955f = false;
        setWillNotDraw(true);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) super.generateLayoutParams(layoutParams);
        if (-1 == layoutParams2.gravity) {
            layoutParams2.gravity = 17;
        }
        return layoutParams2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f297955f = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f297955f = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.b(this)) {
            Rect rect = this.f297953d;
            getWindowVisibleDisplayFrame(rect);
            int[] iArr = this.f297954e;
            getLocationInWindow(iArr);
            if (m2.g() <= 1) {
                ym5.a.c(iArr, "{}");
            }
            for (int i26 = 0; i26 < getChildCount(); i26++) {
                View childAt = getChildAt(i26);
                int top = ((iArr[1] + childAt.getTop()) + childAt.getHeight()) - rect.bottom;
                if (top > 0) {
                    int iMax = Math.max(0, childAt.getTop() - top);
                    childAt.layout(childAt.getLeft(), iMax, childAt.getRight(), childAt.getHeight() + iMax);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        bringToFront();
        bringChildToFront(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (getChildCount() == 0) {
            setVisibility(8);
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).removeView(this);
            }
        }
    }
}

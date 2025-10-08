package com.tencent.mm.plugin.finder.live.bubble;

import ah0.v;
import ah0.z;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.transition.AutoTransition;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import g62.h;
import g62.l;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import n5.g1;
import np2.b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/bubble/LinearBubbleAnimateContainer;", "Landroid/widget/LinearLayout;", "Lkotlinx/coroutines/x0;", "getScope", "", "getDelayTime", "", "isNeedAnimate", "Loh5/f0;", "setIsNeedAnimateShow", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class LinearBubbleAnimateContainer extends LinearLayout {

    /* renamed from: d */
    public final LinkedList f105675d;

    /* renamed from: e */
    public final LinkedList f105676e;

    /* renamed from: f */
    public x0 f105677f;

    /* renamed from: g */
    public q2 f105678g;

    /* renamed from: h */
    public boolean f105679h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinearBubbleAnimateContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final void c(LinearBubbleAnimateContainer linearBubbleAnimateContainer) {
        StringBuilder sb6 = new StringBuilder("runBubbleShow size = ");
        LinkedList linkedList = linearBubbleAnimateContainer.f105675d;
        sb6.append(linkedList.size());
        m2.j("LinearBubbleAnimateContainer", sb6.toString(), null);
        if (linkedList.size() == 0) {
            return;
        }
        v.V(new l(linearBubbleAnimateContainer));
    }

    public final long getDelayTime() {
        return this.f105675d.size() >= 1 ? 3000L : 5000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.x0 getScope() {
        /*
            r2 = this;
            kotlinx.coroutines.x0 r0 = r2.f105677f
            if (r0 == 0) goto L10
            r1 = 0
            if (r0 == 0) goto Le
            boolean r0 = kotlinx.coroutines.y0.h(r0)
            if (r0 != 0) goto Le
            r1 = 1
        Le:
            if (r1 == 0) goto L16
        L10:
            kotlinx.coroutines.x0 r0 = kotlinx.coroutines.y0.b()
            r2.f105677f = r0
        L16:
            kotlinx.coroutines.x0 r0 = r2.f105677f
            if (r0 != 0) goto L1e
            kotlinx.coroutines.x0 r0 = kotlinx.coroutines.y0.b()
        L1e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer.getScope():kotlinx.coroutines.x0");
    }

    public final void d() throws Resources.NotFoundException {
        if (getOrientation() != 0) {
            return;
        }
        int childCount = getChildCount();
        int i16 = -1;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            FrameBubbleContentLayout frameBubbleContentLayout = childAt instanceof FrameBubbleContentLayout ? (FrameBubbleContentLayout) childAt : null;
            if (frameBubbleContentLayout != null && frameBubbleContentLayout.getVisibility() == 0) {
                int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
                if (i16 == -1) {
                    dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
                    i16 = i17;
                }
                ViewGroup.LayoutParams layoutParams = frameBubbleContentLayout.getTargetLayout().getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = dimensionPixelOffset;
                }
                frameBubbleContentLayout.requestLayout();
            }
        }
    }

    public final void e(boolean z16, FrameBubbleContentLayout frameBubbleContentLayout) {
        if (getOrientation() == 0) {
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                FrameBubbleContentLayout frameBubbleContentLayout2 = childAt instanceof FrameBubbleContentLayout ? (FrameBubbleContentLayout) childAt : null;
                if (frameBubbleContentLayout2 != null && frameBubbleContentLayout2.getVisibility() == 0) {
                    ViewGroup.LayoutParams layoutParams = frameBubbleContentLayout2.getTargetLayout().getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.leftMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams2 = frameBubbleContentLayout.getTargetLayout().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.leftMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
            }
            removeView(frameBubbleContentLayout);
            addView(frameBubbleContentLayout, 0);
        } else {
            int childCount2 = getChildCount();
            for (int i17 = 0; i17 < childCount2; i17++) {
                View childAt2 = getChildAt(i17);
                if (childAt2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.leftMargin = 0;
                    }
                }
            }
            bringChildToFront(frameBubbleContentLayout);
        }
        if (z16) {
            f(frameBubbleContentLayout, 0);
        } else {
            frameBubbleContentLayout.setVisibility(0);
        }
        h hVar = frameBubbleContentLayout.sceneStateListener;
        if (hVar != null) {
            hVar.f();
        }
    }

    public final void f(FrameBubbleContentLayout frameBubbleContentLayout, int i16) {
        if (frameBubbleContentLayout.getParent() != null) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.X(FrameBubbleContentLayout.class);
            g1.a(this, autoTransition);
        } else {
            z.a(b.f313277b, "frameBubbleContentLayout_parent_null", false, null, null, false, false, null, 124, null);
        }
        frameBubbleContentLayout.setVisibility(i16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb6 = new StringBuilder("onDetachedFromWindow currentJob: ");
        q2 q2Var = this.f105678g;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        m2.j("LinearBubbleAnimateContainer", sb6.toString(), null);
        q2 q2Var2 = this.f105678g;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        x0 x0Var = this.f105677f;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        this.f105677f = null;
    }

    public final void setIsNeedAnimateShow(boolean z16) {
        this.f105679h = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearBubbleAnimateContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105675d = new LinkedList();
        this.f105676e = new LinkedList();
        this.f105679h = true;
    }
}

package com.tencent.mm.ui.vas.launcher;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import g4.o1;
import g4.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o4.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B%\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0001\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/ui/vas/launcher/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/animation/LayoutTransition;", "transition", "Loh5/f0;", "setLayoutTransition", "Landroid/view/View$OnApplyWindowInsetsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnApplyWindowInsetsListener", "", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class FragmentContainerView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final List f197760d;

    /* renamed from: e, reason: collision with root package name */
    public final List f197761e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f197762f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f197763g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void a(View view) {
        if (((ArrayList) this.f197761e).contains(view)) {
            ((ArrayList) this.f197760d).add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int i16, ViewGroup.LayoutParams layoutParams) {
        o.g(child, "child");
        super.addView(child, i16, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        v2 v2VarI;
        o.g(insets, "insets");
        v2 v2VarH = v2.h(insets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f197762f;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            o.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
            v2VarI = v2.h(windowInsetsOnApplyWindowInsets, null);
        } else {
            v2VarI = o1.i(this, v2VarH);
        }
        o.d(v2VarI);
        if (!v2VarI.f235962a.n()) {
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                o1.b(getChildAt(i16), v2VarI);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.f197763g) {
            Iterator it = this.f197760d.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View child, long j16) {
        o.g(canvas, "canvas");
        o.g(child, "child");
        if (this.f197763g) {
            List list = this.f197760d;
            if ((!list.isEmpty()) && ((ArrayList) list).contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j16);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        o.g(view, "view");
        ((ArrayList) this.f197761e).remove(view);
        if (((ArrayList) this.f197760d).remove(view)) {
            this.f197763g = true;
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets insets) {
        o.g(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                o.d(childAt);
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        o.g(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i16) {
        View childAt = getChildAt(i16);
        o.d(childAt);
        a(childAt);
        super.removeViewAt(i16);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        o.g(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i16, int i17) {
        int i18 = i16 + i17;
        for (int i19 = i16; i19 < i18; i19++) {
            View childAt = getChildAt(i19);
            o.d(childAt);
            a(childAt);
        }
        super.removeViews(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i16, int i17) {
        int i18 = i16 + i17;
        for (int i19 = i16; i19 < i18; i19++) {
            View childAt = getChildAt(i19);
            o.d(childAt);
            a(childAt);
        }
        super.removeViewsInLayout(i16, i17);
    }

    public final void setDrawDisappearingViewsLast(boolean z16) {
        this.f197763g = z16;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        o.g(listener, "listener");
        this.f197762f = listener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        o.g(view, "view");
        if (view.getParent() == this) {
            ((ArrayList) this.f197761e).add(view);
        }
        super.startViewTransition(view);
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i16) {
        String str;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f197760d = new ArrayList();
        this.f197761e = new ArrayList();
        this.f197763g = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f316450b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }
}

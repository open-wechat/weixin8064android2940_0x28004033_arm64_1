package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes12.dex */
public final class p1 extends ViewGroup {

    /* renamed from: d */
    public final HashMap f6368d;

    /* renamed from: e */
    public final HashMap f6369e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        setClipChildren(false);
        this.f6368d = new HashMap();
        this.f6369e = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<k3.o, q2.w> getHolderToLayoutNode() {
        return this.f6368d;
    }

    public final HashMap<q2.w, k3.o> getLayoutNodeToHolder() {
        return this.f6369e;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View child, View target) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Set<k3.o> setKeySet = this.f6368d.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "holderToLayoutNode.keys");
        for (k3.o oVar : setKeySet) {
            oVar.layout(oVar.getLeft(), oVar.getTop(), oVar.getRight(), oVar.getBottom());
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        if (!(View.MeasureSpec.getMode(i16) == 1073741824)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(View.MeasureSpec.getMode(i17) == 1073741824)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i16), View.MeasureSpec.getSize(i17));
        Set<k3.o> setKeySet = this.f6368d.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "holderToLayoutNode.keys");
        for (k3.o oVar : setKeySet) {
            int i19 = oVar.f285908v;
            if (i19 != Integer.MIN_VALUE && (i18 = oVar.f285909w) != Integer.MIN_VALUE) {
                oVar.measure(i19, i18);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            q2.w wVar = (q2.w) this.f6368d.get(childAt);
            if (childAt.isLayoutRequested() && wVar != null) {
                q2.d0 d0Var = q2.w.f332477p0;
                wVar.I(false);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}

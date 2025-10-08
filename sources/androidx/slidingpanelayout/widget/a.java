package androidx.slidingpanelayout.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import g4.o1;
import g4.x0;
import h4.l;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class a extends g4.c {

    /* renamed from: e */
    public final Rect f8030e = new Rect();

    /* renamed from: f */
    public final /* synthetic */ SlidingPaneLayout f8031f;

    public a(SlidingPaneLayout slidingPaneLayout) {
        this.f8031f = slidingPaneLayout;
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(lVar.f258879a);
        l lVar2 = new l(accessibilityNodeInfoObtain);
        super.onInitializeAccessibilityNodeInfo(view, lVar2);
        Rect rect = this.f8030e;
        lVar2.f(rect);
        lVar.k(rect);
        accessibilityNodeInfoObtain.getBoundsInScreen(rect);
        lVar.l(rect);
        boolean zIsVisibleToUser = accessibilityNodeInfoObtain.isVisibleToUser();
        AccessibilityNodeInfo accessibilityNodeInfo = lVar.f258879a;
        accessibilityNodeInfo.setVisibleToUser(zIsVisibleToUser);
        accessibilityNodeInfo.setPackageName(accessibilityNodeInfoObtain.getPackageName());
        lVar.n(accessibilityNodeInfoObtain.getClassName());
        lVar.p(accessibilityNodeInfoObtain.getContentDescription());
        lVar.q(accessibilityNodeInfoObtain.isEnabled());
        accessibilityNodeInfo.setClickable(accessibilityNodeInfoObtain.isClickable());
        lVar.r(accessibilityNodeInfoObtain.isFocusable());
        accessibilityNodeInfo.setFocused(accessibilityNodeInfoObtain.isFocused());
        lVar.i(accessibilityNodeInfoObtain.isAccessibilityFocused());
        accessibilityNodeInfo.setSelected(accessibilityNodeInfoObtain.isSelected());
        accessibilityNodeInfo.setLongClickable(accessibilityNodeInfoObtain.isLongClickable());
        lVar.a(accessibilityNodeInfoObtain.getActions());
        accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities());
        lVar.n(SlidingPaneLayout.class.getName());
        lVar.f258881c = -1;
        accessibilityNodeInfo.setSource(view);
        WeakHashMap weakHashMap = o1.f235921a;
        Object objF = x0.f(view);
        if (objF instanceof View) {
            lVar.f258880b = -1;
            accessibilityNodeInfo.setParent((View) objF);
        }
        SlidingPaneLayout slidingPaneLayout = this.f8031f;
        int childCount = slidingPaneLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = slidingPaneLayout.getChildAt(i16);
            if (!slidingPaneLayout.b(childAt) && childAt.getVisibility() == 0) {
                x0.s(childAt, 1);
                accessibilityNodeInfo.addChild(childAt);
            }
        }
    }

    @Override // g4.c
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (this.f8031f.b(view)) {
            return false;
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }
}

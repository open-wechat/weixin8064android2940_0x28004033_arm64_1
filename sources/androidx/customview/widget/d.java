package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import g4.o1;
import g4.x0;
import h4.p;
import h4.r;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class d extends g4.c {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final e NODE_ADAPTER = new a();
    private static final f SPARSE_VALUES_ADAPTER = new b();
    private final View mHost;
    private final AccessibilityManager mManager;
    private c mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;

    public d(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = o1.f235921a;
        if (x0.c(view) == 0) {
            x0.s(view, 1);
        }
    }

    public final AccessibilityEvent a(int i16, int i17) {
        if (i16 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i17);
            this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i17);
        h4.l lVarObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i16);
        accessibilityEventObtain2.getText().add(lVarObtainAccessibilityNodeInfo.h());
        AccessibilityNodeInfo accessibilityNodeInfo = lVarObtainAccessibilityNodeInfo.f258879a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        onPopulateEventForVirtualView(i16, accessibilityEventObtain2);
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        r.a(accessibilityEventObtain2, this.mHost, i16);
        accessibilityEventObtain2.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final h4.l b(int i16) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        h4.l lVar = new h4.l(accessibilityNodeInfoObtain);
        lVar.q(true);
        lVar.r(true);
        lVar.n(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        lVar.k(rect);
        lVar.l(rect);
        View view = this.mHost;
        lVar.f258880b = -1;
        accessibilityNodeInfoObtain.setParent(view);
        onPopulateNodeForVirtualView(i16, lVar);
        if (lVar.h() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        lVar.f(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(this.mHost.getContext().getPackageName());
        View view2 = this.mHost;
        lVar.f258881c = i16;
        accessibilityNodeInfoObtain.setSource(view2, i16);
        boolean z16 = false;
        if (this.mAccessibilityFocusedVirtualViewId == i16) {
            lVar.i(true);
            lVar.a(128);
        } else {
            lVar.i(false);
            lVar.a(64);
        }
        boolean z17 = this.mKeyboardFocusedVirtualViewId == i16;
        if (z17) {
            lVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            lVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z17);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        accessibilityNodeInfoObtain.getBoundsInScreen(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            lVar.f(this.mTempScreenRect);
            if (lVar.f258880b != -1) {
                h4.l lVar2 = new h4.l(AccessibilityNodeInfo.obtain());
                for (int i17 = lVar.f258880b; i17 != -1; i17 = lVar2.f258880b) {
                    View view3 = this.mHost;
                    lVar2.f258880b = -1;
                    lVar2.f258879a.setParent(view3, -1);
                    lVar2.k(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i17, lVar2);
                    lVar2.f(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                lVar.l(this.mTempScreenRect);
                Rect rect4 = this.mTempScreenRect;
                if (rect4 != null && !rect4.isEmpty() && this.mHost.getWindowVisibility() == 0) {
                    Object parent = this.mHost.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view4 = (View) parent;
                            if (view4.getAlpha() <= 0.0f || view4.getVisibility() != 0) {
                                break;
                            }
                            parent = view4.getParent();
                        } else if (parent != null) {
                            z16 = true;
                        }
                    }
                }
                if (z16) {
                    lVar.f258879a.setVisibleToUser(true);
                }
            }
        }
        return lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x013c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(int r20, android.graphics.Rect r21) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.d.c(int, android.graphics.Rect):boolean");
    }

    public final boolean clearKeyboardFocusForVirtualView(int i16) {
        if (this.mKeyboardFocusedVirtualViewId != i16) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i16, false);
        sendEventForVirtualView(i16, 8);
        return true;
    }

    public final void d(int i16) {
        int i17 = this.mHoveredVirtualViewId;
        if (i17 == i16) {
            return;
        }
        this.mHoveredVirtualViewId = i16;
        sendEventForVirtualView(i16, 128);
        sendEventForVirtualView(i17, 256);
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            d(virtualViewAt);
            return virtualViewAt != Integer.MIN_VALUE;
        }
        if (action != 10 || this.mHoveredVirtualViewId == Integer.MIN_VALUE) {
            return false;
        }
        d(Integer.MIN_VALUE);
        return true;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i16 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return c(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return c(1, null);
            }
            return false;
        }
        int i17 = 66;
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    if (keyCode == 19) {
                        i17 = 33;
                    } else if (keyCode == 21) {
                        i17 = 17;
                    } else if (keyCode != 22) {
                        i17 = 130;
                    }
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z16 = false;
                    while (i16 < repeatCount && c(i17, null)) {
                        i16++;
                        z16 = true;
                    }
                    return z16;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        int i18 = this.mKeyboardFocusedVirtualViewId;
        if (i18 != Integer.MIN_VALUE) {
            onPerformActionForVirtualView(i18, 16, null);
        }
        return true;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // g4.c
    public p getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new c(this);
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f16, float f17);

    public abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i16) {
        invalidateVirtualView(i16, 0);
    }

    public h4.l obtainAccessibilityNodeInfo(int i16) {
        if (i16 != -1) {
            return b(i16);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.mHost);
        h4.l lVar = new h4.l(accessibilityNodeInfoObtain);
        View view = this.mHost;
        WeakHashMap weakHashMap = o1.f235921a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            lVar.f258879a.addChild(this.mHost, ((Integer) arrayList.get(i17)).intValue());
        }
        return lVar;
    }

    public final void onFocusChanged(boolean z16, int i16, Rect rect) {
        int i17 = this.mKeyboardFocusedVirtualViewId;
        if (i17 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i17);
        }
        if (z16) {
            c(i16, rect);
        }
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        onPopulateNodeForHost(lVar);
    }

    public abstract boolean onPerformActionForVirtualView(int i16, int i17, Bundle bundle);

    public void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateEventForVirtualView(int i16, AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateNodeForHost(h4.l lVar) {
    }

    public abstract void onPopulateNodeForVirtualView(int i16, h4.l lVar);

    public void onVirtualViewKeyboardFocusChanged(int i16, boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean performAction(int r6, int r7, android.os.Bundle r8) {
        /*
            r5 = this;
            r0 = -1
            if (r6 == r0) goto L66
            r0 = 1
            if (r7 == r0) goto L61
            r1 = 2
            if (r7 == r1) goto L5c
            r1 = 64
            r2 = 65536(0x10000, float:9.1835E-41)
            r3 = 0
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == r1) goto L2d
            r1 = 128(0x80, float:1.8E-43)
            if (r7 == r1) goto L1b
            boolean r6 = r5.onPerformActionForVirtualView(r6, r7, r8)
            goto L65
        L1b:
            int r7 = r5.mAccessibilityFocusedVirtualViewId
            if (r7 != r6) goto L2a
            r5.mAccessibilityFocusedVirtualViewId = r4
            android.view.View r7 = r5.mHost
            r7.invalidate()
            r5.sendEventForVirtualView(r6, r2)
            goto L2b
        L2a:
            r0 = r3
        L2b:
            r6 = r0
            goto L65
        L2d:
            android.view.accessibility.AccessibilityManager r7 = r5.mManager
            boolean r7 = r7.isEnabled()
            if (r7 == 0) goto L2a
            android.view.accessibility.AccessibilityManager r7 = r5.mManager
            boolean r7 = r7.isTouchExplorationEnabled()
            if (r7 != 0) goto L3e
            goto L2a
        L3e:
            int r7 = r5.mAccessibilityFocusedVirtualViewId
            if (r7 == r6) goto L2a
            if (r7 == r4) goto L4e
            r5.mAccessibilityFocusedVirtualViewId = r4
            android.view.View r8 = r5.mHost
            r8.invalidate()
            r5.sendEventForVirtualView(r7, r2)
        L4e:
            r5.mAccessibilityFocusedVirtualViewId = r6
            android.view.View r7 = r5.mHost
            r7.invalidate()
            r7 = 32768(0x8000, float:4.5918E-41)
            r5.sendEventForVirtualView(r6, r7)
            goto L2b
        L5c:
            boolean r6 = r5.clearKeyboardFocusForVirtualView(r6)
            goto L65
        L61:
            boolean r6 = r5.requestKeyboardFocusForVirtualView(r6)
        L65:
            return r6
        L66:
            android.view.View r6 = r5.mHost
            java.util.WeakHashMap r0 = g4.o1.f235921a
            boolean r6 = g4.x0.j(r6, r7, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.d.performAction(int, int, android.os.Bundle):boolean");
    }

    public final boolean requestKeyboardFocusForVirtualView(int i16) {
        int i17;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i17 = this.mKeyboardFocusedVirtualViewId) == i16) {
            return false;
        }
        if (i17 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i17);
        }
        this.mKeyboardFocusedVirtualViewId = i16;
        onVirtualViewKeyboardFocusChanged(i16, true);
        sendEventForVirtualView(i16, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i16, int i17) {
        ViewParent parent;
        if (i16 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, a(i16, i17));
    }

    public final void invalidateVirtualView(int i16, int i17) {
        ViewParent parent;
        if (i16 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventA = a(i16, 2048);
        h4.b.b(accessibilityEventA, i17);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventA);
    }
}

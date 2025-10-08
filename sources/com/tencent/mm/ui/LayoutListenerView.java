package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;

/* loaded from: classes12.dex */
public class LayoutListenerView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f185291d;

    /* renamed from: e, reason: collision with root package name */
    public x8 f185292e;

    public LayoutListenerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185291d = new byte[0];
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        synchronized (this.f185291d) {
            this.f185292e = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        synchronized (this.f185291d) {
        }
        super.onLayout(z16, i16, i17, i18, i19);
        synchronized (this.f185291d) {
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        synchronized (this.f185291d) {
            x8 x8Var = this.f185292e;
            if (x8Var != null) {
                sa saVar = (sa) x8Var;
                y9 y9Var = saVar.f196590b;
                if (!((y9Var.x().getWindow().getAttributes().flags & 1024) != 0) && i16 != 0 && i17 != 0 && i18 != 0 && i19 != 0 && i16 == i18) {
                    int i26 = saVar.f196589a;
                    if (i17 > i19 && i17 - i19 > i26) {
                        y9Var.f199244k0 = 2;
                        y9Var.j0();
                    } else if (i19 > i17 && i19 - i17 > i26) {
                        y9Var.f199244k0 = 1;
                        y9Var.j0();
                    }
                }
            }
        }
    }

    public void setOnLayoutListener(v8 v8Var) {
        synchronized (this.f185291d) {
        }
    }

    public void setOnPreLayoutListener(w8 w8Var) {
        synchronized (this.f185291d) {
        }
    }

    public void setOnResizedListener(x8 x8Var) {
        synchronized (this.f185291d) {
            this.f185292e = x8Var;
        }
    }

    public LayoutListenerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185291d = new byte[0];
    }
}

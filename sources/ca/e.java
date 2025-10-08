package ca;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import g4.b1;
import g4.d1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class e extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final AccessibilityManager f21106d;

    /* renamed from: e, reason: collision with root package name */
    public final h4.d f21107e;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296769s);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            WeakHashMap weakHashMap = o1.f235921a;
            d1.s(this, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.f21106d = accessibilityManager;
        d dVar = new d(this);
        this.f21107e = dVar;
        h4.c.a(accessibilityManager, dVar);
        setClickableOrFocusableBasedOnAccessibility(accessibilityManager.isTouchExplorationEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClickableOrFocusableBasedOnAccessibility(boolean z16) {
        setClickable(!z16);
        setFocusable(z16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = o1.f235921a;
        b1.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h4.c.b(this.f21106d, this.f21107e);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    public void setOnAttachStateChangeListener(b bVar) {
    }

    public void setOnLayoutChangeListener(c cVar) {
    }
}

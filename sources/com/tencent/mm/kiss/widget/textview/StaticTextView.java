package com.tencent.mm.kiss.widget.textview;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.Layout;
import android.text.Selection;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import xg0.a;
import xg0.g;
import xg0.h;

/* loaded from: classes4.dex */
public class StaticTextView extends View implements a {

    /* renamed from: d */
    public final h f64482d;

    public StaticTextView(Context context) {
        super(context);
        this.f64482d = new h(this, b());
        a();
    }

    public final void a() {
        h hVar = this.f64482d;
        hVar.f423361c = "";
        hVar.f423370l.setWillNotDraw(false);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public yg0.a b() {
        return new yg0.a();
    }

    public void c() {
    }

    public void d() {
    }

    public void e(float f16, float f17) {
        h hVar = this.f64482d;
        yg0.a aVar = hVar.f423360b;
        if (aVar.f436576i == f16 && aVar.f436577j == f17) {
            return;
        }
        aVar.f436576i = f16;
        aVar.f436577j = f17;
        hVar.f423363e = true;
        View view = hVar.f423370l;
        view.requestLayout();
        view.invalidate();
    }

    public void f(CharSequence charSequence, boolean z16) {
        this.f64482d.i(charSequence, z16);
        setContentDescription(charSequence);
        setImportantForAccessibility(1);
    }

    public yg0.a getConfig() {
        h hVar = this.f64482d;
        if (hVar == null) {
            return null;
        }
        return hVar.f423360b;
    }

    @Override // xg0.a
    public int getHorizontalDrawOffset() {
        h hVar = this.f64482d;
        if (hVar == null) {
            return 0;
        }
        return hVar.f423364f;
    }

    public g getLayoutWrapper() {
        h hVar = this.f64482d;
        if (hVar == null) {
            return null;
        }
        return hVar.f423359a;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f64482d.f423362d;
        if (staticLayout == null) {
            return 0;
        }
        return staticLayout.getLineCount();
    }

    public int getLineHeight() {
        return this.f64482d.a();
    }

    public float getLineSpacingExtra() {
        return this.f64482d.f423360b.f436576i;
    }

    public float getLineSpacingMultiplier() {
        return this.f64482d.f423360b.f436577j;
    }

    public int getMaxLines() {
        yg0.a aVar = this.f64482d.f423360b;
        if (aVar != null) {
            return aVar.f436568a;
        }
        return -1;
    }

    public int getOrientation() {
        int i16 = getResources().getConfiguration().orientation;
        m2.j("MicroMsg.StaticTextView", "test test getOrientation " + i16, null);
        return i16;
    }

    public int getSelectionEnd() {
        CharSequence charSequence = this.f64482d.f423361c;
        if (charSequence == null) {
            return -1;
        }
        return Selection.getSelectionEnd(charSequence);
    }

    public int getSelectionStart() {
        CharSequence charSequence = this.f64482d.f423361c;
        if (charSequence == null) {
            return -1;
        }
        return Selection.getSelectionStart(charSequence);
    }

    public CharSequence getText() {
        return this.f64482d.f423361c;
    }

    public int getTextColor() {
        h hVar = this.f64482d;
        g gVar = hVar.f423359a;
        if (gVar != null) {
            return gVar.f423353f.getColor();
        }
        yg0.a aVar = hVar.f423360b;
        if (aVar != null) {
            return aVar.f436580m;
        }
        return 0;
    }

    public float getTextSize() {
        h hVar = this.f64482d;
        g gVar = hVar.f423359a;
        if (gVar != null) {
            return gVar.f423353f.getTextSize();
        }
        yg0.a aVar = hVar.f423360b;
        if (aVar != null) {
            return aVar.f436579l;
        }
        return 0.0f;
    }

    public Layout getTvLayout() {
        return this.f64482d.f423362d;
    }

    @Override // xg0.a
    public int getVerticalDrawOffset() {
        h hVar = this.f64482d;
        if (hVar == null) {
            return 0;
        }
        return hVar.f423365g;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        h hVar = this.f64482d;
        if (hVar != null) {
            hVar.b(canvas);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        c();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 8192) {
            accessibilityEvent.setFromIndex(Selection.getSelectionStart(getText()));
            accessibilityEvent.setToIndex(Selection.getSelectionEnd(getText()));
            if (x8.J0(getText())) {
                return;
            }
            accessibilityEvent.setItemCount(getText().length());
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!x8.J0(getText())) {
            accessibilityNodeInfo.addAction(256);
            accessibilityNodeInfo.addAction(512);
            accessibilityNodeInfo.setMovementGranularities(31);
            if (eo.h.c(18)) {
                accessibilityNodeInfo.addAction(131072);
            }
        }
        if (isFocused() && eo.h.c(18)) {
            accessibilityNodeInfo.addAction(16384);
            accessibilityNodeInfo.addAction(32768);
            accessibilityNodeInfo.addAction(65536);
        }
        if (eo.h.c(19)) {
            yg0.a aVar = this.f64482d.f423360b;
            if ((aVar != null ? aVar.f436568a : -1) > 1) {
                accessibilityNodeInfo.setMultiLine(true);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        h hVar = this.f64482d;
        if (hVar == null) {
            super.onMeasure(i16, i17);
            return;
        }
        Point pointC = hVar.c(i16, i17);
        if (pointC != null) {
            setMeasuredDimension(pointC.x, pointC.y);
        } else {
            super.onMeasure(i16, i17);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (x8.J0(getText())) {
            return;
        }
        accessibilityEvent.getText().add(getText());
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        d();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getTvLayout() == null) {
            return false;
        }
        boolean zD = this.f64482d.d(motionEvent);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zD) {
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public boolean performClick() {
        h hVar = this.f64482d;
        if (hVar == null) {
            return false;
        }
        if (!hVar.f423369k && hVar.f423367i) {
            return super.performClick();
        }
        return false;
    }

    @Override // android.view.View
    public void setClickable(boolean z16) {
        super.setClickable(z16);
        h hVar = this.f64482d;
        if (hVar != null) {
            hVar.f423367i = z16;
        }
    }

    public void setConfig(yg0.a aVar) {
        this.f64482d.f423360b = aVar;
    }

    public void setGravity(int i16) {
        h hVar = this.f64482d;
        yg0.a aVar = hVar.f423360b;
        if (aVar == null || i16 == aVar.f436574g) {
            return;
        }
        aVar.f436574g = i16;
        hVar.f423363e = true;
    }

    public void setHandleClickableSpan(boolean z16) {
        this.f64482d.f423368j = z16;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        h hVar = this.f64482d;
        if (hVar != null) {
            hVar.f();
        }
        super.setLayoutParams(layoutParams);
    }

    public void setLines(int i16) {
        this.f64482d.g(i16);
    }

    public void setMaxLines(int i16) {
        h hVar = this.f64482d;
        yg0.a aVar = hVar.f423360b;
        if (aVar == null || i16 == aVar.f436568a) {
            return;
        }
        aVar.f436568a = i16;
        hVar.f423363e = true;
        hVar.f();
        View view = hVar.f423370l;
        view.requestLayout();
        view.invalidate();
    }

    public void setMinLines(int i16) {
        h hVar = this.f64482d;
        yg0.a aVar = hVar.f423360b;
        if (aVar.f436569b != i16) {
            aVar.f436569b = i16;
            hVar.f();
            View view = hVar.f423370l;
            view.requestLayout();
            view.invalidate();
        }
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        h hVar = this.f64482d;
        if (hVar != null) {
            hVar.f();
        }
        super.setPadding(i16, i17, i18, i19);
    }

    public void setSingleLine(boolean z16) {
        this.f64482d.h(z16);
    }

    public void setText(CharSequence charSequence) {
        f(charSequence, true);
    }

    public void setTextColor(int i16) {
        h hVar = this.f64482d;
        yg0.a aVar = hVar.f423360b;
        if (aVar == null || i16 == aVar.f436580m) {
            return;
        }
        aVar.f436580m = i16;
        hVar.f423363e = true;
    }

    public void setTextLayout(g gVar) {
        this.f64482d.j(gVar);
    }

    public void setTextSize(float f16) {
        this.f64482d.k(0, f16);
    }

    public StaticTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64482d = new h(this, b());
        a();
    }

    public StaticTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64482d = new h(this, b());
        a();
    }
}

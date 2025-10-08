package com.tencent.mm.kiss.widget.textview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.Layout;
import android.text.Selection;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.x2c.X2CTextView;
import java.lang.reflect.Field;
import xg0.a;
import xg0.g;
import xg0.h;

/* loaded from: classes4.dex */
public class SysTextView extends X2CTextView implements a {

    /* renamed from: h */
    public static boolean f64483h;

    /* renamed from: i */
    public static Field f64484i;

    /* renamed from: g */
    public final h f64485g;

    public SysTextView(Context context) throws NoSuchFieldException, SecurityException {
        super(context);
        this.f64485g = new h(this, new yg0.a());
        a();
    }

    public final void a() throws NoSuchFieldException, SecurityException {
        super.setText(" ", TextView.BufferType.SPANNABLE);
        yg0.a aVar = new yg0.a();
        h hVar = this.f64485g;
        hVar.f423360b = aVar;
        hVar.f423360b.f436580m = super.getTextColors().getDefaultColor();
        hVar.f423360b.f436573f = super.getEllipsize();
        hVar.f423360b.f436574g = super.getGravity();
        hVar.f423360b.f436579l = super.getTextSize();
        if (f64483h) {
            return;
        }
        try {
            if (f64484i == null) {
                Field declaredField = TextView.class.getDeclaredField("mSingleLine");
                f64484i = declaredField;
                declaredField.setAccessible(true);
            }
            if (f64484i.getBoolean(this)) {
                hVar.f423360b.f436568a = 1;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SysPLTextView", "initSingleLine error: %s", e16.getMessage());
            f64483h = true;
        }
    }

    @Override // android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
    }

    public void f() {
    }

    public void g() {
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        try {
            return super.getBaseline();
        } catch (Throwable th6) {
            m2.n("MicroMsg.SysPLTextView", th6, "", new Object[0]);
            return -1;
        }
    }

    public yg0.a getConfig() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return null;
        }
        return hVar.f423360b;
    }

    @Override // xg0.a
    public int getHorizontalDrawOffset() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return 0;
        }
        return hVar.f423364f;
    }

    public g getLayoutWrapper() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return null;
        }
        return hVar.f423359a;
    }

    @Override // android.widget.TextView
    public int getLineCount() {
        StaticLayout staticLayout;
        h hVar = this.f64485g;
        if (hVar == null || (staticLayout = hVar.f423362d) == null) {
            return 0;
        }
        return staticLayout.getLineCount();
    }

    @Override // android.widget.TextView
    public int getLineHeight() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return 0;
        }
        return hVar.a();
    }

    @Override // android.widget.TextView
    public int getSelectionEnd() {
        if (getF123067i() == null) {
            return -1;
        }
        return Selection.getSelectionEnd(getF123067i());
    }

    @Override // android.widget.TextView
    public int getSelectionStart() {
        if (getF123067i() == null) {
            return -1;
        }
        return Selection.getSelectionStart(getF123067i());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    /* renamed from: getText */
    public CharSequence getF123067i() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return null;
        }
        return hVar.f423361c;
    }

    public int getTextColor() {
        h hVar = this.f64485g;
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

    @Override // android.widget.TextView
    public float getTextSize() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return 0.0f;
        }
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
        return this.f64485g.f423362d;
    }

    @Override // xg0.a
    public int getVerticalDrawOffset() {
        h hVar = this.f64485g;
        if (hVar == null) {
            return 0;
        }
        return hVar.f423365g;
    }

    public void h(CharSequence charSequence, boolean z16) {
        h hVar = this.f64485g;
        if (hVar == null) {
            super.setText("");
        } else {
            hVar.i(charSequence, z16);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            h hVar = this.f64485g;
            if (hVar == null) {
                return;
            }
            hVar.b(canvas);
        } catch (Throwable th6) {
            m2.n("MicroMsg.SysPLTextView", th6, "", new Object[0]);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        f();
    }

    @Override // android.view.View
    public void onHoverChanged(boolean z16) {
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        try {
            Point pointC = this.f64485g.c(i16, i17);
            if (pointC != null) {
                setMeasuredDimension(pointC.x, pointC.y);
            } else {
                try {
                    super.onMeasure(i16, i17);
                } catch (Exception e16) {
                    m2.n("MicroMsg.SysPLTextView", e16, "onMeasure error: %s", e16.getMessage());
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.SysPLTextView", th6, "", new Object[0]);
        }
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        return true;
    }

    @Override // android.view.View
    public void onProvideStructure(ViewStructure viewStructure) {
        try {
            super.onProvideStructure(viewStructure);
        } catch (Exception e16) {
            m2.n("MicroMsg.SysPLTextView", e16, "onProvideStructure error: %s", e16.getMessage());
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        g();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getTvLayout() == null) {
            return false;
        }
        boolean zD = this.f64485g.d(motionEvent);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zD) {
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public boolean performClick() {
        h hVar = this.f64485g;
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
        h hVar = this.f64485g;
        if (hVar == null) {
            return;
        }
        hVar.f423367i = z16;
    }

    @Override // android.widget.TextView
    public void setGravity(int i16) {
        yg0.a aVar;
        h hVar = this.f64485g;
        if (hVar == null || (aVar = hVar.f423360b) == null || i16 == aVar.f436574g) {
            return;
        }
        aVar.f436574g = i16;
        hVar.f423363e = true;
    }

    public void setHandleClickableSpan(boolean z16) {
        this.f64485g.f423368j = z16;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        h hVar = this.f64485g;
        if (hVar != null) {
            hVar.f();
        }
        super.setLayoutParams(layoutParams);
    }

    @Override // android.widget.TextView
    public void setLines(int i16) {
        h hVar = this.f64485g;
        if (hVar == null) {
            return;
        }
        hVar.g(i16);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i16) {
        yg0.a aVar;
        h hVar = this.f64485g;
        if (hVar == null || (aVar = hVar.f423360b) == null || i16 == aVar.f436568a) {
            return;
        }
        aVar.f436568a = i16;
        hVar.f423363e = true;
        hVar.f();
        View view = hVar.f423370l;
        view.requestLayout();
        view.invalidate();
    }

    @Override // android.widget.TextView
    public void setMinLines(int i16) {
        h hVar = this.f64485g;
        if (hVar == null) {
            return;
        }
        yg0.a aVar = hVar.f423360b;
        if (aVar.f436569b != i16) {
            aVar.f436569b = i16;
            hVar.f();
            View view = hVar.f423370l;
            view.requestLayout();
            view.invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        h hVar = this.f64485g;
        if (hVar != null) {
            hVar.f();
        }
        super.setPadding(i16, i17, i18, i19);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z16) {
        h hVar = this.f64485g;
        if (hVar == null) {
            return;
        }
        hVar.h(z16);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        h(charSequence, false);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i16) {
        yg0.a aVar;
        h hVar = this.f64485g;
        if (hVar == null || (aVar = hVar.f423360b) == null || i16 == aVar.f436580m) {
            return;
        }
        aVar.f436580m = i16;
        hVar.f423363e = true;
    }

    public void setTextLayout(g gVar) {
        h hVar = this.f64485g;
        if (hVar == null) {
            return;
        }
        hVar.j(gVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f16) {
        setTextSize(0, f16);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i16, float f16) {
        h hVar = this.f64485g;
        if (hVar == null) {
            return;
        }
        hVar.k(i16, f16);
    }

    public SysTextView(Context context, AttributeSet attributeSet) throws NoSuchFieldException, SecurityException {
        super(context, attributeSet);
        this.f64485g = new h(this, new yg0.a());
        a();
    }

    public SysTextView(Context context, AttributeSet attributeSet, int i16) throws NoSuchFieldException, SecurityException {
        super(context, attributeSet, i16);
        this.f64485g = new h(this, new yg0.a());
        a();
    }
}

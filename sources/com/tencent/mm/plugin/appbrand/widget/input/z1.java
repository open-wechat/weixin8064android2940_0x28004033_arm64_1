package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public final class z1 extends d4 {
    public pe1.a A;
    public boolean B;
    public String C;
    public MotionEvent D;
    public boolean E;
    public final d5 F;

    /* renamed from: v, reason: collision with root package name */
    public final InputFilter f86472v;

    /* renamed from: w, reason: collision with root package name */
    public final float f86473w;

    /* renamed from: x, reason: collision with root package name */
    public float f86474x;

    /* renamed from: y, reason: collision with root package name */
    public float f86475y;

    /* renamed from: z, reason: collision with root package name */
    public float f86476z;

    public z1(Context context) {
        super(context);
        this.f86472v = new y1(this);
        this.f86474x = 0.0f;
        this.f86475y = 1.2f;
        this.f86476z = getTextSize();
        this.B = false;
        this.C = "cursor";
        this.E = false;
        this.F = new d5(this);
        super.setSingleLine(false);
        super.setLineSpacing(0.0f, 1.0f);
        setVerticalScrollbarPosition(2);
        setSpannableFactory(new v1(this));
        ((t0.n) this.f86141m).put(new w1(this), this);
        setOnLongClickListener(new x1(this));
        this.f86473w = ViewConfiguration.get(context).getScaledTouchSlop();
        setAutoHeight(false);
        setAdjustKeyboardTo("cursor");
        x(0.0f, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void c(float f16, float f17) {
        int iA;
        if (isEnabled()) {
            if (h() && (iA = k5.a(this, f16 + getScrollX(), f17 + getScrollY())) >= 0) {
                setSelection(iA);
            }
            performClick();
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        if (k() <= getHeight()) {
            return false;
        }
        return super.canScrollVertically(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.s4
    public boolean e() {
        return true;
    }

    public String getAdjustKeyboardTo() {
        return this.C;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public View getInputPanel() {
        return t3.y(this);
    }

    @Override // android.widget.TextView
    public int getLineHeight() {
        pe1.a aVar = this.A;
        return aVar != null ? aVar.f326740d : super.getLineHeight();
    }

    @Override // android.widget.TextView
    @Deprecated
    public float getLineSpacingExtra() {
        return super.getLineSpacingExtra();
    }

    @Override // android.widget.TextView
    @Deprecated
    public float getLineSpacingMultiplier() {
        return super.getLineSpacingMultiplier();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, sd1.c
    public boolean h() {
        if (!this.B) {
            k();
            getMeasuredHeight();
        }
        return (isFocusable() || this.f86146r) ? false : true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void o() {
        l5.b(this).restartInput(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0169  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 919
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.input.z1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performHapticFeedback(int i16, int i17) {
        return super.performHapticFeedback(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public Editable s(Editable editable) {
        this.f86144p.a(editable);
        if (this.A != null && !TextUtils.isEmpty(editable)) {
            editable.setSpan(this.A, 0, editable.length(), 18);
        }
        return editable;
    }

    @Override // android.view.View
    public void scrollBy(int i16, int i17) {
        super.scrollBy(i16, i17);
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
        super.scrollTo(i16, i17);
    }

    public void setAdjustKeyboardTo(String str) {
        this.C = str;
    }

    public void setAutoHeight(boolean z16) {
        this.B = z16;
        setVerticalScrollBarEnabled(!z16);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter inputFilter = this.f86472v;
        if (inputFilter != null) {
            int i16 = 0;
            if (inputFilterArr == null) {
                inputFilterArr = new InputFilter[0];
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            while (i16 < inputFilterArr.length) {
                inputFilterArr2[i16] = inputFilterArr[i16];
                i16++;
            }
            inputFilterArr2[i16] = inputFilter;
            inputFilterArr = inputFilterArr2;
        }
        super.setFilters(inputFilterArr);
    }

    @Override // android.widget.TextView
    public void setGravity(int i16) {
        super.setGravity((i16 & (-81) & (-17)) | 48);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, android.widget.TextView
    public final void setInputType(int i16) {
        super.setInputType(i16 | 131072);
    }

    public void setLineHeight(float f16) {
        if (f16 <= 0.0f) {
            return;
        }
        x(f16, true);
    }

    public void setLineSpace(float f16) {
        setLineSpacing(f16, this.f86475y);
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f16, float f17) {
        this.f86474x = f16;
        this.f86475y = f17;
        x(0.0f, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, android.widget.TextView
    public void setSingleLine(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, android.widget.TextView
    public void setTextSize(int i16, float f16) {
        super.setTextSize(i16, f16);
        this.f86476z = TypedValue.applyDimension(i16, f16, getResources().getDisplayMetrics());
        x(0.0f, true);
    }

    public void w() {
        if (this.B) {
            if (getMeasuredHeight() > getMaxHeight()) {
                setMeasuredDimension(getMeasuredWidth(), getMaxHeight());
            } else {
                if (getMeasuredHeight() >= getMinHeight() || getMinHeight() <= 0) {
                    return;
                }
                setMeasuredDimension(getMeasuredWidth(), getMinHeight());
            }
        }
    }

    public final void x(float f16, boolean z16) {
        if (f16 <= 0.0f) {
            f16 = (this.f86475y * this.f86476z) + this.f86474x;
        }
        pe1.a aVar = this.A;
        if (aVar != null) {
            if (!(aVar.f326740d != Math.round(f16))) {
                return;
            }
        }
        pe1.a aVar2 = this.A;
        if (aVar2 == null) {
            this.A = new pe1.a(f16, 17);
        } else {
            aVar2.f326740d = Math.round(f16);
        }
        if (z16) {
            if (hasFocus()) {
                invalidate();
                return;
            }
            p();
            setText(getEditableText());
            t();
        }
    }
}

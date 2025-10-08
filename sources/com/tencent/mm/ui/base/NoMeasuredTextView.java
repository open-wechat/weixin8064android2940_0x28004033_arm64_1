package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.x2c.X2CView;
import ql3.f;
import tw4.u8;
import tw4.v8;
import tw4.w8;

/* loaded from: classes12.dex */
public class NoMeasuredTextView extends X2CView {
    public static final BoringLayout.Metrics Q;
    public int A;
    public Paint.FontMetricsInt B;
    public boolean C;
    public boolean D;
    public v8 E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f186069J;
    public int K;
    public String L;
    public int M;
    public int N;
    public w8 P;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f186070d;

    /* renamed from: e, reason: collision with root package name */
    public int f186071e;

    /* renamed from: f, reason: collision with root package name */
    public Editable.Factory f186072f;

    /* renamed from: g, reason: collision with root package name */
    public Spannable.Factory f186073g;

    /* renamed from: h, reason: collision with root package name */
    public TextUtils.TruncateAt f186074h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f186075i;

    /* renamed from: m, reason: collision with root package name */
    public u8 f186076m;
    private CharSequence mText;

    /* renamed from: n, reason: collision with root package name */
    public final TextPaint f186077n;

    /* renamed from: o, reason: collision with root package name */
    public Layout f186078o;

    /* renamed from: p, reason: collision with root package name */
    public int f186079p;

    /* renamed from: q, reason: collision with root package name */
    public final float f186080q;

    /* renamed from: r, reason: collision with root package name */
    public int f186081r;

    /* renamed from: s, reason: collision with root package name */
    public int f186082s;

    /* renamed from: t, reason: collision with root package name */
    public int f186083t;

    /* renamed from: u, reason: collision with root package name */
    public int f186084u;

    /* renamed from: v, reason: collision with root package name */
    public int f186085v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f186086w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f186087x;

    /* renamed from: y, reason: collision with root package name */
    public BoringLayout f186088y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f186089z;

    static {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.measureText("H");
        Q = new BoringLayout.Metrics();
    }

    public NoMeasuredTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186072f = Editable.Factory.getInstance();
        this.f186073g = Spannable.Factory.getInstance();
        this.f186074h = null;
        this.f186076m = u8.NORMAL;
        this.f186079p = 51;
        this.f186080q = 1.0f;
        this.f186081r = Integer.MAX_VALUE;
        this.f186082s = 1;
        this.f186083t = 0;
        this.f186084u = 1;
        this.f186085v = Integer.MAX_VALUE;
        this.f186086w = false;
        this.f186087x = true;
        this.f186089z = false;
        this.C = false;
        this.D = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.f186069J = -1;
        this.K = -1;
        this.mText = "";
        this.f186075i = "";
        TextPaint textPaint = new TextPaint(1);
        this.f186077n = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        setDrawingCacheEnabled(false);
        this.B = textPaint.getFontMetricsInt();
        e();
        setSingleLine(true);
        setEllipsize(null);
    }

    private int getDesiredHeight() {
        Layout layout = this.f186078o;
        if (layout == null) {
            return 0;
        }
        int lineCount = layout.getLineCount();
        int compoundPaddingTop = getCompoundPaddingTop() + getCompoundPaddingBottom();
        int lineTop = layout.getLineTop(lineCount) + compoundPaddingTop;
        if (this.f186082s == 1) {
            int i16 = this.f186081r;
            if (lineCount > i16) {
                lineTop = layout.getLineTop(i16) + layout.getBottomPadding() + compoundPaddingTop;
                lineCount = this.f186081r;
            }
        } else {
            lineTop = Math.min(lineTop, this.f186081r);
        }
        if (this.f186084u != 1) {
            lineTop = Math.max(lineTop, this.f186083t);
        } else if (lineCount < this.f186083t) {
            lineTop += getLineHeight() * (this.f186083t - lineCount);
        }
        return Math.max(lineTop, getSuggestedMinimumHeight());
    }

    private void setRawTextSize(float f16) {
        TextPaint textPaint = this.f186077n;
        if (f16 != textPaint.getTextSize()) {
            textPaint.setTextSize(f16);
            this.B = textPaint.getFontMetricsInt();
            this.A = (int) (Math.ceil(r5.descent - r5.ascent) + 2.0d);
            if (this.f186078o != null) {
                d();
                requestLayout();
                invalidate();
            }
        }
    }

    public final void a() {
        int right;
        int compoundPaddingRight;
        if (this.f186086w) {
            right = this.f186085v - getCompoundPaddingLeft();
            compoundPaddingRight = getCompoundPaddingRight();
        } else {
            right = (getRight() - getLeft()) - getCompoundPaddingLeft();
            compoundPaddingRight = getCompoundPaddingRight();
        }
        int i16 = right - compoundPaddingRight;
        if (i16 < 1) {
            i16 = 0;
        }
        int i17 = i16;
        BoringLayout.Metrics metrics = Q;
        c(i17, metrics, metrics, i17, false);
    }

    public final int b(boolean z16) {
        int measuredHeight;
        int height;
        int i16 = this.f186079p & 112;
        Layout layout = this.f186078o;
        if (i16 == 48 || (height = layout.getHeight()) >= (measuredHeight = (getMeasuredHeight() - getExtendedPaddingTop()) - getExtendedPaddingBottom())) {
            return 0;
        }
        return i16 == 80 ? measuredHeight - height : (measuredHeight - height) >> 1;
    }

    public void c(int i16, BoringLayout.Metrics metrics, BoringLayout.Metrics metrics2, int i17, boolean z16) {
        int i18 = i16 < 0 ? 0 : i16;
        int i19 = this.f186079p & 7;
        Layout.Alignment alignment = i19 != 1 ? i19 != 5 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
        boolean z17 = this.f186074h != null;
        TextPaint textPaint = this.f186077n;
        if (!z17) {
            this.f186078o = new StaticLayout(this.f186075i, textPaint, i18, alignment, this.f186080q, 0.0f, this.f186087x);
        } else {
            CharSequence charSequence = this.f186075i;
            this.f186078o = new StaticLayout(charSequence, 0, charSequence.length(), textPaint, i18, alignment, this.f186080q, 0.0f, this.f186087x, this.f186074h, i17);
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        Layout layout = this.f186078o;
        return layout != null ? layout.getWidth() : super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return (getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom();
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        Layout layout = this.f186078o;
        return layout != null ? layout.getHeight() : super.computeVerticalScrollRange();
    }

    public final void d() {
        Layout layout = this.f186078o;
        if ((layout instanceof BoringLayout) && this.f186088y == null) {
            this.f186088y = (BoringLayout) layout;
        }
        this.f186078o = null;
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.f186070d;
        if (colorStateList != null && colorStateList.isStateful()) {
            j();
        }
        v8 v8Var = this.E;
        if (v8Var != null) {
            int[] drawableState = getDrawableState();
            Drawable drawable = v8Var.f367839b;
            if (drawable != null && drawable.isStateful()) {
                v8Var.f367839b.setState(drawableState);
            }
            Drawable drawable2 = v8Var.f367840c;
            if (drawable2 != null && drawable2.isStateful()) {
                v8Var.f367840c.setState(drawableState);
            }
            Drawable drawable3 = v8Var.f367841d;
            if (drawable3 != null && drawable3.isStateful()) {
                v8Var.f367841d.setState(drawableState);
            }
            Drawable drawable4 = v8Var.f367842e;
            if (drawable4 == null || !drawable4.isStateful()) {
                return;
            }
            v8Var.f367842e.setState(drawableState);
        }
    }

    public void e() {
        if (this.A == 0) {
            Paint.FontMetricsInt fontMetricsInt = this.B;
            this.A = (int) (Math.ceil(fontMetricsInt.descent - fontMetricsInt.ascent) + 2.0d);
        }
    }

    public void f(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        v8 v8Var = this.E;
        if ((drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) ? false : true) {
            if (v8Var == null) {
                v8Var = new v8(this);
                this.E = v8Var;
            }
            Drawable drawable5 = v8Var.f367841d;
            if (drawable5 != drawable && drawable5 != null) {
                drawable5.setCallback(null);
            }
            v8Var.f367841d = drawable;
            Drawable drawable6 = v8Var.f367839b;
            if (drawable6 != drawable2 && drawable6 != null) {
                drawable6.setCallback(null);
            }
            v8Var.f367839b = drawable2;
            Drawable drawable7 = v8Var.f367842e;
            if (drawable7 != drawable3 && drawable7 != null) {
                drawable7.setCallback(null);
            }
            v8Var.f367842e = drawable3;
            Drawable drawable8 = v8Var.f367840c;
            if (drawable8 != drawable4 && drawable8 != null) {
                drawable8.setCallback(null);
            }
            v8Var.f367840c = drawable4;
            int[] drawableState = getDrawableState();
            Rect rect = v8Var.f367838a;
            if (drawable != null) {
                drawable.setState(drawableState);
                drawable.copyBounds(rect);
                drawable.setCallback(this);
                v8Var.f367845h = rect.width();
                v8Var.f367849l = rect.height();
            } else {
                v8Var.f367849l = 0;
                v8Var.f367845h = 0;
            }
            if (drawable3 != null) {
                drawable3.setState(drawableState);
                drawable3.copyBounds(rect);
                drawable3.setCallback(this);
                v8Var.f367846i = rect.width();
                v8Var.f367850m = rect.height();
            } else {
                v8Var.f367850m = 0;
                v8Var.f367846i = 0;
            }
            if (drawable2 != null) {
                drawable2.setState(drawableState);
                drawable2.copyBounds(rect);
                drawable2.setCallback(this);
                v8Var.f367843f = rect.height();
                v8Var.f367847j = rect.width();
            } else {
                v8Var.f367847j = 0;
                v8Var.f367843f = 0;
            }
            if (drawable4 != null) {
                drawable4.setState(drawableState);
                drawable4.copyBounds(rect);
                drawable4.setCallback(this);
                v8Var.f367844g = rect.height();
                v8Var.f367848k = rect.width();
            } else {
                v8Var.f367848k = 0;
                v8Var.f367844g = 0;
            }
        } else if (v8Var != null) {
            if (v8Var.f367851n == 0) {
                this.E = null;
            } else {
                Drawable drawable9 = v8Var.f367841d;
                if (drawable9 != null) {
                    drawable9.setCallback(null);
                }
                v8Var.f367841d = null;
                Drawable drawable10 = v8Var.f367839b;
                if (drawable10 != null) {
                    drawable10.setCallback(null);
                }
                v8Var.f367839b = null;
                Drawable drawable11 = v8Var.f367842e;
                if (drawable11 != null) {
                    drawable11.setCallback(null);
                }
                v8Var.f367842e = null;
                Drawable drawable12 = v8Var.f367840c;
                if (drawable12 != null) {
                    drawable12.setCallback(null);
                }
                v8Var.f367840c = null;
                v8Var.f367849l = 0;
                v8Var.f367845h = 0;
                v8Var.f367850m = 0;
                v8Var.f367846i = 0;
                v8Var.f367847j = 0;
                v8Var.f367843f = 0;
                v8Var.f367848k = 0;
                v8Var.f367844g = 0;
            }
        }
        invalidate();
    }

    public void g(String str, int i16, int i17) {
        this.L = str;
        this.M = i16;
        this.N = i17;
    }

    @Override // android.view.View
    public int getBaseline() {
        if (this.f186078o == null) {
            return super.getBaseline();
        }
        return getExtendedPaddingTop() + ((this.f186079p & 112) != 48 ? b(true) : 0) + this.f186078o.getLineBaseline(0);
    }

    public int getCompoundDrawablePadding() {
        v8 v8Var = this.E;
        if (v8Var != null) {
            return v8Var.f367851n;
        }
        return 0;
    }

    public Drawable[] getCompoundDrawables() {
        v8 v8Var = this.E;
        return v8Var != null ? new Drawable[]{v8Var.f367841d, v8Var.f367839b, v8Var.f367842e, v8Var.f367840c} : new Drawable[]{null, null, null, null};
    }

    public int getCompoundPaddingBottom() {
        v8 v8Var = this.E;
        return (v8Var == null || v8Var.f367840c == null || !this.I) ? getPaddingBottom() : getPaddingBottom() + v8Var.f367851n + v8Var.f367844g;
    }

    public int getCompoundPaddingLeft() {
        v8 v8Var = this.E;
        return (v8Var == null || v8Var.f367841d == null || !this.F) ? getPaddingLeft() : getPaddingLeft() + v8Var.f367851n + v8Var.f367845h;
    }

    public int getCompoundPaddingRight() {
        v8 v8Var = this.E;
        return (v8Var == null || v8Var.f367842e == null || !this.G) ? getPaddingRight() : getPaddingRight() + v8Var.f367851n + v8Var.f367846i;
    }

    public int getCompoundPaddingTop() {
        v8 v8Var = this.E;
        return (v8Var == null || v8Var.f367839b == null || !this.H) ? getPaddingTop() : getPaddingTop() + v8Var.f367851n + v8Var.f367843f;
    }

    public final int getCurrentTextColor() {
        return this.f186071e;
    }

    public boolean getDefaultEditable() {
        return false;
    }

    public MovementMethod getDefaultMovementMethod() {
        return null;
    }

    public Editable getEditableText() {
        CharSequence charSequence = this.mText;
        if (charSequence instanceof Editable) {
            return (Editable) charSequence;
        }
        return null;
    }

    @ViewDebug.ExportedProperty
    public TextUtils.TruncateAt getEllipsize() {
        return this.f186074h;
    }

    public int getExtendedPaddingBottom() {
        Layout layout = this.f186078o;
        if (layout == null || this.f186082s != 1) {
            return getCompoundPaddingBottom();
        }
        if (layout.getLineCount() <= this.f186081r) {
            return getCompoundPaddingBottom();
        }
        int compoundPaddingTop = getCompoundPaddingTop();
        int compoundPaddingBottom = getCompoundPaddingBottom();
        int height = (getHeight() - compoundPaddingTop) - compoundPaddingBottom;
        int lineTop = this.f186078o.getLineTop(this.f186081r);
        if (lineTop >= height) {
            return compoundPaddingBottom;
        }
        int i16 = this.f186079p & 112;
        return i16 == 48 ? (compoundPaddingBottom + height) - lineTop : i16 == 80 ? compoundPaddingBottom : compoundPaddingBottom + ((height - lineTop) / 2);
    }

    public int getExtendedPaddingTop() {
        int i16;
        Layout layout = this.f186078o;
        if (layout == null || this.f186082s != 1) {
            return getCompoundPaddingTop();
        }
        if (layout.getLineCount() <= this.f186081r) {
            return getCompoundPaddingTop();
        }
        int compoundPaddingTop = getCompoundPaddingTop();
        int height = (getHeight() - compoundPaddingTop) - getCompoundPaddingBottom();
        int lineTop = this.f186078o.getLineTop(this.f186081r);
        return (lineTop < height && (i16 = this.f186079p & 112) != 48) ? i16 == 80 ? (compoundPaddingTop + height) - lineTop : compoundPaddingTop + ((height - lineTop) / 2) : compoundPaddingTop;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f186078o == null) {
            super.getFocusedRect(rect);
            return;
        }
        int selectionEnd = getSelectionEnd();
        if (selectionEnd < 0) {
            super.getFocusedRect(rect);
            return;
        }
        int lineForOffset = this.f186078o.getLineForOffset(selectionEnd);
        rect.top = this.f186078o.getLineTop(lineForOffset);
        rect.bottom = this.f186078o.getLineBottom(lineForOffset);
        int primaryHorizontal = (int) this.f186078o.getPrimaryHorizontal(selectionEnd);
        rect.left = primaryHorizontal;
        rect.right = primaryHorizontal + 1;
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int extendedPaddingTop = getExtendedPaddingTop();
        if ((this.f186079p & 112) != 48) {
            extendedPaddingTop += b(false);
        }
        rect.offset(compoundPaddingLeft, extendedPaddingTop);
    }

    public int getGravity() {
        return this.f186079p;
    }

    public final Layout getLayout() {
        return this.f186078o;
    }

    public int getLineCount() {
        Layout layout = this.f186078o;
        if (layout != null) {
            return layout.getLineCount();
        }
        return 0;
    }

    public int getLineHeight() {
        return Math.round((this.f186077n.getFontMetricsInt(null) * this.f186080q) + 0.0f);
    }

    public TextPaint getPaint() {
        return this.f186077n;
    }

    public int getPaintFlags() {
        return this.f186077n.getFlags();
    }

    @ViewDebug.ExportedProperty
    public int getSelectionEnd() {
        return Selection.getSelectionEnd(getText());
    }

    @ViewDebug.ExportedProperty
    public int getSelectionStart() {
        return Selection.getSelectionStart(getText());
    }

    @ViewDebug.CapturedViewProperty
    public CharSequence getText() {
        return this.mText;
    }

    public final ColorStateList getTextColors() {
        return this.f186070d;
    }

    public float getTextScaleX() {
        return this.f186077n.getTextScaleX();
    }

    public float getTextSize() {
        return this.f186077n.getTextSize();
    }

    public int getTotalPaddingBottom() {
        int i16;
        int measuredHeight;
        int height;
        int extendedPaddingBottom = getExtendedPaddingBottom();
        int i17 = this.f186079p & 112;
        Layout layout = this.f186078o;
        if (i17 == 80 || (height = layout.getHeight()) >= (measuredHeight = (getMeasuredHeight() - getExtendedPaddingTop()) - getExtendedPaddingBottom())) {
            i16 = 0;
        } else {
            i16 = measuredHeight - height;
            if (i17 != 48) {
                i16 >>= 1;
            }
        }
        return extendedPaddingBottom + i16;
    }

    public int getTotalPaddingLeft() {
        return getCompoundPaddingLeft();
    }

    public int getTotalPaddingRight() {
        return getCompoundPaddingRight();
    }

    public int getTotalPaddingTop() {
        return getExtendedPaddingTop() + b(true);
    }

    public Typeface getTypeface() {
        return this.f186077n.getTypeface();
    }

    public void h(CharSequence charSequence, u8 u8Var) {
        if (charSequence == null) {
            charSequence = "";
        }
        CharSequence charSequenceNewEditable = charSequence;
        try {
            if (charSequenceNewEditable.equals(this.mText)) {
                return;
            }
            if (getMeasuredWidth() > 0 && this.P != null && !x8.K0(this.L)) {
                charSequenceNewEditable = this.P.a(this, charSequenceNewEditable, this.L, this.M, this.N);
                this.L = null;
            }
            if (charSequenceNewEditable instanceof Spanned) {
                this.f186089z = false;
            } else {
                this.f186089z = true;
            }
            if (u8Var == u8.EDITABLE) {
                charSequenceNewEditable = this.f186072f.newEditable(charSequenceNewEditable);
            } else if (u8Var == u8.SPANNABLE) {
                charSequenceNewEditable = this.f186073g.newSpannable(charSequenceNewEditable);
            }
            int compoundPaddingRight = getCompoundPaddingRight() + getCompoundPaddingLeft();
            if (this.D) {
                boolean z16 = this.f186086w;
                TextPaint textPaint = this.f186077n;
                if (z16) {
                    int iMin = this.f186085v;
                    if (getMeasuredWidth() > 0) {
                        iMin = Math.min(this.f186085v, getMeasuredWidth());
                    }
                    charSequenceNewEditable = TextUtils.ellipsize(charSequenceNewEditable, textPaint, iMin - compoundPaddingRight, TextUtils.TruncateAt.END);
                } else if (this.C || getMeasuredWidth() <= 0) {
                    this.C = true;
                } else {
                    charSequenceNewEditable = TextUtils.ellipsize(charSequenceNewEditable, textPaint, getMeasuredWidth() - compoundPaddingRight, TextUtils.TruncateAt.END);
                }
            }
            this.f186076m = u8Var;
            this.mText = charSequenceNewEditable;
            this.f186075i = charSequenceNewEditable;
            if (this.f186089z) {
                e();
                invalidate();
                return;
            }
            if (getWidth() == 0) {
                requestLayout();
                invalidate();
                return;
            }
            Layout layout = this.f186078o;
            if (layout == null) {
                a();
                if (this.f186078o.getHeight() != getHeight()) {
                    requestLayout();
                }
                invalidate();
                return;
            }
            int height = layout.getHeight();
            int width = this.f186078o.getWidth();
            BoringLayout.Metrics metrics = Q;
            c(width, metrics, metrics, width - compoundPaddingRight, false);
            if (this.f186074h != TextUtils.TruncateAt.MARQUEE) {
                if (getLayoutParams().height != -2 && getLayoutParams().height != -1) {
                    invalidate();
                    return;
                }
                int height2 = this.f186078o.getHeight();
                if (height2 == height && height2 == getHeight()) {
                    invalidate();
                    return;
                }
            }
            requestLayout();
            invalidate();
        } catch (Throwable th6) {
            Object[] objArr = new Object[3];
            objArr[0] = x8.G1(charSequenceNewEditable.toString());
            CharSequence charSequence2 = this.mText;
            objArr[1] = charSequence2 != null ? x8.G1(charSequence2.toString()) : null;
            objArr[2] = getContext().getClass().getSimpleName();
            m2.n("TextView", th6, "equal err text:%s mText:%s context:%s", objArr);
            f.INSTANCE.c(25996, 0, 33, ((Object) charSequenceNewEditable) + "_" + getContext().getClass().getSimpleName(), 0, this.mText);
        }
    }

    public void i(int i16, float f16) {
        Context context = getContext();
        setRawTextSize(TypedValue.applyDimension(i16, f16, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        int bottom;
        int compoundPaddingTop;
        int i16;
        if (verifyDrawable(drawable)) {
            Rect bounds = drawable.getBounds();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            v8 v8Var = this.E;
            if (v8Var != null) {
                if (drawable == v8Var.f367841d) {
                    compoundPaddingTop = getCompoundPaddingTop();
                    int bottom2 = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - compoundPaddingTop;
                    scrollX += getPaddingLeft();
                    i16 = (bottom2 - v8Var.f367849l) / 2;
                } else if (drawable == v8Var.f367842e) {
                    compoundPaddingTop = getCompoundPaddingTop();
                    int bottom3 = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - compoundPaddingTop;
                    scrollX += ((getRight() - getLeft()) - getPaddingRight()) - v8Var.f367846i;
                    i16 = (bottom3 - v8Var.f367850m) / 2;
                } else {
                    if (drawable == v8Var.f367839b) {
                        int compoundPaddingLeft = getCompoundPaddingLeft();
                        scrollX += compoundPaddingLeft + (((((getRight() - getLeft()) - getCompoundPaddingRight()) - compoundPaddingLeft) - v8Var.f367847j) / 2);
                        bottom = getPaddingTop();
                    } else if (drawable == v8Var.f367840c) {
                        int compoundPaddingLeft2 = getCompoundPaddingLeft();
                        scrollX += compoundPaddingLeft2 + (((((getRight() - getLeft()) - getCompoundPaddingRight()) - compoundPaddingLeft2) - v8Var.f367848k) / 2);
                        bottom = ((getBottom() - getTop()) - getPaddingBottom()) - v8Var.f367844g;
                    }
                    scrollY += bottom;
                }
                bottom = compoundPaddingTop + i16;
                scrollY += bottom;
            }
            invalidate(bounds.left + scrollX, bounds.top + scrollY, bounds.right + scrollX, bounds.bottom + scrollY);
        }
    }

    public final void j() {
        boolean z16 = false;
        int colorForState = this.f186070d.getColorForState(getDrawableState(), 0);
        if (colorForState != this.f186071e) {
            this.f186071e = colorForState;
            z16 = true;
        }
        if (z16) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01bd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.NoMeasuredTextView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence contentDescription = getContentDescription();
        if (x8.K0((String) contentDescription)) {
            contentDescription = getText();
        }
        accessibilityNodeInfo.setText(contentDescription);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        w8 w8Var;
        super.onLayout(z16, i16, i17, i18, i19);
        if (!this.C || getMeasuredWidth() <= 0) {
            return;
        }
        if (x8.K0(this.L) || (w8Var = this.P) == null) {
            setText(TextUtils.ellipsize(this.mText, getPaint(), (getMeasuredWidth() - getCompoundPaddingRight()) - getCompoundPaddingLeft(), TextUtils.TruncateAt.END));
        } else {
            CharSequence charSequenceA = w8Var.a(this, this.mText, this.L, this.M, this.N);
            this.L = null;
            setText(charSequenceA);
        }
        this.C = false;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        View.MeasureSpec.getMode(i16);
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        if (size == 0) {
            setMeasuredDimension(size, this.A);
            return;
        }
        if (this.f186089z) {
            if (this.A == 0) {
                e();
            }
            setMeasuredDimension(size, this.A);
            return;
        }
        BoringLayout.Metrics metrics = Q;
        int compoundPaddingLeft = getCompoundPaddingLeft() + getCompoundPaddingRight();
        int i18 = this.f186086w ? this.f186085v - compoundPaddingLeft : size - compoundPaddingLeft;
        Layout layout = this.f186078o;
        if (layout == null) {
            c(i18, metrics, metrics, i18, false);
        } else {
            if (layout.getWidth() != i18) {
                c(i18, metrics, metrics, i18, false);
            }
        }
        if (mode != 1073741824) {
            int desiredHeight = getDesiredHeight();
            size2 = mode == Integer.MIN_VALUE ? Math.min(desiredHeight, size2) : desiredHeight;
        }
        scrollTo(0, 0);
        setMeasuredDimension(size, size2);
    }

    public void setCompoundDrawablePadding(int i16) {
        v8 v8Var = this.E;
        if (i16 != 0) {
            if (v8Var == null) {
                v8Var = new v8(this);
                this.E = v8Var;
            }
            v8Var.f367851n = i16;
        } else if (v8Var != null) {
            v8Var.f367851n = i16;
        }
        invalidate();
        requestLayout();
    }

    public void setCompoundLeftDrawablesWithIntrinsicBounds(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        v8 v8Var = this.E;
        if (v8Var == null || v8Var.f367841d != drawable) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            f(drawable, null, null, null);
        }
    }

    public void setCompoundRightDrawablesWithIntrinsicBounds(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        v8 v8Var = this.E;
        if (v8Var == null || v8Var.f367842e != drawable) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            f(null, null, drawable, null);
        }
    }

    public void setDrawDownDrawable(boolean z16) {
        if (this.I != z16) {
            invalidate();
        }
        this.I = z16;
    }

    public void setDrawLeftDrawable(boolean z16) {
        if (this.F != z16) {
            invalidate();
        }
        this.F = z16;
    }

    public void setDrawRightDrawable(boolean z16) {
        if (this.G != z16) {
            invalidate();
        }
        this.G = z16;
    }

    public void setDrawTopDrawable(boolean z16) {
        if (this.H != z16) {
            invalidate();
        }
        this.H = z16;
    }

    public void setDrawableLeftPadding(int i16) {
        v8 v8Var = this.E;
        if (v8Var == null || i16 == 0) {
            return;
        }
        v8Var.f367852o = i16;
    }

    public void setDrawableTopPadding(int i16) {
        v8 v8Var = this.E;
        if (v8Var == null || i16 == 0) {
            return;
        }
        v8Var.f367853p = i16;
    }

    public final void setEditableFactory(Editable.Factory factory) {
        this.f186072f = factory;
        setText(this.mText);
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f186074h = truncateAt;
        if (this.f186078o != null) {
            d();
            requestLayout();
            invalidate();
        }
    }

    public void setEllipsizeLater(boolean z16) {
        this.C = z16;
    }

    public void setGravity(int i16) {
        if ((i16 & 7) == 0) {
            i16 |= 3;
        }
        if ((i16 & 112) == 0) {
            i16 |= 48;
        }
        int i17 = i16 & 7;
        int i18 = this.f186079p;
        boolean z16 = i17 != (i18 & 7);
        if (i16 != i18) {
            invalidate();
        }
        this.f186079p = i16;
        Layout layout = this.f186078o;
        if (layout == null || !z16) {
            return;
        }
        int width = layout.getWidth();
        BoringLayout.Metrics metrics = Q;
        c(width, metrics, metrics, (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight(), true);
    }

    public void setHeight(int i16) {
        this.f186083t = i16;
        this.f186081r = i16;
        this.f186084u = 2;
        this.f186082s = 2;
        requestLayout();
        invalidate();
    }

    public void setIncludeFontPadding(boolean z16) {
        this.f186087x = z16;
        if (this.f186078o != null) {
            d();
            requestLayout();
            invalidate();
        }
    }

    public void setLayoutCallback(w8 w8Var) {
        this.P = w8Var;
    }

    public void setLines(int i16) {
        this.f186083t = i16;
        this.f186081r = i16;
        this.f186084u = 1;
        this.f186082s = 1;
        requestLayout();
        invalidate();
    }

    public void setMaxHeight(int i16) {
        this.f186081r = i16;
        this.f186082s = 2;
        requestLayout();
        invalidate();
    }

    public void setMaxLines(int i16) {
        this.f186081r = i16;
        this.f186082s = 1;
        requestLayout();
        invalidate();
    }

    public void setMaxWidth(int i16) {
        this.f186085v = i16;
        this.f186086w = true;
        requestLayout();
        invalidate();
    }

    public void setMinHeight(int i16) {
        this.f186083t = i16;
        this.f186084u = 2;
        requestLayout();
        invalidate();
    }

    public void setMinLines(int i16) {
        this.f186083t = i16;
        this.f186084u = 1;
        requestLayout();
        invalidate();
    }

    public void setMinWidth(int i16) {
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        if (i16 != getPaddingLeft() || i18 != getPaddingRight() || i17 != getPaddingTop() || i19 != getPaddingBottom()) {
            d();
        }
        super.setPadding(i16, i17, i18, i19);
        invalidate();
    }

    public void setPaintFlags(int i16) {
        TextPaint textPaint = this.f186077n;
        if (textPaint.getFlags() != i16) {
            textPaint.setFlags(i16);
            if (this.f186078o != null) {
                d();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setShouldEllipsize(boolean z16) {
        this.D = z16;
    }

    public void setSingleLine(boolean z16) {
        if (z16) {
            setLines(1);
        } else {
            setMaxLines(Integer.MAX_VALUE);
        }
    }

    public final void setSpannableFactory(Spannable.Factory factory) {
        this.f186073g = factory;
        setText(this.mText);
    }

    public final void setText(CharSequence charSequence) {
        h(charSequence, this.f186076m);
    }

    public void setTextColor(int i16) {
        this.f186070d = ColorStateList.valueOf(i16);
        j();
    }

    public final void setTextKeepState(CharSequence charSequence) {
        u8 u8Var = this.f186076m;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        int length = charSequence.length();
        h(charSequence, u8Var);
        if (selectionStart >= 0 || selectionEnd >= 0) {
            CharSequence charSequence2 = this.mText;
            if (charSequence2 instanceof Spannable) {
                Selection.setSelection((Spannable) charSequence2, Math.max(0, Math.min(selectionStart, length)), Math.max(0, Math.min(selectionEnd, length)));
            }
        }
    }

    public void setTextSize(float f16) {
        i(2, f16);
    }

    public void setTypeface(Typeface typeface) {
        TextPaint textPaint = this.f186077n;
        if (textPaint.getTypeface() != typeface) {
            textPaint.setTypeface(typeface);
            if (this.f186078o != null) {
                d();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setWidth(int i16) {
        this.f186085v = i16;
        this.f186086w = true;
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        v8 v8Var;
        boolean zVerifyDrawable = super.verifyDrawable(drawable);
        return (zVerifyDrawable || (v8Var = this.E) == null) ? zVerifyDrawable : drawable == v8Var.f367841d || drawable == v8Var.f367839b || drawable == v8Var.f367842e || drawable == v8Var.f367840c;
    }

    public final void setText(int i16) {
        setText(getContext().getResources().getText(i16));
    }

    public void setTextColor(ColorStateList colorStateList) {
        colorStateList.getClass();
        if (this.f186070d == colorStateList) {
            return;
        }
        this.f186070d = colorStateList;
        j();
    }

    public void setCompoundLeftDrawablesWithIntrinsicBounds(int i16) {
        if (i16 != this.f186069J) {
            this.f186069J = i16;
            setCompoundLeftDrawablesWithIntrinsicBounds(getResources().getDrawable(i16));
        }
    }

    public void setCompoundRightDrawablesWithIntrinsicBounds(int i16) {
        if (i16 != this.K) {
            this.K = i16;
            setCompoundRightDrawablesWithIntrinsicBounds(getResources().getDrawable(i16));
        }
    }
}

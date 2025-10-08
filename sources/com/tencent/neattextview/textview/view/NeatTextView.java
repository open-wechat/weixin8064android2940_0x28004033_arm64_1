package com.tencent.neattextview.textview.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class NeatTextView extends View implements a {
    public static final LruCache K = new LruCache(800);
    public static final Handler L;
    public i A;
    public boolean B;
    public f C;
    public int D;
    public TextUtils.TruncateAt E;
    public float F;
    public boolean G;
    public g H;
    public float[] I;

    /* renamed from: J */
    public rb5.a f201799J;

    /* renamed from: d */
    public rb5.c f201800d;

    /* renamed from: e */
    public boolean f201801e;

    /* renamed from: f */
    public TextView f201802f;

    /* renamed from: g */
    public final e f201803g;

    /* renamed from: h */
    public TextPaint f201804h;

    /* renamed from: i */
    public ColorStateList f201805i;

    /* renamed from: m */
    public ColorStateList f201806m;

    /* renamed from: n */
    public ColorStateList f201807n;

    /* renamed from: o */
    public int f201808o;

    /* renamed from: p */
    public int f201809p;

    /* renamed from: q */
    public int f201810q;

    /* renamed from: r */
    public int f201811r;

    /* renamed from: s */
    public int f201812s;

    /* renamed from: t */
    public int f201813t;

    /* renamed from: u */
    public int f201814u;

    /* renamed from: v */
    public float f201815v;

    /* renamed from: w */
    public float f201816w;

    /* renamed from: x */
    public CharSequence f201817x;

    /* renamed from: y */
    public final Spannable.Factory f201818y;

    /* renamed from: z */
    public CharSequence f201819z;

    public static class AdaptedTextView extends AppCompatTextView {

        /* renamed from: g */
        public d f201820g;

        public AdaptedTextView(Context context) {
            super(context, null);
        }

        @Override // android.view.View
        public void invalidate() {
            super.invalidate();
            d dVar = this.f201820g;
            if (dVar != null) {
                ((b) dVar).f201821a.invalidate();
            }
        }

        @Override // android.view.View
        public void postInvalidate() {
            super.postInvalidate();
            d dVar = this.f201820g;
            if (dVar != null) {
                ((b) dVar).f201821a.postInvalidate();
            }
        }

        public AdaptedTextView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public AdaptedTextView(Context context, AttributeSet attributeSet, int i16) {
            super(context, attributeSet, i16);
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("PreMeasuredThread", -8);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper != null) {
            L = new Handler(looper);
        }
    }

    public NeatTextView(Context context) {
        super(context);
        this.f201803g = new e(this, null);
        this.f201810q = Integer.MAX_VALUE;
        this.f201811r = Integer.MAX_VALUE;
        this.f201812s = Integer.MAX_VALUE;
        this.f201813t = 0;
        this.f201814u = 0;
        this.f201815v = 0.0f;
        this.f201816w = 1.0f;
        this.f201817x = "";
        TextView.BufferType bufferType = TextView.BufferType.NORMAL;
        this.f201818y = Spannable.Factory.getInstance();
        this.B = true;
        this.D = 8388659;
        this.G = true;
        g(context, null, 0);
    }

    public Layout getWrappedTxtLayout() {
        TextView wrappedTextView = getWrappedTextView();
        if (wrappedTextView != null) {
            return wrappedTextView.getLayout();
        }
        return null;
    }

    private void setRawTextSize(float f16) {
        if (f16 != this.f201804h.getTextSize()) {
            this.f201804h.setTextSize(f16);
            if (this.f201800d != null) {
                e();
                requestLayout();
                invalidate();
            }
        }
    }

    public CharSequence a() {
        CharSequence charSequence = this.f201817x;
        return charSequence == null ? "" : charSequence;
    }

    public void b(CharSequence charSequence) {
        c(charSequence, TextView.BufferType.NORMAL, null);
    }

    public void c(CharSequence charSequence, TextView.BufferType bufferType, Boolean bool) {
        boolean zBooleanValue;
        if (charSequence == null) {
            charSequence = "";
        }
        if (bufferType == TextView.BufferType.NORMAL) {
            charSequence = TextUtils.stringOrSpannedString(charSequence);
        } else if (bufferType == TextView.BufferType.SPANNABLE) {
            charSequence = this.f201818y.newSpannable(charSequence);
        }
        this.f201817x = charSequence;
        boolean z16 = true;
        if (h()) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                String string = charSequence.toString();
                LruCache lruCache = K;
                h hVar = (h) lruCache.get(f(string));
                if (hVar == null) {
                    boolean z17 = !string.matches("^[\\u0001-\\u00b7\\u4E00-\\u9FA5\\ue001-\\ue537\\u2005-\\u2027\\u3001-\\u3011\\uff01-\\uffe5\\u2100-\\u2900[\\ud83c\\udc00-\\ud83c\\udfff]|[\\ud83d\\udc00-\\ud83d\\udfff]]+$");
                    lruCache.put(f(string), new h(z17, null));
                    zBooleanValue = z17;
                } else {
                    zBooleanValue = hVar.f201829a;
                }
            }
            if (!zBooleanValue) {
                z16 = false;
            }
        }
        this.f201801e = z16;
        if (z16) {
            if (getLayoutParams() != null) {
                getWrappedTextView().setLayoutParams(getLayoutParams());
            }
            getWrappedTextView().setText(charSequence, bufferType);
            this.f201817x = getWrappedTextView().getText();
            requestLayout();
            invalidate();
        } else {
            e();
        }
        CharSequence charSequence2 = this.f201817x;
        if (charSequence2 instanceof Spannable) {
            ((Spannable) charSequence2).setSpan(this.f201803g, 0, charSequence.length(), 18);
        }
    }

    public final void e() {
        CharSequence charSequence;
        this.f201800d = null;
        Handler handler = L;
        if (handler != null) {
            CharSequence charSequence2 = this.f201817x;
            if (charSequence2 == null && (charSequence = this.f201819z) != null) {
                g gVar = new g(charSequence.toString(), this.f201804h);
                this.H = gVar;
                handler.post(gVar);
            } else {
                if (charSequence2 == null) {
                    return;
                }
                g gVar2 = new g(charSequence2.toString(), this.f201804h);
                this.H = gVar2;
                handler.post(gVar2);
            }
        }
        requestLayout();
        invalidate();
    }

    public final String f(String str) {
        return str + "#" + this.f201804h.getTextSize();
    }

    /* JADX WARN: Finally extract failed */
    public final void g(Context context, AttributeSet attributeSet, int i16) {
        int i17;
        this.A = new i(getContext(), this, new Handler(Looper.getMainLooper()));
        AdaptedTextView adaptedTextView = new AdaptedTextView(context);
        adaptedTextView.setClickable(true);
        adaptedTextView.setFocusable(true);
        adaptedTextView.f201820g = new b(this);
        this.f201802f = adaptedTextView;
        this.f201804h = getWrappedTextView().getPaint();
        boolean z16 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ob5.a.f317757a, i16, 0);
        try {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i18 = -16777216;
            String string = null;
            int i19 = 0;
            int color = -16777216;
            int i26 = -1;
            int dimensionPixelSize = 15;
            int color2 = -16776961;
            int color3 = -7829368;
            while (i19 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i19);
                if (index == 0) {
                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 15);
                } else if (index == 3) {
                    color = typedArrayObtainStyledAttributes.getColor(index, i18);
                } else {
                    if (index == 23) {
                        setMaxLines(typedArrayObtainStyledAttributes.getBoolean(index, z16) ? 1 : this.f201810q);
                    } else if (index == 20) {
                        setLines(typedArrayObtainStyledAttributes.getInt(index, Integer.MAX_VALUE));
                    } else if (index == 7) {
                        setTextGravity(typedArrayObtainStyledAttributes.getInt(index, 16));
                    } else if (index == 13) {
                        setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f201811r));
                    } else if (index == 24) {
                        setSpacingAdd(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.f201815v));
                    } else if (index == 25) {
                        k(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 1), this.f201815v);
                    } else if (index == 15) {
                        setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f201813t));
                    } else if (index == 16) {
                        setMinHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f201814u));
                    } else if (index == 14) {
                        setMaxHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f201812s));
                    } else if (index == 19) {
                        setMaxLines(typedArrayObtainStyledAttributes.getInt(index, Integer.MAX_VALUE));
                    } else if (index == 17) {
                        string = typedArrayObtainStyledAttributes.getString(index);
                    } else if (index == 22) {
                        setWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1));
                    } else if (index == 21) {
                        setHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1));
                    } else if (index == 18) {
                        setHint(typedArrayObtainStyledAttributes.getText(index));
                    } else if (index == 4) {
                        color3 = typedArrayObtainStyledAttributes.getColor(index, -7829368);
                    } else {
                        if (index == 5) {
                            color2 = typedArrayObtainStyledAttributes.getColor(index, -16776961);
                        } else if (index == 6) {
                            i26 = typedArrayObtainStyledAttributes.getInt(index, i26);
                        } else {
                            i17 = i26;
                            if (index == 27) {
                                this.G = typedArrayObtainStyledAttributes.getBoolean(index, true);
                            }
                            i26 = i17;
                        }
                        i19++;
                        z16 = false;
                        i18 = -16777216;
                    }
                    i17 = i26;
                    i26 = i17;
                    i19++;
                    z16 = false;
                    i18 = -16777216;
                }
                i19++;
                z16 = false;
                i18 = -16777216;
            }
            int i27 = i26;
            typedArrayObtainStyledAttributes.recycle();
            setTextColor(color);
            setRawTextSize(dimensionPixelSize);
            setLinkTextColor(color2);
            setHintTextColor(color3);
            if (i27 == 1) {
                setEllipsize(TextUtils.TruncateAt.START);
            } else if (i27 == 2) {
                setEllipsize(TextUtils.TruncateAt.MIDDLE);
            } else if (i27 == 3) {
                setEllipsize(TextUtils.TruncateAt.END);
            }
            if (!TextUtils.isEmpty(string)) {
                b(string);
            }
            getWrappedTextView().setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }

    public final int getCurrentHintTextColor() {
        return this.f201806m != null ? this.f201809p : this.f201808o;
    }

    public final int getCurrentTextColor() {
        return this.f201808o;
    }

    public float getExtraEllipsizeWidth() {
        return this.F;
    }

    public CharSequence getHint() {
        return this.f201819z;
    }

    @Override // com.tencent.neattextview.textview.view.a
    public float getHorizontalOffset() {
        return ((this.D & 7) == 3 || this.f201800d == null) ? getPaddingLeft() : (getMeasuredWidth() - this.f201800d.s()[0]) / 2.0f;
    }

    @Override // com.tencent.neattextview.textview.view.a
    public rb5.a getLayout() {
        rb5.a aVar = this.f201799J;
        if (aVar != null) {
            return aVar;
        }
        c cVar = new c(this);
        this.f201799J = cVar;
        return cVar;
    }

    public int getLineCount() {
        rb5.c cVar = this.f201800d;
        if (cVar != null) {
            return cVar.f344095j.size();
        }
        return 0;
    }

    public int getLineHeight() {
        return Math.round((this.f201804h.getFontMetricsInt(null) * this.f201816w) + this.f201815v);
    }

    public float getLineSpacingExtra() {
        return this.f201815v;
    }

    public float getLineSpacingMultiplier() {
        return this.f201816w;
    }

    public int getMaxHeight() {
        return this.f201812s;
    }

    public int getMaxLines() {
        return this.f201810q;
    }

    public int getMaxWidth() {
        return this.f201811r;
    }

    @Override // com.tencent.neattextview.textview.view.a
    public f getOnDoubleClickListener() {
        return this.C;
    }

    public TextPaint getPaint() {
        return this.f201804h;
    }

    public int getTextGravity() {
        return this.D;
    }

    public float getTextSize() {
        return getPaint().getTextSize();
    }

    public float getVerticalOffset() {
        return ((this.D & 112) == 48 || this.f201800d == null) ? getPaddingTop() : (getMeasuredHeight() - this.f201800d.s()[1]) / 2.0f;
    }

    public TextView getWrappedTextView() {
        return this.f201802f;
    }

    public boolean h() {
        return this.B;
    }

    public rb5.a i(int i16, int i17) {
        if (TextUtils.isEmpty(this.f201817x)) {
            return null;
        }
        NeatLayout neatLayout = new NeatLayout(this.f201817x, null);
        neatLayout.r(getPaint(), i16, i17, getPaddingLeft(), getPaddingTop(), getLineHeight(), this.f201810q, this.E, this.F, this.G, this.D);
        return neatLayout;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    public void j(TextUtils.TruncateAt truncateAt, float f16) {
        this.F = f16;
        this.E = truncateAt;
        getWrappedTextView().setEllipsize(this.E);
        if (this.f201800d != null) {
            this.f201800d = null;
            requestLayout();
            invalidate();
        }
    }

    public void k(float f16, float f17) {
        this.f201815v = f16;
        this.f201816w = f17;
        getWrappedTextView().setLineSpacing(f16, f17);
        requestLayout();
        invalidate();
    }

    public void l(int i16, float f16) {
        Context context = getContext();
        setRawTextSize(TypedValue.applyDimension(i16, f16, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m() {
        /*
            r6 = this;
            android.content.res.ColorStateList r0 = r6.f201805i
            int[] r1 = r6.getDrawableState()
            r2 = 0
            int r0 = r0.getColorForState(r1, r2)
            int r1 = r6.f201808o
            r3 = 1
            if (r0 == r1) goto L14
            r6.f201808o = r0
            r0 = r3
            goto L15
        L14:
            r0 = r2
        L15:
            android.content.res.ColorStateList r1 = r6.f201807n
            if (r1 == 0) goto L2a
            int[] r4 = r6.getDrawableState()
            int r1 = r1.getColorForState(r4, r2)
            android.text.TextPaint r4 = r6.f201804h
            int r5 = r4.linkColor
            if (r1 == r5) goto L2a
            r4.linkColor = r1
            r0 = r3
        L2a:
            android.content.res.ColorStateList r1 = r6.f201806m
            if (r1 == 0) goto L47
            int[] r4 = r6.getDrawableState()
            int r1 = r1.getColorForState(r4, r2)
            int r2 = r6.f201809p
            if (r1 == r2) goto L47
            r6.f201809p = r1
            java.lang.CharSequence r1 = r6.f201817x
            if (r1 == 0) goto L48
            int r1 = r1.length()
            if (r1 != 0) goto L47
            goto L48
        L47:
            r3 = r0
        L48:
            if (r3 == 0) goto L4d
            r6.invalidate()
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.neattextview.textview.view.NeatTextView.m():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0257  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r31) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.neattextview.textview.view.NeatTextView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        boolean z16;
        float[] fArr;
        int i18;
        int i19;
        int i26;
        boolean z17;
        if (this.f201801e) {
            getWrappedTextView().measure(i16, i17);
            setMeasuredDimension(getWrappedTextView().getMeasuredWidth(), getWrappedTextView().getMeasuredHeight());
            return;
        }
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        if (size <= 0 && mode2 == 0) {
            size = getResources().getDisplayMetrics().widthPixels;
        }
        if (size2 <= 0 && mode2 == 0) {
            size2 = Integer.MAX_VALUE;
        }
        int i27 = this.f201811r;
        if (i27 > 0 && i27 < size) {
            size = i27;
        }
        int i28 = this.f201812s;
        if (i28 > 0 && i28 < size2) {
            size2 = i28;
        }
        float paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        float paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        CharSequence charSequence = TextUtils.isEmpty(this.f201817x) ? this.f201819z : this.f201817x;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = "";
            z16 = false;
            fArr = null;
        } else {
            h hVar = (h) K.get(f(charSequence.toString()));
            if (hVar != null) {
                fArr = hVar.f201830b;
                z17 = false;
            } else {
                g gVar = this.H;
                if (gVar != null && this.f201804h.getTextSize() == gVar.f201825d.getTextSize() && gVar.f201828g) {
                    fArr = gVar.f201827f;
                    z17 = true;
                } else {
                    z17 = true;
                    fArr = null;
                }
            }
            z16 = z17;
        }
        NeatLayout neatLayout = new NeatLayout(charSequence, fArr);
        this.f201800d = neatLayout;
        if (this.I == null) {
            i18 = size;
            neatLayout.r(getPaint(), paddingLeft, paddingTop, getPaddingLeft(), getPaddingTop(), getLineHeight(), this.f201810q, this.E, this.F, this.G, this.D);
            i19 = size2;
            i26 = mode2;
        } else {
            i18 = size;
            TextPaint paint = getPaint();
            float[] fArr2 = this.I;
            float paddingLeft2 = getPaddingLeft();
            float paddingTop2 = getPaddingTop();
            float lineHeight = getLineHeight();
            int i29 = this.f201810q;
            TextUtils.TruncateAt truncateAt = this.E;
            float f16 = this.F;
            boolean z18 = this.G;
            i19 = size2;
            int i36 = this.D;
            neatLayout.f344089d = new TextPaint(paint);
            neatLayout.f344101p = f16;
            neatLayout.f344097l = paddingLeft;
            neatLayout.f344098m = paddingLeft2;
            neatLayout.f344099n = paddingTop2;
            neatLayout.f344103r = i29;
            neatLayout.f344102q = truncateAt;
            neatLayout.f344100o = lineHeight;
            neatLayout.f344106u = null;
            neatLayout.f344104s = i36;
            CharSequence charSequence2 = neatLayout.f344086a;
            int length = charSequence2.length();
            if (neatLayout.f344090e == null) {
                float[] fArr3 = new float[length];
                neatLayout.f344090e = fArr3;
                paint.getTextWidths(neatLayout.f344087b, fArr3);
            }
            boolean[] zArr = new boolean[length];
            neatLayout.F = zArr;
            neatLayout.t(charSequence2, paint, zArr);
            neatLayout.u(paint);
            float[] fArr4 = new float[fArr2.length];
            for (int i37 = 0; i37 < fArr2.length; i37++) {
                fArr4[i37] = paddingLeft - fArr2[i37];
            }
            i26 = mode2;
            neatLayout.p(paint, fArr4, paddingLeft, paddingTop, lineHeight, i29, truncateAt, z18);
            neatLayout.q(truncateAt, f16, paint);
        }
        if (z16) {
            K.put(f(this.f201800d.f344087b), new h(this.f201801e, this.f201800d.f344090e));
        }
        e eVar = this.f201803g;
        rb5.c cVar = this.f201800d;
        eVar.getClass();
        eVar.f201823d = new WeakReference(cVar);
        float[] fArrS = this.f201800d.s();
        setMeasuredDimension(Math.max(mode == 1073741824 ? i18 : (int) Math.min(fArrS[0] + getPaddingLeft() + getPaddingRight(), this.f201811r), this.f201813t), Math.max(i26 == 1073741824 ? i19 : (int) Math.min(fArrS[1] + getPaddingTop() + getPaddingBottom(), this.f201812s), this.f201814u));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        i iVar = this.A;
        if (iVar == null || !iVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void postInvalidate() {
        super.postInvalidate();
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.E != truncateAt) {
            this.E = truncateAt;
            getWrappedTextView().setEllipsize(this.E);
            if (this.f201800d != null) {
                this.f201800d = null;
                requestLayout();
                invalidate();
            }
        }
    }

    public void setHeight(int i16) {
        this.f201812s = i16;
        getWrappedTextView().setMaxHeight(i16);
        requestLayout();
        invalidate();
    }

    public final void setHint(int i16) {
        setHint(getContext().getResources().getText(i16));
    }

    public final void setHintTextColor(int i16) {
        this.f201806m = ColorStateList.valueOf(i16);
        getWrappedTextView().setHintTextColor(i16);
        m();
    }

    public void setLineEndExtraWidths(float[] fArr) {
        this.I = fArr;
    }

    public void setLines(int i16) {
        this.f201810q = i16;
        getWrappedTextView().setLines(i16);
        requestLayout();
        invalidate();
    }

    public final void setLinkTextColor(int i16) {
        this.f201807n = ColorStateList.valueOf(i16);
        m();
    }

    public void setMaxHeight(int i16) {
        this.f201812s = i16;
        getWrappedTextView().setMaxHeight(i16);
        requestLayout();
        invalidate();
    }

    public void setMaxLines(int i16) {
        this.f201810q = i16;
        getWrappedTextView().setMaxLines(i16);
        requestLayout();
        invalidate();
    }

    public void setMaxWidth(int i16) {
        this.f201811r = i16;
        getWrappedTextView().setMaxWidth(i16);
        requestLayout();
        invalidate();
    }

    public void setMinHeight(int i16) {
        this.f201814u = i16;
        getWrappedTextView().setMinHeight(i16);
        requestLayout();
        invalidate();
    }

    public void setMinWidth(int i16) {
        this.f201813t = i16;
        getWrappedTextView().setMinWidth(i16);
        requestLayout();
        invalidate();
    }

    public void setNeatEnable(boolean z16) {
        this.B = z16;
    }

    public void setOnDoubleClickListener(f fVar) {
        this.C = fVar;
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        if (i16 != getPaddingLeft() || i18 != getPaddingRight() || i17 != getPaddingTop() || i19 != getPaddingBottom()) {
            this.f201800d = null;
        }
        super.setPadding(i16, i17, i18, i19);
        getWrappedTextView().setPadding(i16, i17, i18, i19);
        invalidate();
    }

    public void setSmartLetterEnable(boolean z16) {
        this.G = z16;
    }

    public void setSpacingAdd(int i16) {
        float f16 = i16;
        this.f201815v = f16;
        getWrappedTextView().setLineSpacing(f16, this.f201816w);
        requestLayout();
        invalidate();
    }

    public void setTextColor(int i16) {
        this.f201805i = ColorStateList.valueOf(i16);
        getWrappedTextView().setTextColor(i16);
        m();
    }

    public void setTextGravity(int i16) {
        getWrappedTextView().setGravity(i16);
        if ((8388615 & i16) == 0) {
            i16 |= 8388611;
        }
        if ((i16 & 112) == 0) {
            i16 |= 48;
        }
        this.D = i16;
    }

    public void setTextSize(float f16) {
        l(2, f16);
    }

    public void setWidth(int i16) {
        this.f201811r = i16;
        getWrappedTextView().setMaxWidth(i16);
        requestLayout();
        invalidate();
    }

    public final void setHint(CharSequence charSequence) {
        this.f201819z = TextUtils.stringOrSpannedString(charSequence);
        getWrappedTextView().setHint(this.f201819z);
        if (TextUtils.isEmpty(this.f201817x)) {
            e();
        }
    }

    public NeatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f201803g = new e(this, null);
        this.f201810q = Integer.MAX_VALUE;
        this.f201811r = Integer.MAX_VALUE;
        this.f201812s = Integer.MAX_VALUE;
        this.f201813t = 0;
        this.f201814u = 0;
        this.f201815v = 0.0f;
        this.f201816w = 1.0f;
        this.f201817x = "";
        TextView.BufferType bufferType = TextView.BufferType.NORMAL;
        this.f201818y = Spannable.Factory.getInstance();
        this.B = true;
        this.D = 8388659;
        this.G = true;
        g(context, attributeSet, 0);
    }

    public NeatTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f201803g = new e(this, null);
        this.f201810q = Integer.MAX_VALUE;
        this.f201811r = Integer.MAX_VALUE;
        this.f201812s = Integer.MAX_VALUE;
        this.f201813t = 0;
        this.f201814u = 0;
        this.f201815v = 0.0f;
        this.f201816w = 1.0f;
        this.f201817x = "";
        TextView.BufferType bufferType = TextView.BufferType.NORMAL;
        this.f201818y = Spannable.Factory.getInstance();
        this.B = true;
        this.D = 8388659;
        this.G = true;
        g(context, attributeSet, i16);
    }
}

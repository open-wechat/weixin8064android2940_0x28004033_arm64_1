package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.GetChars;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u00a2\u0006\u0004\b\u0019\u0010\u001aR*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@BX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0005\"\u0004\b\u0012\u0010\t\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/LiveMarqueeTextView;", "Landroid/view/View;", "", "value", "p", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "", "q", "I", "setTextColor", "(I)V", "textColor", "r", "setLineSpacing", "lineSpacing", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class LiveMarqueeTextView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final List f123720d;

    /* renamed from: e, reason: collision with root package name */
    public int f123721e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f123722f;

    /* renamed from: g, reason: collision with root package name */
    public float f123723g;

    /* renamed from: h, reason: collision with root package name */
    public float f123724h;

    /* renamed from: i, reason: collision with root package name */
    public ValueAnimator f123725i;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f123726m;

    /* renamed from: n, reason: collision with root package name */
    public final String f123727n;

    /* renamed from: o, reason: collision with root package name */
    public long f123728o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public float textSize;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public float lineSpacing;

    /* renamed from: s, reason: collision with root package name */
    public final long f123732s;

    /* renamed from: t, reason: collision with root package name */
    public final long f123733t;

    /* renamed from: u, reason: collision with root package name */
    public int f123734u;

    /* renamed from: v, reason: collision with root package name */
    public final int f123735v;

    /* renamed from: w, reason: collision with root package name */
    public Paint f123736w;

    /* renamed from: x, reason: collision with root package name */
    public final float f123737x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void a(LiveMarqueeTextView liveMarqueeTextView) {
        if (liveMarqueeTextView.f123734u < liveMarqueeTextView.f123735v + 1) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, liveMarqueeTextView.f123724h);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new vp(liveMarqueeTextView));
            valueAnimatorOfFloat.addListener(new xp(liveMarqueeTextView));
            valueAnimatorOfFloat.start();
            liveMarqueeTextView.f123725i = valueAnimatorOfFloat;
            return;
        }
        ValueAnimator valueAnimator = liveMarqueeTextView.f123726m;
        if (valueAnimator != null) {
            valueAnimator.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, liveMarqueeTextView.f123724h);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new yp(liveMarqueeTextView));
        valueAnimatorOfFloat2.addListener(new aq(liveMarqueeTextView));
        valueAnimatorOfFloat2.start();
        liveMarqueeTextView.f123726m = valueAnimatorOfFloat2;
    }

    private final void setLineSpacing(float f16) {
        this.lineSpacing = f16;
    }

    private final void setTextColor(int i16) {
        this.textColor = i16;
        this.f123722f.setColor(i16);
    }

    private final void setTextSize(float f16) {
        this.textSize = f16;
        this.f123722f.setTextSize(f16);
    }

    public final void b() {
        this.f123720d.clear();
        ValueAnimator valueAnimator = this.f123725i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f123726m;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f123734u = 1;
        this.f123721e = 0;
        this.f123723g = 0.0f;
        invalidate();
    }

    public final float getTextSize() {
        return this.textSize;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        this.f123725i = null;
        this.f123726m = null;
        setVisibility(8);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.onDraw(canvas);
        List list = this.f123720d;
        if (((ArrayList) list).isEmpty()) {
            canvas.restoreToCount(iSaveLayer);
            return;
        }
        int i16 = this.f123734u;
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = this.f123721e + i17;
            float height = getHeight();
            float f16 = this.f123724h;
            float f17 = (((height + f16) - (((this.f123734u - i17) - 1) * f16)) - (this.lineSpacing / 2)) - this.f123723g;
            if (f17 >= 0.0f && f17 <= getHeight() + this.lineSpacing + this.f123724h && i18 < ((ArrayList) list).size()) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = getContext();
                CharSequence charSequence = (CharSequence) ((ArrayList) list).get(i18);
                ((w90.e) xVar).getClass();
                SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequence);
                TextPaint textPaint = new TextPaint(this.f123722f);
                float fMeasureText = textPaint.measureText("...");
                float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                float desiredWidth = Layout.getDesiredWidth(spannableStringI, 0, spannableStringI.length(), textPaint);
                Spanned spannedAppend = spannableStringI;
                if (desiredWidth > width) {
                    int length = spannableStringI.length();
                    while (length > 0 && Layout.getDesiredWidth(spannableStringI, 0, length, textPaint) + fMeasureText > width) {
                        length--;
                    }
                    spannedAppend = new SpannableStringBuilder(spannableStringI.subSequence(0, length)).append((CharSequence) "...");
                }
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannedAppend, 0, ((GetChars) spannedAppend).length(), new TextPaint(textPaint), (getWidth() - getPaddingLeft()) - getPaddingRight()).build();
                kotlin.jvm.internal.o.f(staticLayoutBuild, "build(...)");
                canvas.save();
                canvas.translate(getPaddingLeft(), f17 - staticLayoutBuild.getHeight());
                staticLayoutBuild.draw(canvas);
                canvas.restore();
            }
        }
        if (this.f123735v > 1 && (paint = this.f123736w) != null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), this.f123737x, paint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        Paint paint = this.f123722f;
        this.f123724h = Math.abs(paint.getFontMetrics().bottom - paint.getFontMetrics().top) + this.lineSpacing;
        setMeasuredDimension(View.MeasureSpec.getSize(i16), (int) (this.f123724h * this.f123735v));
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Paint paint = new Paint();
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f123737x, 0, -1, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f123736w = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMarqueeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123720d = new ArrayList();
        Paint paint = new Paint();
        this.f123722f = paint;
        String str = "LiveMarqueeTextView_" + hashCode();
        this.f123727n = str;
        this.textSize = 40.0f;
        this.textColor = -16777216;
        this.lineSpacing = 20.0f;
        this.f123732s = 1000L;
        this.f123733t = 800L;
        this.f123734u = 1;
        this.f123735v = 3;
        this.f123737x = 100.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12.q2.f225570h, i16, 0);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setTextSize(typedArrayObtainStyledAttributes.getDimension(1, 40.0f));
            setTextColor(typedArrayObtainStyledAttributes.getColor(0, -16777216));
            setLineSpacing(typedArrayObtainStyledAttributes.getDimension(2, 20.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        setTextSize(this.textSize * is4.a.j(context));
        paint.setAntiAlias(true);
        paint.setTextSize(this.textSize);
        paint.setColor(this.textColor);
        x52.nl nlVar = x52.nl.f420402a;
        long jIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.A).getValue()).p()).intValue();
        this.f123732s = jIntValue;
        long jIntValue2 = ((Number) ((o32.g) ((oh5.n) x52.nl.f420602z).getValue()).p()).intValue();
        this.f123733t = jIntValue2;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.f420586x).getValue()).p()).intValue();
        this.f123735v = iIntValue;
        com.tencent.mm.sdk.platformtools.m2.j(str, "firstScrollInterval: " + jIntValue + ", scrollInterval: " + jIntValue2 + ", maxVisibleCount: " + iIntValue, null);
    }
}

package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import di5.a;
import di5.l;
import java.util.ArrayList;
import java.util.List;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010*\u001a\u00020)\u00a2\u0006\u0004\b+\u0010,J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R*\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R)\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00180\u00178\u0006\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\u00a8\u0006-"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/AdjustSeekBar;", "Landroid/view/View;", "", "enabled", "Loh5/f0;", "setEnabled", "", "value", "d", "F", "getProgress", "()F", "setProgress", "(F)V", "progress", "Lkotlin/Function0;", "e", "Ldi5/a;", "getOnProgressStartChangeCallback", "()Ldi5/a;", "setOnProgressStartChangeCallback", "(Ldi5/a;)V", "onProgressStartChangeCallback", "", "Lkotlin/Function1;", "f", "Ljava/util/List;", "getOnProgressChangedCallback", "()Ljava/util/List;", "onProgressChangedCallback", "g", "Ldi5/l;", "getOnProgressConfirmCallback", "()Ldi5/l;", "setOnProgressConfirmCallback", "(Ldi5/l;)V", "onProgressConfirmCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AdjustSeekBar extends View {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public float progress;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a onProgressStartChangeCallback;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final List onProgressChangedCallback;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public l onProgressConfirmCallback;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f65277h;

    /* renamed from: i, reason: collision with root package name */
    public final float f65278i;

    /* renamed from: m, reason: collision with root package name */
    public final float f65279m;

    /* renamed from: n, reason: collision with root package name */
    public final float f65280n;

    /* renamed from: o, reason: collision with root package name */
    public final int f65281o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f65282p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f65283q;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f65284r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f65285s;

    /* renamed from: t, reason: collision with root package name */
    public float f65286t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final List<l> getOnProgressChangedCallback() {
        return this.onProgressChangedCallback;
    }

    public final l getOnProgressConfirmCallback() {
        return this.onProgressConfirmCallback;
    }

    public final a getOnProgressStartChangeCallback() {
        return this.onProgressStartChangeCallback;
    }

    public final float getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float width2 = getWidth() / 2.0f;
        float height2 = getHeight() / 2.0f;
        float f16 = this.f65278i;
        float f17 = 2;
        float f18 = (height - f16) / f17;
        RectF rectF = this.f65285s;
        rectF.set(0.0f, f18, width, f18 + f16);
        Paint paint = this.f65282p;
        float f19 = this.f65279m;
        canvas.drawRoundRect(rectF, f19, f19, paint);
        Paint paint2 = this.f65284r;
        boolean z16 = this.f65277h;
        if (z16) {
            canvas.drawCircle(width2, height2, m.a(a3.f181960a).getDisplayMetrics().density * 3.0f, paint2);
        }
        float f26 = this.f65280n;
        float width3 = z16 ? ((this.progress * (getWidth() - (f26 * f17))) / f17) + width2 : ((getWidth() - (f17 * f26)) * this.progress) + f26;
        if (!z16) {
            rectF.set(0.0f, f18, width3, f16 + f18);
        } else if (this.progress > 0.0f) {
            rectF.set(width2, f18, width3, f16 + f18);
        } else {
            rectF.set(width3, f18, width2, f16 + f18);
        }
        canvas.drawRoundRect(rectF, f19, f19, paint2);
        canvas.drawCircle(width3, height2, f26, this.f65283q);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc A[PHI: r1
  0x00dc: PHI (r1v19 float) = (r1v14 float), (r1v20 float) binds: [B:49:0x00d9, B:43:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.AdjustSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        if (z16 == isEnabled()) {
            return;
        }
        setAlpha(z16 ? 1.0f : 0.15f);
        super.setEnabled(z16);
    }

    public final void setOnProgressConfirmCallback(l lVar) {
        this.onProgressConfirmCallback = lVar;
    }

    public final void setOnProgressStartChangeCallback(a aVar) {
        this.onProgressStartChangeCallback = aVar;
    }

    public final void setProgress(float f16) {
        this.progress = f16;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustSeekBar(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.onProgressChangedCallback = new ArrayList();
        float f16 = m.a(a3.f181960a).getDisplayMetrics().density * 2.0f;
        this.f65278i = f16;
        float f17 = m.a(a3.f181960a).getDisplayMetrics().density * 2.0f;
        this.f65279m = f17;
        int color = getResources().getColor(R.color.a6i);
        int color2 = getResources().getColor(R.color.acj);
        float f18 = m.a(a3.f181960a).getDisplayMetrics().density * 6.0f;
        this.f65280n = f18;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f65282p = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.f65283q = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        this.f65284r = paint3;
        this.f65285s = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ps0.l.f330457a, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f65277h = typedArrayObtainStyledAttributes.getBoolean(0, this.f65277h);
        this.f65278i = typedArrayObtainStyledAttributes.getDimension(5, f16);
        this.f65279m = typedArrayObtainStyledAttributes.getDimension(4, f17);
        int color3 = typedArrayObtainStyledAttributes.getColor(3, color);
        int color4 = typedArrayObtainStyledAttributes.getColor(2, color2);
        int color5 = typedArrayObtainStyledAttributes.getColor(6, -1);
        this.f65280n = typedArrayObtainStyledAttributes.getDimension(7, f18);
        this.f65281o = typedArrayObtainStyledAttributes.getInteger(1, this.f65281o);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(color3);
        paint2.setColor(color5);
        paint3.setColor(color4);
    }
}

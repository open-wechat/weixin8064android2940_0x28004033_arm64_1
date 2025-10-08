package com.tencent.mm.plugin.mv.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Range;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import eb3.h;
import ji5.p;
import kb3.b0;
import kb3.c0;
import kb3.m;
import kb3.q;
import kb3.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002&5B'\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00102\u001a\u00020\u0002\u00a2\u0006\u0004\b3\u00104R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR*\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\tR\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0005\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR*\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001b8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010%\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,\u00a8\u00066"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/widget/RangeSliderView;", "Landroid/widget/FrameLayout;", "", "value", "d", "I", "getStart", "()I", "setStart", "(I)V", "start", "e", "getEnd", "setEnd", "end", "f", "getProgress", "setProgress", "progress", "g", "getMinWidth", "setMinWidth", "minWidth", "h", "getMaxEnd", "setMaxEnd", "maxEnd", "", "i", "Z", "isActive", "()Z", "setActive", "(Z)V", ExifInterface.LONGITUDE_EAST, "getKeepSizeOnStartChanged", "setKeepSizeOnStartChanged", "keepSizeOnStartChanged", "Lkb3/b0;", "F", "Lkb3/b0;", "getCallback", "()Lkb3/b0;", "setCallback", "(Lkb3/b0;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "kb3/c0", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RangeSliderView extends FrameLayout {
    public Range A;
    public final int[] B;
    public RecyclerView C;
    public int D;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean keepSizeOnStartChanged;

    /* renamed from: F, reason: from kotlin metadata */
    public b0 callback;
    public float G;
    public q2 H;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int start;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int end;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int progress;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int minWidth;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int maxEnd;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isActive;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f143216m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f143217n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f143218o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f143219p;

    /* renamed from: q, reason: collision with root package name */
    public final int f143220q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f143221r;

    /* renamed from: s, reason: collision with root package name */
    public float f143222s;

    /* renamed from: t, reason: collision with root package name */
    public int f143223t;

    /* renamed from: u, reason: collision with root package name */
    public int f143224u;

    /* renamed from: v, reason: collision with root package name */
    public c0 f143225v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f143226w;

    /* renamed from: x, reason: collision with root package name */
    public final Path f143227x;

    /* renamed from: y, reason: collision with root package name */
    public final RectF f143228y;

    /* renamed from: z, reason: collision with root package name */
    public final float f143229z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeSliderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int a(int i16) {
        return (int) (getResources().getDisplayMetrics().density * i16);
    }

    public final boolean b(int i16, boolean z16) {
        RecyclerView recyclerView;
        c0 c0Var = this.f143225v;
        if (c0Var == c0.f288177e) {
            int iF = p.f(this.f143223t + i16, 0, this.end - this.minWidth);
            int i17 = this.start;
            if (iF != i17) {
                setStart(iF);
                b0 b0Var = this.callback;
                if (b0Var != null) {
                    m mVar = (m) b0Var;
                    kb3.o oVar = mVar.f288228a;
                    long widthPerMills = (long) (iF / oVar.f288237e.getWidthPerMills());
                    q qVar = (q) oVar.f288236d;
                    qVar.getClass();
                    StringBuilder sb6 = new StringBuilder("onTrackStartChanged: index=");
                    int i18 = mVar.f288229b;
                    sb6.append(i18);
                    sb6.append(", time=");
                    sb6.append(widthPerMills);
                    m2.j("MicroMsg.MvTracksEditView", sb6.toString(), null);
                    u callback = qVar.f288243a.getCallback();
                    if (callback != null) {
                        ((h) callback).b(i18, widthPerMills);
                    }
                    m2.j("MicroMsg.MvTracksAdapter", "onRangeStartChanged: " + iF, null);
                }
                this.f143226w = false;
                if (z16) {
                    c(iF - i17);
                } else if (!this.keepSizeOnStartChanged && (recyclerView = this.C) != null) {
                    recyclerView.scrollBy(-(iF - i17), 0);
                }
                return true;
            }
            if (!this.f143226w && (i17 == 0 || this.end - i17 <= this.minWidth)) {
                performHapticFeedback(0, 2);
                this.f143226w = true;
            }
        } else if (c0Var == c0.f288178f) {
            int iF2 = p.f(this.f143224u + i16, this.start + this.minWidth, this.maxEnd);
            int i19 = this.end;
            if (iF2 != i19) {
                setEnd(iF2);
                b0 b0Var2 = this.callback;
                if (b0Var2 != null) {
                    m mVar2 = (m) b0Var2;
                    float f16 = mVar2.f288230c.f292775d + iF2;
                    kb3.o oVar2 = mVar2.f288228a;
                    long widthPerMills2 = (long) (f16 / oVar2.f288237e.getWidthPerMills());
                    q qVar2 = (q) oVar2.f288236d;
                    qVar2.getClass();
                    StringBuilder sb7 = new StringBuilder("onTrackEndChanged: index=");
                    int i26 = mVar2.f288229b;
                    sb7.append(i26);
                    sb7.append(", time=");
                    sb7.append(widthPerMills2);
                    m2.j("MicroMsg.MvTracksEditView", sb7.toString(), null);
                    u callback2 = qVar2.f288243a.getCallback();
                    if (callback2 != null) {
                        ((h) callback2).b(i26, widthPerMills2);
                    }
                    m2.j("MicroMsg.MvTracksAdapter", "onRangeEndChanged: " + iF2, null);
                }
                this.f143226w = false;
                if (z16) {
                    c(iF2 - i19);
                }
                return true;
            }
            if (!this.f143226w && (i19 >= this.maxEnd || i19 - this.start <= this.minWidth)) {
                performHapticFeedback(0, 2);
                this.f143226w = true;
            }
        }
        return false;
    }

    public final void c(int i16) {
        RecyclerView recyclerView = this.C;
        if (recyclerView != null) {
            if (i16 < 0) {
                if (this.f143225v == c0.f288177e) {
                    recyclerView.setTranslationX(recyclerView.getTranslationX() + (-i16));
                } else {
                    recyclerView.scrollBy(i16, 0);
                }
            } else if (recyclerView.getTranslationX() > 0.0f) {
                recyclerView.setTranslationX(recyclerView.getTranslationX() + (-i16));
            } else {
                recyclerView.scrollBy(i16, 0);
            }
            this.D += i16;
        }
    }

    public final boolean d() {
        return this.f143225v == c0.f288177e && this.keepSizeOnStartChanged;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.save();
        canvas.clipPath(this.f143227x);
        if (d()) {
            canvas.translate(-this.f143223t, 0.0f);
        } else {
            canvas.translate(-this.start, 0.0f);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.isActive) {
            if (this.f143225v == c0.f288176d) {
                int i16 = this.progress;
                int i17 = this.start;
                canvas.drawRect(i16 - i17, 0.0f, (i16 - i17) + this.f143220q, canvas.getHeight(), this.f143219p);
            }
            Drawable drawable = this.f143216m;
            float f16 = drawable.getBounds().right;
            float f17 = -this.f143221r.top;
            Drawable drawable2 = this.f143217n;
            float f18 = drawable2.getBounds().left;
            Paint paint = this.f143218o;
            canvas.drawRect(f16, f17, f18, 0.0f, paint);
            canvas.drawRect(drawable.getBounds().right, canvas.getHeight(), drawable2.getBounds().left, r7.bottom + canvas.getHeight(), paint);
            drawable.draw(canvas);
            drawable2.draw(canvas);
        }
    }

    public final b0 getCallback() {
        return this.callback;
    }

    public final int getEnd() {
        return this.end;
    }

    public final boolean getKeepSizeOnStartChanged() {
        return this.keepSizeOnStartChanged;
    }

    public final int getMaxEnd() {
        return this.maxEnd;
    }

    public final int getMinWidth() {
        return this.minWidth;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getStart() {
        return this.start;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x000f, code lost:
    
        r0 = null;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            r2 = this;
            super.onAttachedToWindow()
            android.view.ViewParent r0 = r2.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto Le
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L25
            boolean r1 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r1 == 0) goto L1a
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r2.C = r0
            return
        L1a:
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto Le
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto Lf
        L25:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "RangeSliderView should be used inside a RecyclerView"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.widget.RangeSliderView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q2 q2Var = this.H;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.H = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i19 - i17;
        boolean zD = d();
        RectF rectF = this.f143228y;
        if (zD) {
            int i27 = this.start;
            int i28 = this.f143223t;
            rectF.left = i27 - i28;
            rectF.right = this.end - i28;
        } else {
            rectF.left = 0.0f;
            rectF.right = this.end - this.start;
        }
        rectF.top = 0.0f;
        rectF.bottom = i26;
        Path path = this.f143227x;
        path.reset();
        float f16 = this.f143229z;
        path.addRoundRect(rectF, new float[]{f16, f16, f16, f16, f16, f16, f16, f16}, Path.Direction.CW);
        Rect rect = this.f143221r;
        float f17 = rect.top + i26 + rect.bottom;
        Drawable drawable = this.f143216m;
        int intrinsicHeight = (int) ((f17 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
        if (d()) {
            int i29 = this.start;
            int i36 = this.f143223t;
            drawable.setBounds((i29 - i36) - rect.left, -rect.top, (i29 - i36) + intrinsicHeight, rect.bottom + i26);
        } else {
            drawable.setBounds(-rect.left, -rect.top, intrinsicHeight, rect.bottom + i26);
        }
        Drawable drawable2 = this.f143217n;
        int intrinsicHeight2 = (int) ((f17 / drawable2.getIntrinsicHeight()) * drawable2.getIntrinsicWidth());
        if (d()) {
            int i37 = this.end;
            int i38 = this.f143223t;
            drawable2.setBounds((i37 - i38) - intrinsicHeight2, -rect.top, (i37 - i38) + rect.right, i26 + rect.bottom);
        } else {
            int i39 = this.end;
            int i46 = this.start;
            drawable2.setBounds((i39 - i46) - intrinsicHeight2, -rect.top, (i39 - i46) + rect.right, i26 + rect.bottom);
        }
        View childAt = getChildAt(0);
        o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.mv.ui.widget.MvFrameListView");
        MvFrameListView mvFrameListView = (MvFrameListView) childAt;
        mvFrameListView.setDrawStart(this.start);
        mvFrameListView.setDrawEnd(this.end);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (d()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.end - this.f143223t, 1073741824), i17);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.end - this.start, 1073741824), i17);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        RecyclerView recyclerView = this.C;
        if (recyclerView != null) {
            recyclerView.getLocationOnScreen(this.B);
            this.A = new Range(Float.valueOf(r5[0] + (getResources().getDisplayMetrics().density * 40.0f)), Float.valueOf((r5[0] + recyclerView.getWidth()) - (getResources().getDisplayMetrics().density * 40.0f)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.widget.RangeSliderView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setActive(boolean z16) {
        this.isActive = z16;
        invalidate();
    }

    public final void setCallback(b0 b0Var) {
        this.callback = b0Var;
    }

    public final void setEnd(int i16) {
        if (i16 < 0) {
            this.end = 0;
        } else {
            this.end = i16;
        }
        requestLayout();
    }

    public final void setKeepSizeOnStartChanged(boolean z16) {
        this.keepSizeOnStartChanged = z16;
    }

    public final void setMaxEnd(int i16) {
        this.maxEnd = i16;
    }

    public final void setMinWidth(int i16) {
        this.minWidth = i16;
    }

    public final void setProgress(int i16) {
        this.progress = p.f(i16, this.start, this.end);
        postInvalidate();
    }

    public final void setStart(int i16) {
        if (i16 < 0) {
            this.start = 0;
        } else {
            this.start = i16;
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeSliderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f143216m = new BitmapDrawable(getResources(), x.Y(R.raw.music_mv_slider_left_bar, getResources().getDisplayMetrics().density));
        this.f143217n = new BitmapDrawable(getResources(), x.Y(R.raw.music_mv_slider_right_bar, getResources().getDisplayMetrics().density));
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.f143218o = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-1761607681);
        paint2.setStyle(Paint.Style.FILL);
        this.f143219p = paint2;
        this.f143220q = a(2);
        this.f143221r = new Rect(a(2), a(2), a(2), a(2));
        this.f143222s = -1.0f;
        this.f143225v = c0.f288176d;
        this.f143227x = new Path();
        this.f143228y = new RectF();
        this.f143229z = getResources().getDisplayMetrics().density * 4.0f;
        Float fValueOf = Float.valueOf(0.0f);
        this.A = new Range(fValueOf, fValueOf);
        this.B = new int[2];
        setClipToPadding(false);
        setClipChildren(false);
    }
}

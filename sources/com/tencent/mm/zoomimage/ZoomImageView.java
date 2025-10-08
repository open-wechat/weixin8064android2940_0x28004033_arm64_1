package com.tencent.mm.zoomimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import bb5.a;
import bb5.b;
import bb5.c;
import bb5.d;
import bb5.g;
import cb5.f0;
import cb5.g0;
import cb5.j0;
import cb5.m;
import cb5.q;
import db5.c0;
import db5.e0;
import db5.n;
import eb5.a1;
import eb5.n0;
import eb5.t0;
import eb5.u0;
import eb5.v0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wa5.h;
import wa5.i;
import wa5.k;
import ya5.e;
import za5.f;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010X\u001a\u00020W\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y\u0012\b\b\u0002\u0010[\u001a\u00020?\u00a2\u0006\u0004\b\\\u0010]J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R.\u00102\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010>\u001a\u0002032\u0006\u0010+\u001a\u0002038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u00105\u001a\u0004\b<\u00107\"\u0004\b=\u00109R*\u0010F\u001a\u00020?2\u0006\u0010+\u001a\u00020?8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0011\u0010H\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\bG\u0010\u0014R\u0011\u0010J\u001a\u00020\u00168F\u00a2\u0006\u0006\u001a\u0004\bI\u0010\u001aR(\u0010P\u001a\u0004\u0018\u00010K2\b\u0010+\u001a\u0004\u0018\u00010K8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010V\u001a\u0004\u0018\u00010Q2\b\u0010+\u001a\u0004\u0018\u00010Q8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U\u00a8\u0006^"}, d2 = {"Lcom/tencent/mm/zoomimage/ZoomImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/graphics/drawable/Drawable;", "drawable", "Loh5/f0;", "setImageDrawable", "Landroid/net/Uri;", "uri", "setImageURI", "Landroid/widget/ImageView$ScaleType;", "scaleType", "setScaleType", "getScaleType", "Landroid/graphics/Matrix;", "matrix", "setImageMatrix", "Lbb5/g;", "f", "Lbb5/g;", "get_zoomableEngine", "()Lbb5/g;", "_zoomableEngine", "Lya5/e;", "g", "Lya5/e;", "get_subsamplingEngine", "()Lya5/e;", "_subsamplingEngine", "Lkotlinx/coroutines/x0;", "h", "Lkotlinx/coroutines/x0;", "getCoroutineScope", "()Lkotlinx/coroutines/x0;", "setCoroutineScope", "(Lkotlinx/coroutines/x0;)V", "coroutineScope", "Lwa5/k;", "q", "Lwa5/k;", "getLogger", "()Lwa5/k;", "logger", "Lbb5/c;", "value", "r", "Lbb5/c;", "getScrollBar", "()Lbb5/c;", "setScrollBar", "(Lbb5/c;)V", "scrollBar", "", "s", "F", "getRoundCornerRadius", "()F", "setRoundCornerRadius", "(F)V", "roundCornerRadius", "t", "getStrokeWidth", "setStrokeWidth", "strokeWidth", "", "u", "I", "getStrokeColor", "()I", "setStrokeColor", "(I)V", "strokeColor", "getZoomable", "zoomable", "getSubsampling", "subsampling", "Lbb5/b;", "getOnViewTapListener", "()Lbb5/b;", "setOnViewTapListener", "(Lbb5/b;)V", "onViewTapListener", "Lbb5/a;", "getOnViewLongPressListener", "()Lbb5/a;", "setOnViewLongPressListener", "(Lbb5/a;)V", "onViewLongPressListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "zoomimage-view_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class ZoomImageView extends AppCompatImageView {

    /* renamed from: f, reason: from kotlin metadata */
    public final g _zoomableEngine;

    /* renamed from: g, reason: from kotlin metadata */
    public final e _subsamplingEngine;

    /* renamed from: h, reason: from kotlin metadata */
    public x0 coroutineScope;

    /* renamed from: i */
    public final f0 f201521i;

    /* renamed from: m */
    public final f f201522m;

    /* renamed from: n */
    public final Matrix f201523n;

    /* renamed from: o */
    public ImageView.ScaleType f201524o;

    /* renamed from: p */
    public q f201525p;

    /* renamed from: q, reason: from kotlin metadata */
    public final k logger;

    /* renamed from: r, reason: from kotlin metadata */
    public c scrollBar;

    /* renamed from: s, reason: from kotlin metadata */
    public float roundCornerRadius;

    /* renamed from: t, reason: from kotlin metadata */
    public float strokeWidth;

    /* renamed from: u, reason: from kotlin metadata */
    public int strokeColor;

    /* renamed from: v */
    public final Paint f201531v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        g gVar = this._zoomableEngine;
        return gVar != null && gVar.a(true, i16);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        g gVar = this._zoomableEngine;
        return gVar != null && gVar.a(false, i16);
    }

    public final x0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public final k getLogger() {
        return this.logger;
    }

    public final a getOnViewLongPressListener() {
        this.f201521i.getClass();
        return null;
    }

    public final b getOnViewTapListener() {
        this.f201521i.getClass();
        return null;
    }

    public final float getRoundCornerRadius() {
        return this.roundCornerRadius;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        if (this._zoomableEngine != null) {
            return this.f201524o;
        }
        ImageView.ScaleType scaleType = super.getScaleType();
        o.f(scaleType, "getScaleType(...)");
        return scaleType;
    }

    public final c getScrollBar() {
        return this.scrollBar;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final e getSubsampling() {
        e eVar = this._subsamplingEngine;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("subsampling not initialized");
    }

    public final g getZoomable() {
        g gVar = this._zoomableEngine;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("zoomable not initialized");
    }

    public final e get_subsamplingEngine() {
        return this._subsamplingEngine;
    }

    public final g get_zoomableEngine() {
        return this._zoomableEngine;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        x0 x0VarA = y0.a(f3Var);
        this.coroutineScope = x0VarA;
        l.d(x0VarA, ((yk5.a) f3Var).f437514h, null, new ua5.b(this, null), 2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x0 x0Var = this.coroutineScope;
        if (x0Var != null) {
            y0.d(x0Var, "onDetachedFromWindow", null, 2, null);
        }
        this.coroutineScope = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00ac  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r34) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.zoomimage.ZoomImageView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        g gVar = this._zoomableEngine;
        if (gVar == null) {
            return;
        }
        long j16 = ((wa5.g) ((g3) gVar.f14121o).getValue()).f390240a;
        long jA = h.a((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (wa5.g.a(jA, j16)) {
            return;
        }
        ((g3) gVar.f14110d).i(new wa5.g(jA));
        a1 a1Var = gVar.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (wa5.g.a(a1Var.f220155e, jA)) {
            return;
        }
        a1Var.f220155e = jA;
        a1Var.f220151a.a(new n0(a1Var, jA));
        a1.e(a1Var, "containerSizeChanged", false, 2, null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        f0 f0Var = this.f201521i;
        f0Var.getClass();
        j0 j0Var = f0Var.f21903a;
        j0Var.getClass();
        cb5.b bVar = j0Var.f21946c;
        bVar.getClass();
        try {
            int action = event.getAction() & 255;
            cb5.a aVar = bVar.f21863a;
            if (action == 0) {
                g0 g0Var = (g0) aVar;
                g0Var.getClass();
                if (event.getPointerCount() == 1) {
                    j0 j0Var2 = g0Var.f21912a;
                    j0Var2.f21944a = false;
                    j0Var2.f21945b = false;
                }
                di5.l lVar = g0Var.f21913b;
                if (lVar != null) {
                    lVar.invoke(event);
                }
            } else if (action == 1) {
                g0 g0Var2 = (g0) aVar;
                g0Var2.getClass();
                if (event.getPointerCount() == 1) {
                    j0 j0Var3 = g0Var2.f21912a;
                    if (j0Var3.f21944a && !j0Var3.f21945b) {
                        g0Var2.f21914c.invoke(event);
                    }
                }
                di5.l lVar2 = g0Var2.f21915d;
                if (lVar2 != null) {
                    lVar2.invoke(event);
                }
            } else if (action == 3) {
                g0 g0Var3 = (g0) aVar;
                g0Var3.getClass();
                di5.l lVar3 = g0Var3.f21916e;
                if (lVar3 != null) {
                    lVar3.invoke(event);
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        GestureDetector gestureDetector = j0Var.f21947d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/zoomimage/view/zoom/internal/UnifiedGestureDetector", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/zoomimage/view/zoom/internal/UnifiedGestureDetector", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        m mVar = j0Var.f21948e;
        mVar.getClass();
        try {
            mVar.a(event);
        } catch (IllegalArgumentException unused2) {
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r() {
        /*
            r7 = this;
            bb5.g r0 = r7._zoomableEngine
            if (r0 != 0) goto L5
            return
        L5:
            android.graphics.drawable.Drawable r1 = r7.getDrawable()
            r2 = 0
            if (r1 == 0) goto L2a
            int r3 = r1.getIntrinsicWidth()
            int r1 = r1.getIntrinsicHeight()
            long r3 = wa5.h.a(r3, r1)
            wa5.g r1 = new wa5.g
            r1.<init>(r3)
            boolean r3 = wa5.h.c(r3)
            if (r3 == 0) goto L24
            goto L25
        L24:
            r1 = r2
        L25:
            if (r1 == 0) goto L2a
            long r3 = r1.f390240a
            goto L2e
        L2a:
            int r1 = wa5.g.f390239c
            long r3 = wa5.g.f390238b
        L2e:
            kotlinx.coroutines.flow.i2 r1 = r0.f14111e
            wa5.g r5 = new wa5.g
            r5.<init>(r3)
            kotlinx.coroutines.flow.g3 r1 = (kotlinx.coroutines.flow.g3) r1
            r1.i(r5)
            eb5.a1 r0 = r0.f14109c
            r0.getClass()
            wa5.b.d()
            long r5 = r0.f220156f
            boolean r1 = wa5.g.a(r5, r3)
            if (r1 != 0) goto L5d
            r0.f220156f = r3
            eb5.q0 r1 = new eb5.q0
            r1.<init>(r0, r3)
            wa5.k r3 = r0.f220151a
            r3.a(r1)
            r1 = 0
            r3 = 2
            java.lang.String r4 = "contentSizeChanged"
            eb5.a1.e(r0, r4, r1, r3, r2)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.zoomimage.ZoomImageView.r():void");
    }

    public final void setCoroutineScope(x0 x0Var) {
        this.coroutineScope = x0Var;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        super.setImageDrawable(drawable);
        if (drawable2 != getDrawable()) {
            r();
        }
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        k kVar = this.logger;
        kVar.getClass();
        kVar.c(i.f390244g, "ZoomImageView. setImageMatrix() is intercepted");
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        Drawable drawable = getDrawable();
        super.setImageURI(uri);
        if (drawable != getDrawable()) {
            r();
        }
    }

    public final void setOnViewLongPressListener(a aVar) {
        this.f201521i.getClass();
    }

    public final void setOnViewTapListener(b bVar) {
        this.f201521i.getClass();
    }

    public final void setRoundCornerRadius(float f16) {
        this.roundCornerRadius = f16;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        o.g(scaleType, "scaleType");
        g gVar = this._zoomableEngine;
        if (gVar == null) {
            super.setScaleType(scaleType);
            return;
        }
        this.f201524o = scaleType;
        gVar.f(ab5.c.d(scaleType));
        gVar.d(ab5.c.c(scaleType));
    }

    public final void setScrollBar(c cVar) {
        if (o.b(this.scrollBar, cVar)) {
            return;
        }
        this.scrollBar = cVar;
        q qVar = this.f201525p;
        if (qVar != null) {
            qVar.f21984h.a();
        }
        this.f201525p = null;
        c cVar2 = this.scrollBar;
        if (cVar2 != null) {
            this.f201525p = new q(this, cVar2, getZoomable());
        }
    }

    public final void setStrokeColor(int i16) {
        this.strokeColor = i16;
        this.f201531v.setColor(i16);
    }

    public final void setStrokeWidth(float f16) {
        this.strokeWidth = f16;
        this.f201531v.setStrokeWidth(f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomImageView(Context context, AttributeSet attributeSet, int i16) {
        e0 e0Var;
        db5.b bVar;
        n nVar;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f201523n = new Matrix();
        k kVar = new k("ZoomImageView", null, null, 6, null);
        this.logger = kVar;
        this.scrollBar = c.f14096d;
        Paint paint = new Paint();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.strokeWidth);
        paint.setColor(this.strokeColor);
        paint.setXfermode(null);
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(null);
        }
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f201531v = paint;
        ImageView.ScaleType scaleType = super.getScaleType();
        super.setScaleType(ImageView.ScaleType.MATRIX);
        o.d(scaleType);
        this.f201524o = scaleType;
        g gVar = new g(kVar, this);
        gVar.f(ab5.c.d(scaleType));
        gVar.d(ab5.c.c(scaleType));
        boolean z16 = gVar.f14108b.getLayoutDirection() == 1;
        ((g3) gVar.f14115i).i(Boolean.valueOf(z16));
        a1 a1Var = gVar.f14109c;
        a1Var.getClass();
        wa5.b.d();
        if (a1Var.f220160j != z16) {
            a1Var.f220160j = z16;
            a1Var.f220151a.a(new t0(a1Var, z16));
            a1.e(a1Var, "rtlLayoutDirectionChanged", false, 2, null);
        }
        e eVar = new e(gVar);
        this._subsamplingEngine = eVar;
        this._zoomableEngine = gVar;
        this.f201522m = new f(kVar, this, gVar, eVar);
        this.f201521i = new f0(this, gVar);
        q qVar = this.f201525p;
        if (qVar != null) {
            qVar.f21984h.a();
        }
        this.f201525p = null;
        c cVar = this.scrollBar;
        if (cVar != null) {
            this.f201525p = new q(this, cVar, getZoomable());
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, xa5.a.f422017a);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                int i17 = typedArrayObtainStyledAttributes.getInt(2, -1);
                switch (i17) {
                    case 0:
                        nVar = db5.m.f209872a;
                        break;
                    case 1:
                        nVar = db5.m.f209873b;
                        break;
                    case 2:
                        nVar = db5.m.f209874c;
                        break;
                    case 3:
                        nVar = db5.m.f209875d;
                        break;
                    case 4:
                        nVar = db5.m.f209876e;
                        break;
                    case 5:
                        nVar = db5.m.f209877f;
                        break;
                    case 6:
                        nVar = db5.m.f209878g;
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown contentScaleCode: " + i17);
                }
                getZoomable().f(nVar);
            }
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                int i18 = typedArrayObtainStyledAttributes.getInt(0, -1);
                switch (i18) {
                    case 0:
                        bVar = db5.a.f209837a;
                        break;
                    case 1:
                        bVar = db5.a.f209838b;
                        break;
                    case 2:
                        bVar = db5.a.f209839c;
                        break;
                    case 3:
                        bVar = db5.a.f209840d;
                        break;
                    case 4:
                        bVar = db5.a.f209841e;
                        break;
                    case 5:
                        bVar = db5.a.f209842f;
                        break;
                    case 6:
                        bVar = db5.a.f209843g;
                        break;
                    case 7:
                        bVar = db5.a.f209844h;
                        break;
                    case 8:
                        bVar = db5.a.f209845i;
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown alignmentCode: " + i18);
                }
                getZoomable().d(bVar);
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                getZoomable().e(typedArrayObtainStyledAttributes.getBoolean(1, false) ? d.f14100c : d.f14101d);
            }
            if (typedArrayObtainStyledAttributes.hasValue(8)) {
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(8, false);
                g zoomable = getZoomable();
                ((g3) zoomable.f14118l).i(Boolean.valueOf(z17));
                a1 a1Var2 = zoomable.f14109c;
                a1Var2.getClass();
                wa5.b.d();
                if (a1Var2.f220164n != z17) {
                    a1Var2.f220164n = z17;
                    a1Var2.f220151a.a(new u0(a1Var2, z17));
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(13)) {
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(13, false);
                g zoomable2 = getZoomable();
                ((g3) zoomable2.f14117k).i(Boolean.valueOf(z18));
                a1 a1Var3 = zoomable2.f14109c;
                a1Var3.getClass();
                wa5.b.d();
                if (a1Var3.f220163m != z18) {
                    a1Var3.f220163m = z18;
                    a1Var3.f220151a.a(new v0(a1Var3, z18));
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                getZoomable().g(typedArrayObtainStyledAttributes.getBoolean(5, false));
            }
            if (typedArrayObtainStyledAttributes.hasValue(7)) {
                int i19 = typedArrayObtainStyledAttributes.getInt(7, -1);
                if (i19 == 0) {
                    e0Var = e0.f209855c;
                } else if (i19 == 1) {
                    e0 e0Var2 = e0.f209855c;
                    c0 decider = e0Var2.f209857b;
                    e0Var2.getClass();
                    o.g(decider, "decider");
                    e0Var = new e0(1, decider);
                } else if (i19 == 2) {
                    e0 e0Var3 = e0.f209855c;
                    c0 decider2 = e0Var3.f209857b;
                    e0Var3.getClass();
                    o.g(decider2, "decider");
                    e0Var = new e0(2, decider2);
                } else {
                    if (i19 != 3) {
                        throw new IllegalArgumentException("Unknown readModeCode: " + i19);
                    }
                    e0Var = null;
                }
                getZoomable().h(e0Var);
            }
            if (typedArrayObtainStyledAttributes.hasValue(12)) {
                ((g3) getSubsampling().f433482i).i(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(12, false)));
            }
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                getSubsampling().c(typedArrayObtainStyledAttributes.getInt(6, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                getSubsampling().b(typedArrayObtainStyledAttributes.getBoolean(3, false));
            }
            if (typedArrayObtainStyledAttributes.hasValue(14)) {
                getSubsampling().d(typedArrayObtainStyledAttributes.getBoolean(14, false) ? va5.n.f380724b : va5.n.f380725c);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(4, false)) {
                setScrollBar(null);
            } else if (typedArrayObtainStyledAttributes.hasValue(9) || typedArrayObtainStyledAttributes.hasValue(11) || typedArrayObtainStyledAttributes.hasValue(10)) {
                setScrollBar(new c(typedArrayObtainStyledAttributes.getColor(9, -1299675000), typedArrayObtainStyledAttributes.getDimension(11, getResources().getDisplayMetrics().density * 3.0f), typedArrayObtainStyledAttributes.getDimension(10, getResources().getDisplayMetrics().density * 6.0f)));
            }
            typedArrayObtainStyledAttributes.recycle();
            r();
            post(new ua5.c(this));
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }
}

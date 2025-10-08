package com.tencent.mm.plugin.finder.nearby.ui.special.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import fi2.b;
import fi2.c;
import fi2.d;
import fi2.e;
import fi2.f;
import fi2.i;
import fi2.j;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.n0;
import rg2.i2;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\b'\u0010(B#\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010)\u001a\u00020\u0013\u00a2\u0006\u0004\b'\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001a\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\u0016R\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b \u0010!\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/special/view/FrameworkCircleAnimView;", "Landroid/view/View;", "Landroid/graphics/Bitmap;", "getCircleBitmap", "", "centerY", "Loh5/f0;", "setCenterY", "Landroid/graphics/PorterDuffXfermode;", "e", "Loh5/g;", "getSrcInXfermode", "()Landroid/graphics/PorterDuffXfermode;", "srcInXfermode", "Landroid/graphics/Canvas;", "f", "getTmpCanvas", "()Landroid/graphics/Canvas;", "tmpCanvas", "", "n", "getCircleColorLight", "()I", "circleColorLight", "o", "getCircleColorMedium", "circleColorMedium", "p", "getCircleColorFinal", "circleColorFinal", "Landroid/graphics/BlurMaskFilter;", "u", "getBlurMaskFilter", "()Landroid/graphics/BlurMaskFilter;", "blurMaskFilter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FrameworkCircleAnimView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f115179d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g srcInXfermode;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g tmpCanvas;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f115182g;

    /* renamed from: h, reason: collision with root package name */
    public RadialGradient f115183h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f115184i;

    /* renamed from: m, reason: collision with root package name */
    public float f115185m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g circleColorLight;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g circleColorMedium;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g circleColorFinal;

    /* renamed from: q, reason: collision with root package name */
    public float f115189q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f115190r;

    /* renamed from: s, reason: collision with root package name */
    public final ValueAnimator f115191s;

    /* renamed from: t, reason: collision with root package name */
    public final ValueAnimator f115192t;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final g blurMaskFilter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameworkCircleAnimView(Context context) {
        super(context);
        o.g(context, "context");
        setLayerType(1, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f115179d = paint;
        this.srcInXfermode = h.a(i.f229534d);
        this.tmpCanvas = h.a(j.f229537d);
        this.f115184i = new ArrayList();
        this.circleColorLight = h.a(new d(this));
        this.circleColorMedium = h.a(new e(this));
        this.circleColorFinal = h.a(new c(this));
        this.f115191s = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f115192t = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.blurMaskFilter = h.a(b.f229511d);
    }

    private final BlurMaskFilter getBlurMaskFilter() {
        return (BlurMaskFilter) this.blurMaskFilter.getValue();
    }

    private final Bitmap getCircleBitmap() {
        Bitmap bitmap = this.f115182g;
        if (bitmap == null) {
            int width = getWidth();
            int height = getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/FrameworkCircleAnimView", "getCircleBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/nearby/ui/special/view/FrameworkCircleAnimView", "getCircleBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            bitmap = bitmapCreateBitmap;
        }
        this.f115182g = bitmap;
        return bitmap;
    }

    private final int getCircleColorFinal() {
        return ((Number) this.circleColorFinal.getValue()).intValue();
    }

    private final int getCircleColorLight() {
        return ((Number) this.circleColorLight.getValue()).intValue();
    }

    private final int getCircleColorMedium() {
        return ((Number) this.circleColorMedium.getValue()).intValue();
    }

    private final PorterDuffXfermode getSrcInXfermode() {
        return (PorterDuffXfermode) this.srcInXfermode.getValue();
    }

    private final Canvas getTmpCanvas() {
        return (Canvas) this.tmpCanvas.getValue();
    }

    public final void a() {
        if (isAttachedToWindow() && this.f115190r) {
            ValueAnimator valueAnimator = this.f115191s;
            valueAnimator.cancel();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            ValueAnimator valueAnimator2 = this.f115192t;
            valueAnimator2.cancel();
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.removeAllListeners();
            setAlpha(1.0f);
            valueAnimator.setDuration(750L);
            valueAnimator.addUpdateListener(new f(this));
            valueAnimator.start();
            valueAnimator2.setDuration(350L);
            valueAnimator2.addUpdateListener(new fi2.g(this));
            valueAnimator2.addListener(new fi2.h(this));
            valueAnimator2.setStartDelay(750L);
            valueAnimator2.start();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f115182g = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapD3;
        Bitmap bitmapD32;
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i2 i2Var = (i2) zVar.a((AppCompatActivity) context).a(i2.class);
        int width = getWidth();
        int height = getHeight();
        if (!((Boolean) ((n) i2Var.f345714e).getValue()).booleanValue()) {
            bitmapD3 = null;
        } else if (width <= 0 || height <= 0) {
            m2.s("LiveSquareFrameworkLoadingUIC", "generateMaskBitmap: width=" + width + ", height=" + height, null);
            bitmapD3 = null;
        } else {
            bitmapD3 = i2Var.D3(width, height);
            bitmapD3.eraseColor(0);
            g gVar = i2Var.f345717h;
            ((Canvas) ((n) gVar).getValue()).setBitmap(bitmapD3);
            Iterator it = i2Var.f345713d.iterator();
            int i16 = height;
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view.isShown() && view.getAlpha() > 0.0f && view.getParent() != null && view.getGlobalVisibleRect((Rect) ((n) i2Var.f345716g).getValue())) {
                    view.getLocationInWindow(i2Var.E3());
                    if (i2Var.E3()[1] < i16) {
                        i16 = i2Var.E3()[1];
                    }
                    if (view.getWidth() == 0 || view.getHeight() == 0) {
                        bitmapD32 = null;
                    } else {
                        bitmapD32 = i2Var.D3(view.getWidth(), view.getHeight());
                        Canvas canvas2 = new Canvas(bitmapD32);
                        Drawable background = view.getBackground();
                        if (background != null) {
                            background.draw(canvas2);
                        }
                        view.draw(canvas2);
                    }
                    if (bitmapD32 != null) {
                        ((Canvas) ((n) gVar).getValue()).drawBitmap(bitmapD32, i2Var.E3()[0], i2Var.E3()[1], (Paint) null);
                    }
                }
            }
            if (i16 != height) {
                i2Var.C3().setCenterY(i16);
            }
        }
        if (bitmapD3 == null) {
            return;
        }
        Paint paint = this.f115179d;
        canvas.drawBitmap(bitmapD3, 0.0f, 0.0f, paint);
        Bitmap circleBitmap = getCircleBitmap();
        circleBitmap.eraseColor(0);
        getTmpCanvas().setBitmap(circleBitmap);
        paint.setShader(this.f115183h);
        getTmpCanvas().drawCircle(0.0f, this.f115185m, this.f115189q, paint);
        paint.setShader(null);
        paint.setXfermode(getSrcInXfermode());
        paint.setMaskFilter(getBlurMaskFilter());
        canvas.drawBitmap(circleBitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        paint.setMaskFilter(null);
    }

    public final void setCenterY(float f16) {
        boolean z16 = !(f16 == this.f115185m);
        this.f115185m = f16;
        if (z16) {
            ArrayList arrayList = this.f115184i;
            arrayList.clear();
            arrayList.add(new RadialGradient(0.0f, this.f115185m, (getHeight() - this.f115185m) / 3.0f, new int[]{getCircleColorLight(), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            arrayList.add(new RadialGradient(0.0f, this.f115185m, ((getHeight() - this.f115185m) / 3.0f) * 2.0f, new int[]{getCircleColorMedium(), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            arrayList.add(new RadialGradient(0.0f, this.f115185m, getHeight() - this.f115185m, new int[]{getCircleColorFinal(), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            this.f115183h = (RadialGradient) n0.Y(arrayList, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameworkCircleAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setLayerType(1, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f115179d = paint;
        this.srcInXfermode = h.a(i.f229534d);
        this.tmpCanvas = h.a(j.f229537d);
        this.f115184i = new ArrayList();
        this.circleColorLight = h.a(new d(this));
        this.circleColorMedium = h.a(new e(this));
        this.circleColorFinal = h.a(new c(this));
        this.f115191s = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f115192t = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.blurMaskFilter = h.a(b.f229511d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameworkCircleAnimView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setLayerType(1, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f115179d = paint;
        this.srcInXfermode = h.a(i.f229534d);
        this.tmpCanvas = h.a(j.f229537d);
        this.f115184i = new ArrayList();
        this.circleColorLight = h.a(new d(this));
        this.circleColorMedium = h.a(new e(this));
        this.circleColorFinal = h.a(new c(this));
        this.f115191s = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f115192t = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.blurMaskFilter = h.a(b.f229511d);
    }
}

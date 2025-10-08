package com.tencent.mm.plugin.gallery.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.s2;
import di5.l;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import tt2.d;
import tt2.p;
import tt2.q;
import tt2.s;
import tt2.t;
import tt2.u;
import tt2.v;
import tt2.w;
import tt2.x;
import tt2.y;
import tt2.z;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0006\u0010.\u001a\u00020\t\u00a2\u0006\u0004\b,\u0010/J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\u0015\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u001b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001e\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\u0014R\u001d\u0010\"\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u000b\u001a\u0004\b%\u0010&\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/gallery/view/TouchableGalleryScrollBar;", "Landroid/view/View;", "Ltt2/d;", "Lcom/tencent/mm/ui/s2;", "getCurrentMode", "Landroid/graphics/Bitmap;", "getIndicatorBitmap", "", "getScrollMinOffset", "", "g", "Loh5/g;", "getNormalWidth", "()I", "normalWidth", "h", "getNormalHeight", "normalHeight", "i", "getNormalRadius", "()F", "normalRadius", "m", "getFocusWidth", "focusWidth", "n", "getFocusHeight", "focusHeight", "o", "getFocusingRadius", "focusingRadius", "s", "getNormalIndicatorBitmap", "()Landroid/graphics/Bitmap;", "normalIndicatorBitmap", "Landroid/graphics/Paint;", "u", "getBitmapPainter", "()Landroid/graphics/Paint;", "bitmapPainter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TouchableGalleryScrollBar extends View implements d {

    /* renamed from: d */
    public final String f130264d;

    /* renamed from: e */
    public s2 f130265e;

    /* renamed from: f */
    public final Paint f130266f;

    /* renamed from: g, reason: from kotlin metadata */
    public final g normalWidth;

    /* renamed from: h, reason: from kotlin metadata */
    public final g normalHeight;

    /* renamed from: i, reason: from kotlin metadata */
    public final g normalRadius;

    /* renamed from: m, reason: from kotlin metadata */
    public final g focusWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public final g focusHeight;

    /* renamed from: o, reason: from kotlin metadata */
    public final g focusingRadius;

    /* renamed from: p */
    public float f130273p;

    /* renamed from: q */
    public float f130274q;

    /* renamed from: r */
    public final int f130275r;

    /* renamed from: s, reason: from kotlin metadata */
    public final g normalIndicatorBitmap;

    /* renamed from: t */
    public final int f130277t;

    /* renamed from: u, reason: from kotlin metadata */
    public final g bitmapPainter;

    /* renamed from: v */
    public boolean f130279v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchableGalleryScrollBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f130264d = "MicroMsg.Gallery.TouchableScrollBar-[" + hashCode() + ']';
        this.f130265e = s2.NORMAL;
        Paint paint = new Paint();
        this.f130266f = paint;
        this.normalWidth = h.a(new z(this));
        this.normalHeight = h.a(new w(this));
        this.normalRadius = h.a(new y(this));
        this.focusWidth = h.a(new u(this));
        this.focusHeight = h.a(new t(this));
        this.focusingRadius = h.a(new v(this));
        this.f130273p = getNormalWidth();
        this.f130274q = getNormalHeight();
        int iD = a.d(getContext(), R.color.UN_BW_97);
        this.f130275r = a.d(getContext(), R.color.UN_BW_0_Alpha_0_9);
        this.normalIndicatorBitmap = h.a(new x(this));
        this.f130277t = a.f(getContext(), R.dimen.c8);
        this.bitmapPainter = h.a(new p(this));
        paint.setColor(iD);
        paint.setStyle(Paint.Style.FILL);
    }

    private final Paint getBitmapPainter() {
        return (Paint) this.bitmapPainter.getValue();
    }

    private final int getFocusHeight() {
        return ((Number) this.focusHeight.getValue()).intValue();
    }

    private final int getFocusWidth() {
        return ((Number) this.focusWidth.getValue()).intValue();
    }

    private final float getFocusingRadius() {
        return ((Number) this.focusingRadius.getValue()).floatValue();
    }

    private final int getNormalHeight() {
        return ((Number) this.normalHeight.getValue()).intValue();
    }

    private final Bitmap getNormalIndicatorBitmap() {
        return (Bitmap) this.normalIndicatorBitmap.getValue();
    }

    private final float getNormalRadius() {
        return ((Number) this.normalRadius.getValue()).floatValue();
    }

    private final int getNormalWidth() {
        return ((Number) this.normalWidth.getValue()).intValue();
    }

    public void b(s2 targetMode, long j16, l lVar, di5.a aVar) {
        o.g(targetMode, "targetMode");
        s2 s2Var = this.f130265e;
        String str = this.f130264d;
        if (s2Var == targetMode) {
            m2.j(str, "enterTargetModeWithAnim: skip", null);
            return;
        }
        m2.j(str, "enterTargetModeWithAnim: curMode=" + this.f130265e.name() + ", newMode=" + targetMode.name(), null);
        Size sizeD = d(this.f130265e);
        Size sizeD2 = d(targetMode);
        this.f130265e = targetMode;
        this.f130279v = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.addUpdateListener(new q(sizeD, sizeD2, this, lVar));
        valueAnimatorOfFloat.addListener(new s(aVar, this));
        valueAnimatorOfFloat.start();
    }

    public float c(int i16, s2 mode) {
        o.g(mode, "mode");
        return i16 - (mode == s2.NORMAL ? getNormalHeight() : getFocusHeight());
    }

    public Size d(s2 mode) {
        o.g(mode, "mode");
        return mode == s2.NORMAL ? new Size(getNormalWidth(), getNormalHeight()) : new Size(getFocusWidth(), getFocusHeight());
    }

    @Override // tt2.d
    /* renamed from: getCurrentMode, reason: from getter */
    public s2 getF130265e() {
        return this.f130265e;
    }

    public final Bitmap getIndicatorBitmap() throws Resources.NotFoundException {
        Drawable drawableE = gk.e(getContext(), R.raw.slide_indicator, this.f130275r);
        o.d(drawableE);
        int intrinsicWidth = drawableE.getIntrinsicWidth();
        int intrinsicHeight = drawableE.getIntrinsicHeight();
        Bitmap.Config config = drawableE.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(intrinsicHeight));
        arrayList.add(Integer.valueOf(intrinsicWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/gallery/view/TouchableGalleryScrollBar", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/gallery/view/TouchableGalleryScrollBar", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight());
        drawableE.draw(canvas);
        int height = bitmapCreateBitmap.getHeight();
        int i16 = this.f130277t;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, i16, (height * i16) / bitmapCreateBitmap.getWidth(), true);
        o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        bitmapCreateBitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    @Override // tt2.d
    public float getScrollMinOffset() {
        return 0.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap normalIndicatorBitmap;
        o.g(canvas, "canvas");
        this.f130265e.name();
        s2 s2Var = this.f130265e;
        if (s2Var != s2.NORMAL) {
            if (s2Var == s2.FULL_SCREEN_FOCUS) {
                float f16 = this.f130273p;
                if (f16 == 0.0f) {
                    return;
                }
                float f17 = this.f130274q;
                if (f17 == 0.0f) {
                    return;
                }
                canvas.drawRoundRect(0.0f, 0.0f, f16, f17, getFocusingRadius(), getFocusingRadius(), this.f130266f);
                return;
            }
            return;
        }
        float f18 = this.f130273p;
        if (!(f18 == 0.0f)) {
            float f19 = this.f130274q;
            if (!(f19 == 0.0f)) {
                canvas.drawRoundRect(0.0f, 0.0f, f18, f19, getNormalRadius(), getNormalRadius(), this.f130266f);
            }
        }
        if (this.f130279v || (normalIndicatorBitmap = getNormalIndicatorBitmap()) == null) {
            return;
        }
        float f26 = 2;
        canvas.drawBitmap(normalIndicatorBitmap, (this.f130273p - normalIndicatorBitmap.getWidth()) / f26, (this.f130274q - normalIndicatorBitmap.getHeight()) / f26, getBitmapPainter());
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchableGalleryScrollBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f130264d = "MicroMsg.Gallery.TouchableScrollBar-[" + hashCode() + ']';
        this.f130265e = s2.NORMAL;
        Paint paint = new Paint();
        this.f130266f = paint;
        this.normalWidth = h.a(new z(this));
        this.normalHeight = h.a(new w(this));
        this.normalRadius = h.a(new y(this));
        this.focusWidth = h.a(new u(this));
        this.focusHeight = h.a(new t(this));
        this.focusingRadius = h.a(new v(this));
        this.f130273p = getNormalWidth();
        this.f130274q = getNormalHeight();
        int iD = a.d(getContext(), R.color.UN_BW_97);
        this.f130275r = a.d(getContext(), R.color.UN_BW_0_Alpha_0_9);
        this.normalIndicatorBitmap = h.a(new x(this));
        this.f130277t = a.f(getContext(), R.dimen.c8);
        this.bitmapPainter = h.a(new p(this));
        paint.setColor(iD);
        paint.setStyle(Paint.Style.FILL);
    }
}

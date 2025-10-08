package com.tencent.mm.plugin.emojicapture.ui.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import cv1.n;
import fv1.d0;
import ie0.a;
import ik3.e;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lj3.b;
import ph5.v;
import vu1.f;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0012\u0010\u0014J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\tJ\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/editor/TextEditorItemView;", "Landroid/view/View;", "Lvu1/f;", "", "editing", "Loh5/f0;", "setEditing", "", "getText", "", "getTextColor", "Lcom/tencent/mm/plugin/emojicapture/ui/editor/EditorItemContainer;", "getItemContainer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextEditorItemView extends View implements f {
    public static final /* synthetic */ int N = 0;
    public float A;
    public final float B;
    public boolean C;
    public final float D;
    public final PointF E;
    public final PointF F;
    public final e G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Path f93213J;
    public final float K;
    public final float L;
    public final float[] M;

    /* renamed from: d, reason: collision with root package name */
    public boolean f93214d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f93215e;

    /* renamed from: f, reason: collision with root package name */
    public final Typeface[] f93216f;

    /* renamed from: g, reason: collision with root package name */
    public int f93217g;

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f93218h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f93219i;

    /* renamed from: m, reason: collision with root package name */
    public final float f93220m;

    /* renamed from: n, reason: collision with root package name */
    public final Path f93221n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f93222o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f93223p;

    /* renamed from: q, reason: collision with root package name */
    public final int f93224q;

    /* renamed from: r, reason: collision with root package name */
    public int f93225r;

    /* renamed from: s, reason: collision with root package name */
    public final Bitmap[] f93226s;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f93227t;

    /* renamed from: u, reason: collision with root package name */
    public final float f93228u;

    /* renamed from: v, reason: collision with root package name */
    public final gv1.e f93229v;

    /* renamed from: w, reason: collision with root package name */
    public int f93230w;

    /* renamed from: x, reason: collision with root package name */
    public int f93231x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f93232y;

    /* renamed from: z, reason: collision with root package name */
    public float f93233z;

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextEditorItemView(android.content.Context r8, android.util.AttributeSet r9, int r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.editor.TextEditorItemView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final Bitmap a(Typeface typeface) {
        FontTextView fontTextView = new FontTextView(getContext(), null);
        RectF rectF = this.f93227t;
        fontTextView.setMaxWidth(rectF.width());
        fontTextView.setTextDrawer(this.f93229v);
        fontTextView.setTypeface(typeface);
        fontTextView.b(this.f93223p, this.f93230w, this.f93231x, true);
        fontTextView.measure(View.MeasureSpec.makeMeasureSpec((int) (rectF.width() - (2 * this.f93228u)), Integer.MIN_VALUE), 0);
        int measuredWidth = fontTextView.getMeasuredWidth();
        int measuredHeight = fontTextView.getMeasuredHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(measuredHeight));
        arrayList.add(Integer.valueOf(measuredWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/editor/TextEditorItemView", "createTextBitmap", "(Landroid/graphics/Typeface;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/emojicapture/ui/editor/TextEditorItemView", "createTextBitmap", "(Landroid/graphics/Typeface;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.save();
        fontTextView.draw(canvas);
        canvas.restore();
        return bitmapCreateBitmap;
    }

    @Override // fv1.c0
    public void b(RectF bounds, float f16) {
        o.g(bounds, "bounds");
        this.f93227t.set(bounds);
        this.f93213J.addRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f16, f16, Path.Direction.CW);
        PointF pointF = this.E;
        float f17 = 2;
        float fWidth = bounds.left + (bounds.width() / f17);
        RectF rectF = this.f93222o;
        pointF.set(fWidth - (rectF.width() / f17), (bounds.bottom - this.D) - rectF.height());
        this.G.f270595g.setTranslate(pointF.x, pointF.y);
    }

    public final void c(int i16, int i17) {
        float f16 = 2;
        float f17 = this.f93220m;
        float f18 = f17 * f16;
        float f19 = i16 + f18;
        float f26 = i17 + f18;
        RectF rectF = this.f93222o;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        boolean zIsEmpty = rectF.isEmpty();
        PointF pointF = this.E;
        if (zIsEmpty) {
            pointF.offset(f19 / f16, -f26);
        } else {
            pointF.offset((fWidth - f19) / f16, (fHeight - f26) / f16);
        }
        rectF.set(0.0f, 0.0f, f19, f26);
        Path path = this.f93221n;
        path.reset();
        path.addRoundRect(rectF, f17, f17, Path.Direction.CW);
        e eVar = this.G;
        eVar.f270595g.preTranslate((eVar.f270604p - f19) / f16, eVar.f270603o - f26);
        if (!this.f93214d) {
            eVar.f270595g.setTranslate(pointF.x, pointF.y);
        }
        eVar.f270604p = (int) f19;
        eVar.f270603o = (int) f26;
    }

    public final void d() {
        boolean z16 = this.f93214d;
        String[] strArr = this.f93215e;
        gv1.e eVar = this.f93229v;
        Typeface[] typefaceArr = this.f93216f;
        Bitmap[] bitmapArr = this.f93226s;
        if (z16) {
            int i16 = this.f93225r + 1;
            this.f93225r = i16;
            this.f93225r = i16 % this.f93224q;
            int i17 = this.f93217g;
            Typeface typeface = typefaceArr[i17];
            eVar.b(strArr[i17]);
            int i18 = this.f93217g + 1;
            this.f93217g = i18;
            this.f93217g = i18 % typefaceArr.length;
            if (bitmapArr[this.f93225r] == null) {
                Bitmap bitmapA = a(typeface);
                bitmapArr[this.f93225r] = bitmapA;
                c(bitmapA.getWidth(), bitmapA.getHeight());
            }
            Runnable runnable = this.f93218h;
            removeCallbacks(runnable);
            postDelayed(runnable, 100L);
        } else if (bitmapArr[this.f93225r] == null) {
            Typeface typeface2 = typefaceArr[0];
            eVar.b(strArr[this.f93217g]);
            Bitmap bitmapA2 = a(typeface2);
            bitmapArr[this.f93225r] = bitmapA2;
            c(bitmapA2.getWidth(), bitmapA2.getHeight());
        }
        invalidate();
    }

    public final void e(CharSequence charSequence, int i16, boolean z16) {
        setContentDescription(charSequence);
        if (z16) {
            this.f93223p = charSequence;
            this.f93230w = i16;
            this.f93231x = n.a(i16);
            this.f93214d = !(charSequence == null || charSequence.length() == 0);
            v.t(this.f93226s, null, 0, 0, 6, null);
            this.f93225r = 0;
            this.f93217g = 0;
            d();
        }
    }

    @Override // kj3.n
    public kj3.a f() {
        return null;
    }

    @Override // vu1.f
    public EditorItemContainer getItemContainer() {
        if (!(getParent().getParent() instanceof EditorItemContainer)) {
            return null;
        }
        ViewParent parent = getParent().getParent();
        o.e(parent, "null cannot be cast to non-null type com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer");
        return (EditorItemContainer) parent;
    }

    public final CharSequence getText() {
        if (this.f93214d) {
            return this.f93223p;
        }
        return null;
    }

    public final int getTextColor() {
        if (this.f93214d) {
            return this.f93230w;
        }
        return 0;
    }

    @Override // fv1.c0
    public boolean l() {
        e("", 0, true);
        post(new d0(this));
        return true;
    }

    @Override // kj3.n
    public lj3.a o(Matrix matrix) {
        if (!this.f93214d) {
            return null;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postConcat(this.G.f270595g);
        PointF pointF = this.F;
        matrix2.postTranslate(pointF.x, pointF.y);
        if (matrix != null) {
            matrix2.postConcat(matrix);
        }
        return new b(this.f93226s, 100L, matrix2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.I) {
            canvas.clipPath(this.f93213J);
        }
        canvas.save();
        canvas.concat(this.G.f270595g);
        if (this.H) {
            canvas.drawPath(this.f93221n, this.f93219i);
        }
        Bitmap bitmap = this.f93226s[this.f93225r];
        if (bitmap != null) {
            PointF pointF = this.F;
            canvas.drawBitmap(bitmap, pointF.x, pointF.y, (Paint) null);
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.editor.TextEditorItemView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // fv1.c0
    public void pause() {
        removeCallbacks(this.f93218h);
    }

    @Override // fv1.c0
    public void resume() {
        d();
    }

    @Override // fv1.c0
    public void setEditing(boolean z16) {
        this.H = z16;
        postInvalidate();
    }

    public TextEditorItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

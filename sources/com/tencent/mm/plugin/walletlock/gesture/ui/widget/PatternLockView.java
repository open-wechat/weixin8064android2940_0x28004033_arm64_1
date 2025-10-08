package com.tencent.mm.plugin.walletlock.gesture.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import sg4.l;
import yg4.k;

/* loaded from: classes10.dex */
public class PatternLockView extends View {
    public float A;
    public float B;
    public boolean C;
    public long D;
    public final int E;
    public final int F;
    public float G;
    public float H;
    public a I;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f171294d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f171295e;

    /* renamed from: f, reason: collision with root package name */
    public final Path f171296f;

    /* renamed from: g, reason: collision with root package name */
    public final Matrix f171297g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f171298h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f171299i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f171300m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[][] f171301n;

    /* renamed from: o, reason: collision with root package name */
    public final d f171302o;

    /* renamed from: p, reason: collision with root package name */
    public final int f171303p;

    /* renamed from: q, reason: collision with root package name */
    public final float f171304q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f171305r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f171306s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f171307t;

    /* renamed from: u, reason: collision with root package name */
    public int f171308u;

    /* renamed from: v, reason: collision with root package name */
    public b f171309v;

    /* renamed from: w, reason: collision with root package name */
    public final Bitmap f171310w;

    /* renamed from: x, reason: collision with root package name */
    public final Bitmap f171311x;

    /* renamed from: y, reason: collision with root package name */
    public final Bitmap f171312y;

    /* renamed from: z, reason: collision with root package name */
    public final Bitmap f171313z;

    public PatternLockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f171294d = paint;
        Paint paint2 = new Paint();
        this.f171295e = paint2;
        this.f171296f = new Path();
        this.f171297g = new Matrix();
        this.f171298h = new Rect();
        this.f171299i = new Rect();
        this.f171300m = new ArrayList(9);
        this.f171301n = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 3, 3);
        d dVar = d.Square;
        this.f171302o = dVar;
        this.f171303p = 6;
        this.f171304q = 0.66f;
        this.f171305r = false;
        this.f171306s = true;
        this.f171307t = false;
        this.f171308u = isInEditMode() ? -1 : getResources().getColor(R.color.f35342m);
        this.f171309v = b.Correct;
        this.f171310w = null;
        this.f171311x = null;
        this.f171312y = null;
        this.f171313z = null;
        this.A = -1.0f;
        this.B = -1.0f;
        this.C = false;
        this.D = 0L;
        this.E = 0;
        this.F = 0;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f356079a);
        this.f171306s = typedArrayObtainStyledAttributes.getBoolean(4, this.f171306s);
        int i16 = typedArrayObtainStyledAttributes.getInt(1, 200);
        int i17 = typedArrayObtainStyledAttributes.getInt(2, 6);
        this.f171303p = i17;
        this.f171305r = typedArrayObtainStyledAttributes.getBoolean(0, this.f171305r);
        int i18 = typedArrayObtainStyledAttributes.getInt(3, 0);
        if (i18 == 0 || i18 != 1) {
            this.f171302o = dVar;
        } else {
            this.f171302o = d.Rectangle;
        }
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint2.setDither(false);
        paint2.setAlpha(i16);
        paint.setAntiAlias(true);
        paint.setDither(true);
        if (isInEditMode()) {
            return;
        }
        Bitmap bitmapE = e(is4.a.i(getContext(), R.drawable.afe));
        this.f171310w = bitmapE;
        Bitmap bitmapE2 = e(is4.a.i(getContext(), js4.d.b() ? R.drawable.afg : R.drawable.aff));
        this.f171311x = bitmapE2;
        this.f171312y = bitmapE2;
        Bitmap bitmapE3 = e(is4.a.i(getContext(), js4.d.b() ? R.drawable.afi : R.drawable.afh));
        this.f171313z = bitmapE3;
        this.f171303p = (int) (i17 * x.g0().density);
        Bitmap[] bitmapArr = {bitmapE, bitmapE2, bitmapE2, bitmapE3};
        for (int i19 = 0; i19 < 4; i19++) {
            Bitmap bitmap = bitmapArr[i19];
            this.E = Math.max(bitmap.getWidth(), this.E);
            this.F = Math.max(bitmap.getHeight(), this.F);
        }
    }

    public final void a() {
        for (int i16 = 0; i16 < 3; i16++) {
            for (int i17 = 0; i17 < 3; i17++) {
                this.f171301n[i16][i17] = false;
            }
        }
    }

    public void b() {
        this.f171300m.clear();
        a();
        this.f171309v = b.Correct;
        invalidate();
        a aVar = this.I;
        if (aVar != null) {
            aVar.onPatternCleared(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final yg4.k c(float r12, float r13) {
        /*
            r11 = this;
            float r0 = r11.H
            float r1 = r11.f171304q
            float r2 = r1 * r0
            int r3 = r11.getPaddingTop()
            float r3 = (float) r3
            float r4 = r0 - r2
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            float r3 = r3 + r4
            r4 = 0
            r6 = r4
        L13:
            r7 = -1
            r8 = 3
            if (r6 >= r8) goto L27
            float r9 = (float) r6
            float r9 = r9 * r0
            float r9 = r9 + r3
            int r10 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r10 < 0) goto L24
            float r9 = r9 + r2
            int r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r9 > 0) goto L24
            goto L28
        L24:
            int r6 = r6 + 1
            goto L13
        L27:
            r6 = r7
        L28:
            boolean[][] r13 = r11.f171301n
            r0 = 0
            if (r6 < 0) goto L59
            float r2 = r11.G
            float r1 = r1 * r2
            int r3 = r11.getPaddingLeft()
            float r3 = (float) r3
            float r9 = r2 - r1
            float r9 = r9 / r5
            float r3 = r3 + r9
        L39:
            if (r4 >= r8) goto L4c
            float r5 = (float) r4
            float r5 = r5 * r2
            float r5 = r5 + r3
            int r9 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r9 < 0) goto L49
            float r5 = r5 + r1
            int r5 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r5 > 0) goto L49
            r7 = r4
            goto L4c
        L49:
            int r4 = r4 + 1
            goto L39
        L4c:
            if (r7 < 0) goto L59
            r12 = r13[r6]
            boolean r12 = r12[r7]
            if (r12 != 0) goto L59
            yg4.k r12 = yg4.k.a(r6, r7)
            goto L5a
        L59:
            r12 = r0
        L5a:
            if (r12 == 0) goto L7e
            int r0 = r12.f436639a
            r13 = r13[r0]
            int r0 = r12.f436640b
            r1 = 1
            r13[r0] = r1
            java.util.ArrayList r13 = r11.f171300m
            r13.add(r12)
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.a r0 = r11.I
            if (r0 == 0) goto L76
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r13)
            r0.onPatternGestureNodeJoin(r11, r2)
        L76:
            boolean r13 = r11.f171305r
            if (r13 == 0) goto L7d
            r11.performHapticFeedback(r1, r8)
        L7d:
            return r12
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView.c(float, float):yg4.k");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.graphics.Canvas r9, int r10, int r11, boolean r12) {
        /*
            r8 = this;
            if (r12 == 0) goto L3e
            boolean r12 = r8.f171306s
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.b r0 = com.tencent.mm.plugin.walletlock.gesture.ui.widget.b.Wrong
            if (r12 != 0) goto Ld
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.b r12 = r8.f171309v
            if (r12 == r0) goto Ld
            goto L3e
        Ld:
            boolean r12 = r8.C
            if (r12 == 0) goto L14
            android.graphics.Bitmap r12 = r8.f171311x
            goto L40
        L14:
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.b r12 = r8.f171309v
            if (r12 != r0) goto L1b
            android.graphics.Bitmap r12 = r8.f171313z
            goto L40
        L1b:
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.b r0 = com.tencent.mm.plugin.walletlock.gesture.ui.widget.b.Correct
            if (r12 == r0) goto L3b
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.b r0 = com.tencent.mm.plugin.walletlock.gesture.ui.widget.b.Animate
            if (r12 != r0) goto L24
            goto L3b
        L24:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "unknown display mode "
            r10.<init>(r11)
            com.tencent.mm.plugin.walletlock.gesture.ui.widget.b r11 = r8.f171309v
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L3b:
            android.graphics.Bitmap r12 = r8.f171312y
            goto L40
        L3e:
            android.graphics.Bitmap r12 = r8.f171310w
        L40:
            float r0 = r8.G
            float r1 = r8.H
            int r2 = r8.E
            float r3 = (float) r2
            float r0 = r0 - r3
            r3 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r3
            int r0 = (int) r0
            int r4 = r8.F
            float r5 = (float) r4
            float r1 = r1 - r5
            float r1 = r1 * r3
            int r1 = (int) r1
            android.content.res.Resources r3 = r8.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r5 = r8.G
            r6 = 1107558400(0x42040000, float:33.0)
            float r3 = r3 * r6
            float r5 = r5 - r3
            float r6 = (float) r2
            float r5 = r5 / r6
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = java.lang.Math.min(r5, r6)
            float r7 = r8.H
            float r7 = r7 - r3
            float r3 = (float) r4
            float r7 = r7 / r3
            float r3 = java.lang.Math.min(r7, r6)
            android.graphics.Matrix r6 = r8.f171297g
            int r10 = r10 + r0
            float r10 = (float) r10
            int r11 = r11 + r1
            float r11 = (float) r11
            r6.setTranslate(r10, r11)
            int r10 = r2 / 2
            float r10 = (float) r10
            int r11 = r4 / 2
            float r11 = (float) r11
            r6.preTranslate(r10, r11)
            r6.preScale(r5, r3)
            int r10 = -r2
            int r10 = r10 / 2
            float r10 = (float) r10
            int r11 = -r4
            int r11 = r11 / 2
            float r11 = (float) r11
            r6.preTranslate(r10, r11)
            boolean r10 = r8.isInEditMode()
            if (r10 != 0) goto L9e
            android.graphics.Paint r10 = r8.f171294d
            r9.drawBitmap(r12, r6, r10)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView.d(android.graphics.Canvas, int, int, boolean):void");
    }

    public final Bitmap e(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap.Config config = drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(intrinsicHeight));
        arrayList.add(Integer.valueOf(intrinsicWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/ui/widget/PatternLockView", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/walletlock/gesture/ui/widget/PatternLockView", "drawable2Bitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final float f(int i16) {
        float paddingLeft = getPaddingLeft();
        float f16 = this.G;
        return paddingLeft + (i16 * f16) + (f16 * 0.5f);
    }

    public final float g(int i16) {
        float paddingTop = getPaddingTop();
        float f16 = this.H;
        return paddingTop + (i16 * f16) + (f16 * 0.5f);
    }

    public boolean getDisplayLine() {
        return this.f171306s;
    }

    public boolean getEnableHapticFeedback() {
        return this.f171305r;
    }

    public boolean getEnableInput() {
        return this.f171307t;
    }

    public List<k> getPattern() {
        return new ArrayList(this.f171300m);
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return (int) ((this.F * 3.0d) / getResources().getDisplayMetrics().density);
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return (int) ((this.E * 3.0d) / getResources().getDisplayMetrics().density);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f16;
        ArrayList arrayList = this.f171300m;
        int size = arrayList.size();
        b bVar = this.f171309v;
        b bVar2 = b.Animate;
        boolean[][] zArr = this.f171301n;
        if (bVar == bVar2) {
            int iElapsedRealtime = (((int) (SystemClock.elapsedRealtime() - this.D)) % ((size + 1) * 700)) / 700;
            a();
            for (int i16 = 0; i16 < iElapsedRealtime; i16++) {
                k kVar = (k) arrayList.get(i16);
                zArr[kVar.f436639a][kVar.f436640b] = true;
            }
            if (iElapsedRealtime > 0 && iElapsedRealtime < size) {
                float f17 = (r9 % 700) / 700.0f;
                k kVar2 = (k) arrayList.get(iElapsedRealtime - 1);
                float f18 = f(kVar2.f436640b);
                float fG = g(kVar2.f436639a);
                k kVar3 = (k) arrayList.get(iElapsedRealtime);
                float f19 = (f(kVar3.f436640b) - f18) * f17;
                float fG2 = f17 * (g(kVar3.f436639a) - fG);
                this.A = f18 + f19;
                this.B = fG + fG2;
            }
            invalidate();
        }
        Paint paint = this.f171295e;
        paint.setColor(this.f171308u);
        paint.setStrokeWidth(this.f171303p);
        Path path = this.f171296f;
        path.rewind();
        boolean z16 = this.f171306s || this.f171309v == b.Wrong;
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        float f26 = this.G;
        float f27 = this.H;
        Paint paint2 = this.f171294d;
        boolean z17 = (paint2.getFlags() & 2) != 0;
        paint2.setFilterBitmap(true);
        boolean z18 = z17;
        int i17 = 0;
        while (i17 < 3) {
            Paint paint3 = paint2;
            float f28 = paddingTop + (i17 * f27);
            float f29 = f27;
            int i18 = 0;
            for (int i19 = 3; i18 < i19; i19 = 3) {
                int i26 = paddingLeft;
                float f36 = paddingLeft + (i18 * f26);
                boolean z19 = zArr[i17][i18];
                if (z19) {
                    f16 = f26;
                } else {
                    f16 = f26;
                    d(canvas, (int) f36, (int) f28, z19);
                }
                i18++;
                paddingLeft = i26;
                f26 = f16;
            }
            i17++;
            paint2 = paint3;
            f27 = f29;
        }
        int i27 = paddingLeft;
        float f37 = f26;
        float f38 = f27;
        Paint paint4 = paint2;
        if (z16) {
            int i28 = 0;
            boolean z26 = false;
            while (i28 < size) {
                k kVar4 = (k) arrayList.get(i28);
                boolean[] zArr2 = zArr[kVar4.f436639a];
                int i29 = kVar4.f436640b;
                if (!zArr2[i29]) {
                    break;
                }
                float f39 = f(i29);
                float fG3 = g(kVar4.f436639a);
                if (i28 == 0) {
                    path.moveTo(f39, fG3);
                } else {
                    path.lineTo(f39, fG3);
                }
                i28++;
                z26 = true;
            }
            if ((this.C || this.f171309v == bVar2) && z26) {
                path.lineTo(this.A, this.B);
            }
            canvas.drawPath(path, paint);
        }
        for (int i36 = 0; i36 < 3; i36++) {
            float f46 = paddingTop + (i36 * f38);
            int i37 = 0;
            while (i37 < 3) {
                int i38 = i27;
                float f47 = i38 + (i37 * f37);
                boolean z27 = zArr[i36][i37];
                if (z27) {
                    d(canvas, (int) f47, (int) f46, z27);
                }
                i37++;
                i27 = i38;
            }
        }
        paint4.setFilterBitmap(z18);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        int size = View.MeasureSpec.getSize(i16);
        int mode = View.MeasureSpec.getMode(i16);
        if (mode == Integer.MIN_VALUE) {
            suggestedMinimumWidth = Math.max(size, suggestedMinimumWidth);
        } else if (mode != 0) {
            suggestedMinimumWidth = size;
        }
        int size2 = View.MeasureSpec.getSize(i17);
        int mode2 = View.MeasureSpec.getMode(i17);
        if (mode2 == Integer.MIN_VALUE) {
            suggestedMinimumHeight = Math.max(size2, suggestedMinimumHeight);
        } else if (mode2 != 0) {
            suggestedMinimumHeight = size2;
        }
        if (this.f171302o == d.Square) {
            suggestedMinimumWidth = Math.min(suggestedMinimumWidth, suggestedMinimumHeight);
            suggestedMinimumHeight = suggestedMinimumWidth;
        }
        setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        b bVar = b.Correct;
        String str = savedState.f171314d;
        if (str == null) {
            throw new IllegalArgumentException("Serialized pattern is null");
        }
        ArrayList arrayList = new ArrayList();
        for (byte b16 : str.getBytes()) {
            arrayList.add(k.a(b16 / 3, b16 % 3));
        }
        ArrayList arrayList2 = this.f171300m;
        arrayList2.clear();
        a();
        arrayList2.addAll(arrayList);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            this.f171301n[kVar.f436639a][kVar.f436640b] = true;
        }
        setDisplayMode(bVar);
        this.f171309v = b.values()[savedState.f171315e];
        this.f171306s = savedState.f171316f;
        this.f171307t = savedState.f171317g;
        this.f171305r = savedState.f171318h;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        ArrayList arrayList = this.f171300m;
        if (arrayList == null) {
            throw new IllegalArgumentException("pattern is null");
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i16 = 0; i16 < size; i16++) {
            k kVar = (k) arrayList.get(i16);
            bArr[i16] = (byte) ((kVar.f436639a * 3) + kVar.f436640b);
        }
        return new SavedState(parcelableOnSaveInstanceState, new String(bArr), this.f171309v.ordinal(), this.f171306s, this.f171307t, this.f171305r);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        this.G = ((i16 - getPaddingLeft()) - getPaddingRight()) / 3.0f;
        this.H = ((i17 - getPaddingTop()) - getPaddingBottom()) / 3.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f16;
        MotionEvent motionEvent2 = motionEvent;
        int i16 = 0;
        if (!this.f171307t || !isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        float f17 = 0.5f;
        b bVar = b.Correct;
        ArrayList arrayList = this.f171300m;
        boolean z16 = true;
        if (action == 0) {
            arrayList.clear();
            a();
            this.f171309v = bVar;
            invalidate();
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            k kVarC = c(x16, y16);
            if (kVarC != null) {
                this.C = true;
                this.f171309v = bVar;
                a aVar = this.I;
                if (aVar != null) {
                    aVar.onPatternStart(this);
                }
            } else {
                this.C = false;
            }
            if (kVarC != null) {
                float f18 = f(kVarC.f436640b);
                float fG = g(kVarC.f436639a);
                float f19 = this.G * 0.5f;
                float f26 = this.H * 0.5f;
                invalidate((int) (f18 - f19), (int) (fG - f26), (int) (f18 + f19), (int) (fG + f26));
            }
            this.A = x16;
            this.B = y16;
            return true;
        }
        if (action == 1) {
            if (arrayList.isEmpty()) {
                return true;
            }
            this.C = false;
            a aVar2 = this.I;
            if (aVar2 != null) {
                aVar2.onPatternCompleted(this, new ArrayList(arrayList));
            }
            invalidate();
            return true;
        }
        if (action != 2) {
            if (action != 3) {
                return false;
            }
            if (this.C) {
                this.C = false;
                arrayList.clear();
                a();
                this.f171309v = bVar;
                invalidate();
                a aVar3 = this.I;
                if (aVar3 != null) {
                    aVar3.onPatternCleared(this);
                }
            }
            return true;
        }
        float f27 = this.f171303p;
        int historySize = motionEvent.getHistorySize();
        Rect rect = this.f171298h;
        rect.setEmpty();
        boolean z17 = false;
        while (i16 < historySize + 1) {
            float historicalX = i16 < historySize ? motionEvent2.getHistoricalX(i16) : motionEvent.getX();
            float historicalY = i16 < historySize ? motionEvent2.getHistoricalY(i16) : motionEvent.getY();
            k kVarC2 = c(historicalX, historicalY);
            int size = arrayList.size();
            if (kVarC2 != null && size == z16) {
                this.C = z16;
                a aVar4 = this.I;
                if (aVar4 != null) {
                    aVar4.onPatternStart(this);
                }
            }
            float fAbs = Math.abs(historicalX - this.A);
            float fAbs2 = Math.abs(historicalY - this.B);
            if (fAbs > 0.0f || fAbs2 > 0.0f) {
                z17 = true;
            }
            if (!this.C || size <= 0) {
                f16 = f27;
            } else {
                k kVar = (k) arrayList.get(size - 1);
                float f28 = f(kVar.f436640b);
                float fG2 = g(kVar.f436639a);
                float fMin = Math.min(f28, historicalX) - f27;
                float fMax = Math.max(f28, historicalX) + f27;
                float fMin2 = Math.min(fG2, historicalY) - f27;
                float fMax2 = Math.max(fG2, historicalY) + f27;
                if (kVarC2 != null) {
                    float f29 = this.G * f17;
                    float f36 = this.H * f17;
                    float f37 = f(kVarC2.f436640b);
                    float fG3 = g(kVarC2.f436639a);
                    f16 = f27;
                    fMin = Math.min(f37 - f29, fMin);
                    fMax = Math.max(f37 + f29, fMax);
                    fMin2 = Math.min(fG3 - f36, fMin2);
                    fMax2 = Math.max(fG3 + f36, fMax2);
                } else {
                    f16 = f27;
                }
                rect.union(Math.round(fMin), Math.round(fMin2), Math.round(fMax), Math.round(fMax2));
            }
            i16++;
            motionEvent2 = motionEvent;
            f27 = f16;
            f17 = 0.5f;
            z16 = true;
        }
        float x17 = motionEvent.getX();
        this.A = x17;
        if (x17 < getPaddingLeft() + r2) {
            this.A = getPaddingLeft() + r2;
        } else if (this.A > ((getPaddingLeft() + getWidth()) - getPaddingRight()) - r2) {
            this.A = ((getPaddingLeft() + getWidth()) - getPaddingRight()) - r2;
        }
        float y17 = motionEvent.getY();
        this.B = y17;
        if (y17 < getPaddingTop() + r2) {
            this.B = getPaddingTop() + r2;
        } else if (this.B > ((getPaddingTop() + getHeight()) - getPaddingRight()) - r2) {
            this.B = ((getPaddingTop() + getHeight()) - getPaddingBottom()) - r2;
        }
        if (!z17) {
            return true;
        }
        Rect rect2 = this.f171299i;
        rect2.union(rect);
        invalidate(rect2);
        rect2.set(rect);
        return true;
    }

    public void setDisplayLine(boolean z16) {
        this.f171306s = z16;
        invalidate();
    }

    public void setDisplayMode(b bVar) {
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            this.f171308u = getResources().getColor(R.color.f35342m);
        } else if (iOrdinal == 1) {
            this.f171308u = getResources().getColor(R.color.f36035st);
        } else if (iOrdinal == 2) {
            ArrayList arrayList = this.f171300m;
            if (arrayList.size() == 0) {
                throw new IllegalStateException("You should set a pattern before animating.");
            }
            this.f171307t = false;
            this.f171308u = getResources().getColor(R.color.f35342m);
            k kVar = (k) arrayList.get(0);
            this.A = f(kVar.f436640b);
            this.B = g(kVar.f436639a);
            a();
            this.D = SystemClock.elapsedRealtime();
        }
        this.f171309v = bVar;
        invalidate();
    }

    public void setEnableHapticFeedback(boolean z16) {
        this.f171305r = z16;
    }

    public void setEnableInput(boolean z16) {
        this.f171307t = z16;
    }

    public void setOnPatternListener(a aVar) {
        this.I = aVar;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();

        /* renamed from: d, reason: collision with root package name */
        public final String f171314d;

        /* renamed from: e, reason: collision with root package name */
        public final int f171315e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f171316f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f171317g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f171318h;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f171314d = parcel.readString();
            this.f171315e = parcel.readInt();
            this.f171316f = ((Boolean) parcel.readValue(null)).booleanValue();
            this.f171317g = ((Boolean) parcel.readValue(null)).booleanValue();
            this.f171318h = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeString(this.f171314d);
            parcel.writeInt(this.f171315e);
            parcel.writeValue(Boolean.valueOf(this.f171316f));
            parcel.writeValue(Boolean.valueOf(this.f171317g));
            parcel.writeValue(Boolean.valueOf(this.f171318h));
        }

        public SavedState(Parcelable parcelable, String str, int i16, boolean z16, boolean z17, boolean z18) {
            super(parcelable);
            this.f171314d = str;
            this.f171315e = i16;
            this.f171316f = z16;
            this.f171317g = z17;
            this.f171318h = z18;
        }
    }
}

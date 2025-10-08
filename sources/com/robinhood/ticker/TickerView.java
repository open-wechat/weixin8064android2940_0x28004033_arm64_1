package com.robinhood.ticker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import ob.a;
import ob.c;
import ob.d;
import ob.e;
import ob.f;
import ob.g;
import ob.h;
import ob.i;
import ob.j;

/* loaded from: classes12.dex */
public class TickerView extends View {

    /* renamed from: x, reason: collision with root package name */
    public static final Interpolator f27443x = new AccelerateDecelerateInterpolator();

    /* renamed from: d, reason: collision with root package name */
    public final Paint f27444d;

    /* renamed from: e, reason: collision with root package name */
    public final f f27445e;

    /* renamed from: f, reason: collision with root package name */
    public final e f27446f;

    /* renamed from: g, reason: collision with root package name */
    public final ValueAnimator f27447g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f27448h;

    /* renamed from: i, reason: collision with root package name */
    public String f27449i;

    /* renamed from: m, reason: collision with root package name */
    public int f27450m;

    /* renamed from: n, reason: collision with root package name */
    public int f27451n;

    /* renamed from: o, reason: collision with root package name */
    public int f27452o;

    /* renamed from: p, reason: collision with root package name */
    public int f27453p;

    /* renamed from: q, reason: collision with root package name */
    public float f27454q;

    /* renamed from: r, reason: collision with root package name */
    public int f27455r;

    /* renamed from: s, reason: collision with root package name */
    public long f27456s;

    /* renamed from: t, reason: collision with root package name */
    public long f27457t;

    /* renamed from: u, reason: collision with root package name */
    public Interpolator f27458u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f27459v;

    /* renamed from: w, reason: collision with root package name */
    public String f27460w;

    public TickerView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        TextPaint textPaint = new TextPaint(1);
        this.f27444d = textPaint;
        f fVar = new f(textPaint);
        this.f27445e = fVar;
        this.f27446f = new e(fVar);
        this.f27447g = ValueAnimator.ofFloat(1.0f);
        this.f27448h = new Rect();
        c(context, attributeSet, 0, 0);
    }

    public final void a() {
        boolean z16 = this.f27450m != b();
        boolean z17 = this.f27451n != (((int) this.f27445e.f317626c) + getPaddingTop()) + getPaddingBottom();
        if (z16 || z17) {
            requestLayout();
        }
    }

    public final int b() {
        boolean z16 = this.f27459v;
        int i16 = 0;
        float f16 = 0.0f;
        e eVar = this.f27446f;
        if (z16) {
            ArrayList arrayList = eVar.f317620a;
            int size = arrayList.size();
            while (i16 < size) {
                d dVar = (d) arrayList.get(i16);
                dVar.a();
                f16 += dVar.f317614l;
                i16++;
            }
        } else {
            ArrayList arrayList2 = eVar.f317620a;
            int size2 = arrayList2.size();
            while (i16 < size2) {
                d dVar2 = (d) arrayList2.get(i16);
                dVar2.a();
                f16 += dVar2.f317616n;
                i16++;
            }
        }
        return ((int) f16) + getPaddingLeft() + getPaddingRight();
    }

    public void c(Context context, AttributeSet attributeSet, int i16, int i17) throws Resources.NotFoundException {
        j jVar = new j(this, context.getResources());
        int[] iArr = a.f317597a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i16, i17);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, iArr);
            jVar.a(typedArrayObtainStyledAttributes2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        jVar.a(typedArrayObtainStyledAttributes);
        this.f27458u = f27443x;
        this.f27457t = typedArrayObtainStyledAttributes.getInt(11, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE);
        this.f27459v = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.f27452o = jVar.f317635a;
        int i18 = jVar.f317636b;
        Paint paint = this.f27444d;
        if (i18 != 0) {
            paint.setShadowLayer(jVar.f317639e, jVar.f317637c, jVar.f317638d, i18);
        }
        int i19 = jVar.f317643i;
        if (i19 != 0) {
            this.f27455r = i19;
            setTypeface(paint.getTypeface());
        }
        setTextColor(jVar.f317641g);
        setTextSize(jVar.f317642h);
        int i26 = typedArrayObtainStyledAttributes.getInt(12, 0);
        if (i26 == 1) {
            setCharacterLists("0123456789");
        } else if (i26 == 2) {
            setCharacterLists("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
        } else if (isInEditMode()) {
            setCharacterLists("0123456789");
        }
        int i27 = typedArrayObtainStyledAttributes.getInt(13, 0);
        f fVar = this.f27445e;
        if (i27 == 0) {
            fVar.f317628e = i.ANY;
        } else if (i27 == 1) {
            fVar.f317628e = i.UP;
        } else {
            if (i27 != 2) {
                throw new IllegalArgumentException("Unsupported ticker_defaultPreferredScrollingDirection: " + i27);
            }
            fVar.f317628e = i.DOWN;
        }
        if (this.f27446f.f317622c != null) {
            d(jVar.f317640f, false);
        } else {
            this.f27460w = jVar.f317640f;
        }
        typedArrayObtainStyledAttributes.recycle();
        g gVar = new g(this);
        ValueAnimator valueAnimator = this.f27447g;
        valueAnimator.addUpdateListener(gVar);
        valueAnimator.addListener(new h(this));
    }

    public void d(String str, boolean z16) {
        ArrayList arrayList;
        char[] cArr;
        e eVar;
        int i16;
        ArrayList arrayList2;
        char[] cArr2;
        boolean z17;
        int i17;
        TickerView tickerView = this;
        if (TextUtils.equals(str, tickerView.f27449i)) {
            return;
        }
        tickerView.f27449i = str;
        boolean z18 = false;
        char[] charArray = str == null ? new char[0] : str.toCharArray();
        e eVar2 = tickerView.f27446f;
        if (eVar2.f317622c == null) {
            throw new IllegalStateException("Need to call #setCharacterLists first.");
        }
        int i18 = 0;
        while (true) {
            arrayList = eVar2.f317620a;
            if (i18 >= arrayList.size()) {
                break;
            }
            d dVar = (d) arrayList.get(i18);
            dVar.a();
            if (dVar.f317614l > 0.0f) {
                i18++;
            } else {
                arrayList.remove(i18);
            }
        }
        int size = arrayList.size();
        char[] cArr3 = new char[size];
        for (int i19 = 0; i19 < size; i19++) {
            cArr3[i19] = ((d) arrayList.get(i19)).f317605c;
        }
        Set set = eVar2.f317623d;
        ArrayList arrayList3 = new ArrayList();
        int i26 = 0;
        int i27 = 0;
        while (true) {
            boolean z19 = i26 == size ? true : z18;
            boolean z26 = i27 == charArray.length ? true : z18;
            if (z19 && z26) {
                break;
            }
            if (z19) {
                int length = charArray.length - i27;
                for (int i28 = 0; i28 < length; i28++) {
                    arrayList3.add(1);
                }
            } else if (z26) {
                int i29 = size - i26;
                for (int i36 = 0; i36 < i29; i36++) {
                    arrayList3.add(2);
                }
            } else {
                HashSet hashSet = (HashSet) set;
                boolean zContains = hashSet.contains(Character.valueOf(cArr3[i26]));
                boolean zContains2 = hashSet.contains(Character.valueOf(charArray[i27]));
                if (zContains && zContains2) {
                    int i37 = i26 + 1;
                    while (true) {
                        if (i37 >= size) {
                            i17 = size;
                            break;
                        } else {
                            if (!hashSet.contains(Character.valueOf(cArr3[i37]))) {
                                i17 = i37;
                                break;
                            }
                            i37++;
                        }
                    }
                    int length2 = i27 + 1;
                    while (true) {
                        if (length2 >= charArray.length) {
                            length2 = charArray.length;
                            break;
                        } else if (!hashSet.contains(Character.valueOf(charArray[length2]))) {
                            break;
                        } else {
                            length2++;
                        }
                    }
                    int i38 = length2;
                    int i39 = i17 - i26;
                    int i46 = i38 - i27;
                    int iMax = Math.max(i39, i46);
                    if (i39 == i46) {
                        for (int i47 = 0; i47 < iMax; i47++) {
                            arrayList3.add(0);
                        }
                        cArr = charArray;
                        eVar = eVar2;
                        i16 = size;
                        arrayList2 = arrayList;
                        cArr2 = cArr3;
                        z17 = false;
                    } else {
                        int i48 = i39 + 1;
                        int i49 = i46 + 1;
                        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i48, i49);
                        for (int i56 = 0; i56 < i48; i56++) {
                            iArr[i56][0] = i56;
                        }
                        z17 = false;
                        for (int i57 = 0; i57 < i49; i57++) {
                            iArr[0][i57] = i57;
                        }
                        int i58 = 1;
                        while (i58 < i48) {
                            e eVar3 = eVar2;
                            int i59 = 1;
                            while (i59 < i49) {
                                int i66 = i58 - 1;
                                int i67 = size;
                                int i68 = i59 - 1;
                                ArrayList arrayList4 = arrayList;
                                int i69 = cArr3[i66 + i26] == charArray[i68 + i27] ? 0 : 1;
                                int[] iArr2 = iArr[i58];
                                int[] iArr3 = iArr[i66];
                                iArr2[i59] = Math.min(iArr3[i59] + 1, Math.min(iArr2[i68] + 1, iArr3[i68] + i69));
                                i59++;
                                size = i67;
                                arrayList = arrayList4;
                                charArray = charArray;
                                cArr3 = cArr3;
                            }
                            i58++;
                            eVar2 = eVar3;
                        }
                        cArr = charArray;
                        eVar = eVar2;
                        i16 = size;
                        arrayList2 = arrayList;
                        cArr2 = cArr3;
                        ArrayList arrayList5 = new ArrayList(iMax * 2);
                        int i76 = i48 - 1;
                        while (true) {
                            i49--;
                            while (true) {
                                if (i76 <= 0 && i49 <= 0) {
                                    break;
                                }
                                if (i76 == 0) {
                                    arrayList5.add(1);
                                    break;
                                }
                                if (i49 != 0) {
                                    int i77 = i49 - 1;
                                    int i78 = iArr[i76][i77];
                                    int i79 = i76 - 1;
                                    int[] iArr4 = iArr[i79];
                                    int i86 = iArr4[i49];
                                    int i87 = iArr4[i77];
                                    if (i78 < i86 && i78 < i87) {
                                        arrayList5.add(1);
                                        break;
                                    } else {
                                        if (i86 >= i87) {
                                            arrayList5.add(0);
                                            i76 = i79;
                                            break;
                                        }
                                        arrayList5.add(2);
                                    }
                                } else {
                                    arrayList5.add(2);
                                }
                                i76--;
                            }
                        }
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            arrayList3.add(arrayList5.get(size2));
                        }
                    }
                    i27 = i38;
                    i26 = i17;
                } else {
                    cArr = charArray;
                    eVar = eVar2;
                    i16 = size;
                    arrayList2 = arrayList;
                    cArr2 = cArr3;
                    z17 = false;
                    if (zContains) {
                        arrayList3.add(1);
                    } else if (zContains2) {
                        arrayList3.add(2);
                        i26++;
                    } else {
                        arrayList3.add(0);
                        i26++;
                    }
                    i27++;
                }
                tickerView = this;
                z18 = z17;
                eVar2 = eVar;
                size = i16;
                arrayList = arrayList2;
                charArray = cArr;
                cArr3 = cArr2;
            }
        }
        int size3 = arrayList3.size();
        int[] iArr5 = new int[size3];
        for (int i88 = 0; i88 < arrayList3.size(); i88++) {
            iArr5[i88] = ((Integer) arrayList3.get(i88)).intValue();
        }
        int i89 = 0;
        int i96 = 0;
        for (int i97 = 0; i97 < size3; i97++) {
            int i98 = iArr5[i97];
            if (i98 == 0) {
                ((d) arrayList.get(i89)).c(charArray[i96]);
                i89++;
                i96++;
            } else if (i98 == 1) {
                arrayList.add(i89, new d(eVar2.f317622c, eVar2.f317621b));
                ((d) arrayList.get(i89)).c(charArray[i96]);
                i89++;
                i96++;
            } else {
                if (i98 != 2) {
                    throw new IllegalArgumentException("Unknown action: " + iArr5[i97]);
                }
                ((d) arrayList.get(i89)).c((char) 0);
                i89++;
            }
        }
        setContentDescription(str);
        if (z16) {
            ValueAnimator valueAnimator = tickerView.f27447g;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setStartDelay(tickerView.f27456s);
            valueAnimator.setDuration(tickerView.f27457t);
            valueAnimator.setInterpolator(tickerView.f27458u);
            valueAnimator.start();
            return;
        }
        eVar2.a(1.0f);
        int size4 = arrayList.size();
        for (int i99 = 0; i99 < size4; i99++) {
            d dVar2 = (d) arrayList.get(i99);
            dVar2.a();
            dVar2.f317616n = dVar2.f317614l;
        }
        a();
        invalidate();
    }

    public boolean getAnimateMeasurementChange() {
        return this.f27459v;
    }

    public long getAnimationDelay() {
        return this.f27456s;
    }

    public long getAnimationDuration() {
        return this.f27457t;
    }

    public Interpolator getAnimationInterpolator() {
        return this.f27458u;
    }

    public int getGravity() {
        return this.f27452o;
    }

    public String getText() {
        return this.f27449i;
    }

    public int getTextColor() {
        return this.f27453p;
    }

    public float getTextSize() {
        return this.f27454q;
    }

    public Typeface getTypeface() {
        return this.f27444d.getTypeface();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        e eVar = this.f27446f;
        ArrayList arrayList = eVar.f317620a;
        int size = arrayList.size();
        float f16 = 0.0f;
        for (int i16 = 0; i16 < size; i16++) {
            d dVar = (d) arrayList.get(i16);
            dVar.a();
            f16 += dVar.f317614l;
        }
        f fVar = this.f27445e;
        float f17 = fVar.f317626c;
        int i17 = this.f27452o;
        Rect rect = this.f27448h;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f18 = (i17 & 16) == 16 ? rect.top + ((iHeight - f17) / 2.0f) : 0.0f;
        float f19 = (i17 & 1) == 1 ? rect.left + ((iWidth - f16) / 2.0f) : 0.0f;
        if ((i17 & 48) == 48) {
            f18 = 0.0f;
        }
        if ((i17 & 80) == 80) {
            f18 = rect.top + (iHeight - f17);
        }
        if ((i17 & 8388611) == 8388611) {
            f19 = 0.0f;
        }
        if ((i17 & 8388613) == 8388613) {
            f19 = rect.left + (iWidth - f16);
        }
        canvas.translate(f19, f18);
        canvas.clipRect(0.0f, 0.0f, f16, f17);
        canvas.translate(0.0f, fVar.f317627d);
        Paint paint = this.f27444d;
        ArrayList arrayList2 = eVar.f317620a;
        int size2 = arrayList2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            d dVar2 = (d) arrayList2.get(i18);
            if (dVar2.b(canvas, paint, dVar2.f317607e, dVar2.f317610h, dVar2.f317611i)) {
                int i19 = dVar2.f317610h;
                if (i19 >= 0) {
                    dVar2.f317605c = dVar2.f317607e[i19];
                }
                dVar2.f317617o = dVar2.f317611i;
            }
            dVar2.b(canvas, paint, dVar2.f317607e, dVar2.f317610h + 1, dVar2.f317611i - dVar2.f317612j);
            dVar2.b(canvas, paint, dVar2.f317607e, dVar2.f317610h - 1, dVar2.f317611i + dVar2.f317612j);
            dVar2.a();
            canvas.translate(dVar2.f317614l, 0.0f);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        this.f27450m = b();
        this.f27451n = ((int) this.f27445e.f317626c) + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSize(this.f27450m, i16), View.resolveSize(this.f27451n, i17));
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f27448h.set(getPaddingLeft(), getPaddingTop(), i16 - getPaddingRight(), i17 - getPaddingBottom());
    }

    public void setAnimateMeasurementChange(boolean z16) {
        this.f27459v = z16;
    }

    public void setAnimationDelay(long j16) {
        this.f27456s = j16;
    }

    public void setAnimationDuration(long j16) {
        this.f27457t = j16;
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.f27458u = interpolator;
    }

    public void setCharacterLists(String... strArr) {
        e eVar = this.f27446f;
        eVar.getClass();
        eVar.f317622c = new c[strArr.length];
        for (int i16 = 0; i16 < strArr.length; i16++) {
            eVar.f317622c[i16] = new c(strArr[i16]);
        }
        eVar.f317623d = new HashSet();
        for (int i17 = 0; i17 < strArr.length; i17++) {
            eVar.f317623d.addAll(((HashMap) eVar.f317622c[i17].f317602c).keySet());
        }
        String str = this.f27460w;
        if (str != null) {
            d(str, false);
            this.f27460w = null;
        }
    }

    public void setGravity(int i16) {
        if (this.f27452o != i16) {
            this.f27452o = i16;
            invalidate();
        }
    }

    public void setPreferredScrollingDirection(i iVar) {
        this.f27445e.f317628e = iVar;
    }

    public void setText(String str) {
        d(str, !TextUtils.isEmpty(this.f27449i));
    }

    public void setTextColor(int i16) {
        if (this.f27453p != i16) {
            this.f27453p = i16;
            this.f27444d.setColor(i16);
            invalidate();
        }
    }

    public void setTextSize(float f16) {
        if (this.f27454q != f16) {
            this.f27454q = f16;
            this.f27444d.setTextSize(f16);
            f fVar = this.f27445e;
            ((HashMap) fVar.f317625b).clear();
            Paint.FontMetrics fontMetrics = fVar.f317624a.getFontMetrics();
            float f17 = fontMetrics.bottom;
            float f18 = fontMetrics.top;
            fVar.f317626c = f17 - f18;
            fVar.f317627d = -f18;
            a();
            invalidate();
        }
    }

    public void setTypeface(Typeface typeface) {
        int i16 = this.f27455r;
        if (i16 == 3) {
            typeface = Typeface.create(typeface, 3);
        } else if (i16 == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i16 == 2) {
            typeface = Typeface.create(typeface, 2);
        }
        this.f27444d.setTypeface(typeface);
        f fVar = this.f27445e;
        ((HashMap) fVar.f317625b).clear();
        Paint.FontMetrics fontMetrics = fVar.f317624a.getFontMetrics();
        float f16 = fontMetrics.bottom;
        float f17 = fontMetrics.top;
        fVar.f317626c = f16 - f17;
        fVar.f317627d = -f17;
        a();
        invalidate();
    }

    public TickerView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        TextPaint textPaint = new TextPaint(1);
        this.f27444d = textPaint;
        f fVar = new f(textPaint);
        this.f27445e = fVar;
        this.f27446f = new e(fVar);
        this.f27447g = ValueAnimator.ofFloat(1.0f);
        this.f27448h = new Rect();
        c(context, attributeSet, i16, 0);
    }
}

package com.tencent.mm.ui.indicator;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.CustomViewPager;
import g4.r1;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class TitlePageIndicator extends View implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public ViewPager.OnPageChangeListener f195761d;

    /* renamed from: e, reason: collision with root package name */
    public int f195762e;

    /* renamed from: f, reason: collision with root package name */
    public float f195763f;

    /* renamed from: g, reason: collision with root package name */
    public int f195764g;

    /* renamed from: h, reason: collision with root package name */
    public int f195765h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f195766i;

    /* renamed from: m, reason: collision with root package name */
    public int f195767m;
    private CustomViewPager mViewPager;

    /* renamed from: n, reason: collision with root package name */
    public int f195768n;

    /* renamed from: o, reason: collision with root package name */
    public int f195769o;

    /* renamed from: p, reason: collision with root package name */
    public int f195770p;

    /* renamed from: q, reason: collision with root package name */
    public float f195771q;

    /* renamed from: r, reason: collision with root package name */
    public float f195772r;

    /* renamed from: s, reason: collision with root package name */
    public float f195773s;

    /* renamed from: t, reason: collision with root package name */
    public int f195774t;

    /* renamed from: u, reason: collision with root package name */
    public float f195775u;

    /* renamed from: v, reason: collision with root package name */
    public int f195776v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f195777w;

    /* renamed from: x, reason: collision with root package name */
    public a f195778x;

    /* renamed from: y, reason: collision with root package name */
    public a f195779y;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();

        /* renamed from: d, reason: collision with root package name */
        public int f195780d;

        public SavedState(Parcel parcel, b bVar) {
            super(parcel);
            this.f195780d = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f195780d);
        }
    }

    public TitlePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f195762e = -1;
        this.f195766i = new Paint();
        new Rect();
        this.f195775u = -1.0f;
        this.f195776v = -1;
        b();
    }

    private int getCount() {
        return this.mViewPager.getAdapter().getCount() + 1;
    }

    public final Rect a(int i16, Paint paint) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        CharSequence pageTitle = this.mViewPager.getAdapter().getPageTitle(i16);
        if (pageTitle == null) {
            pageTitle = "";
        }
        paint.getTextBounds(pageTitle.toString(), 0, pageTitle.length(), rect2);
        rect.left = 0;
        rect.top = (getHeight() - rect2.height()) / 2;
        rect.right = rect.left + rect2.width();
        rect.bottom = rect.top + rect2.height();
        return rect;
    }

    public final void b() {
        if (isInEditMode()) {
            return;
        }
        this.f195772r = is4.a.b(getContext(), 16);
        this.f195771q = is4.a.b(getContext(), 16);
        this.f195773s = is4.a.b(getContext(), 16);
        this.f195767m = is4.a.d(getContext(), R.color.f35333d);
        this.f195768n = is4.a.d(getContext(), R.color.aaw);
        this.f195769o = is4.a.b(getContext(), 17);
        this.f195770p = is4.a.b(getContext(), 22);
        this.f195778x = new a(this.f195767m, this.f195768n, 100);
        this.f195779y = new a(this.f195768n, this.f195767m, 100);
        Paint paint = this.f195766i;
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.LEFT);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        Method method = r1.f235940a;
        this.f195774t = viewConfiguration.getScaledPagingTouchSlop();
    }

    public float getClipPadding() {
        return this.f195773s;
    }

    public int getSelectedColor() {
        return this.f195768n;
    }

    public int getTextColor() {
        return this.f195767m;
    }

    public float getTextSize() {
        return this.f195766i.getTextSize();
    }

    public float getTitlePadding() {
        return this.f195771q;
    }

    public float getTopPadding() {
        return this.f195772r;
    }

    public Typeface getTypeface() {
        return this.f195766i.getTypeface();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        int count;
        int i16;
        int i17;
        Rect rectA;
        CustomViewPager customViewPager;
        super.onDraw(canvas);
        if (this.mViewPager == null || (count = getCount()) == 0) {
            return;
        }
        if (this.f195762e == -1 && (customViewPager = this.mViewPager) != null) {
            this.f195762e = customViewPager.getCurrentItem();
        }
        int left = getLeft();
        int width = getWidth() + left;
        int i18 = this.f195762e;
        float f16 = this.f195763f;
        if (f16 > 0.5d) {
            i18++;
            f16 = 1.0f - f16;
        }
        Paint paint = this.f195766i;
        ArrayList arrayList = new ArrayList();
        int count2 = getCount();
        int width2 = getWidth();
        getHeight();
        int i19 = width2 / 2;
        int i26 = 0;
        while (i26 < count2) {
            if (i18 == i26) {
                paint.setTextSize(this.f195770p - ((r10 - this.f195769o) * f16));
                rectA = a(i26, paint);
            } else {
                int i27 = this.f195770p;
                paint.setTextSize(this.f195769o + ((i27 - r11) * f16));
                rectA = a(i26, paint);
            }
            int i28 = rectA.right - rectA.left;
            float f17 = i28;
            int clipPadding = (((int) (i19 - (f17 / 2.0f))) - (((int) (this.f195764g - (this.f195763f * (f17 + getClipPadding())))) / 2)) + (((int) ((i26 - this.f195762e) * ((width2 - i28) - getClipPadding()))) / 2);
            rectA.left = clipPadding;
            rectA.right = clipPadding + i28;
            arrayList.add(rectA);
            i26++;
            count2 = count2;
            i19 = i19;
        }
        int size = arrayList.size();
        if (this.f195762e >= size) {
            setCurrentItem(size - 1);
            return;
        }
        int i29 = 0;
        while (i29 < count) {
            Rect rect = (Rect) arrayList.get(i29);
            int i36 = rect.left;
            if ((i36 <= left || i36 >= width) && ((i16 = rect.right) <= left || i16 >= width)) {
                i17 = i29;
            } else {
                boolean z16 = i29 == i18;
                CharSequence pageTitle = this.mViewPager.getAdapter().getPageTitle(i29);
                if (pageTitle == null) {
                    pageTitle = "";
                }
                if (z16) {
                    paint.setTextSize(this.f195770p - ((r7 - this.f195769o) * f16));
                    paint.setColor(this.f195779y.a((int) (100.0f * f16)));
                } else {
                    int i37 = this.f195770p;
                    paint.setTextSize(this.f195769o + ((i37 - r10) * f16));
                    paint.setColor(this.f195778x.a((int) (100.0f * f16)));
                }
                i17 = i29;
                canvas.drawText(pageTitle, 0, pageTitle.length(), rect.left, rect.bottom, paint);
            }
            i29 = i17 + 1;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        this.f195765h = i16;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f195761d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i16);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        m2.j("MicroMsg.TitlePageIndicator", "onPageScrolled %s, %s, %s", Integer.valueOf(i16), Float.valueOf(f16), Integer.valueOf(i17));
        this.f195762e = i16;
        this.f195763f = f16;
        this.f195764g = i17;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f195761d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i16, f16, i17);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        if (this.f195765h == 0) {
            this.f195762e = i16;
            invalidate();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f195761d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i16);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f195762e = savedState.f195780d;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f195780d = this.f195762e;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.indicator.TitlePageIndicator.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentItem(int i16) throws Resources.NotFoundException {
        CustomViewPager customViewPager = this.mViewPager;
        if (customViewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        customViewPager.setCurrentItem(i16);
        this.f195762e = i16;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f195761d = onPageChangeListener;
    }

    public void setSelectedBold(boolean z16) {
        invalidate();
    }

    public void setSelectedColor(int i16) {
        this.f195768n = i16;
        invalidate();
    }

    public void setTextColor(int i16) {
        this.f195766i.setColor(i16);
        this.f195767m = i16;
        invalidate();
    }

    public void setTextSize(float f16) {
        this.f195766i.setTextSize(f16);
        invalidate();
    }

    public void setTitlePadding(float f16) {
        this.f195771q = f16;
        invalidate();
    }

    public void setTopPadding(float f16) {
        this.f195772r = f16;
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        this.f195766i.setTypeface(typeface);
        invalidate();
    }

    public void setViewPager(CustomViewPager customViewPager) {
        CustomViewPager customViewPager2 = this.mViewPager;
        if (customViewPager2 == customViewPager) {
            return;
        }
        if (customViewPager2 != null) {
            customViewPager2.setOnPageChangeListener(null);
        }
        if (customViewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.mViewPager = customViewPager;
        customViewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public TitlePageIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f195762e = -1;
        this.f195766i = new Paint();
        new Rect();
        this.f195775u = -1.0f;
        this.f195776v = -1;
        b();
    }
}

package com.tencent.mm.ui.widget.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.ok;
import com.tencent.mm.view.x2c.X2CAppCompatButton;
import j61.q0;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s55.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001b\u0010\u001dJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/ui/widget/button/WeButton;", "Lcom/tencent/mm/view/x2c/X2CAppCompatButton;", "", "resId", "Loh5/f0;", "setIcon", "radius", "setRadius", "color", q0.NAME, "setTextColor", "m", "I", "getHorizontalPadding", "()I", "setHorizontalPadding", "(I)V", "horizontalPadding", "n", "getContentWidth", "setContentWidth", "contentWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "c55/a", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class WeButton extends X2CAppCompatButton {

    /* renamed from: f, reason: collision with root package name */
    public int f198147f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f198148g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f198149h;

    /* renamed from: i, reason: collision with root package name */
    public final int f198150i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int horizontalPadding;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int contentWidth;

    /* renamed from: o, reason: collision with root package name */
    public int f198153o;

    /* renamed from: p, reason: collision with root package name */
    public int f198154p;

    /* renamed from: q, reason: collision with root package name */
    public final int f198155q;

    /* renamed from: r, reason: collision with root package name */
    public int f198156r;

    /* renamed from: s, reason: collision with root package name */
    public int f198157s;

    /* renamed from: t, reason: collision with root package name */
    public final int f198158t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeButton(Context context, AttributeSet attributeSet, int i16) {
        Integer numValueOf;
        super(context, attributeSet, i16);
        o.g(context, "context");
        new Path();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352118t);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.f352102d);
            o.f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            this.f198147f = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            this.f198148g = typedArrayObtainStyledAttributes2.getDrawable(2);
            this.f198150i = (int) (typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0) * lk.f195936b);
            this.f198155q = typedArrayObtainStyledAttributes.getColor(0, 0);
            this.f198158t = typedArrayObtainStyledAttributes.getColor(1, 0);
            typedArrayObtainStyledAttributes.recycle();
            typedArrayObtainStyledAttributes2.recycle();
        }
        setClipToOutline(true);
        setOutlineProvider(new c55.a(this.f198147f));
        Drawable background = getBackground();
        if (background != null) {
            numValueOf = Integer.valueOf(background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0);
        } else {
            numValueOf = null;
        }
        o.d(numValueOf);
        int iIntValue = numValueOf.intValue();
        this.f198153o = iIntValue;
        if (ok.f196328b) {
            if (iIntValue == getContext().getColor(R.color.Brand_100)) {
                iIntValue = getContext().getColor(R.color.Brand_100_CARE);
            } else if (iIntValue == getContext().getColor(R.color.Red_100)) {
                iIntValue = getContext().getColor(R.color.Red_100_CARE);
            }
        }
        this.f198153o = iIntValue;
        this.f198154p = gk.b(context.getResources().getColor(R.color.abv), this.f198153o);
        ok.i(getPaint());
        this.f198156r = getCurrentTextColor();
        this.f198157s = gk.b(context.getResources().getColor(R.color.abv), getCurrentTextColor());
        a();
    }

    public final void a() {
        Drawable drawable = this.f198148g;
        if (drawable != null) {
            int i16 = this.f198150i;
            if (drawable != null) {
                drawable.setBounds(0, 0, i16, i16);
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/widget/button/WeButton", "updateicon", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/widget/button/WeButton", "updateicon", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable drawable2 = this.f198148g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i16, i16);
                drawable2.draw(canvas);
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), bitmapCreateBitmap);
            this.f198149h = bitmapDrawable;
            bitmapDrawable.setBounds(0, 0, i16, i16);
            Drawable drawable3 = this.f198149h;
            if (drawable3 != null) {
                drawable3.setColorFilter(this.f198156r, PorterDuff.Mode.SRC_ATOP);
            }
            setCompoundDrawables(this.f198149h, null, null, null);
            Rect rect = new Rect();
            getPaint().getTextBounds(getText().toString(), 0, getText().length(), rect);
            float fWidth = rect.width();
            getContext();
            this.contentWidth = i16 + lk.e(getContext(), R.dimen.alo) + ((int) (fWidth * lk.f195936b));
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int width;
        o.g(canvas, "canvas");
        super.draw(canvas);
        if (getWidth() <= 0 || this.f198148g == null || (width = (int) ((getWidth() / 2.0d) - (this.contentWidth / 2.0d))) == this.horizontalPadding || width <= getPaddingLeft()) {
            return;
        }
        this.horizontalPadding = width;
        setPadding(width, 0, width, 0);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int i16 = this.f198153o;
        if (i16 != 0) {
            int i17 = this.f198156r;
            if (isPressed()) {
                i16 = this.f198154p;
                i17 = this.f198157s;
            } else if (!isEnabled()) {
                i16 = this.f198155q;
                i17 = this.f198158t;
            }
            super.setBackgroundColor(i16);
            super.setTextColor(i17);
            Drawable drawable = this.f198149h;
            if (drawable != null) {
                gk.f(drawable, i17);
            }
        }
    }

    public final int getContentWidth() {
        return this.contentWidth;
    }

    public final int getHorizontalPadding() {
        return this.horizontalPadding;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        return super.post(runnable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        if (this.f198153o != i16) {
            this.f198153o = i16;
            this.f198154p = gk.b(getContext().getColor(R.color.abv), this.f198153o);
        }
        super.setBackgroundColor(i16);
    }

    public final void setContentWidth(int i16) {
        this.contentWidth = i16;
    }

    public final void setHorizontalPadding(int i16) {
        this.horizontalPadding = i16;
    }

    public final void setIcon(int i16) {
        this.f198148g = getContext().getDrawable(i16);
        a();
    }

    public final void setRadius(int i16) {
        this.f198147f = i16;
        setClipToOutline(true);
        setOutlineProvider(new c55.a(i16));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i16) {
        if (this.f198156r != i16) {
            this.f198156r = i16;
            this.f198157s = gk.b(getContext().getResources().getColor(R.color.abv), this.f198156r);
        }
        super.setTextColor(i16);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}

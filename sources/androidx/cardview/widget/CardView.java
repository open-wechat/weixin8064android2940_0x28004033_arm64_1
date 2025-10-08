package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import s0.a;
import s0.b;
import s0.c;
import s0.d;
import s0.e;

/* loaded from: classes12.dex */
public class CardView extends FrameLayout {

    /* renamed from: i */
    public static final int[] f6059i = {R.attr.colorBackground};

    /* renamed from: m */
    public static final d f6060m = new b();

    /* renamed from: d */
    public boolean f6061d;

    /* renamed from: e */
    public boolean f6062e;

    /* renamed from: f */
    public final Rect f6063f;

    /* renamed from: g */
    public final Rect f6064g;

    /* renamed from: h */
    public final c f6065h;

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.bm);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((b) f6060m).a(this.f6065h).f351269h;
    }

    public float getCardElevation() {
        return ((a) this.f6065h).f351261b.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f6063f.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f6063f.left;
    }

    public int getContentPaddingRight() {
        return this.f6063f.right;
    }

    public int getContentPaddingTop() {
        return this.f6063f.top;
    }

    public float getMaxCardElevation() {
        return ((b) f6060m).a(this.f6065h).f351266e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f6062e;
    }

    public float getRadius() {
        return ((b) f6060m).a(this.f6065h).f351262a;
    }

    public boolean getUseCompatPadding() {
        return this.f6061d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public void setCardBackgroundColor(int i16) {
        d dVar = f6060m;
        c cVar = this.f6065h;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i16);
        e eVarA = ((b) dVar).a(cVar);
        eVarA.b(colorStateListValueOf);
        eVarA.invalidateSelf();
    }

    public void setCardElevation(float f16) {
        ((a) this.f6065h).f351261b.setElevation(f16);
    }

    public void setMaxCardElevation(float f16) {
        ((b) f6060m).b(this.f6065h, f16);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i16) {
        super.setMinimumHeight(i16);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i16) {
        super.setMinimumWidth(i16);
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i16, int i17, int i18, int i19) {
    }

    public void setPreventCornerOverlap(boolean z16) {
        if (z16 != this.f6062e) {
            this.f6062e = z16;
            d dVar = f6060m;
            c cVar = this.f6065h;
            b bVar = (b) dVar;
            bVar.b(cVar, bVar.a(cVar).f351266e);
        }
    }

    public void setRadius(float f16) {
        e eVarA = ((b) f6060m).a(this.f6065h);
        if (f16 == eVarA.f351262a) {
            return;
        }
        eVarA.f351262a = f16;
        eVarA.c(null);
        eVarA.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z16) {
        if (this.f6061d != z16) {
            this.f6061d = z16;
            d dVar = f6060m;
            c cVar = this.f6065h;
            b bVar = (b) dVar;
            bVar.b(cVar, bVar.a(cVar).f351266e);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i16) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i16);
        Rect rect = new Rect();
        this.f6063f = rect;
        this.f6064g = new Rect();
        a aVar = new a(this);
        this.f6065h = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r0.a.f341271a, i16, com.tencent.mm.R.style.e5);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f6059i);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.tencent.mm.R.color.hk) : getResources().getColor(com.tencent.mm.R.color.hj));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f6061d = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f6062e = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        b bVar = (b) f6060m;
        e eVar = new e(colorStateListValueOf, dimension);
        aVar.f351260a = eVar;
        setBackgroundDrawable(eVar);
        setClipToOutline(true);
        setElevation(dimension2);
        bVar.b(aVar, dimension3);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        e eVarA = ((b) f6060m).a(this.f6065h);
        eVarA.b(colorStateList);
        eVarA.invalidateSelf();
    }
}

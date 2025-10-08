package com.google.android.material.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.tencent.mm.R;
import q9.a;
import v9.d0;

/* loaded from: classes12.dex */
public class MaterialCardView extends CardView {

    /* renamed from: n */
    public final a f26094n;

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.hc);
    }

    public int getStrokeColor() {
        return this.f26094n.f333705b;
    }

    public int getStrokeWidth() {
        return this.f26094n.f333706c;
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f16) {
        super.setRadius(f16);
        this.f26094n.b();
    }

    public void setStrokeColor(int i16) {
        a aVar = this.f26094n;
        aVar.f333705b = i16;
        aVar.b();
    }

    public void setStrokeWidth(int i16) {
        a aVar = this.f26094n;
        aVar.f333706c = i16;
        aVar.b();
        aVar.a();
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296765o, i16, R.style.vb, new int[0]);
        a aVar = new a(this);
        this.f26094n = aVar;
        aVar.f333705b = typedArrayD.getColor(0, -1);
        aVar.f333706c = typedArrayD.getDimensionPixelSize(1, 0);
        aVar.b();
        aVar.a();
        typedArrayD.recycle();
    }
}

package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* loaded from: classes12.dex */
public class e0 {

    /* renamed from: a */
    public final CompoundButton f5420a;

    /* renamed from: b */
    public ColorStateList f5421b = null;

    /* renamed from: c */
    public PorterDuff.Mode f5422c = null;

    /* renamed from: d */
    public boolean f5423d = false;

    /* renamed from: e */
    public boolean f5424e = false;

    /* renamed from: f */
    public boolean f5425f;

    public e0(CompoundButton compoundButton) {
        this.f5420a = compoundButton;
    }

    public void a() {
        CompoundButton compoundButton = this.f5420a;
        Drawable drawableA = androidx.core.widget.f.a(compoundButton);
        if (drawableA != null) {
            if (this.f5423d || this.f5424e) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f5423d) {
                    y3.b.h(drawableMutate, this.f5421b);
                }
                if (this.f5424e) {
                    y3.b.i(drawableMutate, this.f5422c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b(AttributeSet attributeSet, int i16) {
        int resourceId;
        CompoundButton compoundButton = this.f5420a;
        TypedArray typedArrayObtainStyledAttributes = compoundButton.getContext().obtainStyledAttributes(attributeSet, g0.a.f234467m, i16, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(h0.a.a(compoundButton.getContext(), resourceId));
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                androidx.core.widget.e.c(compoundButton, typedArrayObtainStyledAttributes.getColorStateList(1));
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                androidx.core.widget.e.d(compoundButton, y0.c(typedArrayObtainStyledAttributes.getInt(2, -1), null));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}

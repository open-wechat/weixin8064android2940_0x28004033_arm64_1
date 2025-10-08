package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* loaded from: classes12.dex */
public class q2 {

    /* renamed from: a */
    public final Context f5551a;

    /* renamed from: b */
    public final TypedArray f5552b;

    /* renamed from: c */
    public TypedValue f5553c;

    public q2(Context context, TypedArray typedArray) {
        this.f5551a = context;
        this.f5552b = typedArray;
    }

    public static q2 l(Context context, AttributeSet attributeSet, int[] iArr, int i16, int i17) {
        return new q2(context, context.obtainStyledAttributes(attributeSet, iArr, i16, i17));
    }

    public boolean a(int i16, boolean z16) {
        return this.f5552b.getBoolean(i16, z16);
    }

    public ColorStateList b(int i16) {
        int resourceId;
        TypedArray typedArray = this.f5552b;
        if (typedArray.hasValue(i16) && (resourceId = typedArray.getResourceId(i16, 0)) != 0) {
            Object obj = h0.a.f257187a;
            ColorStateList colorStateList = this.f5551a.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i16);
    }

    public int c(int i16, int i17) {
        return this.f5552b.getDimensionPixelOffset(i16, i17);
    }

    public int d(int i16, int i17) {
        return this.f5552b.getDimensionPixelSize(i16, i17);
    }

    public Drawable e(int i16) {
        int resourceId;
        TypedArray typedArray = this.f5552b;
        return (!typedArray.hasValue(i16) || (resourceId = typedArray.getResourceId(i16, 0)) == 0) ? typedArray.getDrawable(i16) : h0.a.a(this.f5551a, resourceId);
    }

    public Drawable f(int i16) {
        int resourceId;
        TypedArray typedArray = this.f5552b;
        if (!typedArray.hasValue(i16) || (resourceId = typedArray.getResourceId(i16, 0)) == 0) {
            return null;
        }
        return h0.f().i(this.f5551a, resourceId, true);
    }

    public Typeface g(int i16, int i17, w3.p pVar) {
        int resourceId = this.f5552b.getResourceId(i16, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f5553c == null) {
            this.f5553c = new TypedValue();
        }
        TypedValue typedValue = this.f5553c;
        ThreadLocal threadLocal = w3.q.f388726a;
        Context context = this.f5551a;
        if (context.isRestricted()) {
            return null;
        }
        return w3.q.b(context, resourceId, typedValue, i17, pVar, null, true, false);
    }

    public int h(int i16, int i17) {
        return this.f5552b.getInt(i16, i17);
    }

    public int i(int i16, int i17) {
        return this.f5552b.getResourceId(i16, i17);
    }

    public CharSequence j(int i16) {
        return this.f5552b.getText(i16);
    }

    public boolean k(int i16) {
        return this.f5552b.hasValue(i16);
    }

    public void m() {
        this.f5552b.recycle();
    }
}

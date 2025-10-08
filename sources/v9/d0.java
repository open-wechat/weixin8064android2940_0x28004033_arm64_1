package v9;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f380277a = {R.attr.f35020cq};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f380278b = {R.attr.f35022cs};

    public static void a(Context context, AttributeSet attributeSet, int i16, int i17) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296774x, i16, i17);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z16) {
            c(context, f380278b, "Theme.MaterialComponents");
        }
        c(context, f380277a, "Theme.AppCompat");
    }

    public static void b(Context context, AttributeSet attributeSet, int[] iArr, int i16, int i17, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296774x, i16, i17);
        boolean z16 = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 != null && iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i16, i17);
            for (int i18 : iArr2) {
                if (typedArrayObtainStyledAttributes2.getResourceId(i18, -1) == -1) {
                    typedArrayObtainStyledAttributes2.recycle();
                    break;
                }
            }
            typedArrayObtainStyledAttributes2.recycle();
            z16 = true;
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z16 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!z16) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static void c(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (zHasValue) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    public static TypedArray d(Context context, AttributeSet attributeSet, int[] iArr, int i16, int i17, int... iArr2) {
        a(context, attributeSet, i16, i17);
        b(context, attributeSet, iArr, i16, i17, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i16, i17);
    }
}

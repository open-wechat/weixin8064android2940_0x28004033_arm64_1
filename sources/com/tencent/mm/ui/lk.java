package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.util.TypedValue;

/* loaded from: classes9.dex */
public abstract class lk {

    /* renamed from: a */
    public static float f195935a = -1.0f;

    /* renamed from: b */
    public static float f195936b = 1.0f;

    /* renamed from: c */
    public static final SparseIntArray f195937c = new SparseIntArray();

    public static int a(Context context, int i16) {
        return Math.round(f(context) * i16);
    }

    public static int b(Context context, int i16) {
        return Math.round(i16 / f(context));
    }

    public static int c(Context context, int i16) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i16, typedValue, true);
        return typedValue.data;
    }

    public static Drawable d(Context context, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i16});
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable;
    }

    public static int e(Context context, int i16) throws Resources.NotFoundException {
        if (context == null) {
            kk.b("WeUIResHelper", "get dimension pixel size, resId %d, but context is null" + i16, new Object[0]);
            return 0;
        }
        SparseIntArray sparseIntArray = f195937c;
        int i17 = sparseIntArray.get(i16, 0);
        if (i17 != 0) {
            return i17;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i16);
        sparseIntArray.put(i16, dimensionPixelSize);
        return dimensionPixelSize;
    }

    public static float f(Context context) {
        if (context != null && f195935a < 0.0f) {
            f195935a = context.getResources().getDisplayMetrics().density;
        }
        return f195935a;
    }
}

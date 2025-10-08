package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;

/* loaded from: classes12.dex */
public abstract class m2 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f5507a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f5508b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f5509c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f5510d = {R.attr.state_pressed};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f5511e = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f5512f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f5513g = new int[1];

    public static int a(Context context, int i16) {
        ColorStateList colorStateListC = c(context, i16);
        if (colorStateListC != null && colorStateListC.isStateful()) {
            return colorStateListC.getColorForState(f5508b, colorStateListC.getDefaultColor());
        }
        ThreadLocal threadLocal = f5507a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f16 = typedValue.getFloat();
        return x3.b.i(b(context, i16), Math.round(Color.alpha(r4) * f16));
    }

    public static int b(Context context, int i16) {
        int[] iArr = f5513g;
        iArr[0] = i16;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:3:0x000a, B:5:0x0010, B:7:0x0016, B:12:0x0021), top: B:17:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.res.ColorStateList c(android.content.Context r3, int r4) {
        /*
            int[] r0 = androidx.appcompat.widget.m2.f5513g
            r1 = 0
            r0[r1] = r4
            r4 = 0
            android.content.res.TypedArray r4 = r3.obtainStyledAttributes(r4, r0)
            boolean r0 = r4.hasValue(r1)     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L21
            int r0 = r4.getResourceId(r1, r1)     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L21
            java.lang.Object r2 = h0.a.f257187a     // Catch: java.lang.Throwable -> L1f
            android.content.res.ColorStateList r3 = r3.getColorStateList(r0)     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L21
            goto L25
        L1f:
            r3 = move-exception
            goto L29
        L21:
            android.content.res.ColorStateList r3 = r4.getColorStateList(r1)     // Catch: java.lang.Throwable -> L1f
        L25:
            r4.recycle()
            return r3
        L29:
            r4.recycle()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.m2.c(android.content.Context, int):android.content.res.ColorStateList");
    }
}

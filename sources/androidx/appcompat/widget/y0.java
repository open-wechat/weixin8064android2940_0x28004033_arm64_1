package androidx.appcompat.widget;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;

/* loaded from: classes12.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Rect f5597a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public static final Class f5598b;

    static {
        try {
            f5598b = Class.forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(Drawable drawable) {
        if (!(drawable instanceof DrawableContainer)) {
            if (drawable instanceof y3.k) {
                ((y3.l) ((y3.k) drawable)).getClass();
                return a(null);
            }
            if (drawable instanceof i0.a) {
                return a(((i0.a) drawable).f265975d);
            }
            if (drawable instanceof ScaleDrawable) {
                return a(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!a(drawable2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Rect b(android.graphics.drawable.Drawable r11) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.Class r0 = androidx.appcompat.widget.y0.f5598b
            if (r0 == 0) goto L95
            boolean r1 = r11 instanceof y3.k     // Catch: java.lang.Exception -> L95
            if (r1 == 0) goto L11
            y3.k r11 = (y3.k) r11     // Catch: java.lang.Exception -> L95
            y3.l r11 = (y3.l) r11     // Catch: java.lang.Exception -> L95
            r1 = 0
            r11.getClass()     // Catch: java.lang.Exception -> L95
            r11 = r1
        L11:
            java.lang.Class r1 = r11.getClass()     // Catch: java.lang.Exception -> L95
            java.lang.String r2 = "getOpticalInsets"
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L95
            java.lang.reflect.Method r1 = r1.getMethod(r2, r4)     // Catch: java.lang.Exception -> L95
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L95
            java.lang.Object r11 = r1.invoke(r11, r2)     // Catch: java.lang.Exception -> L95
            if (r11 == 0) goto L95
            android.graphics.Rect r1 = new android.graphics.Rect     // Catch: java.lang.Exception -> L95
            r1.<init>()     // Catch: java.lang.Exception -> L95
            java.lang.reflect.Field[] r0 = r0.getFields()     // Catch: java.lang.Exception -> L95
            int r2 = r0.length     // Catch: java.lang.Exception -> L95
            r4 = r3
        L31:
            if (r4 >= r2) goto L94
            r5 = r0[r4]     // Catch: java.lang.Exception -> L95
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Exception -> L95
            int r7 = r6.hashCode()     // Catch: java.lang.Exception -> L95
            r8 = 1
            r9 = 3
            r10 = 2
            switch(r7) {
                case -1383228885: goto L62;
                case 115029: goto L58;
                case 3317767: goto L4e;
                case 108511772: goto L44;
                default: goto L43;
            }     // Catch: java.lang.Exception -> L95
        L43:
            goto L6c
        L44:
            java.lang.String r7 = "right"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> L95
            if (r6 == 0) goto L6c
            r6 = r10
            goto L6d
        L4e:
            java.lang.String r7 = "left"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> L95
            if (r6 == 0) goto L6c
            r6 = r3
            goto L6d
        L58:
            java.lang.String r7 = "top"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> L95
            if (r6 == 0) goto L6c
            r6 = r8
            goto L6d
        L62:
            java.lang.String r7 = "bottom"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Exception -> L95
            if (r6 == 0) goto L6c
            r6 = r9
            goto L6d
        L6c:
            r6 = -1
        L6d:
            if (r6 == 0) goto L8b
            if (r6 == r8) goto L84
            if (r6 == r10) goto L7d
            if (r6 == r9) goto L76
            goto L91
        L76:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> L95
            r1.bottom = r5     // Catch: java.lang.Exception -> L95
            goto L91
        L7d:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> L95
            r1.right = r5     // Catch: java.lang.Exception -> L95
            goto L91
        L84:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> L95
            r1.top = r5     // Catch: java.lang.Exception -> L95
            goto L91
        L8b:
            int r5 = r5.getInt(r11)     // Catch: java.lang.Exception -> L95
            r1.left = r5     // Catch: java.lang.Exception -> L95
        L91:
            int r4 = r4 + 1
            goto L31
        L94:
            return r1
        L95:
            android.graphics.Rect r11 = androidx.appcompat.widget.y0.f5597a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.y0.b(android.graphics.drawable.Drawable):android.graphics.Rect");
    }

    public static PorterDuff.Mode c(int i16, PorterDuff.Mode mode) {
        if (i16 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i16 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i16 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i16) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}

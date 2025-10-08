package g4;

import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes12.dex */
public abstract class j2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f235897a;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f235898b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f235899c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f235900d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f235897a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f235898b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f235899c = declaredField3;
            declaredField3.setAccessible(true);
            f235900d = true;
        } catch (ReflectiveOperationException e16) {
            e16.getMessage();
        }
    }
}

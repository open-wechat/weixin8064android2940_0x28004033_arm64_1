package xa;

import com.google.gson.l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class c extends b {

    /* renamed from: d */
    public static Class f421777d;

    /* renamed from: b */
    public final Object f421778b;

    /* renamed from: c */
    public final Field f421779c;

    public c() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        Object obj;
        Field declaredField = null;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f421777d = cls;
            Field declaredField2 = cls.getDeclaredField("theUnsafe");
            declaredField2.setAccessible(true);
            obj = declaredField2.get(null);
        } catch (Exception unused) {
            obj = null;
        }
        this.f421778b = obj;
        try {
            declaredField = AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused2) {
        }
        this.f421779c = declaredField;
    }

    @Override // xa.b
    public void a(AccessibleObject accessibleObject) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Field field;
        boolean z16 = false;
        Object obj = this.f421778b;
        if (obj != null && (field = this.f421779c) != null) {
            try {
                f421777d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(obj, accessibleObject, Long.valueOf(((Long) f421777d.getMethod("objectFieldOffset", Field.class).invoke(obj, field)).longValue()), Boolean.TRUE);
                z16 = true;
            } catch (Exception unused) {
            }
        }
        if (z16) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e16) {
            throw new l("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e16);
        }
    }
}

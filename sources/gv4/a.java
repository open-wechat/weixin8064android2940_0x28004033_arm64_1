package gv4;

import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f256417a;

    /* renamed from: b, reason: collision with root package name */
    public final String f256418b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f256419c;

    /* renamed from: d, reason: collision with root package name */
    public Field f256420d;

    public a(Object obj, String str, String str2) {
        if (obj == null) {
            throw new IllegalArgumentException("obj cannot be null");
        }
        this.f256417a = obj;
        this.f256418b = str;
    }

    public Object a() throws NoSuchFieldException {
        b();
        Field field = this.f256420d;
        if (field == null) {
            throw new NoSuchFieldException();
        }
        try {
            return field.get(this.f256417a);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("unable to cast object");
        }
    }

    public final void b() {
        if (this.f256419c) {
            return;
        }
        this.f256419c = true;
        Class<?> superclass = this.f256417a.getClass();
        while (superclass != null) {
            try {
                Field declaredField = superclass.getDeclaredField(this.f256418b);
                declaredField.setAccessible(true);
                this.f256420d = declaredField;
                return;
            } catch (Exception unused) {
            } finally {
                superclass.getSuperclass();
            }
        }
    }
}

package xq;

import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f426197a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f426198b;

    /* renamed from: c, reason: collision with root package name */
    public Field f426199c;

    public c(Object obj, String str, String str2) {
        if (obj == null) {
            throw new IllegalArgumentException("obj cannot be null");
        }
        this.f426197a = obj;
    }

    public Object a() throws NoSuchFieldException {
        b();
        Field field = this.f426199c;
        if (field == null) {
            throw new NoSuchFieldException();
        }
        try {
            return field.get(this.f426197a);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("unable to cast object");
        }
    }

    public final void b() {
        if (this.f426198b) {
            return;
        }
        this.f426198b = true;
        Class<?> superclass = this.f426197a.getClass();
        while (superclass != null) {
            try {
                Field declaredField = superclass.getDeclaredField("mContentRoot");
                declaredField.setAccessible(true);
                this.f426199c = declaredField;
                return;
            } catch (Exception unused) {
            } finally {
                superclass.getSuperclass();
            }
        }
    }
}

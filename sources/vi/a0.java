package vi;

import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f381891a;

    /* renamed from: b, reason: collision with root package name */
    public final String f381892b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f381893c;

    /* renamed from: d, reason: collision with root package name */
    public Field f381894d;

    public a0(Class cls, String str) {
        if (cls == null || str == null || str.length() == 0) {
            throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
        }
        this.f381891a = cls;
        this.f381892b = str;
    }

    public synchronized Object a(Object obj) {
        return b(false, obj);
    }

    public synchronized Object b(boolean z16, Object obj) {
        c();
        Field field = this.f381894d;
        if (field != null) {
            try {
                return field.get(obj);
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException("unable to cast object");
            }
        }
        if (!z16) {
            throw new NoSuchFieldException();
        }
        j.f("ReflectFiled", String.format("Field %s is no exists.", this.f381892b), new Object[0]);
        return null;
    }

    public final synchronized void c() {
        if (this.f381893c) {
            return;
        }
        for (Class superclass = this.f381891a; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(this.f381892b);
                declaredField.setAccessible(true);
                this.f381894d = declaredField;
                break;
            } catch (Exception unused) {
            }
        }
        this.f381893c = true;
    }

    public synchronized boolean d(Object obj, Object obj2, boolean z16) {
        c();
        Field field = this.f381894d;
        if (field != null) {
            field.set(obj, obj2);
            return true;
        }
        if (z16) {
            j.f("ReflectFiled", String.format("Field %s is no exists.", this.f381892b), new Object[0]);
            return false;
        }
        throw new NoSuchFieldException("Method " + this.f381892b + " is not exists.");
    }
}

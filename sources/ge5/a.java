package ge5;

import java.lang.reflect.Field;
import rd5.o;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f237878a;

    /* renamed from: b, reason: collision with root package name */
    public final String f237879b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f237880c;

    /* renamed from: d, reason: collision with root package name */
    public Field f237881d;

    public a(Class cls, String str) {
        if (cls == null || str == null || str.length() == 0) {
            throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
        }
        this.f237878a = cls;
        this.f237879b = str;
    }

    public synchronized Object a(boolean z16) {
        b();
        Field field = this.f237881d;
        if (field != null) {
            try {
                return field.get(null);
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException("unable to cast object");
            }
        }
        if (!z16) {
            throw new NoSuchFieldException();
        }
        o.f344523c.w("ReflectFiled", String.format("Field %s is no exists.", this.f237879b), new Object[0]);
        return null;
    }

    public final synchronized void b() {
        if (this.f237880c) {
            return;
        }
        for (Class superclass = this.f237878a; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(this.f237879b);
                declaredField.setAccessible(true);
                this.f237881d = declaredField;
                break;
            } catch (Exception unused) {
            }
        }
        this.f237880c = true;
    }

    public synchronized boolean c(Object obj, Object obj2, boolean z16) {
        b();
        Field field = this.f237881d;
        if (field != null) {
            field.set(obj, obj2);
            return true;
        }
        if (z16) {
            o.f344523c.w("ReflectFiled", String.format("Field %s is no exists.", this.f237879b), new Object[0]);
            return false;
        }
        throw new NoSuchFieldException("Method " + this.f237879b + " is not exists.");
    }
}

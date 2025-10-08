package xn;

import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f425448a;

    /* renamed from: b, reason: collision with root package name */
    public final String f425449b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f425450c;

    /* renamed from: d, reason: collision with root package name */
    public Field f425451d;

    /* renamed from: e, reason: collision with root package name */
    public final String f425452e;

    public b(Object obj, String str, String str2) {
        if (obj == null) {
            throw new IllegalArgumentException("obj cannot be null");
        }
        this.f425448a = obj;
        this.f425449b = str;
        this.f425452e = str2;
    }

    public Object a() throws NoSuchFieldException {
        b();
        Field field = this.f425451d;
        if (field == null) {
            throw new NoSuchFieldException();
        }
        try {
            return field.get(this.f425448a);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("unable to cast object");
        }
    }

    public final void b() {
        if (this.f425450c) {
            return;
        }
        this.f425450c = true;
        Class<?> superclass = this.f425448a.getClass();
        while (superclass != null) {
            try {
                try {
                    Field declaredField = superclass.getDeclaredField(this.f425449b);
                    declaredField.setAccessible(true);
                    this.f425451d = declaredField;
                    return;
                } finally {
                    superclass.getSuperclass();
                }
            } catch (Exception unused) {
                String str = this.f425452e;
                if (str != null) {
                    try {
                        if (!str.equals("")) {
                            Field[] declaredFields = superclass.getDeclaredFields();
                            int length = declaredFields.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 < length) {
                                    Field field = declaredFields[i16];
                                    if (field.getType().getName().equals(str)) {
                                        field.setAccessible(true);
                                        this.f425451d = field;
                                        break;
                                    }
                                    i16++;
                                }
                            }
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }
}

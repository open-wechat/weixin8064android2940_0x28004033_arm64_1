package sd5;

import java.lang.reflect.Field;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.o0;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static volatile o0 f354956a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f354957b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f354958c;

    static {
        Class cls;
        Field field = null;
        try {
            try {
                cls = DispatchedContinuation.class;
                int i16 = DispatchedContinuation.f293128d;
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
        } catch (ClassNotFoundException unused2) {
            cls = Class.forName("kotlinx.coroutines.DispatchedContinuation");
        }
        f354957b = cls;
        if (cls != null) {
            try {
                Field field2 = cls.getField("continuation");
                if (field2 != null) {
                    field2.setAccessible(true);
                    field = field2;
                }
            } catch (NoSuchFieldError unused3) {
            }
        }
        f354958c = field;
    }
}

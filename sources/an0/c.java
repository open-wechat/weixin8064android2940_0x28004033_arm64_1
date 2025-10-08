package an0;

import android.hardware.camera2.CaptureRequest;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Constructor f4603a;

    public static final CaptureRequest.Key a(String name, Class klass) throws NoSuchMethodException, SecurityException {
        o.g(name, "name");
        o.g(klass, "klass");
        try {
            if (f4603a == null) {
                Constructor constructor = CaptureRequest.Key.class.getConstructor(String.class, klass.getClass());
                f4603a = constructor;
                o.d(constructor);
                constructor.setAccessible(true);
            }
            try {
                Constructor constructor2 = f4603a;
                o.d(constructor2);
                return (CaptureRequest.Key) constructor2.newInstance(name, klass);
            } catch (Exception e16) {
                e16.getMessage();
                return null;
            }
        } catch (NoSuchMethodException e17) {
            e17.getMessage();
            return null;
        }
    }
}
